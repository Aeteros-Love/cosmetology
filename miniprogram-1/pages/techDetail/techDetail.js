// pages/techDetail/techDetail.js
Page({

    /**
     * 页面的初始数据
     */
    data: {
        techInfo:{},
        projectData:[],
        businessInfo:{}
    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad: function (options) {
        var that=this
        wx.request({
            url: 'http://127.0.0.1:8080/technician/getTecbyId/'+options.id, //仅为示例，并非真实的接口地址
            header: {
              'content-type': 'application/json' // 默认值
            },
            success (res) {
              if (res.data.code=='0001') {
                that.setData({
                    techInfo:res.data.data,
                    projectData:res.data.data.projects,
                    businessInfo:res.data.data.business
                })
              }
            }
          })
    },
    toProDetail:function(e){
      var pid=e.currentTarget.dataset.id;
      wx.navigateTo({
        url: '/pages/proDetail/proDetail?id='+pid,
      })
    },
    gohere:function(){
      wx.request({
        url: 'https://apis.map.qq.com/ws/geocoder/v1', //仅为示例，并非真实的接口地址
        data:{
          address:this.data.businessInfo.busaddress, //商家地址信息
          key:'5WNBZ-2JYR6-SPUSL-M3WGH-U4KDT-K2FYV'  //开发者key
        },
        header: {
          'content-type': 'application/json' // 默认值
        },
        success (res) {
          wx.openLocation({
            latitude:res.data.result.location.lat,  //位置维度信息
            longitude:res.data.result.location.lng, //位置经度信息
            scale: 18
          })
        }
      })
    },
    tels: function(){
      wx.makePhoneCall({
        phoneNumber: this.data.businessInfo.bustell,
      })
    },
    /**
     * 生命周期函数--监听页面初次渲染完成
     */
    onReady: function () {

    },

    /**
     * 生命周期函数--监听页面显示
     */
    onShow: function () {

    },

    /**
     * 生命周期函数--监听页面隐藏
     */
    onHide: function () {

    },

    /**
     * 生命周期函数--监听页面卸载
     */
    onUnload: function () {

    },

    /**
     * 页面相关事件处理函数--监听用户下拉动作
     */
    onPullDownRefresh: function () {

    },

    /**
     * 页面上拉触底事件的处理函数
     */
    onReachBottom: function () {

    },

    /**
     * 用户点击右上角分享
     */
    onShareAppMessage: function () {

    }
})