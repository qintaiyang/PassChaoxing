package com.alipay.apmobilesecuritysdk.p082e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p080c.C3940a;
import com.alipay.apmobilesecuritysdk.p083f.C3957a;
import org.json.JSONObject;
import p319q2.C6671a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3952e {
    /* renamed from: a */
    public static C3953f m8629a(Context context) {
        if (context == null) {
            return null;
        }
        String strM8679a = C3957a.m8679a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C6671a.m22033d(strM8679a)) {
            strM8679a = C3957a.m8680a("device_feature_file_name", "device_feature_file_key");
        }
        if (C6671a.m22033d(strM8679a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM8679a);
            C3953f c3953f = new C3953f();
            c3953f.m8631a(jSONObject.getString("imei"));
            c3953f.m8633b(jSONObject.getString("imsi"));
            c3953f.m8635c(jSONObject.getString("mac"));
            c3953f.m8637d(jSONObject.getString("bluetoothmac"));
            c3953f.m8639e(jSONObject.getString("gsi"));
            return c3953f;
        } catch (Exception e10) {
            C3940a.m8601a(e10);
            return null;
        }
    }
}
