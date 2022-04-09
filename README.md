easycode：自动代码生成器

jar

```java
<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-web</artifactId>
		</dependency>

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-test</artifactId>
			<scope>test</scope>
		</dependency>

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-jdbc</artifactId>
		</dependency>
		<dependency>
			<groupId>mysql</groupId>
			<artifactId>mysql-connector-java</artifactId>
			<scope>runtime</scope>
		</dependency>
		<dependency>
			<groupId>org.mybatis.spring.boot</groupId>
			<artifactId>mybatis-spring-boot-starter</artifactId>
			<version>2.2.0</version>
		</dependency>

		<dependency>
			<groupId>org.springframework.data</groupId>
			<artifactId>spring-data-commons</artifactId>
			<version>2.5.4</version>
		</dependency>
```





## 业务需求

### 首页轮播图

后端提供数据

分析：需要哪些参数：imagetype ：banner   imagestate = 1 

请求路径：queryImageByType 

返回值：List



小程序：

js发请求：

```javascript
wx.request({
      url: 'http://localhost:8080/image/queryImageByType', //仅为示例，并非真实的接口地址
      data: {
        imagetype: 'banner'
      },
      header: {
        'content-type': 'application/json' // 默认值
      },
      success (res) {
        console.log(res.data)
        if (res.data.code == '0001') {
          that.setData({
            bannerData:res.data.data
          })
        }
      }
```

h5:微信文档---》组件---》视图容器----》swiper

```html
<swiper indicator-dots="{{indicatorDots}}"
        autoplay="{{autoplay}}" interval="{{interval}}" duration="{{duration}}">
        <block wx:for="{{background}}" wx:key="*this">
          <swiper-item>
            <view class="swiper-item {{item}}"></view>
          </swiper-item>
        </block>
      </swiper>
```

css:

```css
page{
  height: 100%;
}

swiper image{
  width: 100%;
}
swiper{
  height: 26%;
}
```



### 导航栏

分析：需要哪些参数：imagetype ：nav ，imagestate = 1 

请求路径：queryImageByType 

返回值：List



后端：调用轮播图的接口

小程序：js发起请求：

```javascript
wx.request({
      url: 'http://localhost:8080/image/queryImageByType', //仅为示例，并非真实的接口地址
      data: {
        imagetype: 'nav'
      },
      header: {
        'content-type': 'application/json' // 默认值
      },
      success (res) {
        console.log(res.data)
        if (res.data.code == '0001') {
          that.setData({
            navData:res.data.data
          })
        }
      }
    })
```

h5页面：

```html
<view class="nav">
  <view class="navItem" wx:for="{{navData}}" wx:key="*this">
    <image src="{{'http://localhost:8080/img/'+item.imageurl}}"></image>
    <view>{{item.imagetitle}}</view>
  </view>
</view>
```

css:

```css
.nav{
  display: flex;
  justify-content: space-between;
  padding: 0 20rpx;
  margin-top: 40rpx;
}

.navItem image{
  width: 100rpx;
  height: 100rpx;
}

.navItem{
  display: flex;
  align-items: center;
  flex-direction: column;
}
```



### 定义首页接口：项目信息全查询

页面需要的数据：项目图片、项目名称、项目价格、项目描述

接口参数：无

接口路径：getProInfos

项目图片的路径需要关联查询：image表

```sql
select
            p.id pid,
            p.proexplain,
            p.proprice,
            p.prostep,
            p.protypeid,
            p.proname,
            p.imageid,
            p.prostatus,
            p.busid,
            p.tecid,
            i.imageurl
          from
            project p ,image i
          where
            p.imageid = i.id
          and
            p.prostatus='1'
```



### tabbar页面

新建两个页面：技师页面、个人页面

小程序文档----》框架---》小程序配置---》全局配置

```java
"tabBar": {
    "list": [
      {
        "pagePath": "pages/index/index",
        "text": "首页"
      },
      {
        "pagePath": "pages/logs/logs",
        "text": "日志"
      }
    ]
  }
```



### 小程序授权

创建一个授权页面

小程序的API---》开放接口---》用户信息----》wx.getUserProfile



### 注册功能

1、接收参数 ：用户名、手机号、密码、nickname、微信头像url

接收参数--->非空判断--->判断用户是否存在--->密码加密---->用户注册

post请求的header: 'Content-type': 'application/x-www-form-urlencoded'

```java
<!--md5加密-->
        <dependency>
            <groupId>org.apache.shiro</groupId>
            <artifactId>shiro-core</artifactId>
            <version>1.4.0</version>
        </dependency>
```





