package com.chaoxing.mobile.study.account;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginMethodHelper {

    /* renamed from: b */
    public static volatile LoginMethodHelper f81432b;

    /* renamed from: a */
    public LoginMethod f81433a = LoginMethod.ManualLogin;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LoginMethod {
        ManualLogin,
        AutoLogin
    }

    /* renamed from: a */
    public static LoginMethodHelper m87944a() {
        if (f81432b == null) {
            synchronized (LoginMethodHelper.class) {
                try {
                    if (f81432b == null) {
                        f81432b = new LoginMethodHelper();
                    }
                } finally {
                }
            }
        }
        return f81432b;
    }

    /* renamed from: b */
    public boolean m87945b() {
        return this.f81433a == LoginMethod.AutoLogin;
    }

    /* renamed from: c */
    public boolean m87946c() {
        return this.f81433a == LoginMethod.ManualLogin;
    }

    /* renamed from: d */
    public void m87947d() {
        this.f81433a = LoginMethod.ManualLogin;
    }

    /* renamed from: e */
    public void m87948e(LoginMethod method) {
        this.f81433a = method;
    }
}
