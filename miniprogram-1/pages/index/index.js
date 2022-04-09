// pages/index/index.js
Page({

    /**
     * 页面的初始数据
     */
    data: {
        bannerData:[],
        navData:[],
        proData:[],
        page: 1,
        isData: true,
        proDataByType:[],
        typename: "推荐",
        currentIndex: 0
    },

    /**
     * 生命周期函数--监听页面加载
     */
    onLoad: function (options) {
        var that = this
        wx.request({
            url: 'http://127.0.0.1:8080/image/queryImageByType', //仅为示例，并非真实的接口地址
            data: {
              imagetype: 'banner'
            },
            header: {
              'content-type': 'application/json' // 默认值
            },
            success (res) {
              if(res.data.code == '0001'){
                  that.setData({
                      bannerData:res.data.data
                  })
              }
            }
          })

          wx.request({
            url: 'http://127.0.0.1:8080/image/queryImageByType', //仅为示例，并非真实的接口地址
            data: {
              imagetype: 'nav'
            },
            header: {
              'content-type': 'application/json' // 默认值
            },
            success (res) {
              if(res.data.code == '0001'){
                  that.setData({
                      navData:res.data.data
                  })
              }
            }
          })

          wx.request({
            url: 'http://127.0.0.1:8080/project/getProInfos', //仅为示例，并非真实的接口地址
            data:{
              page:that.data.page,
              limit:10
            },
            header: {
              'content-type': 'application/json' // 默认值
            },
            success (res) {
              if(res.data.code == '0001'){
                that.setData({
                    proData:res.data.data
                })
              }
            }
          })
    },
    toProDetail:function(e){
      wx.navigateTo({
        url: '/pages/proDetail/proDetail?id=' + e.currentTarget.dataset.id,
      })
    },
    lower:function(e){
      var that = this
      if(e.currentTarget.dataset.name != that.data.typename&&e.currentTarget.dataset.name!=null){
        that.data.isData=true
        that.data.page =0
        that.setData({
          typename: e.currentTarget.dataset.name,
          proData:[]
        })
        var index = e.currentTarget.dataset.id
        that.setData ({
          currentIndex: index
        })
      }
      if(that.data.typename != "推荐"){
        that.data.page++
        if(that.data.isData == true){
          wx.request({
            url: 'http://127.0.0.1:8080/project/getProByType', //仅为示例，并非真实的接口地址
            header: {
              'content-type': 'application/json' // 默认值
            },
            data: {
              typename: that.data.typename,
              page: that.data.page,
              limit:'10'
            },
            success (res) {
              if(res.data.code == "0001"){
                var proList = [...that.data.proData, ...res.data.data]
                if(proList.length>=res.data.count){
                  that.data.isData = false
                }
                that.setData({
                  proData:proList
                })
              }
            }
          })
        }
      }else{
        that.data.page++
        if(that.data.isData == true){
          wx.request({
            url: 'http://127.0.0.1:8080/project/getProInfos', //仅为示例，并非真实的接口地址
            header: {
              'content-type': 'appX lication/json' // 默认值
            },
            data: {
              page: that.data.page,
              limit:'10'
            },
            success (res) {
              if(res.data.code == "0001"){
                var proList = [...that.data.proData, ...res.data.data]
                if(proList.length>=res.data.count){
                  that.data.isData = false
                  wx.showToast({
                    title: '已经到底啦~',
                    icon: 'none'
                  })
                }
                that.setData({
                  proData:proList
                })
              }
            }
          })
        }
      }
    },
    toSearch:function(){
      wx.navigateTo({
        url: '/pages/search/search',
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