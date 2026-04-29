package com.chaoxing.mobile.group.bean;

import com.fanzhou.p294to.PagesOffset;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TPageOffTopicList<T> implements Serializable {
    private List<T> datas;
    private PagesOffset poff;

    public List<T> getList() {
        return this.datas;
    }

    public PagesOffset getPoff() {
        return this.poff;
    }

    public void setList(List<T> list) {
        this.datas = list;
    }

    public void setPoff(PagesOffset poff) {
        this.poff = poff;
    }
}
