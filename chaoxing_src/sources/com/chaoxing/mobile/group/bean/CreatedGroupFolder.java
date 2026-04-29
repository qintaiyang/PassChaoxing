package com.chaoxing.mobile.group.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreatedGroupFolder implements Serializable {
    private int count;
    private String createTime;
    private int folder_order;

    /* renamed from: id */
    private int f46915id;
    private String name;
    private int pid;
    private int uid;
    private String updateTime;
    private String xpath;

    public int getCount() {
        return this.count;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public int getFolder_order() {
        return this.folder_order;
    }

    public int getId() {
        return this.f46915id;
    }

    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.pid;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public String getXpath() {
        return this.xpath;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setFolder_order(int folder_order) {
        this.folder_order = folder_order;
    }

    public void setId(int id2) {
        this.f46915id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public void setXpath(String xpath) {
        this.xpath = xpath;
    }
}
