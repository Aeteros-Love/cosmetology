package com.xkd.demo.dao;

import com.xkd.demo.entity.Project;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;
import java.util.List;


public interface ProjectDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Project queryById(Long id);

    /**
     * 查询指定行数据
     *
     * @param project 查询条件
     * @param pageable         分页对象
     * @return 对象列表
     */
    List<Project> queryAllByLimit(Project project, @Param("pageable") Pageable pageable);

    /**
     * 统计总行数
     *
     * @param project 查询条件
     * @return 总行数
     */
    long count(Project project);

    /**
     * 新增数据
     *
     * @param project 实例对象
     * @return 影响行数
     */
    int insert(Project project);

    /**
     * 批量新增数据（MyBatis原生foreach方法）
     *
     * @param entities List<Project> 实例对象列表
     * @return 影响行数
     */
    int insertBatch(@Param("entities") List<Project> entities);

    /**
     * 批量新增或按主键更新数据（MyBatis原生foreach方法）
     *
     * @param entities List<Project> 实例对象列表
     * @return 影响行数
     * @throws org.springframework.jdbc.BadSqlGrammarException 入参是空List的时候会抛SQL语句错误的异常，请自行校验入参
     */
    int insertOrUpdateBatch(@Param("entities") List<Project> entities);

    /**
     * 修改数据
     *
     * @param project 实例对象
     * @return 影响行数
     */
    int update(Project project);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 查询全部项目信息包括项目的图片
     * @param start 从第多少条开始查
     * @param limit 一页多少条数据
     * @return ResponesData
     */
    List<Project> getProInfos(int start,int limit);

    /**
     * 根据id查详情
     * @param id 产品id
     * @return 一个Project
     */
    Project getProInfoById(Long id);

    /**
     * 根据id查订单
     * @param id 产品id
     * @return 实体和商家部分信息
     */
    Project getBusAndProByProId(Long id);

    /**
     * 查询项目的总条数
     * @return 多少条
     */
    Long queryCount();

    List<Project> getProByType(String typename, int start, int limit);

    /**
     * 根据部分商品名称查询产品详情
     * @param proname 商品名称
     * @return ResponesData
     */
    List<Project> getProInfoByProname(String newProname);
}

