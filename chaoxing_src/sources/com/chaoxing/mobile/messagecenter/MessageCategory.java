package com.chaoxing.mobile.messagecenter;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MessageCategory implements Serializable {
    public static final int NEED_LOAD = 1;
    public static final int UNNEED_LOAD = 0;
    private static final long serialVersionUID = 1;

    /* renamed from: id */
    private int f61261id;
    private String name;
    private int needLogin;
    private int page;
    private int pageSize;
    private int totalCount;
    private String unitId;

    public int getId() {
        return this.f61261id;
    }

    public String getName() {
        return this.name;
    }

    public int getNeedLogin() {
        return this.needLogin;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public void setId(int id2) {
        this.f61261id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNeedLogin(int needLogin) {
        this.needLogin = needLogin;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public String toString() {
        return "MessageCenterMenu [id=" + this.f61261id + ", name=" + this.name + ", page=" + this.page + ", pageSize=" + this.pageSize + ", totalCount=" + this.totalCount + ", needLogin=" + this.needLogin + "]";
    }

    public Object clone() throws CloneNotSupportedException {
        return (MessageCategory) super.clone();
    }
}
