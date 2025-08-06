import axios from 'axios'
import { ElMessage } from 'element-plus'
// import { getToken } from '@/stores/auth'
import router from '@/router'

axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'

const service = axios.create({
//   baseURL: import.meta.env.VITE_API_BASE_URL,

  // baseURL: "http://192.168.4.7:8081",
  baseURL: "http://localhost:8081",

  timeout: 10000
})
service.defaults.withCredentials = true;
// 请求拦截器
service.interceptors.request.use(
  config => {
    // if (getToken()) {
    //   config.headers['Authorization'] = `Bearer ${getToken()}`
    // }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      ElMessage.error(res.message || 'Error')
      return Promise.reject(new Error(res.message || 'Error'))
    } else {
      return res
    }
  },
  error => {
    // ✅ 完整错误处理逻辑如下：
    const status = error?.response?.status
    if (status === 401) {
      ElMessage.error('未授权，请重新登录')
      // 清除登录信息并跳转登录页
      localStorage.removeItem('JSESSIONID')
      
      // 确保跳转
      router.replace('/login').then(() => {
        window.location.reload() // 强制刷新页面
      })
    } else if (error.request) {
      // 🌐 请求已发出但无响应（网络问题）
      ElMessage.error('网络错误，请检查您的网络连接')
    } else if (error.message.includes('timeout')) {
      // ⏱️ 请求超时
      ElMessage.error('请求超时，请稍后重试')
    } else {
      // ❓ 其他未知错误
      ElMessage.error(`请求异常：${error.message}`)
    }

    return Promise.reject(error)
  }
)

export default service;