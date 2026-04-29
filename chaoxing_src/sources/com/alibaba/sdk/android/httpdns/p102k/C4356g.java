package com.alibaba.sdk.android.httpdns.p102k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4356g<T> extends C4357h<T> {

    /* renamed from: a */
    private final a f9246a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.k.g$a */
    public interface a {
        /* renamed from: a */
        void mo11542a(C4354e c4354e);

        /* renamed from: a */
        void mo11543a(C4354e c4354e, Object obj);

        /* renamed from: a */
        void mo11544a(C4354e c4354e, Throwable th2);
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4357h, com.alibaba.sdk.android.httpdns.p102k.C4353d
    /* renamed from: a */
    public T mo11476a() {
        try {
            a aVar = this.f9246a;
            if (aVar != null) {
                try {
                    aVar.mo11542a(mo11552a());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            T t11 = (T) super.mo11476a();
            a aVar2 = this.f9246a;
            if (aVar2 != null) {
                try {
                    aVar2.mo11543a(mo11552a(), t11);
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            return t11;
        } catch (Throwable th2) {
            a aVar3 = this.f9246a;
            if (aVar3 != null) {
                try {
                    aVar3.mo11544a(mo11552a(), th2);
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            throw th2;
        }
    }

    public C4356g(C4353d<T> c4353d, a aVar) {
        super(c4353d);
        this.f9246a = aVar;
    }
}
