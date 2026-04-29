package com.baidu.mshield.p136x0.p144i;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p123a.C4508g;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p126d.C4511a;
import com.baidu.mshield.p122b.p128f.C4521d;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p149b.C4581c;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.utility.C4540c;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p234i2.AbstractC6021e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4569a extends C4511a {

    /* renamed from: c */
    public C4570b f12707c;

    /* renamed from: b */
    public HashMap<String, String> m12398b() {
        HashMap<String, String> map;
        String strM12401a;
        String str;
        String str2;
        HashMap<String, String> map2 = new HashMap<>();
        String strOptString = "";
        try {
            byte[] bArrM12328d = C4555d.m12328d();
            try {
                strM12401a = this.f12707c.m12401a(URLEncoder.encode(Base64.encodeToString(C4521d.m12056d(bArrM12328d, C4522e.m12059a(C4540c.m12255b(this.f12548b)).getBytes()), 0)));
            } catch (Throwable th) {
                C4555d.m12313a(th);
                strM12401a = "";
            }
            try {
                if (TextUtils.isEmpty(strM12401a)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    C4574a c4574a = new C4574a(this.f12548b);
                    jSONObject2.put("so", c4574a.m12461p());
                    jSONObject.put("jwl", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    String strM12434c = c4574a.m12434c("plc114");
                    map = null;
                    try {
                        if (TextUtils.isEmpty(strM12434c)) {
                            str = strM12401a;
                            jSONObject4.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, "0");
                            jSONObject4.put(GeoFence.BUNDLE_KEY_FENCE, "0");
                            jSONObject4.put(AiChannelData.channel_writing, "0");
                        } else {
                            JSONObject jSONObject5 = new JSONObject(strM12434c);
                            if (jSONObject5.has(GeoFence.BUNDLE_KEY_FENCE) && jSONObject5.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).has("uv6")) {
                                String strOptString2 = jSONObject5.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optJSONObject("uv6").optString(GeoFence.BUNDLE_KEY_LOCERRORCODE, "");
                                str = strM12401a;
                                String strOptString3 = jSONObject5.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optJSONObject("uv6").optString(GeoFence.BUNDLE_KEY_FENCE, "");
                                String strOptString4 = jSONObject5.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optJSONObject("uv6").optString(AiChannelData.channel_writing, "");
                                jSONObject4.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, strOptString2);
                                jSONObject4.put(GeoFence.BUNDLE_KEY_FENCE, strOptString3);
                                jSONObject4.put(AiChannelData.channel_writing, strOptString4);
                            } else {
                                str = strM12401a;
                            }
                        }
                        jSONObject3.put("uv6", jSONObject4);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, "");
                        String strM12434c2 = c4574a.m12434c("plc115");
                        if (!TextUtils.isEmpty(strM12434c2)) {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strM12434c2).optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
                            if (jSONObjectOptJSONObject.has("uv4") && jSONObjectOptJSONObject.optJSONObject("uv4").has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
                                jSONObject6.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, jSONObjectOptJSONObject.optJSONObject("uv4").optString(GeoFence.BUNDLE_KEY_LOCERRORCODE));
                            }
                        }
                        jSONObject3.put("uv4", jSONObject6);
                        jSONObject.put("sec", jSONObject3);
                        try {
                            String strM12571y = new C4580b(this.f12548b).m12571y();
                            if (!TextUtils.isEmpty(strM12571y)) {
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("ver", strM12571y);
                                jSONObject.put("sig", jSONObject7);
                            }
                        } catch (Throwable th2) {
                            C4555d.m12313a(th2);
                        }
                        try {
                            C4580b c4580b = new C4580b(this.f12548b);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("1", c4580b.m12569x());
                            String strM12490L = c4580b.m12490L();
                            if (TextUtils.isEmpty(strM12490L)) {
                                String strM11997a = C4508g.m11997a(this.f12548b);
                                C4510a.m12010b(" manufacturer: " + strM11997a.toLowerCase());
                                if (!TextUtils.isEmpty(strM11997a)) {
                                    strM12490L = C4522e.m12059a(strM11997a.toLowerCase());
                                    c4580b.m12544l(strM12490L);
                                }
                            }
                            jSONObject8.put("2", strM12490L);
                            String strM12491M = c4580b.m12491M();
                            if (TextUtils.isEmpty(strM12491M)) {
                                String propertyByType = EngineImpl.getInstance(this.f12548b).getPropertyByType("mod");
                                C4510a.m12010b(" model: " + propertyByType.toLowerCase());
                                if (!TextUtils.isEmpty(propertyByType)) {
                                    strM12491M = C4522e.m12059a(propertyByType.toLowerCase());
                                    c4580b.m12548m(strM12491M);
                                }
                            }
                            jSONObject8.put("3", strM12491M);
                            String strM12559s = c4580b.m12559s();
                            if (TextUtils.isEmpty(strM12559s)) {
                                String lowerCase = Build.ID.toLowerCase();
                                C4510a.m12010b(" buildId: " + lowerCase);
                                strM12559s = C4522e.m12059a(lowerCase);
                                c4580b.m12517d(strM12559s);
                            }
                            jSONObject8.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, strM12559s);
                            String strM12514d = c4580b.m12514d();
                            if (TextUtils.isEmpty(strM12514d)) {
                                String strM12001b = C4508g.m12001b(this.f12548b);
                                C4510a.m12010b(" romName: " + strM12001b.toLowerCase());
                                if (!TextUtils.isEmpty(strM12001b)) {
                                    strM12514d = C4522e.m12059a(strM12001b.toLowerCase());
                                    c4580b.m12562t(strM12514d);
                                }
                            }
                            jSONObject8.put(GeoFence.BUNDLE_KEY_FENCE, strM12514d);
                            String strM12519e = c4580b.m12519e();
                            if (TextUtils.isEmpty(strM12519e)) {
                                String strM12003c = C4508g.m12003c(this.f12548b);
                                C4510a.m12010b(" romVersion: " + strM12003c.toLowerCase());
                                if (!TextUtils.isEmpty(strM12003c)) {
                                    strM12519e = C4522e.m12059a(strM12003c.toLowerCase());
                                    c4580b.m12564u(strM12519e);
                                }
                            }
                            jSONObject8.put(AiChannelData.channel_writing, strM12519e);
                            String strM12561t = c4580b.m12561t();
                            if (TextUtils.isEmpty(strM12561t)) {
                                String propertyByType2 = EngineImpl.getInstance(this.f12548b).getPropertyByType("arv");
                                C4510a.m12010b(" romVersion: " + propertyByType2.toLowerCase());
                                if (!TextUtils.isEmpty(propertyByType2)) {
                                    strM12561t = C4522e.m12059a(propertyByType2.toLowerCase());
                                    c4580b.m12521e(strM12561t);
                                }
                            }
                            jSONObject8.put("7", strM12561t);
                            String strM12690d = C4599f.m12690d(this.f12548b);
                            if (TextUtils.isEmpty(strM12690d)) {
                                jSONObject8.put(AiChannelData.channel_translation, "");
                            } else {
                                try {
                                    jSONObject8.put(AiChannelData.channel_translation, new JSONObject(strM12690d).optString("2", ""));
                                } catch (Throwable th3) {
                                    C4555d.m12313a(th3);
                                }
                            }
                            jSONObject.put("f", jSONObject8);
                        } catch (Throwable th4) {
                            C4555d.m12313a(th4);
                        }
                        try {
                            jSONObject.put("prv", "1");
                            JSONObject jSONObject9 = new JSONObject();
                            jSONObject9.put("cu", C4555d.m12335i(this.f12548b));
                            jSONObject9.put("zi", C4540c.m12255b(this.f12548b));
                            jSONObject9.put("cuw", new C4581c(this.f12548b).m12574a());
                            jSONObject.put("ids", jSONObject9);
                        } catch (Throwable th5) {
                            C4555d.m12313a(th5);
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject);
                        String string = C4555d.m12305a(this.f12548b, "1044103", jSONArray).toString();
                        byte[] bArrM12404a = this.f12707c.m12404a(bArrM12328d, string);
                        C4510a.m12010b("getPolicy: " + string);
                        String str3 = str;
                        String strM12013a = m12013a(str3, bArrM12404a);
                        new C4580b(this.f12548b).m12500a(System.currentTimeMillis(), !TextUtils.isEmpty(strM12013a));
                        C4510a.m12010b("get policy r: " + strM12013a);
                        if (TextUtils.isEmpty(strM12013a)) {
                            return map;
                        }
                        try {
                            JSONObject jSONObject10 = new JSONObject(strM12013a);
                            String strOptString5 = jSONObject10.optString("skey");
                            strOptString = jSONObject10.optString(AbstractC6021e.f18737m);
                            str2 = new String(AbstractC4504c.m11987b(C4521d.m12053a(Base64.decode(strOptString.getBytes(), 0), C4521d.m12055c(Base64.decode(strOptString5.getBytes(), 0), m12012a().getBytes()))));
                        } catch (Throwable th6) {
                            C4555d.m12313a(th6);
                            str2 = strOptString;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            return map;
                        }
                        C4510a.m12010b("policy d: " + str2);
                        map2.put("url", str3);
                        map2.put(ExecutorServiceC4937a.f14218b, strM12013a);
                        map2.put("decrpt", str2);
                        return map2;
                    } catch (Throwable th7) {
                        th = th7;
                        C4555d.m12313a(th);
                        return map;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    map = null;
                }
            } catch (Throwable th9) {
                th = th9;
                C4555d.m12313a(th);
                return map;
            }
        } catch (Throwable th10) {
            th = th10;
            map = null;
            C4555d.m12313a(th);
            return map;
        }
    }

    public C4569a(Context context, Handler handler) {
        super(context, handler);
        this.f12548b = context;
        this.f12707c = C4570b.m12399a(context);
    }
}
