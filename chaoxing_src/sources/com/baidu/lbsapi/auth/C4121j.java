package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* renamed from: com.baidu.lbsapi.auth.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4121j extends Authenticator {

    /* renamed from: a */
    final /* synthetic */ C4120i f8614a;

    public C4121j(C4120i c4120i) {
        this.f8614a = c4120i;
    }

    @Override // java.net.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        if (!TextUtils.isEmpty(this.f8614a.f8612g) && !TextUtils.isEmpty(this.f8614a.f8613h)) {
            return new PasswordAuthentication(this.f8614a.f8612g, this.f8614a.f8613h.toCharArray());
        }
        C4113b.m9427a("Proxy Username or Password is null");
        return null;
    }
}
