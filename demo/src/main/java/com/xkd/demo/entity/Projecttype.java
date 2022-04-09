package com.xkd.demo.entity;

import java.io.Serializable;


public class Projecttype implements Serializable {
    private static final long serialVersionUID = 135967962175140175L;
    /**
     * 项目类型id
     */
    private Long id;
    /**
     * 项目类型
     */
    private String name;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

