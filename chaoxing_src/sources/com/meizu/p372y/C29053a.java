package com.meizu.p372y;

import android.net.TrafficStats;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p365r.C29013a;
import com.meizu.p365r.C29014b;
import com.meizu.p365r.EnumC29017e;
import com.meizu.p367t.C29029k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.y.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29053a {
    /* renamed from: a */
    public static void m116486a(C29029k c29029k, C29014b c29014b) {
        if (c29014b.m116193m() != EnumC29017e.OK_HTTP_RESPONSE && c29029k != null && c29029k.m116384a() != null && c29029k.m116384a().mo116300f() != null) {
            try {
                try {
                    c29029k.m116384a().mo116300f().close();
                    if (!MinSdkChecker.isSupportNotificationChannel()) {
                        return;
                    }
                } catch (Exception unused) {
                    C29013a.m116172a("Unable to close source data");
                    if (!MinSdkChecker.isSupportNotificationChannel()) {
                        return;
                    }
                }
                TrafficStats.clearThreadStatsTag();
            } catch (Throwable th2) {
                if (MinSdkChecker.isSupportNotificationChannel()) {
                    TrafficStats.clearThreadStatsTag();
                }
                throw th2;
            }
        }
    }
}
