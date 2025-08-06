// 引入 Dialog
import { checkAssetList, saveCheck, saveDetail } from "@/api/check.js"
Page({
  data: {
    activeNames: [],
    checked: true,
    checkGroups: {},
    isEmpty: true,

    show: false,
    discrepancyNote: "",
    inventoryCheckDetailId:"",
    checkId:"",
    assetId:"",
    difference:0

  },


 
  onChange(event) {
    this.setData({
      activeNames: event.detail,
    });
  },
  // 查看详情
  viewDetail() {
    wx.navigateTo({
      url: '/pages/check/assetcheck'
    })
  },

  onAbnormalClick(event) {
    const dataset = event.currentTarget.dataset;
    console.log(dataset);
    const locationName = dataset.location;
    const categoryName = dataset.category;
    const assetIndex = dataset.index;
    this.setData({
      show: true,
      inventoryCheckDetailId:dataset.inventorycheckdetailid,
      checkId:dataset.checkid,
      assetId:dataset.assetsid
    })
  },
  //确定异常
  async confirm(){
    console.log("------------->",this.data.discrepancyNote,this.data.inventoryCheckDetailId,this.data.checkId,this.data.assetId,this.data.difference);
    const result=await saveDetail({
      discrepancyNote:this.data.discrepancyNote,
    inventoryCheckDetailId:this.data.inventoryCheckDetailId,
    checkId:this.data.checkId,
    assetId:this.data.assetId,
    difference:this.data.difference
    })
    if(result.code===200){
      wx.showToast({
        title: '提交成功',
        icon:"error",
        mask:true
      })
    }
  },
  onClose(event) {
    this.setData({
      show: false
    })
  },

  // 删除不再使用的checked属性
  // data: {
  //   activeNames: [],
  //   checkGroups: {},
  //   isEmpty: true,
  //   show: false,
  //   discrepancyNote: "",
  //   locationName: "",
  //   categoryName: "",
  //   assetIndex: "",
  //   totalAssetsCount: 0
  // },

  onSaveCheck() {
    var data = []
    // 遍历每个 location
    for (let location in this.data.checkGroups) {
      const categories = this.data.checkGroups[location];

      // 遍历每个分类（如电脑、手机）
      for (let category in categories) {
        const assets = categories[category];

        // 遍历资产数组
        for (let i = 0; i < assets.length; i++) {
          var assetItem = assets[i]
          assetItem.id = assetItem.inventoryCheckDetailId
          data.push(assetItem)
        }
      }
    }

    saveCheck(data).then(res=>{
      if(res.code==200){
        wx.showToast({
          title: '提交成功',
          mask:true
        })
      }
    })
  },
  groupByLocationAndCategory(data) {
    const groupedByLocation = {};

    data.forEach(item => {
      const { locationName, categoryName } = item;
  
      if (!groupedByLocation[locationName]) {
        groupedByLocation[locationName] = {};
      }
  
      if (!groupedByLocation[locationName][categoryName]) {
        groupedByLocation[locationName][categoryName] = [];
      }
      if (item.actualQuantity == 1) {
        item.checked = true;
      } else {
        item.checked = false;
      }
      groupedByLocation[locationName][categoryName].push(item);
    });
    return groupedByLocation;
  },
  getCheckList(id) {
    this.setData({
      checkGroups: []
    });
    checkAssetList(id).then(res=>{
      
      console.log("checkAssetList", res);
      var group = this.groupByLocationAndCategory(res.data);
      this.setData({
        checkGroups: group
      });
      this.setData({
        isEmpty: Object.keys(group).length === 0
      });
      console.log("group = ", group);
    })
  },
  /**
   * 生命周期函数--监听页面显示
   */
  onLoad(options) {
    this.getCheckList(options.id);
  },

});