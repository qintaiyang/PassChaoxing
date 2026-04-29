package com.baidu.platform.comapi.p155b;

import com.alibaba.fastjson2.C3319b;
import com.baidu.platform.comapi.logstatistics.C4633d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4615a {

    /* renamed from: a */
    private static JSONObject f12872a;

    /* renamed from: b */
    public static C4615a f12873b;

    /* renamed from: c */
    private C4633d f12874c = null;

    /* renamed from: a */
    public static C4615a m12754a() {
        if (f12873b == null) {
            f12873b = new C4615a();
        }
        if (f12872a == null) {
            f12872a = new JSONObject();
        }
        return f12873b;
    }

    /* renamed from: b */
    private void m12755b() {
        f12872a = null;
        f12872a = new JSONObject();
    }

    /* renamed from: a */
    public synchronized boolean m12756a(String str) {
        boolean zM12973a;
        try {
            if (this.f12874c == null) {
                this.f12874c = C4633d.m12969b();
            }
            if (this.f12874c != null) {
                JSONObject jSONObject = f12872a;
                if (jSONObject != null && jSONObject.length() > 0) {
                    zM12973a = this.f12874c.m12973a(C3319b.f6038p, 1, str, f12872a.toString());
                } else {
                    zM12973a = this.f12874c.m12973a(C3319b.f6038p, 1, str, (String) null);
                }
                m12755b();
            } else {
                zM12973a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zM12973a;
    }
}
