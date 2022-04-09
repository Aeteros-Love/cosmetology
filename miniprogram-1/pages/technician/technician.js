// pages/technician/technician.js
Page({

    /**
     * 页面的初始数据
     */
    data: {
        tecData:[]
    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad: function (options) {
        var that = this
        wx.request({
            url: 'http://127.0.0.1:8080/technician/getTecInfo', //仅为示例，并非真实的接口地址
            header: {
              'content-type': 'application/json' // 默认值
            },
            success (res) {
                if(res.data.code == '0001'){
                  that.setData({
                    tecData:res.data.data
                })
              }
            }
          })
    },
    toTechDetail:function(e){
      var pid=e.currentTarget.dataset.id;
      wx.navigateTo({
        url: '/pages/techDetail/techDetail?id='+pid,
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