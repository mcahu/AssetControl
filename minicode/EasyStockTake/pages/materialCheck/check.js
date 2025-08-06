// 引入 Dialog
import { listSelf } from "@/api/check.js"
Page({
  data: {
    checkAssetList:[],
    isEmity:false
  },
  // 查看详情
  viewDetail(e) {
    if (e.target.dataset.id) {
      wx.navigateTo({
        url: `/pages/materialCheck/detail?id=${e.target.dataset.id}`,
      });
    }
  },
  // 获取盘点列表
  getCheckList() {
    listSelf(1).then(res=>{
      console.log("checkList", res);
      if(res.data.length==0){
        this.setData({
          isEmity:true
        })
      }
      this.setData({
        checkAssetList:res.data
      });
    })
  },
  /**
   * 生命周期函数--监听页面显示
   */
  onShow() {
    this.getCheckList();
  },

});