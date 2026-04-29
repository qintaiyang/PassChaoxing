package com.chaoxing.mobile.note;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DataListBean<T> implements Serializable {
    private int allCount;
    private String lastAuxValue;
    private int lastPage;
    private long lastUpdateTime;
    private List<T> list;
    private int page;
    private int pageCount;
    private int pageSize;
    private int realCount;

    public int getAllCount() {
        return this.allCount;
    }

    public String getLastAuxValue() {
        return this.lastAuxValue;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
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

    public int getRealCount() {
        return this.realCount;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setLastAuxValue(String lastAuxValue) {
        this.lastAuxValue = lastAuxValue;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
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

    public void setRealCount(int realCount) {
        this.realCount = realCount;
    }
}
