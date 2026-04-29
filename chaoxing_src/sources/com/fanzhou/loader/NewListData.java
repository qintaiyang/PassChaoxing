package com.fanzhou.loader;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NewListData<T> implements Serializable {
    private long lastGetMsgListTime;
    private int lastPage;
    private String lastValue;
    private List<T> list;
    private int pageSize;

    public long getLastGetMsgListTime() {
        return this.lastGetMsgListTime;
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

    public int getPageSize() {
        return this.pageSize;
    }

    public void setLastGetMsgListTime(long pLastGetMsgListTime) {
        this.lastGetMsgListTime = pLastGetMsgListTime;
    }

    public void setLastPage(int pLastPage) {
        this.lastPage = pLastPage;
    }

    public void setLastValue(String pLastValue) {
        this.lastValue = pLastValue;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setPageSize(int pPageSize) {
        this.pageSize = pPageSize;
    }
}
