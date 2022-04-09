package com.xkd.demo.service.impl;

import com.xkd.demo.dao.UserDao;
import com.xkd.demo.entity.Order;
import com.xkd.demo.dao.OrderDao;
import com.xkd.demo.entity.User;
import com.xkd.demo.service.OrderService;
import com.xkd.demo.util.ResponesCode;
import com.xkd.demo.util.ResponesData;
import com.xkd.demo.util.SendMessageUtil;
import com.xkd.demo.util.StringUtil;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


@Service("orderService")
public class OrderServiceImpl implements OrderService {
    @Resource
    private OrderDao orderDao;

    @Resource
    private UserDao userDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Order queryById(Long id) {
        return this.orderDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param order 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<Order> queryByPage(Order order, PageRequest pageRequest) {
        long total = this.orderDao.count(order);
        return new PageImpl<>(this.orderDao.queryAllByLimit(order, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param order 实例对象
     * @return 实例对象
     */
    @Override
    public Order insert(Order order) {
        this.orderDao.insert(order);
        return order;
    }

    /**
     * 修改数据
     *
     * @param order 实例对象
     * @return 实例对象
     */
    @Override
    public Order update(Order order) {
        this.orderDao.update(order);
        return this.queryById(order.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.orderDao.deleteById(id) > 0;
    }

    @Override
    public ResponesData createOrder(Order order, String token) {
        try{
            //非空判断
            String username = order.getUsername();
            String usertell = order.getUsertell();
            if(StringUtil.isNull(username)||StringUtil.isNull(usertell)){
                return new ResponesData(ResponesCode.ERROR06);
            }
            //根据token拿openid
            String openid = userDao.queryOpenidByToken(token);
            //下单的时间
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String placedate = simpleDateFormat.format(new Date());
            order.setOpenid(openid);
            order.setPlacedate(placedate);
            order.setOrderstate("0");
            //生成订单
            orderDao.insert(order);
            SendMessageUtil sendMessageUtil = new SendMessageUtil();
            sendMessageUtil.send(order.getUsertell());
            return new ResponesData(ResponesCode.SUCCESS);
        }catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }

    }

    @Override
    public ResponesData getOrderByState(String token, String orderstate) {
        // 根据token查询openid
        String openid = userDao.queryOpenidByToken(token);
        // 根据openid和订单状态查询我的指定订单
        List<Order> orders = orderDao.queryOrder(openid,orderstate);
        return new ResponesData(ResponesCode.SUCCESS,orders);
    }
}
