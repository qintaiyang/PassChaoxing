package com.alipay.apmobilesecuritysdk.p114d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p113c.C4466a;
import com.alipay.apmobilesecuritysdk.p115e.C4478e;
import com.alipay.apmobilesecuritysdk.p115e.C4479f;
import com.alipay.apmobilesecuritysdk.p116f.C4483a;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p871q2.C39171a;
import p939s2.C39969c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4471c {
    /* renamed from: a */
    public static Map<String, String> m11889a(Context context) {
        C39969c c39969cM162529e = C39969c.m162529e();
        HashMap map = new HashMap();
        C4479f c4479fM11911a = C4478e.m11911a(context);
        String strM162526b = C39969c.m162526b(context);
        String strM162528d = C39969c.m162528d(context);
        String strM162547w = C39969c.m162547w(context);
        String strM162507A = C39969c.m162507A(context);
        if (c4479fM11911a != null) {
            if (C39171a.m159571d(strM162526b)) {
                strM162526b = c4479fM11911a.m11912a();
            }
            if (C39171a.m159571d(strM162528d)) {
                strM162528d = c4479fM11911a.m11914b();
            }
            if (C39171a.m159571d(strM162547w)) {
                strM162547w = c4479fM11911a.m11916c();
            }
            if (C39171a.m159571d(strM162507A)) {
                strM162507A = c4479fM11911a.m11920e();
            }
        }
        String str = strM162526b;
        String str2 = strM162528d;
        String str3 = strM162547w;
        String str4 = strM162507A;
        C4479f c4479f = new C4479f(str, str2, str3, "", str4);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", c4479f.m11912a());
                jSONObject.put(Constants.KEY_IMSI, c4479f.m11914b());
                jSONObject.put("mac", c4479f.m11916c());
                jSONObject.put("bluetoothmac", c4479f.m11918d());
                jSONObject.put("gsi", c4479f.m11920e());
                String string = jSONObject.toString();
                C4483a.m11964a("device_feature_file_name", "device_feature_file_key", string);
                C4483a.m11963a(context, "device_feature_prefs_name", "device_feature_prefs_key", string);
            } catch (Exception e11) {
                C4466a.m11883a(e11);
            }
        }
        map.put("AD1", str);
        map.put("AD2", str2);
        map.put("AD3", C39969c.m162537m(context));
        map.put("AD5", C39969c.m162541q(context));
        map.put("AD6", C39969c.m162543s(context));
        map.put("AD7", C39969c.m162545u(context));
        map.put("AD8", str3);
        map.put("AD9", C39969c.m162549y(context));
        map.put("AD10", str4);
        map.put("AD11", C39969c.m162534j());
        map.put("AD12", c39969cM162529e.m162551a());
        map.put("AD13", C39969c.m162536l());
        map.put("AD14", C39969c.m162540p());
        map.put("AD15", C39969c.m162542r());
        map.put("AD16", C39969c.m162544t());
        map.put("AD17", "");
        map.put("AD19", C39969c.m162509C(context));
        map.put("AD20", C39969c.m162546v());
        map.put("AD22", "");
        map.put("AD23", C39969c.m162513G(context));
        map.put("AD24", C39171a.m159579l(C39969c.m162539o(context)));
        map.put("AD26", C39969c.m162535k(context));
        map.put("AD27", C39969c.m162512F());
        map.put("AD28", C39969c.m162516J());
        map.put("AD29", C39969c.m162520N());
        map.put("AD30", C39969c.m162514H());
        map.put("AD31", C39969c.m162518L());
        map.put("AD32", C39969c.m162508B());
        map.put("AD33", C39969c.m162510D());
        map.put("AD34", C39969c.m162517K(context));
        map.put("AD35", C39969c.m162519M(context));
        map.put("AD36", C39969c.m162515I(context));
        map.put("AD37", C39969c.m162550z());
        map.put("AD38", C39969c.m162548x());
        map.put("AD39", C39969c.m162531g(context));
        map.put("AD40", C39969c.m162533i(context));
        map.put("AD41", C39969c.m162530f());
        map.put("AD42", C39969c.m162532h());
        map.put("AL3", C39969c.m162511E(context));
        return map;
    }
}
