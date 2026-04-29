package com.chaoxing.library.async.job;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.async.job.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8130a<T> {

    /* renamed from: a */
    public int f26487a;

    /* renamed from: b */
    public T f26488b;

    /* renamed from: c */
    public Throwable f26489c;

    /* renamed from: a */
    public static <T> C8130a<T> m31220a(Throwable tr2) {
        C8130a<T> c8130a = new C8130a<>();
        c8130a.f26487a = 0;
        c8130a.f26489c = tr2;
        return c8130a;
    }

    /* renamed from: b */
    public static <T> C8130a<T> m31221b(T t11) {
        C8130a<T> c8130a = new C8130a<>();
        c8130a.f26487a = 1;
        c8130a.f26488b = t11;
        return c8130a;
    }
}
