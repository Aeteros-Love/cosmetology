package com.xkd.demo.service.impl;

import com.xkd.demo.entity.Project;
import com.xkd.demo.dao.ProjectDao;
import com.xkd.demo.service.ProjectService;
import com.xkd.demo.util.ResponesCode;
import com.xkd.demo.util.ResponesData;
import com.xkd.demo.util.StringUtil;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import javax.annotation.Resource;
import java.util.List;


@Service("projectService")
public class ProjectServiceImpl implements ProjectService {
    @Resource
    private ProjectDao projectDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Project queryById(Long id) {
        return this.projectDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param project 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<Project> queryByPage(Project project, PageRequest pageRequest) {
        long total = this.projectDao.count(project);
        return new PageImpl<>(this.projectDao.queryAllByLimit(project, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param project 实例对象
     * @return 实例对象
     */
    @Override
    public Project insert(Project project) {
        this.projectDao.insert(project);
        return project;
    }

    /**
     * 修改数据
     *
     * @param project 实例对象
     * @return 实例对象
     */
    @Override
    public Project update(Project project) {
        this.projectDao.update(project);
        return this.queryById(project.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.projectDao.deleteById(id) > 0;
    }

    @Override
    public ResponesData getProInfos(int start,int limit) {
        try {
            Long count = projectDao.queryCount();
            List<Project> proInfos = projectDao.getProInfos(start,limit);
            return new ResponesData(ResponesCode.SUCCESS,proInfos,count);
        }catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }
    }

    @Override
    public ResponesData getProInfoById(Long id) {
        try{
            Project proInfoById = projectDao.getProInfoById(id);
            return new ResponesData(ResponesCode.SUCCESS,proInfoById);
        }catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }

    }

    @Override
    public ResponesData getBusAndProByProId(Long id) {
        try{
            Project busAndProByProId = projectDao.getBusAndProByProId(id);
            return new ResponesData(ResponesCode.SUCCESS,busAndProByProId);
        }catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }
    }

    /**
     * 根据项目的类型进行分页展示
     * @param typename 类型名
     * @param start 开始下标
     * @param limit 每页展示信息的条数
     * @return ResponseData 项目信息列表
     */
    @Override
    public ResponesData getProByType(String typename,int start,int limit) {
        try{
            List<Project> project = projectDao.getProByType(typename,start,limit);
            return new ResponesData(ResponesCode.SUCCESS,project);

        }
        catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }
    }

    /**
     * 根据部分商品名称查询产品详情
     * @param proname 商品名称
     * @return ResponesData
     */
    @Override
    public ResponesData getProInfoByProname(String proname) {
        try{
            //非空校验
            if(StringUtil.isNull(proname)){
                return new ResponesData(ResponesCode.ERROR07);
            }
            String newProname = '%' + proname + '%';
            List<Project> proInfoByProname = projectDao.getProInfoByProname(newProname);
            return new ResponesData(ResponesCode.SUCCESS,proInfoByProname);
        }catch (Exception e){
            return new ResponesData(ResponesCode.FAIL);
        }
    }
}
