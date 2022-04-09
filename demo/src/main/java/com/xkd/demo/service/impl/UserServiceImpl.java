package com.xkd.demo.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.xkd.demo.entity.User;
import com.xkd.demo.dao.UserDao;
import com.xkd.demo.service.UserService;
import com.xkd.demo.util.HttpClientUtil;
import com.xkd.demo.util.ResponesCode;
import com.xkd.demo.util.ResponesData;
import com.xkd.demo.util.StringUtil;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import javax.annotation.Resource;

/**
 * (User)表服务实现类
 *
 * @author makejava
 * @since 2022-03-29 09:49:30
 */
@Service("userService")
public class UserServiceImpl implements UserService {
    @Resource
    private UserDao userDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public User queryById(Long id) {
        return this.userDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param user 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<User> queryByPage(User user, PageRequest pageRequest) {
        long total = this.userDao.count(user);
        return new PageImpl<>(this.userDao.queryAllByLimit(user, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param user 实例对象
     * @return 实例对象
     */
    @Override
    public User insert(User user) {
        this.userDao.insert(user);
        return user;
    }

    /**
     * 修改数据
     *
     * @param user 实例对象
     * @return 实例对象
     */
    @Override
    public User update(User user) {
        this.userDao.update(user);
        return this.queryById(user.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.userDao.deleteById(id) > 0;
    }

    @Override
    public ResponesData userRegister(User user) {
        //非空校验
        String username =  user.getUsername();
        String phone = user.getPhone();
        String password = user.getPassword();

        if(StringUtil.isNull(username)){
            return new ResponesData(ResponesCode.ERROR01);
        }
        if(StringUtil.isNull(phone)){
            return new ResponesData(ResponesCode.ERROR02);
        }
        if(StringUtil.isNull(password)){
            return new ResponesData(ResponesCode.ERROR03);
        }
        
        //判断用户名是否已被注册
        User userByuserName = userDao.queryUserByuserName(username);
        if(userByuserName != null){
            return new ResponesData(ResponesCode.ERROR04);
        }

        //密码加密
        Md5Hash md5Hash = new Md5Hash(password,"xkd",10);
        String newPassword = md5Hash.toString();

        user.setPassword(newPassword);
        userDao.insert(user);
        return new ResponesData(ResponesCode.SUCCESS01);
    }

    @Override
    public ResponesData userLogin(String code, String phone, String password) {
        //非空校验
        if(StringUtil.isNull(phone)){
            return new ResponesData(ResponesCode.ERROR02);
        }
        if(StringUtil.isNull(password)){
            return new ResponesData(ResponesCode.ERROR03);
        }

        //密码加密
        Md5Hash md5Hash = new Md5Hash(password,"xkd",10);
        String newPassword = md5Hash.toString();

        //如果能拿到user说明手机号密码正确，如果没拿到说明手机号密码错误
        User user = userDao.queryUserByPhoneAndPassword(phone,newPassword);
        if(user == null){
            return new ResponesData(ResponesCode.ERROR05);
        }

        try{
            //调取微信登录接口获取session_key和openid
            String url = "https://api.weixin.qq.com/sns/jscode2session?appid=wxf1c3a0b79a144efd&secret=e8b0995923ab1c33fd92333da6d1344c&js_code=" + code + "&grant_type=authorization_code";
            //模拟get访问url
            String result = HttpClientUtil.doGet(url);
            JSONObject jsonResult = (JSONObject) JSONObject.parse(result);
            String session_key = (String) jsonResult.get("session_key");
            String openid = (String) jsonResult.get("openid");

            Md5Hash md5HashToken = new Md5Hash(openid,session_key,10);
            String token = md5HashToken.toString();

            user.setOpenid(openid);
            user.setSessionkey(session_key);
            user.setToken(token);
            userDao.update(user);
            return new ResponesData(ResponesCode.SUCCESS02,token);
        }catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }
    }
}
