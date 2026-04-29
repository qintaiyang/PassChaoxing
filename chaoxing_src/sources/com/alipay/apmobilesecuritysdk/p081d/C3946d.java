package com.alipay.apmobilesecuritysdk.p081d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p080c.C3941b;
import java.util.HashMap;
import java.util.Map;
import p340s2.C7174c;
import p340s2.C7176e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3946d {
    /* renamed from: a */
    public static synchronized Map<String, String> m8608a() {
        HashMap map;
        map = new HashMap();
        try {
            new C3941b();
            map.put("AE16", "");
        } catch (Throwable unused) {
        }
        return map;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m8609a(Context context) {
        HashMap map;
        try {
            C7176e.m24046b();
            C7174c.m24022e();
            map = new HashMap();
            map.put("AE1", C7176e.m24048d());
            StringBuilder sb = new StringBuilder();
            sb.append(C7176e.m24049e() ? "1" : "0");
            map.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C7176e.m24047c(context) ? "1" : "0");
            map.put("AE3", sb2.toString());
            map.put("AE4", C7176e.m24050f());
            map.put("AE5", C7176e.m24051g());
            map.put("AE6", C7176e.m24052h());
            map.put("AE7", C7176e.m24053i());
            map.put("AE8", C7176e.m24054j());
            map.put("AE9", C7176e.m24055k());
            map.put("AE10", C7176e.m24056l());
            map.put("AE11", C7176e.m24057m());
            map.put("AE12", C7176e.m24058n());
            map.put("AE13", C7176e.m24059o());
            map.put("AE14", C7176e.m24060p());
            map.put("AE15", C7176e.m24061q());
            map.put("AE21", C7174c.m24031n());
        } catch (Throwable th) {
            throw th;
        }
        return map;
    }
}
