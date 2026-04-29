package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.C4644g;

/* renamed from: com.baidu.lbsapi.auth.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4652o implements C4644g.a {

    /* renamed from: a */
    final /* synthetic */ String f10352a;

    /* renamed from: b */
    final /* synthetic */ LBSAuthManager f10353b;

    public C4652o(LBSAuthManager lBSAuthManager, String str) {
        this.f10353b = lBSAuthManager;
        this.f10352a = str;
    }

    @Override // com.baidu.lbsapi.auth.C4644g.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo12735a(String str) {
        this.f10353b.m12687a(str, this.f10352a);
    }
}
