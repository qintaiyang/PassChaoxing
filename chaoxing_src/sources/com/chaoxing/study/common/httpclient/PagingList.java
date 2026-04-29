package com.chaoxing.study.common.httpclient;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PagingList<T> implements Serializable {
    private int allCount;
    private int index_Id;
    private long index_updateTime;
    private long lastGetMsgListTime;
    private int lastPage;
    private long lastValue;
    private List<T> list;
    private int page;
    private int pageCount;
    private int pageSize;

    public int getAllCount() {
        return this.allCount;
    }

    public int getIndex_Id() {
        return this.index_Id;
    }

    public long getIndex_updateTime() {
        return this.index_updateTime;
    }

    public long getLastGetMsgListTime() {
        return this.lastGetMsgListTime;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastValue() {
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

    public void setAllCount(int i11) {
        this.allCount = i11;
    }

    public void setIndex_Id(int i11) {
        this.index_Id = i11;
    }

    public void setIndex_updateTime(long j11) {
        this.index_updateTime = j11;
    }

    public void setLastGetMsgListTime(long j11) {
        this.lastGetMsgListTime = j11;
    }

    public void setLastPage(int i11) {
        this.lastPage = i11;
    }

    public void setLastValue(long j11) {
        this.lastValue = j11;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public void setPage(int i11) {
        this.page = i11;
    }

    public void setPageCount(int i11) {
        this.pageCount = i11;
    }

    public void setPageSize(int i11) {
        this.pageSize = i11;
    }
}
