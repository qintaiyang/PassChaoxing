package com.rongkecloud.android.lps;

import com.rongkecloud.android.lps.util.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class LPSLog {
    public static void log(int i11, String str, String str2) {
        log(i11, str, str2, null);
    }

    public static void log(int i11, String str, String str2, Throwable th2) {
        RKCloudLog.log(i11, str, str2, th2);
    }
}
