package com.networkbench.agent.impl.util;

import android.text.TextUtils;
import com.networkbench.agent.impl.crash.anomalous.AnomalousCallBackControl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29676aa {
    /* renamed from: a */
    public static String m119434a() {
        return m119436b(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m119435a(long j11) {
        return m119436b(j11);
    }

    /* renamed from: c */
    private static String m119437c(long j11) {
        try {
            if (j11 <= 0) {
                return String.valueOf(System.currentTimeMillis()) + String.valueOf((int) (((Math.random() * 9.0d) + 1.0d) * 100000.0d));
            }
            return String.valueOf(j11) + String.valueOf((int) (((Math.random() * 9.0d) + 1.0d) * 100000.0d));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static String m119436b(long j11) {
        if (AnomalousCallBackControl.getInstance().getErrorIdGenerateBlock() == null) {
            return m119437c(j11);
        }
        String uuidCallBack = AnomalousCallBackControl.getInstance().getUuidCallBack();
        if (TextUtils.isEmpty(uuidCallBack)) {
            return m119437c(j11);
        }
        if (uuidCallBack.length() > 64) {
            return uuidCallBack.substring(0, 64);
        }
        return uuidCallBack;
    }
}
