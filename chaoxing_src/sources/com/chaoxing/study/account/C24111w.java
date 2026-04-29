package com.chaoxing.study.account;

import android.content.Context;
import ge.InterfaceC33345h;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24111w implements InterfaceC33345h<PassportResult> {

    /* renamed from: a */
    public Context f90712a;

    /* renamed from: b */
    public C24108t f90713b;

    @Override // ge.InterfaceC33345h
    public void onFailure(Throwable th2) {
        this.f90713b.mo31515c(C41628a.m168537a(th2));
    }

    public C24111w(Context context, C24108t c24108t) {
        this.f90712a = context.getApplicationContext();
        this.f90713b = c24108t;
    }

    @Override // ge.InterfaceC33345h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(PassportResult passportResult) {
        try {
            if (passportResult.isStatus()) {
                this.f90713b.m98163g(passportResult);
                return;
            }
            String mes = passportResult.getMes();
            if (mes == null) {
                mes = C24102q.f90682e + this.f90712a.getString(C24052R.string.study_account_login_error);
            }
            this.f90713b.mo31515c(mes);
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f90713b.mo31515c(C24102q.f90678a + this.f90712a.getString(C24052R.string.study_account_login_error));
        }
    }
}
