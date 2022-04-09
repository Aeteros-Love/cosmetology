package com.xkd.demo.controller;

import com.xkd.demo.entity.Project;
import com.xkd.demo.service.ProjectService;
import com.xkd.demo.util.ResponesData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;


@RestController
@RequestMapping("project")
public class ProjectController {
    /**
     * 服务对象
     */
    @Resource
    private ProjectService projectService;

    /**
     * 分页查询
     *
     * @param project 筛选条件
     * @param pageRequest      分页对象
     * @return 查询结果
     */
    @GetMapping
    public ResponseEntity<Page<Project>> queryByPage(Project project, PageRequest pageRequest) {
        return ResponseEntity.ok(this.projectService.queryByPage(project, pageRequest));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public ResponseEntity<Project> queryById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(this.projectService.queryById(id));
    }

    /**
     * 新增数据
     *
     * @param project 实体
     * @return 新增结果
     */
    @PostMapping
    public ResponseEntity<Project> add(Project project) {
        return ResponseEntity.ok(this.projectService.insert(project));
    }

    /**
     * 编辑数据
     *
     * @param project 实体
     * @return 编辑结果
     */
    @PutMapping
    public ResponseEntity<Project> edit(Project project) {
        return ResponseEntity.ok(this.projectService.update(project));
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @DeleteMapping
    public ResponseEntity<Boolean> deleteById(Long id) {
        return ResponseEntity.ok(this.projectService.deleteById(id));
    }

    @GetMapping("/getProInfos")
    public ResponesData getProInfos(int page,int limit){
        int start = (page - 1) * limit;
        return projectService.getProInfos(start,limit);
    }

    @GetMapping("/getProInfoById")
    public ResponesData getProInfoById(Long id){
        return projectService.getProInfoById(id);
    }

    @GetMapping("/getBusAndProByProId")
    public ResponesData getBusAndProByProId(Long id){
        return projectService.getBusAndProByProId(id);
    }

    /**
     * 根据项目类型获取项目信息
     * @param typename 项目类型名
     * @return 项目信息
     */
    @GetMapping("/getProByType")
    public ResponesData getProByType(String typename,int page,int limit){
        int start = (page - 1) * limit;
        return projectService.getProByType(typename,start,limit);
    }

    /**
     * 根据部分商品名称查询产品详情
     * @param proname 商品名称
     * @return ResponesData
     */
    @GetMapping("/getProInfoByProname")
    public ResponesData getProInfoByProname(String proname){
        return projectService.getProInfoByProname(proname);
    }
}

