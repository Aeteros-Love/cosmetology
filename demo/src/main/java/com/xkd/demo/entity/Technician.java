package com.xkd.demo.entity;

import java.io.Serializable;
import java.util.List;


public class Technician implements Serializable {
    private static final long serialVersionUID = -85076067705098619L;
    /**
     * 技师id
     */
    private Long id;
    /**
     * 技师简介
     */
    private String techexplain;
    /**
     * 技师姓名
     */
    private String techname;
    /**
     * 关联商家id
     */
    private Long busid;
    /**
     * 技师头像路径
     */
    private String imageurl;

    /**
     * 关联商家信息
     */
    private Business business;
    /**
     * 技师能做到项目列表
     * */
    private List<Project> projects;


    public Business getBusiness() {
        return business;
    }

    public void setBusiness(Business business) {
        this.business = business;
    }

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTechexplain() {
        return techexplain;
    }

    public void setTechexplain(String techexplain) {
        this.techexplain = techexplain;
    }

    public String getTechname() {
        return techname;
    }

    public void setTechname(String techname) {
        this.techname = techname;
    }

    public Long getBusid() {
        return busid;
    }

    public void setBusid(Long busid) {
        this.busid = busid;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

}

