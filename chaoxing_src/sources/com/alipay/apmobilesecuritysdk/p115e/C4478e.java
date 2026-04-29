package com.alipay.apmobilesecuritysdk.p115e;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p113c.C4466a;
import com.alipay.apmobilesecuritysdk.p116f.C4483a;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4478e {
    /* renamed from: a */
    public static C4479f m11911a(Context context) {
        if (context == null) {
            return null;
        }
        String strM11961a = C4483a.m11961a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C39171a.m159571d(strM11961a)) {
            strM11961a = C4483a.m11962a("device_feature_file_name", "device_feature_file_key");
        }
        if (C39171a.m159571d(strM11961a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM11961a);
            C4479f c4479f = new C4479f();
            c4479f.m11913a(jSONObject.getString("imei"));
            c4479f.m11915b(jSONObject.getString(Constants.KEY_IMSI));
            c4479f.m11917c(jSONObject.getString("mac"));
            c4479f.m11919d(jSONObject.getString("bluetoothmac"));
            c4479f.m11921e(jSONObject.getString("gsi"));
            return c4479f;
        } catch (Exception e11) {
            C4466a.m11883a(e11);
            return null;
        }
    }
}
