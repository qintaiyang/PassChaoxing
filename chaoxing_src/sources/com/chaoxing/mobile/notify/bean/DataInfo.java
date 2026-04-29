package com.chaoxing.mobile.notify.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DataInfo<T> implements Serializable {
    private int allCount;
    private List<T> list;
    private PageInfo poff;

    public int getAllCount() {
        return this.allCount;
    }

    public List<T> getList() {
        return this.list;
    }

    public PageInfo getPoff() {
        return this.poff;
    }

    public void setAllCount(int pAllCount) {
        this.allCount = pAllCount;
    }

    public void setList(List<T> pList) {
        this.list = pList;
    }

    public void setPoff(PageInfo pPoff) {
        this.poff = pPoff;
    }
}
