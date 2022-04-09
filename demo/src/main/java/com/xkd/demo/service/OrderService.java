package com.xkd.demo.service;

import com.xkd.demo.entity.Order;
import com.xkd.demo.entity.User;
import com.xkd.demo.util.ResponesData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;


public interface OrderService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Order queryById(Long id);

    /**
     * 分页查询
     *
     * @param order 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<Order> queryByPage(Order order, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param order 实例对象
     * @return 实例对象
     */
    Order insert(Order order);

    /**
     * 修改数据
     *
     * @param order 实例对象
     * @return 实例对象
     */
    Order update(Order order);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    /**
     * 创建订单
     * @param order 订单实体
     * @param token 登录成功返回的token信息
     * @return ResponesData对象
     */
    ResponesData createOrder(Order order, String token);

    /**
     *  根据订单状态查看个人的订单
     * @param token 登录成功返回的token信息
     * @param orderstate 订单状态
     * @return ResponesData对象
     */
    ResponesData getOrderByState(String token, String orderstate);
}
