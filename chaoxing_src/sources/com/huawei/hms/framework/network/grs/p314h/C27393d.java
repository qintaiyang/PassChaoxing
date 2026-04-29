package com.huawei.hms.framework.network.grs.p314h;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.h.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27393d {

    /* renamed from: a */
    private static final Map<String, a> f103161a = new ConcurrentHashMap(16);

    /* renamed from: a */
    public static a m110070a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("map size of get is before: ");
        Map<String, a> map = f103161a;
        sb2.append(map.size());
        Logger.m109880v("RequestUtil", sb2.toString());
        a aVar = map.get(str);
        Logger.m109880v("RequestUtil", "map size of get is after: " + map.size());
        return aVar;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.framework.network.grs.h.d$a */
    public static class a {

        /* renamed from: a */
        private final long f103162a;

        /* renamed from: b */
        private final long f103163b;

        public a(long j11, long j12) {
            this.f103162a = j11;
            this.f103163b = j12;
        }

        /* renamed from: a */
        public boolean m110072a() {
            if (SystemClock.elapsedRealtime() - this.f103163b <= this.f103162a) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public static void m110071a(String str, a aVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("map size of put is before: ");
        Map<String, a> map = f103161a;
        sb2.append(map.size());
        Logger.m109880v("RequestUtil", sb2.toString());
        map.put(str, aVar);
        Logger.m109880v("RequestUtil", "map size of put is after: " + map.size());
    }
}
