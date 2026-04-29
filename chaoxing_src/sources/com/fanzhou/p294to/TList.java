package com.fanzhou.p294to;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TList<T> {
    private int allCount;
    private String lastAuxValue;
    private int lastPage;
    private String lastValue;
    private List<T> list;
    private int page;
    private int pageCount;
    private int pageSize;
    private String s_praisecount;
    private String serviceId;
    private int type;

    public int getAllCount() {
        return this.allCount;
    }

    public String getLastAuxValue() {
        return this.lastAuxValue;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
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

    public String getS_praisecount() {
        return this.s_praisecount;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public int getType() {
        return this.type;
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

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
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

    public void setS_praisecount(String s_praisecount) {
        this.s_praisecount = s_praisecount;
    }

    public void setType(int type) {
        this.type = type;
    }
}
