package com.xkd.demo.service;

import com.xkd.demo.entity.User;
import com.xkd.demo.util.ResponesData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;


public interface UserService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    User queryById(Long id);

    /**
     * 分页查询
     *
     * @param user 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<User> queryByPage(User user, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param user 实例对象
     * @return 实例对象
     */
    User insert(User user);

    /**
     * 修改数据
     *
     * @param user 实例对象
     * @return 实例对象
     */
    User update(User user);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    /**
     * 用户注册
     * @param user 网名、头像、用户名、手机号、密码
     * @return ResponesData
     */
    ResponesData userRegister(User user);

    /**
     * 用户登录
     * @param code code
     * @param phone 手机号
     * @param newPassword 密码
     * @return ResponesData
     */
    ResponesData userLogin(String code, String phone, String newPassword);
}
