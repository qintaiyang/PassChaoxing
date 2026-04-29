package com.alipay.apmobilesecuritysdk.p115e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p113c.C4466a;
import com.alipay.apmobilesecuritysdk.p116f.C4483a;
import org.json.JSONObject;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4477d {
    /* renamed from: a */
    public static C4476c m11904a(String str) {
        try {
            if (C39171a.m159571d(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C4476c(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString("timestamp"), jSONObject.optString("tid"), jSONObject.optString("utdid"));
        } catch (Exception e11) {
            C4466a.m11883a(e11);
            return null;
        }
    }

    /* renamed from: b */
    public static synchronized C4476c m11908b() {
        String strM11962a = C4483a.m11962a("wxcasxx_v4", "key_wxcasxx_v4");
        if (C39171a.m159571d(strM11962a)) {
            return null;
        }
        return m11904a(strM11962a);
    }

    /* renamed from: a */
    public static synchronized void m11905a() {
    }

    /* renamed from: b */
    public static synchronized C4476c m11909b(Context context) {
        String strM11961a;
        try {
            strM11961a = C4483a.m11961a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
            if (C39171a.m159571d(strM11961a)) {
                strM11961a = C4483a.m11962a("wxcasxx_v4", "key_wxcasxx_v4");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m11904a(strM11961a);
    }

    /* renamed from: c */
    public static synchronized C4476c m11910c(Context context) {
        String strM11961a = C4483a.m11961a(context, "vkeyid_profiles_v4", "key_deviceid_v4");
        if (C39171a.m159571d(strM11961a)) {
            return null;
        }
        return m11904a(strM11961a);
    }

    /* renamed from: a */
    public static synchronized void m11906a(Context context) {
        C4483a.m11963a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
        C4483a.m11964a("wxcasxx_v4", "key_wxcasxx_v4", "");
    }

    /* renamed from: a */
    public static synchronized void m11907a(Context context, C4476c c4476c) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c4476c.f9605a);
            jSONObject.put("deviceInfoHash", c4476c.f9606b);
            jSONObject.put("timestamp", c4476c.f9607c);
            jSONObject.put("tid", c4476c.f9608d);
            jSONObject.put("utdid", c4476c.f9609e);
            String string = jSONObject.toString();
            C4483a.m11963a(context, "vkeyid_profiles_v4", "key_deviceid_v4", string);
            C4483a.m11964a("wxcasxx_v4", "key_wxcasxx_v4", string);
        } catch (Exception e11) {
            C4466a.m11883a(e11);
        }
    }
}
