package com.xkd.demo.service.impl;

import com.xkd.demo.entity.Technician;
import com.xkd.demo.dao.TechnicianDao;
import com.xkd.demo.service.TechnicianService;
import com.xkd.demo.util.ResponesCode;
import com.xkd.demo.util.ResponesData;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import javax.annotation.Resource;


@Service("technicianService")
public class TechnicianServiceImpl implements TechnicianService {
    @Resource
    private TechnicianDao technicianDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Technician queryById(Long id) {
        return this.technicianDao.queryById(id);
    }

    /**
     * 分页查询
     *
     * @param technician 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @Override
    public Page<Technician> queryByPage(Technician technician, PageRequest pageRequest) {
        long total = this.technicianDao.count(technician);
        return new PageImpl<>(this.technicianDao.queryAllByLimit(technician, pageRequest), pageRequest, total);
    }

    /**
     * 新增数据
     *
     * @param technician 实例对象
     * @return 实例对象
     */
    @Override
    public Technician insert(Technician technician) {
        this.technicianDao.insert(technician);
        return technician;
    }

    /**
     * 修改数据
     *
     * @param technician 实例对象
     * @return 实例对象
     */
    @Override
    public Technician update(Technician technician) {
        this.technicianDao.update(technician);
        return this.queryById(technician.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.technicianDao.deleteById(id) > 0;
    }

    @Override
    public ResponesData getTecInfo() {
        return new ResponesData(ResponesCode.SUCCESS,technicianDao.getTecInfo());
    }
    @Override
    public ResponesData getTecbyId(Long id) {
        try {
            Technician technician = technicianDao.getTecbyId(id);
            return new ResponesData(ResponesCode.SUCCESS, technician);
        } catch (Exception e) {
            return new ResponesData(ResponesCode.FAIL);
        }
    }
}
