package com.chaoxing.study.account;

import android.content.Context;
import ge.InterfaceC33345h;
import ie.C33960f;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24112x implements InterfaceC33345h<PassportResult> {

    /* renamed from: a */
    public Context f90714a;

    /* renamed from: b */
    public C24108t f90715b;

    /* renamed from: c */
    public String f90716c;

    public C24112x(Context context, C24108t c24108t) {
        this(context, c24108t, null);
    }

    public C24112x(Context context, C24108t c24108t, String str) {
        this.f90714a = context.getApplicationContext();
        this.f90715b = c24108t;
        this.f90716c = str;
    }

    @Override // ge.InterfaceC33345h
    public void onFailure(Throwable th2) {
        this.f90715b.mo31515c(C41628a.m168537a(th2));
    }

    @Override // ge.InterfaceC33345h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(PassportResult passportResult) {
        try {
            if (passportResult.isStatus()) {
                int type = passportResult.getType();
                if (type != 1) {
                    if (type != 2) {
                        if (type != 3) {
                            this.f90715b.mo31515c(C24102q.f90681d + this.f90714a.getString(C24052R.string.study_account_login_error));
                            return;
                        }
                        this.f90715b.mo66601e(passportResult.getBindUrl(), passportResult.getIgnoreUrl());
                        this.f90715b.mo31514a();
                        return;
                    }
                    this.f90715b.m98164h(null, passportResult.getWebUrl());
                    this.f90715b.mo31514a();
                    return;
                }
                if (C33960f.m137137m(passportResult.getUrl())) {
                    if (C33960f.m137137m(this.f90716c)) {
                        this.f90715b.mo66599b(this.f90716c);
                    }
                    this.f90715b.m98163g(passportResult);
                    return;
                } else {
                    this.f90715b.mo31515c(C24102q.f90680c + this.f90714a.getString(C24052R.string.study_account_login_error));
                    return;
                }
            }
            String mes = passportResult.getMes();
            if (mes == null) {
                mes = C24102q.f90682e + this.f90714a.getString(C24052R.string.study_account_login_error);
            }
            this.f90715b.mo31515c(mes);
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f90715b.mo31515c(C24102q.f90678a + this.f90714a.getString(C24052R.string.study_account_login_error));
        }
    }
}
