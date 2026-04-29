package com.chaoxing.android.cxhttp;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PagingData<T, P> implements Serializable {
    private List<T> data;
    private P pagination;

    public PagingData() {
    }

    public PagingData(List<T> list, P p11) {
        this.data = list;
        this.pagination = p11;
    }

    public List<T> getData() {
        return this.data;
    }

    public P getPagination() {
        return this.pagination;
    }

    public void setData(List<T> list) {
        this.data = list;
    }

    public void setPagination(P p11) {
        this.pagination = p11;
    }
}
