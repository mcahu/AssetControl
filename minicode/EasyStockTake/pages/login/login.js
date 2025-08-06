// pages/login/login.js
import { login } from "@/api/login.js"
const app = getApp()
Page({

  /**
   * 页面的初始数据
   */
  data: {
    statusBarHeight: app.globalData.statusBarHeight,
    username:"admin5",
    password:"admin",
    passwordType:true
    // userType:0
  },

  // 表单提交
  onSubmit() {
    const { username, password } = this.data;
    
    // 表单验证
    if (!username || !password) {
      wx.showToast({
        title: '请填写完整信息',
        icon: 'none'
      });
      return;
    }
    
    // 模拟登录请求
    wx.showLoading({
      title: '登录中...'
    });
    
    login({
      username,
      password
    }).then(res=>{
      console.log(res);

      wx.showToast({
        title: '登录成功',
        icon: 'success'
      });
      // 存储用户信息
      wx.setStorageSync('sessionId', res.data.sessionId);
      wx.setStorageSync('id', res.data.id);
      wx.setStorageSync('username', res.data.username);
      wx.switchTab({
        url: '/pages/index/index'
      });
    }).catch(err=>{
      console.log(err);
      wx.hideLoading();
    })
  },

  // 新增方法：切换密码可见性
  togglePasswordVisibility() {
    console.log(2121)
    this.setData({
      passwordType: !this.data.passwordType
    });
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad(options) {

  },

  /**
   * 生命周期函数--监听页面初次渲染完成
   */
  onReady() {

  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow() {

  },

  /**
   * 生命周期函数--监听页面隐藏
   */
  onHide() {

  },

  /**
   * 生命周期函数--监听页面卸载
   */
  onUnload() {

  },

  /**
   * 页面相关事件处理函数--监听用户下拉动作
   */
  onPullDownRefresh() {

  },

  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom() {

  },

  /**
   * 用户点击右上角分享
   */
  onShareAppMessage() {

  }
})