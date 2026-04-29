package com.alibaba.sdk.android.httpdns.p069k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3830g<T> extends C3831h<T> {

    /* renamed from: a */
    private final a f7519a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.k.g$a */
    public interface a {
        /* renamed from: a */
        void mo8260a(C3828e c3828e);

        /* renamed from: a */
        void mo8261a(C3828e c3828e, Object obj);

        /* renamed from: a */
        void mo8262a(C3828e c3828e, Throwable th);
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3831h, com.alibaba.sdk.android.httpdns.p069k.C3827d
    /* renamed from: a */
    public T mo8194a() {
        try {
            a aVar = this.f7519a;
            if (aVar != null) {
                try {
                    aVar.mo8260a(mo8270a());
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            T t9 = (T) super.mo8194a();
            a aVar2 = this.f7519a;
            if (aVar2 != null) {
                try {
                    aVar2.mo8261a(mo8270a(), t9);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return t9;
        } catch (Throwable th) {
            a aVar3 = this.f7519a;
            if (aVar3 != null) {
                try {
                    aVar3.mo8262a(mo8270a(), th);
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            throw th;
        }
    }

    public C3830g(C3827d<T> c3827d, a aVar) {
        super(c3827d);
        this.f7519a = aVar;
    }
}
