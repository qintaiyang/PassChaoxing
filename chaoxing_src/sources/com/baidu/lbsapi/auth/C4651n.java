package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.C4642e;

/* renamed from: com.baidu.lbsapi.auth.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4651n implements C4642e.a {

    /* renamed from: a */
    final /* synthetic */ String f10350a;

    /* renamed from: b */
    final /* synthetic */ LBSAuthManager f10351b;

    public C4651n(LBSAuthManager lBSAuthManager, String str) {
        this.f10351b = lBSAuthManager;
        this.f10350a = str;
    }

    @Override // com.baidu.lbsapi.auth.C4642e.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo12728a(String str) {
        this.f10351b.m12687a(str, this.f10350a);
    }
}
