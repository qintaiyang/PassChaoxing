package com.chaoxing.study.contacts.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TRoleGroupDataList<T> implements Serializable {
    private boolean hasMore;
    private String msg;
    private List<T> roleGroupList;
    private boolean status;
    private int total;

    public String getMsg() {
        return this.msg;
    }

    public List<T> getRoleGroupList() {
        return this.roleGroupList;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setHasMore(boolean hasMore) {
        this.hasMore = hasMore;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setRoleGroupList(List<T> roleGroupList) {
        this.roleGroupList = roleGroupList;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}
