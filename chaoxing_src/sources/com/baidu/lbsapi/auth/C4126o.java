package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.C4118g;

/* renamed from: com.baidu.lbsapi.auth.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4126o implements C4118g.a {

    /* renamed from: a */
    final /* synthetic */ String f8625a;

    /* renamed from: b */
    final /* synthetic */ LBSAuthManager f8626b;

    public C4126o(LBSAuthManager lBSAuthManager, String str) {
        this.f8626b = lBSAuthManager;
        this.f8625a = str;
    }

    @Override // com.baidu.lbsapi.auth.C4118g.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo9454a(String str) {
        this.f8626b.m9406a(str, this.f8625a);
    }
}
