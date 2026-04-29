package com.alipay.apmobilesecuritysdk.p115e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p113c.C4466a;
import com.alipay.apmobilesecuritysdk.p116f.C4483a;
import org.json.JSONObject;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4474a {
    /* renamed from: a */
    public static C4475b m11897a(String str) {
        try {
            if (C39171a.m159571d(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C4475b(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"));
        } catch (Exception e11) {
            C4466a.m11883a(e11);
            return null;
        }
    }

    /* renamed from: b */
    public static synchronized C4475b m11901b() {
        String strM11962a = C4483a.m11962a("wxcasxx_v3", "wxcasxx");
        if (C39171a.m159571d(strM11962a)) {
            return null;
        }
        return m11897a(strM11962a);
    }

    /* renamed from: a */
    public static synchronized void m11898a() {
    }

    /* renamed from: b */
    public static synchronized C4475b m11902b(Context context) {
        String strM11961a;
        try {
            strM11961a = C4483a.m11961a(context, "vkeyid_profiles_v3", "deviceid");
            if (C39171a.m159571d(strM11961a)) {
                strM11961a = C4483a.m11962a("wxcasxx_v3", "wxcasxx");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m11897a(strM11961a);
    }

    /* renamed from: c */
    public static synchronized C4475b m11903c(Context context) {
        String strM11961a = C4483a.m11961a(context, "vkeyid_profiles_v3", "deviceid");
        if (C39171a.m159571d(strM11961a)) {
            return null;
        }
        return m11897a(strM11961a);
    }

    /* renamed from: a */
    public static synchronized void m11899a(Context context) {
        C4483a.m11963a(context, "vkeyid_profiles_v3", "deviceid", "");
        C4483a.m11964a("wxcasxx_v3", "wxcasxx", "");
    }

    /* renamed from: a */
    public static synchronized void m11900a(Context context, C4475b c4475b) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c4475b.f9602a);
            jSONObject.put("deviceInfoHash", c4475b.f9603b);
            jSONObject.put("timestamp", c4475b.f9604c);
            String string = jSONObject.toString();
            C4483a.m11963a(context, "vkeyid_profiles_v3", "deviceid", string);
            C4483a.m11964a("wxcasxx_v3", "wxcasxx", string);
        } catch (Exception e11) {
            C4466a.m11883a(e11);
        }
    }
}
