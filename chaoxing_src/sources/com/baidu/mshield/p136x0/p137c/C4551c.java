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
/* renamed from: com.baidu.mshield.x0.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4551c extends C4550b {

    /* renamed from: a */
    public static String f12652a;

    /* renamed from: b */
    public static String f12653b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.c.c$a */
    public static class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f12654a;

        /* renamed from: b */
        public final /* synthetic */ Context f12655b;

        public a(JSONObject jSONObject, Context context) {
            this.f12654a = jSONObject;
            this.f12655b = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            int i9;
            String str2;
            int i10;
            String str3;
            JSONObject jSONObject;
            String str4 = GeoFence.BUNDLE_KEY_LOCERRORCODE;
            try {
                int iOptInt = this.f12654a.optInt("1", 0);
                String strOptString = this.f12654a.optString(GeoFence.BUNDLE_KEY_LOCERRORCODE, "");
                int iOptInt2 = this.f12654a.has("7") ? this.f12654a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C4510a.m12010b("detect app encryptStr====" + C4551c.f12653b);
                String strM13689b = C4845a.m13689b(C4551c.f12653b);
                C4510a.m12010b("detect app decryptStr====" + strM13689b);
                JSONObject jSONObject2 = !TextUtils.isEmpty(strM13689b) ? new JSONObject(strM13689b) : new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str5 = "0";
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Iterator<String> it = itKeys;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                        JSONObject jSONObject4 = jSONObject2;
                        String strOptString2 = jSONObjectOptJSONObject.optString("p");
                        String str6 = strOptString;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                        JSONObject jSONObject5 = new JSONObject();
                        String str7 = strValueOf;
                        PackageInfo packageInfoM12286b = C4550b.m12286b(this.f12655b, strOptString2);
                        if (packageInfoM12286b != null) {
                            str3 = next;
                            if (iOptInt == 1) {
                                i9 = iOptInt;
                                jSONObject5.put(str5, C4522e.m12058a(new File(packageInfoM12286b.applicationInfo.sourceDir)));
                            } else {
                                i9 = iOptInt;
                            }
                            jSONObject5.put("1", "1");
                            if (C4550b.m12287c(this.f12655b, strOptString2)) {
                                jSONObject5.put(str4, "1");
                            } else {
                                jSONObject5.put(str4, str5);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    JSONObject jSONObject7 = jSONObject3;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    int i11 = iOptInt2;
                                    String next2 = itKeys2.next();
                                    String str8 = str5;
                                    String strOptString3 = jSONObjectOptJSONObject2.optString(next2);
                                    if (TextUtils.isEmpty(strOptString3)) {
                                        jSONObject3 = jSONObject7;
                                        str5 = str8;
                                        iOptInt2 = i11;
                                    } else {
                                        JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString3).exists()) {
                                            String[] strArrM11983a = C4503b.m11983a(strOptString3);
                                            stringBuffer.append(strArrM11983a[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM11983a[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM11983a[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM11983a[3]);
                                        }
                                        arrayList.add(strOptString3);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        jSONObject3 = jSONObject7;
                                        str5 = str8;
                                        iOptInt2 = i11;
                                        jSONObjectOptJSONObject2 = jSONObject8;
                                    }
                                }
                            }
                            String str9 = str5;
                            JSONObject jSONObject9 = jSONObjectOptJSONObject2;
                            int i12 = iOptInt2;
                            jSONObject = jSONObject3;
                            jSONObject5.put("3", String.valueOf(C4550b.m12284a(this.f12655b, strOptString2, arrayList)));
                            jSONObject5.put(GeoFence.BUNDLE_KEY_FENCE, jSONObject6.toString());
                            jSONObject5.put(AiChannelData.channel_writing, packageInfoM12286b.firstInstallTime);
                            jSONObject5.put("7", packageInfoM12286b.lastUpdateTime);
                            if (jSONObject9 == null || jSONObject9.length() <= 0) {
                                str2 = str9;
                                jSONObject5.put("8", str2);
                            } else {
                                jSONObject5.put("8", "1");
                                str2 = str9;
                            }
                            jSONObject5.put(AiChannelData.channel_translation, packageInfoM12286b.versionName);
                            i10 = i12;
                            if (i10 == 1) {
                                String[] strArrM12285a = C4550b.m12285a(this.f12655b, strOptString2);
                                for (int i13 = 0; i13 < strArrM12285a.length; i13++) {
                                    String str10 = strArrM12285a[i13];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str10)) {
                                        String[] strArrM11983a2 = C4503b.m11983a(str10);
                                        stringBuffer2.append(strArrM11983a2[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM11983a2[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM11983a2[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM11983a2[3]);
                                    }
                                    jSONObject5.put(String.valueOf(i13 + 10), stringBuffer2.toString());
                                }
                            }
                        } else {
                            str = str4;
                            i9 = iOptInt;
                            str2 = str5;
                            i10 = iOptInt2;
                            str3 = next;
                            jSONObject = jSONObject3;
                            jSONObject5.put("1", str2);
                        }
                        JSONObject jSONObject10 = jSONObject;
                        jSONObject10.put(str3, jSONObject5);
                        jSONObject3 = jSONObject10;
                        iOptInt2 = i10;
                        itKeys = it;
                        jSONObject2 = jSONObject4;
                        strOptString = str6;
                        strValueOf = str7;
                        str4 = str;
                        str5 = str2;
                        iOptInt = i9;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("3", jSONObject3);
                jSONObject11.put(str5, strValueOf);
                jSONObject11.put(GeoFence.BUNDLE_KEY_FENCE, strOptString);
                jSONObject11.put("8", EngineImpl.getInstance(this.f12655b).getPropertyByType("mod"));
                jSONArray.put(jSONObject11);
                C4510a.m12010b("handleNativeCollect: upArray=" + jSONArray);
                C4555d.m12323b(this.f12655b, jSONArray, "1001159");
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }
    }

    /* renamed from: a */
    public static void m12289a(Context context) {
        try {
            C4574a c4574a = new C4574a(context);
            String strM12434c = c4574a.m12434c("plc115");
            C4510a.m12010b("handleCollectRoutine: policy=" + strM12434c);
            if (TextUtils.isEmpty(strM12434c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM12434c);
            boolean z9 = true;
            if (jSONObject.optInt("1", 0) != 1) {
                z9 = false;
            }
            C4510a.m12010b("handleCollectRoutine: sw=" + z9);
            if (z9) {
                if (System.currentTimeMillis() - c4574a.m12453h() < jSONObject.optInt("3", 24) * 3600000) {
                    C4510a.m12010b("handleCollectRoutine not time");
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optJSONObject("uv4");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                    if ((jSONObjectOptJSONObject.has("7") ? jSONObjectOptJSONObject.optJSONObject("7").optInt("2", 0) : 0) == 0) {
                        f12653b = f12652a;
                    } else {
                        f12653b = jSONObjectOptJSONObject.optString("2");
                    }
                    if (TextUtils.isEmpty(f12653b)) {
                        return;
                    }
                    new Timer().schedule(new a(jSONObjectOptJSONObject, context), iOptInt * 1000);
                }
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }
}
