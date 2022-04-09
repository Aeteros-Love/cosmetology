package com.xkd.demo.entity;

import java.io.Serializable;


public class Tecpro implements Serializable {
    private static final long serialVersionUID = 192626449047650972L;
    
    private Long id;
    
    private Long tecid;
    
    private Long proid;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTecid() {
        return tecid;
    }

    public void setTecid(Long tecid) {
        this.tecid = tecid;
    }

    public Long getProid() {
        return proid;
    }

    public void setProid(Long proid) {
        this.proid = proid;
    }

}