### 登录功能

小程序端：wx.login()---->获取code-------request()：code、phone、password

后端：接收参数（code、phone、password）----->非空校验---->密码加密（对比密文、手机号对比）----->调用获取凭证接口（获取session_key和openid，通过code和appid和app密钥）----->生成自定义登录状态（token：和session_key和openid）------>把我们所有的所有的信息更新进数据库



jar

```java
<dependency>
			<groupId>org.apache.httpcomponents</groupId>
			<artifactId>httpclient</artifactId>
			<version>4.5.7</version>
		</dependency>
		<dependency>
			<groupId>org.apache.httpcomponents</groupId>
			<artifactId>httpcore</artifactId>
			<version>4.4.11</version>
		</dependency>
		<dependency>
			<groupId>com.alibaba</groupId>
			<artifactId>fastjson</artifactId>
			<version>1.2.40</version>
		</dependency>
```

模拟get访问

```java
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;

public class HttpClientUtil {

    public static String doGet(String url) {
        String result = null;
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpGet get = new HttpGet(url);
        CloseableHttpResponse response = null;
        try {
            response = httpClient.execute(get);
            if (response != null && response.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = response.getEntity();
                result = EntityUtils.toString(entity,"utf8");
            }
            return result;
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                httpClient.close();
                if (response != null) {
                    response.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
```





### 点击产品进去商品详情页面

1、对每个产品绑定一个点击事件

2、点击之后--->详情页面  (index.JS 点击事件，需要携带上一个参数id）

3、详情页面应该展示哪个产品取决于我传输的是哪个id

4、根据id查询我的项目详情



### 点击商品详情页面的预定按钮进行预定

1、在商品详情页面点击立即预定---->跳转到订单页面  一定要携带上产品id

2、订单页面获取id

3、根据产品id获取订单页面所需要的数据



4、提供数据：imageirl（图片表）、商家名称（商家表）、项目名称（项目表）、服务时间（商家表）





### 创建订单

需求：点击确认预定之后，需要生成一个新的订单，如果做

1、确定后台需要哪些数据：token（openid根据token获取）、项目名称、预约时间、预约客户姓名、手机号、留言、bid、pid

2、把相依的订单所需要的数据生成新的订单并存入数据库



### 个人订单展示

我的页面：tab栏 【全部订单、已消费、待消费、预定中】

现状：所有的view（全部订单、已消费、待消费、预定中）都有下边框。。。。希望的效果：点击某一个view标签时，给当前的标签加上一个下边框

当该标签的的class属性等于navTab时就会有效果，点击某一个view标签时，给该标签加上class=navTab



查看订单：需要参数：token(拿openid查询自己的订单)、订单状态

订单状态：

| 订单状态 | 状态码 |
| -------- | ------ |
| 预定中   | 0      |
| 待消费   | 1      |
| 已消费   | 2      |

展示的数据：项目图片（图片表）、项目名称（项目表）、商家名称（商家表）、项目价格（项目表）、商家营业时间（商家表） 订单表



### 首页产品详情分页展示

1、第一次进入首页时默认加载10条数据，每页10条，逐次增加页数

2、页面触发上拉刷新（发请求--->获取数据）



select * from p limit 0 ,10      10,10    20,10    30，10

页数：1，10      2，10     3，10       4，10 





小总结：

1、搭建项目

​	1）、新建maven项目

​	2）、添加依赖web依赖、mysql依赖、mybatis依赖、http依赖、shiro依赖

​    3）、集成easycode 自动生成代码，controller service接口  service实现类 dao接口 sql映射文件 模型类

​	4）、启动类扫描dao接口 @mapperscan（”**） 

​	5）、配置信息

2、业务处理（详情如上）





## 服务器部署

代码修改

启动类的修改

继承SpringBootServletInitializer

重写方法

```java
@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder.sources(DemoApplication.class);
	}
```



创建一个config的包、创建CorsConfig类

跨域

```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry){
        registry.addMapping("/**").allowedOriginPatterns("*")
                .allowedMethods("GET","HEAD","PUT","DELETE","OPTIONS")
                .allowCredentials(true).maxAge(3600);
    }
}
```



打jar包

pom.xml中 ----build-----plugins添加

```java
<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
			</plugin>
```

打war包

```java
<plugin>
    <!--springboot的maven插件-->
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-maven-plugin</artifactId>
    <version>1.4.1.RELEASE</version>
    <executions>
        <execution>
            <goals>
                <goal>repackage</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

声明打包方式

```java
<packaging>war</packaging>
```



打包命令 mvn clean package