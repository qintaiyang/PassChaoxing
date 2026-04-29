package com.chad.library.adapter.base.entity;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class SectionEntity<T> implements Serializable {
    public String header;
    public boolean isHeader;

    /* renamed from: t */
    public T f16774t;

    public SectionEntity(boolean z11, String str) {
        this.isHeader = z11;
        this.header = str;
        this.f16774t = null;
    }

    public SectionEntity(T t11) {
        this.isHeader = false;
        this.header = null;
        this.f16774t = t11;
    }
}
