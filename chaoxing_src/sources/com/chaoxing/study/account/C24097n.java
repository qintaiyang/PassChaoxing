package com.chaoxing.study.account;

import android.content.Context;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.account.model.Account;
import ge.InterfaceC33345h;
import ie.C33960f;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24097n implements InterfaceC33345h<LoginResult> {

    /* renamed from: a */
    public Context f90667a;

    /* renamed from: b */
    public C24076m f90668b;

    /* renamed from: c */
    public int f90669c;

    /* renamed from: d */
    public boolean f90670d = true;

    /* renamed from: b */
    public void m98150b(boolean z11) {
        this.f90670d = z11;
    }

    public C24097n(Context context, C24076m c24076m, int i11) {
        this.f90667a = context.getApplicationContext();
        this.f90668b = c24076m;
        this.f90669c = i11;
    }

    @Override // ge.InterfaceC33345h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(LoginResult loginResult) {
        try {
            if (loginResult.getResult() == 1) {
                Account msg = loginResult.getMsg();
                if (msg == null) {
                    msg = C24061c.m98076e(C8104e.m30969l().m30979m());
                }
                if (msg != null) {
                    this.f90668b.m98108o(msg);
                    C24061c.m98084m(this.f90667a, System.currentTimeMillis());
                    return;
                } else {
                    if (this.f90670d) {
                        this.f90668b.mo88062g(C24102q.f90694q + this.f90667a.getString(C24052R.string.study_account_login_error), this.f90670d);
                        return;
                    }
                    return;
                }
            }
            int errorCode = loginResult.getErrorCode();
            if (errorCode != -5) {
                if (errorCode != 2000) {
                    String errorMsg = loginResult.getErrorMsg();
                    Account accountM98076e = C24061c.m98076e(C8104e.m30969l().m30979m());
                    if (accountM98076e == null) {
                        if (C33960f.m137129e(errorMsg)) {
                            errorMsg = this.f90667a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
                        }
                        this.f90668b.mo88062g(errorMsg, this.f90670d);
                        return;
                    }
                    this.f90668b.m98108o(accountM98076e);
                    if (C33960f.m137137m(errorMsg)) {
                        this.f90668b.mo98067a(errorMsg);
                        return;
                    }
                    return;
                }
                String errorMsg2 = loginResult.getErrorMsg();
                if (C33960f.m137129e(errorMsg2)) {
                    errorMsg2 = this.f90667a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
                }
                this.f90668b.mo88060e(errorMsg2, true);
                return;
            }
            Account msg2 = loginResult.getMsg();
            if (msg2 != null && C33960f.m137137m(msg2.getUrl())) {
                this.f90668b.m98106j(null, msg2.getUrl());
                this.f90668b.mo88061f();
                return;
            }
            if (msg2 == null) {
                msg2 = C24061c.m98076e(C8104e.m30969l().m30979m());
            }
            if (msg2 == null) {
                String errorMsg3 = loginResult.getErrorMsg();
                if (C33960f.m137129e(errorMsg3)) {
                    this.f90668b.mo88062g(errorMsg3, this.f90670d);
                    return;
                }
                return;
            }
            this.f90668b.m98108o(msg2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            Account accountM98076e2 = C24061c.m98076e(C8104e.m30969l().m30979m());
            if (accountM98076e2 == null) {
                this.f90668b.mo88062g(C24102q.f90692o + this.f90667a.getString(C24052R.string.study_account_login_error), this.f90670d);
                return;
            }
            this.f90668b.m98108o(accountM98076e2);
        }
    }

    @Override // ge.InterfaceC33345h
    public void onFailure(Throwable th2) {
        Account accountM98076e = C24061c.m98076e(C8104e.m30969l().m30979m());
        if (accountM98076e == null) {
            this.f90668b.mo88062g(C41628a.m168537a(th2), this.f90670d);
        } else {
            this.f90668b.m98108o(accountM98076e);
        }
    }
}
