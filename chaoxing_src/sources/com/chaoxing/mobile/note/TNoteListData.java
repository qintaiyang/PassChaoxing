package com.chaoxing.mobile.note;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TNoteListData<T> implements Serializable {
    private int allCount;
    private long lastUpdateTime;
    private List<T> list;
    private String msg;
    private int page;
    private int pageCount;
    private int pageSize;
    private int realCount;
    private boolean result;

    public int getAllCount() {
        return this.allCount;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public List<T> getList() {
        return this.list;
    }

    public String getMsg() {
        return this.msg;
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

    public boolean isResult() {
        return this.result;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setMsg(String msg) {
        this.msg = msg;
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

    public void setResult(boolean result) {
        this.result = result;
    }
}
