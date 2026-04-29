package com.chaoxing.mobile.note.bean;

import com.fanzhou.p294to.PagesOffset;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TPageOffListNew<T> implements Serializable {
    private List<T> data;
    private PagesOffset pagesOffset;

    public List<T> getData() {
        return this.data;
    }

    public PagesOffset getPoff() {
        return this.pagesOffset;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public void setPoff(PagesOffset poff) {
        this.pagesOffset = poff;
    }
}
