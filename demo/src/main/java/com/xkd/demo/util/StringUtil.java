package com.xkd.demo.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StringUtil {
    public static boolean isNull(String str){
        if(str == null){
            return true;
        }
        String trim =  str.trim();
        if("".equals(trim)){
            return true;
        }
        return false;
    }

    /**
     * 将时间字符串转化为 Date格式
     * @param time 时间字符串
     * @return data
     * @throws ParseException 转化异常
     */
    public static Date stringToDate(String time) throws ParseException {

        Date date;
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        date = formatter.parse(time);

        return date;

    }
}
