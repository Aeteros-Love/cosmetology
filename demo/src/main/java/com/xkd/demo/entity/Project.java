package com.xkd.demo.entity;

import java.io.Serializable;


public class Project implements Serializable {
    private static final long serialVersionUID = 847374881212031725L;
    /**
     * 项目id
     */
    private Long id;
    /**
     * 项目介绍
     */
    private String proexplain;
    /**
     * 项目价格
     */
    private String proprice;
    /**
     * 项目步骤
     */
    private String prostep;
    /**
     * 关联项目类型id
     */
    private Long protypeid;
    /**
     * 项目名称
     */
    private String proname;
    /**
     * 关联图片id
     */
    private Long imageid;
    /**
     * 项目状态
     */
    private String prostatus;
    /**
     * 关联公司id
     */
    private Long busid;
    
    private Long tecid;

    private Image image;

    private Business business;

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public Business getBusiness() {
        return business;
    }

    public void setBusiness(Business business) {
        this.business = business;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProexplain() {
        return proexplain;
    }

    public void setProexplain(String proexplain) {
        this.proexplain = proexplain;
    }

    public String getProprice() {
        return proprice;
    }

    public void setProprice(String proprice) {
        this.proprice = proprice;
    }

    public String getProstep() {
        return prostep;
    }

    public void setProstep(String prostep) {
        this.prostep = prostep;
    }

    public Long getProtypeid() {
        return protypeid;
    }

    public void setProtypeid(Long protypeid) {
        this.protypeid = protypeid;
    }

    public String getProname() {
        return proname;
    }

    public void setProname(String proname) {
        this.proname = proname;
    }

    public Long getImageid() {
        return imageid;
    }

    public void setImageid(Long imageid) {
        this.imageid = imageid;
    }

    public String getProstatus() {
        return prostatus;
    }

    public void setProstatus(String prostatus) {
        this.prostatus = prostatus;
    }

    public Long getBusid() {
        return busid;
    }

    public void setBusid(Long busid) {
        this.busid = busid;
    }

    public Long getTecid() {
        return tecid;
    }

    public void setTecid(Long tecid) {
        this.tecid = tecid;
    }

}

