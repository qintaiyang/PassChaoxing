package com.alipay.apmobilesecuritysdk.p082e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p080c.C3940a;
import com.alipay.apmobilesecuritysdk.p083f.C3957a;
import org.json.JSONObject;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3948a {
    /* renamed from: a */
    public static C3949b m8615a(String str) {
        try {
            if (C6671a.m22033d(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C3949b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e10) {
            C3940a.m8601a(e10);
            return null;
        }
    }

    /* renamed from: b */
    public static synchronized C3949b m8619b() {
        String strM8680a = C3957a.m8680a("wxcasxx_v3", "wxcasxx");
        if (C6671a.m22033d(strM8680a)) {
            return null;
        }
        return m8615a(strM8680a);
    }

    /* renamed from: a */
    public static synchronized void m8616a() {
    }

    /* renamed from: b */
    public static synchronized C3949b m8620b(Context context) {
        String strM8679a;
        try {
            strM8679a = C3957a.m8679a(context, "vkeyid_profiles_v3", "deviceid");
            if (C6671a.m22033d(strM8679a)) {
                strM8679a = C3957a.m8680a("wxcasxx_v3", "wxcasxx");
            }
        } catch (Throwable th) {
            throw th;
        }
        return m8615a(strM8679a);
    }

    /* renamed from: c */
    public static synchronized C3949b m8621c(Context context) {
        String strM8679a = C3957a.m8679a(context, "vkeyid_profiles_v3", "deviceid");
        if (C6671a.m22033d(strM8679a)) {
            return null;
        }
        return m8615a(strM8679a);
    }

    /* renamed from: a */
    public static synchronized void m8617a(Context context) {
        C3957a.m8681a(context, "vkeyid_profiles_v3", "deviceid", "");
        C3957a.m8682a("wxcasxx_v3", "wxcasxx", "");
    }

    /* renamed from: a */
    public static synchronized void m8618a(Context context, C3949b c3949b) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c3949b.f7875a);
            jSONObject.put("deviceInfoHash", c3949b.f7876b);
            jSONObject.put("timestamp", c3949b.f7877c);
            String string = jSONObject.toString();
            C3957a.m8681a(context, "vkeyid_profiles_v3", "deviceid", string);
            C3957a.m8682a("wxcasxx_v3", "wxcasxx", string);
        } catch (Exception e10) {
            C3940a.m8601a(e10);
        }
    }
}
