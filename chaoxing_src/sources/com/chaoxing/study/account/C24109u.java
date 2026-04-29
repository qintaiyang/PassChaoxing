package com.chaoxing.study.account;

import android.content.Context;
import com.chaoxing.study.account.model.Account;
import ge.InterfaceC33345h;
import ie.C33960f;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24109u implements InterfaceC33345h<LoginResult> {

    /* renamed from: a */
    public Context f90710a;

    /* renamed from: b */
    public C24108t f90711b;

    @Override // ge.InterfaceC33345h
    public void onFailure(Throwable th2) {
        this.f90711b.mo31515c(C41628a.m168537a(th2));
    }

    public C24109u(Context context, C24108t c24108t) {
        this.f90710a = context.getApplicationContext();
        this.f90711b = c24108t;
    }

    @Override // ge.InterfaceC33345h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(LoginResult loginResult) {
        try {
            if (loginResult.getResult() == 1) {
                Account msg = loginResult.getMsg();
                if (msg != null) {
                    this.f90711b.m98162f(msg);
                    C24061c.m98084m(this.f90710a, System.currentTimeMillis());
                    return;
                }
                this.f90711b.mo31515c(C24102q.f90688k + this.f90710a.getString(C24052R.string.study_account_login_error));
                return;
            }
            int errorCode = loginResult.getErrorCode();
            if (errorCode != -5) {
                String errorMsg = loginResult.getErrorMsg();
                if (C33960f.m137129e(errorMsg)) {
                    errorMsg = this.f90710a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
                }
                this.f90711b.mo31515c(errorMsg);
                return;
            }
            Account msg2 = loginResult.getMsg();
            if (msg2 != null && C33960f.m137137m(msg2.getUrl())) {
                this.f90711b.m98164h(null, msg2.getUrl());
                this.f90711b.mo31514a();
                return;
            }
            String errorMsg2 = loginResult.getErrorMsg();
            if (C33960f.m137127c(errorMsg2)) {
                errorMsg2 = this.f90710a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
            }
            this.f90711b.mo31515c(errorMsg2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f90711b.mo31515c(C24102q.f90686i + this.f90710a.getString(C24052R.string.study_account_login_error));
        }
    }
}
