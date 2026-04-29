package com.baidu.mshield.p136x0.p137c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.C4503b;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.xclient.gdid.C4845a;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4549a extends C4550b {

    /* renamed from: a */
    public static String f12648a = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.c.a$a */
    public static class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f12649a;

        /* renamed from: b */
        public final /* synthetic */ Context f12650b;

        /* renamed from: c */
        public final /* synthetic */ C4574a f12651c;

        public a(JSONObject jSONObject, Context context, C4574a c4574a) {
            this.f12649a = jSONObject;
            this.f12650b = context;
            this.f12651c = c4574a;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            int i9;
            String str2;
            String str3;
            int i10;
            String str4 = GeoFence.BUNDLE_KEY_LOCERRORCODE;
            try {
                int iOptInt = this.f12649a.optInt("1", 0);
                String strOptString = this.f12649a.optString(GeoFence.BUNDLE_KEY_LOCERRORCODE, "");
                String strOptString2 = this.f12649a.optString(GeoFence.BUNDLE_KEY_FENCE, "");
                String strOptString3 = this.f12649a.optString(AiChannelData.channel_writing, "");
                int iOptInt2 = this.f12649a.has("7") ? this.f12649a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C4510a.m12010b("detect app encryptStr====" + C4549a.f12648a);
                String strM13689b = C4845a.m13689b(C4549a.f12648a);
                C4510a.m12010b("detect app decryptStr====" + strM13689b);
                JSONObject jSONObject = !TextUtils.isEmpty(strM13689b) ? new JSONObject(strM13689b) : new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                String str5 = "8";
                String str6 = "0";
                if (jSONObject.length() > 0) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str7 = strOptString2;
                        String next = itKeys.next();
                        String str8 = strOptString;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        JSONObject jSONObject3 = jSONObject;
                        String strOptString4 = jSONObjectOptJSONObject.optString("p");
                        String str9 = strValueOf;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = jSONObject2;
                        PackageInfo packageInfoM12286b = C4550b.m12286b(this.f12650b, strOptString4);
                        if (packageInfoM12286b != null) {
                            str2 = next;
                            if (iOptInt == 1) {
                                i9 = iOptInt;
                                jSONObject4.put(str6, C4522e.m12058a(new File(packageInfoM12286b.applicationInfo.sourceDir)));
                            } else {
                                i9 = iOptInt;
                            }
                            jSONObject4.put("1", "1");
                            if (C4550b.m12287c(this.f12650b, strOptString4)) {
                                jSONObject4.put(str4, "1");
                            } else {
                                jSONObject4.put(str4, str6);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    int i11 = iOptInt2;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    String str10 = str6;
                                    String next2 = itKeys2.next();
                                    String str11 = str5;
                                    String strOptString5 = jSONObjectOptJSONObject2.optString(next2);
                                    if (TextUtils.isEmpty(strOptString5)) {
                                        iOptInt2 = i11;
                                        str5 = str11;
                                        str6 = str10;
                                    } else {
                                        JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString5).exists()) {
                                            String[] strArrM11983a = C4503b.m11983a(strOptString5);
                                            stringBuffer.append(strArrM11983a[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM11983a[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM11983a[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM11983a[3]);
                                        }
                                        arrayList.add(strOptString5);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        iOptInt2 = i11;
                                        str5 = str11;
                                        str6 = str10;
                                        jSONObjectOptJSONObject2 = jSONObject7;
                                    }
                                }
                            }
                            String str12 = str5;
                            JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                            String str13 = str6;
                            int i12 = iOptInt2;
                            jSONObject4.put("3", String.valueOf(C4550b.m12284a(this.f12650b, strOptString4, arrayList)));
                            jSONObject4.put(GeoFence.BUNDLE_KEY_FENCE, jSONObject6.toString());
                            jSONObject4.put(AiChannelData.channel_writing, packageInfoM12286b.firstInstallTime);
                            jSONObject4.put("7", packageInfoM12286b.lastUpdateTime);
                            if (jSONObject8 == null || jSONObject8.length() <= 0) {
                                str5 = str12;
                                str3 = str13;
                                jSONObject4.put(str5, str3);
                            } else {
                                str5 = str12;
                                jSONObject4.put(str5, "1");
                                str3 = str13;
                            }
                            jSONObject4.put(AiChannelData.channel_translation, packageInfoM12286b.versionName);
                            i10 = i12;
                            if (i10 == 1) {
                                String[] strArrM12285a = C4550b.m12285a(this.f12650b, strOptString4);
                                for (int i13 = 0; i13 < strArrM12285a.length; i13++) {
                                    String str14 = strArrM12285a[i13];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str14)) {
                                        String[] strArrM11983a2 = C4503b.m11983a(str14);
                                        stringBuffer2.append(strArrM11983a2[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM11983a2[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM11983a2[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM11983a2[3]);
                                    }
                                    jSONObject4.put(String.valueOf(i13 + 10), stringBuffer2.toString());
                                }
                            }
                        } else {
                            str = str4;
                            i9 = iOptInt;
                            str2 = next;
                            str3 = str6;
                            i10 = iOptInt2;
                            jSONObject4.put("1", str3);
                        }
                        jSONObject5.put(str2, jSONObject4);
                        str6 = str3;
                        iOptInt2 = i10;
                        strOptString = str8;
                        strOptString2 = str7;
                        jSONObject = jSONObject3;
                        strValueOf = str9;
                        iOptInt = i9;
                        jSONObject2 = jSONObject5;
                        str4 = str;
                    }
                }
                String str15 = strOptString;
                String str16 = strOptString2;
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("3", jSONObject2);
                jSONObject9.put(str6, strValueOf);
                jSONObject9.put(GeoFence.BUNDLE_KEY_FENCE, str15);
                jSONObject9.put(AiChannelData.channel_writing, str16);
                jSONObject9.put("7", strOptString3);
                jSONObject9.put(str5, EngineImpl.getInstance(this.f12650b).getPropertyByType("mod"));
                jSONArray.put(jSONObject9);
                C4510a.m12010b("handleNativeCollect: upArray=" + jSONArray);
                C4555d.m12323b(this.f12650b, jSONArray, "1001159");
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(str15);
                stringBuffer3.append("_");
                stringBuffer3.append(str16);
                stringBuffer3.append("_");
                stringBuffer3.append(strOptString3);
                this.f12651c.m12449f(stringBuffer3.toString());
                C4549a.f12648a = "";
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }
    }

    /* renamed from: a */
    public static void m12283a(Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            C4574a c4574a = new C4574a(context);
            String strM12434c = c4574a.m12434c("plc114");
            C4510a.m12010b("handleNativeCollect: policy=" + strM12434c);
            if (TextUtils.isEmpty(strM12434c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM12434c);
            boolean z9 = jSONObject.optInt("1", 0) == 1;
            C4510a.m12010b("handleNativeCollect: sw=" + z9);
            if (z9 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optJSONObject("uv6")) != null) {
                C4510a.m12010b("detect app encrypt===" + f12648a);
                int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                if (TextUtils.isEmpty(f12648a)) {
                    return;
                }
                new Timer().schedule(new a(jSONObjectOptJSONObject, context, c4574a), iOptInt * 1000);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }
}
