package com.fanzhou.loader;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OffsetData<T> {
    private int allCount;
    private int lastPage;
    private String lastValue;
    private List<T> list;
    private String offsetValue;
    private int pageSize;
    private String s_allCount;

    public int getAllCount() {
        return this.allCount;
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

    public String getOffsetValue() {
        return this.offsetValue;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public String getS_allCount() {
        return this.s_allCount;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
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

    public void setOffsetValue(String offsetValue) {
        this.offsetValue = offsetValue;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setS_allCount(String s_allCount) {
        this.s_allCount = s_allCount;
    }
}
