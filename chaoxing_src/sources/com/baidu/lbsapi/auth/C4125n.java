package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.C4116e;

/* renamed from: com.baidu.lbsapi.auth.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4125n implements C4116e.a {

    /* renamed from: a */
    final /* synthetic */ String f8623a;

    /* renamed from: b */
    final /* synthetic */ LBSAuthManager f8624b;

    public C4125n(LBSAuthManager lBSAuthManager, String str) {
        this.f8624b = lBSAuthManager;
        this.f8623a = str;
    }

    @Override // com.baidu.lbsapi.auth.C4116e.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo9447a(String str) {
        this.f8624b.m9406a(str, this.f8623a);
    }
}
