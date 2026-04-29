package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* renamed from: com.baidu.lbsapi.auth.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4647j extends Authenticator {

    /* renamed from: a */
    final /* synthetic */ C4646i f10341a;

    public C4647j(C4646i c4646i) {
        this.f10341a = c4646i;
    }

    @Override // java.net.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        if (!TextUtils.isEmpty(this.f10341a.f10339g) && !TextUtils.isEmpty(this.f10341a.f10340h)) {
            return new PasswordAuthentication(this.f10341a.f10339g, this.f10341a.f10340h.toCharArray());
        }
        C4639b.m12708a("Proxy Username or Password is null");
        return null;
    }
}
