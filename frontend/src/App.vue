<template>
  <div id="app">
    <h1>二手交易平台</h1>
    <div v-if="!isLoggedIn">
      <h2>登录</h2>
      <input v-model="loginForm.username" placeholder="用户名" />
      <input v-model="loginForm.password" type="password" placeholder="密码" />
      <button @click="login">登录</button>
      <h2>注册</h2>
      <input v-model="registerForm.username" placeholder="用户名" />
      <input v-model="registerForm.password" type="password" placeholder="密码" />
      <input v-model="registerForm.email" placeholder="邮箱" />
      <button @click="register">注册</button>
    </div>
    <div v-else>
      <h2>商品列表</h2>
      <div v-for="product in products" :key="product.id" class="product">
        <h3>{{ product.name }}</h3>
        <p>{{ product.description }}</p>
        <p>价格: {{ product.price }}</p>
        <img v-if="product.imageUrl" :src="product.imageUrl" alt="商品图片" />
      </div>
      <h2>发布商品</h2>
      <input v-model="productForm.name" placeholder="商品名称" />
      <input v-model="productForm.description" placeholder="商品描述" />
      <input v-model="productForm.price" placeholder="价格" type="number" step="0.01" />
      <input v-model="productForm.imageUrl" placeholder="图片URL" />
      <button @click="addProduct">发布</button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'App',
  data() {
    return {
      isLoggedIn: false,
      currentUser: null,
      loginForm: {
        username: '',
        password: ''
      },
      registerForm: {
        username: '',
        password: '',
        email: ''
      },
      productForm: {
        name: '',
        description: '',
        price: '',
        imageUrl: ''
      },
      products: []
    }
  },
  methods: {
    async login() {
      const response = await fetch('/api/users/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(this.loginForm)
      })
      const user = await response.json()
      if (user) {
        this.isLoggedIn = true
        this.currentUser = user
        this.loadProducts()
      }
    },
    async register() {
      await fetch('/api/users/register', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(this.registerForm)
      })
      alert('注册成功，请登录')
    },
    async loadProducts() {
      const response = await fetch('/api/products')
      this.products = await response.json()
    },
    async addProduct() {
      const productData = {
        ...this.productForm,
        userId: this.currentUser.id
      }
      await fetch('/api/products', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(productData)
      })
      this.loadProducts()
      this.productForm = {
        name: '',
        description: '',
        price: '',
        imageUrl: ''
      }
    }
  }
}
</script>

<style>
#app {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}
.product {
  border: 1px solid #ccc;
  padding: 10px;
  margin: 10px 0;
}
img {
  max-width: 200px;
}
</style>