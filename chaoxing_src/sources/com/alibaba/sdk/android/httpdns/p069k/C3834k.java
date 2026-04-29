package com.alibaba.sdk.android.httpdns.p069k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3834k<T> extends C3831h<T> {

    /* renamed from: a */
    private int f7521a;

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3831h, com.alibaba.sdk.android.httpdns.p069k.C3827d
    /* renamed from: a */
    public T mo8194a() {
        while (true) {
            try {
                return (T) super.mo8194a();
            } catch (Throwable th) {
                if (!m8288a(th)) {
                    throw th;
                }
                if (this.f7521a <= 0) {
                    throw th;
                }
                mo8270a().m8274a();
                this.f7521a--;
            }
        }
    }

    /* renamed from: a */
    private boolean m8288a(Throwable th) {
        if (th instanceof C3826c) {
            return ((C3826c) th).m8267b();
        }
        return true;
    }

    public C3834k(C3827d<T> c3827d, int i9) {
        super(c3827d);
        this.f7521a = i9;
    }
}
