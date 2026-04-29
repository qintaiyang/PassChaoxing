package com.baidu.platform.comapi.p188b;

import com.baidu.platform.comapi.logstatistics.C5159d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5141a {

    /* renamed from: a */
    private static JSONObject f14599a;

    /* renamed from: b */
    public static C5141a f14600b;

    /* renamed from: c */
    private C5159d f14601c = null;

    /* renamed from: a */
    public static C5141a m16035a() {
        if (f14600b == null) {
            f14600b = new C5141a();
        }
        if (f14599a == null) {
            f14599a = new JSONObject();
        }
        return f14600b;
    }

    /* renamed from: b */
    private void m16036b() {
        f14599a = null;
        f14599a = new JSONObject();
    }

    /* renamed from: a */
    public synchronized boolean m16037a(String str) {
        boolean zM16254a;
        try {
            if (this.f14601c == null) {
                this.f14601c = C5159d.m16250b();
            }
            if (this.f14601c != null) {
                JSONObject jSONObject = f14599a;
                if (jSONObject != null && jSONObject.length() > 0) {
                    zM16254a = this.f14601c.m16254a(1100, 1, str, f14599a.toString());
                } else {
                    zM16254a = this.f14601c.m16254a(1100, 1, str, (String) null);
                }
                m16036b();
            } else {
                zM16254a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zM16254a;
    }
}
