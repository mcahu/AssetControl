import WxRequest, { ErrorType } from 'wx-request-plus';

// 推荐方式: 使用静态工厂方法创建实例
const http = WxRequest.create({
  baseURL: 'http://127.0.0.1:8081',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
});

// 请求拦截器
http.interceptors.request.use(
  config => {
    // 添加token
    config.headers = { 
      ...config.headers,
      'Cookie': `JSESSIONID=${wx.getStorageSync('sessionId')}` 
    };
    // 对GET请求默认启用缓存
    if (config.method?.toUpperCase() === 'GET' && config.cache === undefined) {
      config.cache = true;
    }
    return config;
  },
  error => {
    return Promise.reject(error);
  }
);

// 响应拦截器
http.interceptors.response.use(
  response => response.data,
  error => {
    // 根据错误类型处理
    console.log(error.type,ErrorType)
    switch(error.type) {
      case ErrorType.TIMEOUT:
        console.error('请求超时', error.config.url);
        break;
      case ErrorType.NETWORK:
        console.error('网络连接错误', error.config.url);
        break;
      case ErrorType.SERVER:
        console.error('服务器错误', error.status, error.config.url);
        break;
      case ErrorType.CLIENT:
        wx.clearStorageSync()
        wx.reLaunch({
          url: '/pages/login/login',
        })
       // console.error('客户端错误', error.status, error.config.url);
        break;
    }
    
    // 可以选择继续抛出错误或返回特定值
    return Promise.reject(error);
  }
);

// 导出wxRequest实例
export default http;