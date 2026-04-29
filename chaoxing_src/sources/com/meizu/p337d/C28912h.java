package com.meizu.p337d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28912h<T> {

    /* renamed from: a */
    private T f108787a;

    /* renamed from: b */
    private T f108788b;

    /* renamed from: b */
    public T m115565b() {
        T t11 = this.f108787a;
        return t11 != null ? t11 : this.f108788b;
    }

    public C28912h(T t11) {
        if (t11 != null) {
            this.f108788b = t11;
            return;
        }
        throw new RuntimeException("proxy must be has a default implementation");
    }
}
