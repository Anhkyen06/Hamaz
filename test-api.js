// Test API endpoints
const axios = require('axios');

const API_BASE = 'http://localhost:8080/api';

async function testAPI() {
  try {
    console.log('🧪 Testing API endpoints...\n');

    // Test 1: Health check
    console.log('1. Testing health check...');
    try {
      const healthResponse = await axios.get(`${API_BASE}/health`);
      console.log('✅ Health check passed:', healthResponse.status);
    } catch (error) {
      console.log('❌ Health check failed:', error.message);
    }

    // Test 2: Register new user
    console.log('\n2. Testing user registration...');
    try {
      const registerData = {
        username: 'testuser2',
        password: 'test123',
        email: 'testuser2@hamaz.vn',
        firstName: 'Test',
        lastName: 'User2'
      };
      
      const registerResponse = await axios.post(`${API_BASE}/auth/register`, registerData);
      console.log('✅ Registration successful:', registerResponse.status);
    } catch (error) {
      console.log('❌ Registration failed:', error.response?.data || error.message);
    }

    // Test 3: Login
    console.log('\n3. Testing user login...');
    try {
      const loginData = {
        username: 'customer',
        password: 'customer123'
      };
      
      const loginResponse = await axios.post(`${API_BASE}/auth/login`, loginData);
      console.log('✅ Login successful:', loginResponse.status);
      console.log('Token:', loginResponse.data.token ? 'Present' : 'Missing');
    } catch (error) {
      console.log('❌ Login failed:', error.response?.data || error.message);
    }

    // Test 4: Get products
    console.log('\n4. Testing products endpoint...');
    try {
      const productsResponse = await axios.get(`${API_BASE}/products`);
      console.log('✅ Products endpoint working:', productsResponse.status);
      console.log('Products count:', productsResponse.data.length || 'Unknown');
    } catch (error) {
      console.log('❌ Products endpoint failed:', error.response?.data || error.message);
    }

    // Test 5: Get categories
    console.log('\n5. Testing categories endpoint...');
    try {
      const categoriesResponse = await axios.get(`${API_BASE}/products/categories`);
      console.log('✅ Categories endpoint working:', categoriesResponse.status);
      console.log('Categories count:', categoriesResponse.data.length || 'Unknown');
    } catch (error) {
      console.log('❌ Categories endpoint failed:', error.response?.data || error.message);
    }

  } catch (error) {
    console.error('❌ API test failed:', error.message);
  }
}

// Run the test
testAPI();










