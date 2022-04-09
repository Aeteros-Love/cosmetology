// pages/order/order.js
Page({

    /**
     * 页面的初始数据
     */
    data: {
        busInfo:[],
        date:'日期选择',
        time:'时间选择'
    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad: function (options) {
        var that = this
        wx.request({
            url: 'http://127.0.0.1:8080/project/getBusAndProByProId', //仅为示例，并非真实的接口地址
            data: {
                id: options.id
            },
            header: {
              'content-type': 'application/json' // 默认值
            },
            success (res) {
                that.setData({
                    busInfo: res.data.data
                }) 
            }
        })
    },
    bindDateChange:function(e){
        this.setData({
            date: e.detail.value
        }) 
    },
    bindTimeChange:function(e){
        this.setData({
            time: e.detail.value
        }) 
    },
    formSubmit:function(e){
        var that = this
        //判断用户是否在线
        wx.getStorage({
            key:"token",
            success(res){
                //发起请求
                wx.request({
                    url: 'http://127.0.0.1:8080/order/createOrder', //仅为示例，并非真实的接口地址
                    data: {
                        token:res.data,
                        proname:that.data.busInfo.proname,
                        makedate:that.data.date + " " + that.data.time,
                        username:e.detail.value.username,
                        usertell:e.detail.value.phone,
                        information:e.detail.value.information,
                        busid:that.data.busInfo.busid,
                        proid:that.data.busInfo.id
                    },
                    method:"POST",
                    header: {
                      'content-type': 'application/x-www-form-urlencoded' // 默认值
                    },
                    success (res) {
                        if(res.data.code == '0001'){
                            wx.switchTab({
                                url: '/pages/my/my',
                            })
                            wx.showToast({
                                title: '预定成功',
                                icon: 'success',
                                duration: 2000
                            })
                        }
                    }
                })
            },
            fail:function(){
                //失败挑战
                wx.navigateTo({
                    url: '/pages/login/login',
                })
                wx.showToast({
                    title: '请先登录',
                    icon: 'error',
                    duration: 2000
                })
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