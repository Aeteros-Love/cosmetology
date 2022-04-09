package com.xkd.demo.util;

import com.zhenzi.sms.ZhenziSmsClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;


@Configuration      //1.主要用于标记配置类，兼备Component的效果。
@EnableScheduling   // 2.开启定时任
public class SendMessageUtil {

//    public String telephone = null;
//    public Date makeDate = null;

//    public SendMessageUtil(){
//
//        Date today = new Date();//获取今天的日期
//        Calendar c = Calendar.getInstance();
//        c.setTime(today);
//        c.add(Calendar.DAY_OF_MONTH, 1);
//        this.makeDate = c.getTime();//这是明天
//    }

//    @Scheduled(cron = "0/5 * * * * ?")
    public void send(String telephone){

        try {
            String apiUrl = "https://sms_developer.zhenzikj.com";
            //榛子云系统上获取
            String appId = "111327";
            String appSecret = "72aabbbb-8e76-422d-b2b2-f6eca77cb094";
            String templateId= "8834";
            //然后创建一个map集合
            Map<String,Object> map = new HashMap<>();
            map.put("number",telephone);
            map.put("templateId",templateId);

            //然后创建一个字符串类型的数组用来存放模板参数
            String code = String.valueOf(new Random().nextInt(999999));
            String[] templateParams = new String[2];
            templateParams[0] = code;
            templateParams[1] = "2";
            map.put("templateParams",templateParams);
            ZhenziSmsClient client = new ZhenziSmsClient(apiUrl, appId, appSecret);

            String send = client.send(map);

        } catch (Exception e) {
            e.printStackTrace();
        }
//        Date now = new Date();
//        int seconds = (int)((now.getTime() - this.makeDate.getTime())/1000);
//
//        if(seconds==0){
//            try {
//                String apiUrl = "https://sms_developer.zhenzikj.com";
//                //榛子云系统上获取
//                String appId = "111327";
//                String appSecret = "72aabbbb-8e76-422d-b2b2-f6eca77cb094";
//                String templateId= "8834";
//                //然后创建一个map集合
//                Map<String,Object> map = new HashMap<>();
//                map.put("number",this.telephone);
//                map.put("templateId",templateId);
//
//                //然后创建一个字符串类型的数组用来存放模板参数
//                String code = String.valueOf(new Random().nextInt(999999));
//                String[] templateParams = new String[2];
//                templateParams[0] = code;
//                templateParams[1] = "2";
//                map.put("templateParams",templateParams);
//                ZhenziSmsClient client = new ZhenziSmsClient(apiUrl, appId, appSecret);
//
//                String send = client.send(map);
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }

    }

//    public String getTelephone() {
//        return telephone;
//    }
//
//    public void setTelephone(String telephone) {
//        this.telephone = telephone;
//    }
//
//    public Date getMakeDate() {
//        return makeDate;
//    }
//
//    public void setMakeDate(Date makeDate) {
//        this.makeDate = makeDate;
//    }
}
