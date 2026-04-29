package com.alibaba.sdk.android.httpdns.p102k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4360k<T> extends C4357h<T> {

    /* renamed from: a */
    private int f9248a;

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4357h, com.alibaba.sdk.android.httpdns.p102k.C4353d
    /* renamed from: a */
    public T mo11476a() {
        while (true) {
            try {
                return (T) super.mo11476a();
            } catch (Throwable th2) {
                if (!m11570a(th2)) {
                    throw th2;
                }
                if (this.f9248a <= 0) {
                    throw th2;
                }
                mo11552a().m11556a();
                this.f9248a--;
            }
        }
    }

    /* renamed from: a */
    private boolean m11570a(Throwable th2) {
        if (th2 instanceof C4352c) {
            return ((C4352c) th2).m11549b();
        }
        return true;
    }

    public C4360k(C4353d<T> c4353d, int i11) {
        super(c4353d);
        this.f9248a = i11;
    }
}
