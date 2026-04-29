package com.alibaba.sdk.android.httpdns.p071m;

import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3860e implements C3830g.a {

    /* renamed from: a */
    private int f7661a = 0;

    /* renamed from: a */
    private final C3856a[] f7662a;

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8260a(C3828e c3828e) {
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8261a(C3828e c3828e, Object obj) {
    }

    public C3860e(C3856a[] c3856aArr) {
        this.f7662a = c3856aArr;
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8262a(C3828e c3828e, Throwable th) {
        int i9 = this.f7661a + 1;
        this.f7661a = i9;
        C3856a[] c3856aArr = this.f7662a;
        if (i9 < c3856aArr.length) {
            c3828e.m8277a(c3856aArr[i9].m8390a());
            c3828e.m8275a(this.f7662a[this.f7661a].m8389a(c3828e.m8284c()));
        }
    }
}
