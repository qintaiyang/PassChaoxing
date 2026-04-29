package com.alibaba.sdk.android.httpdns.p104m;

import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4386e implements C4356g.a {

    /* renamed from: a */
    private int f9388a = 0;

    /* renamed from: a */
    private final C4382a[] f9389a;

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11542a(C4354e c4354e) {
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11543a(C4354e c4354e, Object obj) {
    }

    public C4386e(C4382a[] c4382aArr) {
        this.f9389a = c4382aArr;
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11544a(C4354e c4354e, Throwable th2) {
        int i11 = this.f9388a + 1;
        this.f9388a = i11;
        C4382a[] c4382aArr = this.f9389a;
        if (i11 < c4382aArr.length) {
            c4354e.m11559a(c4382aArr[i11].m11672a());
            c4354e.m11557a(this.f9389a[this.f9388a].m11671a(c4354e.m11566c()));
        }
    }
}
