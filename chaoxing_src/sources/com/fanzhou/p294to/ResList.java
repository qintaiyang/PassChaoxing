package com.fanzhou.p294to;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ResList<T> {
    private int allCount;
    private long lastRequestTime;
    private List<T> list;
    private int page;
    private int pageCount;
    private int pageSize;
    private int pid;

    public int getAllCount() {
        return this.allCount;
    }

    public long getLastRequestTime() {
        return this.lastRequestTime;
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

    public int getPid() {
        return this.pid;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setLastRequestTime(long lastRequestTime) {
        this.lastRequestTime = lastRequestTime;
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

    public void setPid(int pid) {
        this.pid = pid;
    }
}
