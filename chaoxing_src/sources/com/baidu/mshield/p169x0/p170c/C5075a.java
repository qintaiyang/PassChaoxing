package com.baidu.mshield.p169x0.p170c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p156a.C5029b;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.xclient.gdid.C5371a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5075a extends C5076b {

    /* renamed from: a */
    public static String f14375a = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.c.a$a */
    public static class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f14376a;

        /* renamed from: b */
        public final /* synthetic */ Context f14377b;

        /* renamed from: c */
        public final /* synthetic */ C5100a f14378c;

        public a(JSONObject jSONObject, Context context, C5100a c5100a) {
            this.f14376a = jSONObject;
            this.f14377b = context;
            this.f14378c = c5100a;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            int i11;
            String str2;
            String str3;
            int i12;
            String str4 = "4";
            try {
                int iOptInt = this.f14376a.optInt("1", 0);
                String strOptString = this.f14376a.optString("4", "");
                String strOptString2 = this.f14376a.optString("5", "");
                String strOptString3 = this.f14376a.optString("6", "");
                int iOptInt2 = this.f14376a.has("7") ? this.f14376a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C5036a.m15291b("detect app encryptStr====" + C5075a.f14375a);
                String strM16970b = C5371a.m16970b(C5075a.f14375a);
                C5036a.m15291b("detect app decryptStr====" + strM16970b);
                JSONObject jSONObject = !TextUtils.isEmpty(strM16970b) ? new JSONObject(strM16970b) : new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                String str5 = "8";
                String str6 = "0";
                if (jSONObject.length() > 0) {
                    Iterator itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str7 = strOptString2;
                        String str8 = (String) itKeys.next();
                        String str9 = strOptString;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str8);
                        JSONObject jSONObject3 = jSONObject;
                        String strOptString4 = jSONObjectOptJSONObject.optString("p");
                        String str10 = strValueOf;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(C39598f.f143720f);
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = jSONObject2;
                        PackageInfo packageInfoM15567b = C5076b.m15567b(this.f14377b, strOptString4);
                        if (packageInfoM15567b != null) {
                            str2 = str8;
                            if (iOptInt == 1) {
                                i11 = iOptInt;
                                jSONObject4.put(str6, C5048e.m15339a(new File(packageInfoM15567b.applicationInfo.sourceDir)));
                            } else {
                                i11 = iOptInt;
                            }
                            jSONObject4.put("1", "1");
                            if (C5076b.m15568c(this.f14377b, strOptString4)) {
                                jSONObject4.put(str4, "1");
                            } else {
                                jSONObject4.put(str4, str6);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    int i13 = iOptInt2;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    String str11 = str6;
                                    String str12 = (String) itKeys2.next();
                                    String str13 = str5;
                                    String strOptString5 = jSONObjectOptJSONObject2.optString(str12);
                                    if (TextUtils.isEmpty(strOptString5)) {
                                        iOptInt2 = i13;
                                        str5 = str13;
                                        str6 = str11;
                                    } else {
                                        JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString5).exists()) {
                                            String[] strArrM15264a = C5029b.m15264a(strOptString5);
                                            stringBuffer.append(strArrM15264a[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM15264a[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM15264a[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM15264a[3]);
                                        }
                                        arrayList.add(strOptString5);
                                        jSONObject6.put(str12, stringBuffer.toString());
                                        iOptInt2 = i13;
                                        str5 = str13;
                                        str6 = str11;
                                        jSONObjectOptJSONObject2 = jSONObject7;
                                    }
                                }
                            }
                            String str14 = str5;
                            JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                            String str15 = str6;
                            int i14 = iOptInt2;
                            jSONObject4.put("3", String.valueOf(C5076b.m15565a(this.f14377b, strOptString4, arrayList)));
                            jSONObject4.put("5", jSONObject6.toString());
                            jSONObject4.put("6", packageInfoM15567b.firstInstallTime);
                            jSONObject4.put("7", packageInfoM15567b.lastUpdateTime);
                            if (jSONObject8 == null || jSONObject8.length() <= 0) {
                                str5 = str14;
                                str3 = str15;
                                jSONObject4.put(str5, str3);
                            } else {
                                str5 = str14;
                                jSONObject4.put(str5, "1");
                                str3 = str15;
                            }
                            jSONObject4.put("9", packageInfoM15567b.versionName);
                            i12 = i14;
                            if (i12 == 1) {
                                String[] strArrM15566a = C5076b.m15566a(this.f14377b, strOptString4);
                                for (int i15 = 0; i15 < strArrM15566a.length; i15++) {
                                    String str16 = strArrM15566a[i15];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str16)) {
                                        String[] strArrM15264a2 = C5029b.m15264a(str16);
                                        stringBuffer2.append(strArrM15264a2[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM15264a2[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM15264a2[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM15264a2[3]);
                                    }
                                    jSONObject4.put(String.valueOf(i15 + 10), stringBuffer2.toString());
                                }
                            }
                        } else {
                            str = str4;
                            i11 = iOptInt;
                            str2 = str8;
                            str3 = str6;
                            i12 = iOptInt2;
                            jSONObject4.put("1", str3);
                        }
                        jSONObject5.put(str2, jSONObject4);
                        str6 = str3;
                        iOptInt2 = i12;
                        strOptString = str9;
                        strOptString2 = str7;
                        jSONObject = jSONObject3;
                        strValueOf = str10;
                        iOptInt = i11;
                        jSONObject2 = jSONObject5;
                        str4 = str;
                    }
                }
                String str17 = strOptString;
                String str18 = strOptString2;
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("3", jSONObject2);
                jSONObject9.put(str6, strValueOf);
                jSONObject9.put("5", str17);
                jSONObject9.put("6", str18);
                jSONObject9.put("7", strOptString3);
                jSONObject9.put(str5, EngineImpl.getInstance(this.f14377b).getPropertyByType("mod"));
                jSONArray.put(jSONObject9);
                C5036a.m15291b("handleNativeCollect: upArray=" + jSONArray);
                C5081d.m15604b(this.f14377b, jSONArray, "1001159");
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(str17);
                stringBuffer3.append("_");
                stringBuffer3.append(str18);
                stringBuffer3.append("_");
                stringBuffer3.append(strOptString3);
                this.f14378c.m15730f(stringBuffer3.toString());
                C5075a.f14375a = "";
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }
    }

    /* renamed from: a */
    public static void m15564a(Context context) {
        JSONObject jSONObjectOptJSONObject;
        try {
            C5100a c5100a = new C5100a(context);
            String strM15715c = c5100a.m15715c("plc114");
            C5036a.m15291b("handleNativeCollect: policy=" + strM15715c);
            if (TextUtils.isEmpty(strM15715c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM15715c);
            boolean z11 = jSONObject.optInt("1", 0) == 1;
            C5036a.m15291b("handleNativeCollect: sw=" + z11);
            if (z11 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv6")) != null) {
                C5036a.m15291b("detect app encrypt===" + f14375a);
                int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                if (TextUtils.isEmpty(f14375a)) {
                    return;
                }
                new Timer().schedule(new a(jSONObjectOptJSONObject, context, c5100a), iOptInt * 1000);
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }
}
