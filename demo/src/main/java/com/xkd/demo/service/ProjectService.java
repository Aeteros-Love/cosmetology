package com.xkd.demo.service;

import com.xkd.demo.entity.Project;
import com.xkd.demo.util.ResponesData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;


public interface ProjectService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Project queryById(Long id);

    /**
     * 分页查询
     *
     * @param project 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    Page<Project> queryByPage(Project project, PageRequest pageRequest);

    /**
     * 新增数据
     *
     * @param project 实例对象
     * @return 实例对象
     */
    Project insert(Project project);

    /**
     * 修改数据
     *
     * @param project 实例对象
     * @return 实例对象
     */
    Project update(Project project);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    /**
     * 查询全部项目信息包括项目的图片
     * @param start 从第多少条开始查
     * @param limit 一页多少条数据
     * @return ResponesData
     */
    ResponesData getProInfos(int start,int limit);

    /**
     * 根据ID查询产品详情
     * @param id 产品id
     * @return ResponesData
     */
    ResponesData getProInfoById(Long id);

    /**
     * 根据ID查询订单页面需要的数据
     * @param id 产品id
     * @return ResponesData
     */
    ResponesData getBusAndProByProId(Long id);

    /**
     * 根据项目类型获取项目信息
     * @param typename 类型名
     * @return 项目信息
     */
    ResponesData getProByType(String typename,int start,int limit);

    /**
     * 根据部分商品名称查询产品详情
     * @param proname 商品名称
     * @return ResponesData
     */
    ResponesData getProInfoByProname(String proname);
}
