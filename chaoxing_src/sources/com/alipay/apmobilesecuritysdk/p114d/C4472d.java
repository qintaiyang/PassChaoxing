package com.alipay.apmobilesecuritysdk.p114d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p113c.C4467b;
import java.util.HashMap;
import java.util.Map;
import p939s2.C39969c;
import p939s2.C39971e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4472d {
    /* renamed from: a */
    public static synchronized Map<String, String> m11890a() {
        HashMap map;
        map = new HashMap();
        try {
            new C4467b();
            map.put("AE16", "");
        } catch (Throwable unused) {
        }
        return map;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m11891a(Context context) {
        HashMap map;
        try {
            C39971e.m162553b();
            C39969c.m162529e();
            map = new HashMap();
            map.put("AE1", C39971e.m162555d());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C39971e.m162556e() ? "1" : "0");
            map.put("AE2", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C39971e.m162554c(context) ? "1" : "0");
            map.put("AE3", sb3.toString());
            map.put("AE4", C39971e.m162557f());
            map.put("AE5", C39971e.m162558g());
            map.put("AE6", C39971e.m162559h());
            map.put("AE7", C39971e.m162560i());
            map.put("AE8", C39971e.m162561j());
            map.put("AE9", C39971e.m162562k());
            map.put("AE10", C39971e.m162563l());
            map.put("AE11", C39971e.m162564m());
            map.put("AE12", C39971e.m162565n());
            map.put("AE13", C39971e.m162566o());
            map.put("AE14", C39971e.m162567p());
            map.put("AE15", C39971e.m162568q());
            map.put("AE21", C39969c.m162538n());
        } catch (Throwable th2) {
            throw th2;
        }
        return map;
    }
}
