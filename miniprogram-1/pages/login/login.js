// pages/login/login.js
Page({

    /**
     * 页面的初始数据
     */
    data: {

    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad: function (options) {

    },
    formSubmit:function(e){
        wx.login({
            success (res) {
                if (res.code) {
                    //发起网络请求
                    wx.request({
                        url: 'http://127.0.0.1:8080/user/userLogin', //仅为示例，并非真实的接口地址
                        data: {
                        code: res.code,
                        phone: e.detail.value.phone,
                        password: e.detail.value.password
                        },
                        method:"POST",
                        header: {
                          'content-type': 'application/x-www-form-urlencoded' // 默认值
                        },
                        success (res) {
                            if(res.data.code == '0003'){
                                // wx.switchTab({
                                //     url: '/pages/my/my'
                                // })
                                wx.showToast({
                                    title: res.data.msg,
                                    icon: 'success',
                                    duration: 2000
                                })
                                wx.navigateBack({
                                    delta: 1
                                  })
                                wx.setStorage({
                                    key:"token",
                                    data: res.data
                                })
                            }else{
                                wx.showToast({
                                    title: res.data.msg,
                                    icon: 'error',
                                    duration: 2000
                                })
                            }
                        }
                    })
                }
            }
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