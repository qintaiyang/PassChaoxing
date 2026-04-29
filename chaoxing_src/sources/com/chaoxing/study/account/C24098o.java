package com.chaoxing.study.account;

import android.content.Context;
import com.chaoxing.study.account.model.Account;
import ge.InterfaceC33345h;
import ie.C33960f;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24098o implements InterfaceC33345h<LoginResult> {

    /* renamed from: a */
    public Context f90671a;

    /* renamed from: b */
    public C24076m f90672b;

    /* renamed from: c */
    public int f90673c;

    /* renamed from: d */
    public boolean f90674d = true;

    /* renamed from: b */
    public void m98152b(boolean z11) {
        this.f90674d = z11;
    }

    @Override // ge.InterfaceC33345h
    public void onFailure(Throwable th2) {
        this.f90672b.mo88062g(C41628a.m168537a(th2), this.f90674d);
    }

    public C24098o(Context context, C24076m c24076m, int i11) {
        this.f90671a = context.getApplicationContext();
        this.f90672b = c24076m;
        this.f90673c = i11;
    }

    @Override // ge.InterfaceC33345h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(LoginResult loginResult) {
        try {
            if (loginResult.getResult() == 1) {
                Account msg = loginResult.getMsg();
                if (msg != null) {
                    if (this.f90673c == 3) {
                        this.f90672b.m98108o(msg);
                    } else {
                        this.f90672b.m98107n(msg);
                    }
                    C24061c.m98084m(this.f90671a, System.currentTimeMillis());
                    return;
                }
                if (this.f90674d) {
                    this.f90672b.mo88062g(C24102q.f90694q + this.f90671a.getString(C24052R.string.study_account_login_error), this.f90674d);
                    return;
                }
                return;
            }
            int errorCode = loginResult.getErrorCode();
            if (errorCode != -5) {
                if (errorCode != 2000) {
                    String errorMsg = loginResult.getErrorMsg();
                    if (C33960f.m137129e(errorMsg)) {
                        errorMsg = this.f90671a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
                    }
                    this.f90672b.mo88062g(errorMsg, this.f90674d);
                    return;
                }
                String errorMsg2 = loginResult.getErrorMsg();
                if (C33960f.m137129e(errorMsg2)) {
                    errorMsg2 = this.f90671a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
                }
                this.f90672b.mo88060e(errorMsg2, true);
                return;
            }
            Account msg2 = loginResult.getMsg();
            if (msg2 != null && C33960f.m137137m(msg2.getUrl())) {
                this.f90672b.m98106j(null, msg2.getUrl());
                this.f90672b.mo88061f();
                return;
            }
            String errorMsg3 = loginResult.getErrorMsg();
            if (C33960f.m137129e(errorMsg3)) {
                errorMsg3 = this.f90671a.getString(C24052R.string.study_account_login_error) + "(" + errorCode + ")";
            }
            this.f90672b.mo88062g(errorMsg3, this.f90674d);
        } catch (Throwable th2) {
            th2.printStackTrace();
            this.f90672b.mo88062g(C24102q.f90692o + this.f90671a.getString(C24052R.string.study_account_login_error), this.f90674d);
        }
    }
}
