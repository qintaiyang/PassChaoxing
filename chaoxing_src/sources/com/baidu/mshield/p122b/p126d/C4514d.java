package com.baidu.mshield.p122b.p126d;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import com.baidu.mshield.p122b.p125c.C4510a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4514d {
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m12027a() {
        try {
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static void m12028b() {
        try {
            TrafficStats.setThreadStatsTag(155648);
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
    }
}
