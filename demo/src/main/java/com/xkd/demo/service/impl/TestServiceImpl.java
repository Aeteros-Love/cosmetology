package com.xkd.demo.service.impl;

import com.xkd.demo.dao.TestDao;
import com.xkd.demo.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TestServiceImpl implements TestService {

    @Resource
    private TestDao testDao;

    @Override
    public List queryAll() {

        return testDao.queryAll();
    }
}
