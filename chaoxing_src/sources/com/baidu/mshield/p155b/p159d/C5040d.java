package com.baidu.mshield.p155b.p159d;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import com.baidu.mshield.p155b.p158c.C5036a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5040d {
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m15308a() {
        try {
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static void m15309b() {
        try {
            TrafficStats.setThreadStatsTag(155648);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
    }
}
