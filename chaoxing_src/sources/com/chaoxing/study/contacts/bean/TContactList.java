package com.chaoxing.study.contacts.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TContactList<T> implements Serializable {
    private int allCount;
    private CurrentUser currentUser;
    private int isadmin;
    private List<T> list;
    private int page;
    private int pageCount;
    private int pageSize;

    public int getAllCount() {
        return this.allCount;
    }

    public CurrentUser getCurrentUser() {
        return this.currentUser;
    }

    public int getIsadmin() {
        return this.isadmin;
    }

    public List<T> getList() {
        return this.list;
    }

    public int getPage() {
        return this.page;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setCurrentUser(CurrentUser pCurrentUser) {
        this.currentUser = pCurrentUser;
    }

    public void setIsadmin(int pIsadmin) {
        this.isadmin = pIsadmin;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }
}
