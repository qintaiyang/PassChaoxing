package com.unicom.online.account.kernel;

import com.umeng.analytics.AnalyticsConfig;
import java.util.HashMap;

/* renamed from: com.unicom.online.account.kernel.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31545g {

    /* renamed from: a */
    public String f121072a;

    /* renamed from: b */
    public long f121073b;

    /* renamed from: c */
    public long f121074c;

    /* renamed from: d */
    public long f121075d;

    /* renamed from: a */
    public final HashMap<String, Object> m127430a() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("url", this.f121072a);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f121073b);
        map.put(AnalyticsConfig.RTD_START_TIME, sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(this.f121074c);
        map.put("endTime", sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f121075d);
        map.put("forcedTime", sb4.toString());
        return map;
    }

    /* renamed from: b */
    public final void m127431b() {
        this.f121072a = "";
        this.f121073b = 0L;
        this.f121074c = 0L;
        this.f121075d = 0L;
    }

    public final String toString() {
        return "{url':" + this.f121072a + "', startTime:" + this.f121073b + ", endTime:" + this.f121074c + '}';
    }
}
