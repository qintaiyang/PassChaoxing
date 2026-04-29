package com.alipay.apmobilesecuritysdk.p082e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p080c.C3940a;
import com.alipay.apmobilesecuritysdk.p083f.C3957a;
import org.json.JSONObject;
import p180d2.C5693b;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3951d {
    /* renamed from: a */
    public static C3950c m8622a(String str) {
        try {
            if (C6671a.m22033d(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C3950c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString(C5693b.f17695g));
        } catch (Exception e10) {
            C3940a.m8601a(e10);
            return null;
        }
    }

    /* renamed from: b */
    public static synchronized C3950c m8626b() {
        String strM8680a = C3957a.m8680a("wxcasxx_v4", "key_wxcasxx_v4");
        if (C6671a.m22033d(strM8680a)) {
            return null;
        }
        return m8622a(strM8680a);
    }

    /* renamed from: a */
    public static synchronized void m8623a() {
    }

    /* renamed from: b */
    public static synchronized C3950c m8627b(Context context) {
        String strM8679a;
        try {
            strM8679a = C3957a.m8679a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C6671a.m22033d(strM8679a)) {
                strM8679a = C3957a.m8680a("wxcasxx_v4", "key_wxcasxx_v4");
            }
        } catch (Throwable th) {
            throw th;
        }
        return m8622a(strM8679a);
    }

    /* renamed from: c */
    public static synchronized C3950c m8628c(Context context) {
        String strM8679a = C3957a.m8679a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
        if (C6671a.m22033d(strM8679a)) {
            return null;
        }
        return m8622a(strM8679a);
    }

    /* renamed from: a */
    public static synchronized void m8624a(Context context) {
        C3957a.m8681a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
        C3957a.m8682a("wxcasxx_v4", "key_wxcasxx_v4", "");
    }

    /* renamed from: a */
    public static synchronized void m8625a(Context context, C3950c c3950c) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c3950c.f7878a);
            jSONObject.put("deviceInfoHash", c3950c.f7879b);
            jSONObject.put("timestamp", c3950c.f7880c);
            jSONObject.put("tid", c3950c.f7881d);
            jSONObject.put(C5693b.f17695g, c3950c.f7882e);
            String string = jSONObject.toString();
            C3957a.m8681a(context, "vkeyid_profiles_v4", "key_deviceid_v4", string);
            C3957a.m8682a("wxcasxx_v4", "key_wxcasxx_v4", string);
        } catch (Exception e10) {
            C3940a.m8601a(e10);
        }
    }
}
