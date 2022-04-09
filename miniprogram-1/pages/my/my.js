// pages/my/my.js
Page({

    /**
     * 页面的初始数据
     */
    data: {
        userInfo:[],
        navTabData:['全部订单','已消费','待消费','预定中'],
        currentIndex:0,
        orderData:[],
    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad: function (options) {
        var that = this;
        wx.getStorage({
            key: 'userInfo',
            success (res) {
              that.setData({
                  userInfo:res.data
              })
            }
        })
        wx.getStorage({
            key: 'token',
            success (res) {
              //用户已登录 拿默认页面订单数据
              wx.request({
                url: 'http://127.0.0.1:8080/order/getOrderByState', //仅为示例，并非真实的接口地址
                data: {
                    token: res.data,
                    orderstate:''
                },
                header: {
                  'content-type': 'application/json' // 默认值
                },
                success (res) {
                    that.setData({
                        orderData:res.data.data
                    })
                }
            })
            }
        })
    },
    toRegister:function(){
        wx.navigateTo({
            url: '/pages/register/register'
        })
    },
    toLogin:function(){
        wx.navigateTo({
            url: '/pages/login/login'
        })
    },
    getOrderData:function(e){
        var that = this
        var index = e.currentTarget.dataset.inx
        that.setData({
            currentIndex:index
        })
        var orderstate = ''
        if(index == 1){
            orderstate = 2
        }else if(index == 1){
            orderstate = 1
        }else if(index == 3){
            orderstate = 0
        }
        //获得token 如果成功则发起请求
        wx.getStorage({
            key: 'token',
            success (res) {
              //用户已登录 拿默认页面订单数据
              wx.request({
                url: 'http://127.0.0.1:8080/order/getOrderByState', //仅为示例，并非真实的接口地址
                data: {
                    token: res.data,
                    orderstate: orderstate
                },
                header: {
                  'content-type': 'application/json' // 默认值
                },
                success (res) {
                    that.setData({
                        orderData:res.data.data
                    })
                }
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