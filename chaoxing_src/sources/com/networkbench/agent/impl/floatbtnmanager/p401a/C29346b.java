package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.app.Activity;
import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29346b {
    /* renamed from: a */
    public static AbstractC29353i m118124a(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            if (C29352h.m118134b()) {
                return new C29350f(activity);
            }
            if (C29352h.m118135c()) {
                return new C29349e(activity);
            }
            if (C29352h.m118133a()) {
                return new C29348d(activity);
            }
            if (C29352h.m118136d()) {
                return new C29351g(activity);
            }
        } else if (C29352h.m118135c()) {
            return new C29349e(activity);
        }
        return new C29345a(activity);
    }
}
