package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27452q1 {

    /* renamed from: c */
    private static C27452q1 f103321c = new C27452q1();

    /* renamed from: a */
    private boolean f103322a = false;

    /* renamed from: b */
    private Context f103323b = AbstractC27451q0.m110400i();

    /* renamed from: b */
    public static C27452q1 m110407b() {
        return f103321c;
    }

    @TargetApi(24)
    /* renamed from: a */
    public boolean m110408a() {
        boolean zIsUserUnlocked;
        if (!this.f103322a) {
            Context context = this.f103323b;
            if (context == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                UserManager userManager = (UserManager) context.getSystemService("user");
                if (userManager != null) {
                    zIsUserUnlocked = userManager.isUserUnlocked();
                } else {
                    this.f103322a = false;
                }
            } else {
                zIsUserUnlocked = true;
            }
            this.f103322a = zIsUserUnlocked;
        }
        return this.f103322a;
    }

    private C27452q1() {
    }
}
