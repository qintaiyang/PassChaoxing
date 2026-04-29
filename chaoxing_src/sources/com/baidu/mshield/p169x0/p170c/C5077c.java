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
/* renamed from: com.baidu.mshield.x0.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5077c extends C5076b {

    /* renamed from: a */
    public static String f14379a;

    /* renamed from: b */
    public static String f14380b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.c.c$a */
    public static class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f14381a;

        /* renamed from: b */
        public final /* synthetic */ Context f14382b;

        public a(JSONObject jSONObject, Context context) {
            this.f14381a = jSONObject;
            this.f14382b = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            int i11;
            String str2;
            int i12;
            String str3;
            JSONObject jSONObject;
            String str4 = "4";
            try {
                int iOptInt = this.f14381a.optInt("1", 0);
                String strOptString = this.f14381a.optString("4", "");
                int iOptInt2 = this.f14381a.has("7") ? this.f14381a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C5036a.m15291b("detect app encryptStr====" + C5077c.f14380b);
                String strM16970b = C5371a.m16970b(C5077c.f14380b);
                C5036a.m15291b("detect app decryptStr====" + strM16970b);
                JSONObject jSONObject2 = !TextUtils.isEmpty(strM16970b) ? new JSONObject(strM16970b) : new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str5 = "0";
                if (jSONObject2.length() > 0) {
                    Iterator itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String str6 = (String) itKeys.next();
                        Iterator it = itKeys;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(str6);
                        JSONObject jSONObject4 = jSONObject2;
                        String strOptString2 = jSONObjectOptJSONObject.optString("p");
                        String str7 = strOptString;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(C39598f.f143720f);
                        JSONObject jSONObject5 = new JSONObject();
                        String str8 = strValueOf;
                        PackageInfo packageInfoM15567b = C5076b.m15567b(this.f14382b, strOptString2);
                        if (packageInfoM15567b != null) {
                            str3 = str6;
                            if (iOptInt == 1) {
                                i11 = iOptInt;
                                jSONObject5.put(str5, C5048e.m15339a(new File(packageInfoM15567b.applicationInfo.sourceDir)));
                            } else {
                                i11 = iOptInt;
                            }
                            jSONObject5.put("1", "1");
                            if (C5076b.m15568c(this.f14382b, strOptString2)) {
                                jSONObject5.put(str4, "1");
                            } else {
                                jSONObject5.put(str4, str5);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    JSONObject jSONObject7 = jSONObject3;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    int i13 = iOptInt2;
                                    String str9 = (String) itKeys2.next();
                                    String str10 = str5;
                                    String strOptString3 = jSONObjectOptJSONObject2.optString(str9);
                                    if (TextUtils.isEmpty(strOptString3)) {
                                        jSONObject3 = jSONObject7;
                                        str5 = str10;
                                        iOptInt2 = i13;
                                    } else {
                                        JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString3).exists()) {
                                            String[] strArrM15264a = C5029b.m15264a(strOptString3);
                                            stringBuffer.append(strArrM15264a[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM15264a[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM15264a[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM15264a[3]);
                                        }
                                        arrayList.add(strOptString3);
                                        jSONObject6.put(str9, stringBuffer.toString());
                                        jSONObject3 = jSONObject7;
                                        str5 = str10;
                                        iOptInt2 = i13;
                                        jSONObjectOptJSONObject2 = jSONObject8;
                                    }
                                }
                            }
                            String str11 = str5;
                            JSONObject jSONObject9 = jSONObjectOptJSONObject2;
                            int i14 = iOptInt2;
                            jSONObject = jSONObject3;
                            jSONObject5.put("3", String.valueOf(C5076b.m15565a(this.f14382b, strOptString2, arrayList)));
                            jSONObject5.put("5", jSONObject6.toString());
                            jSONObject5.put("6", packageInfoM15567b.firstInstallTime);
                            jSONObject5.put("7", packageInfoM15567b.lastUpdateTime);
                            if (jSONObject9 == null || jSONObject9.length() <= 0) {
                                str2 = str11;
                                jSONObject5.put("8", str2);
                            } else {
                                jSONObject5.put("8", "1");
                                str2 = str11;
                            }
                            jSONObject5.put("9", packageInfoM15567b.versionName);
                            i12 = i14;
                            if (i12 == 1) {
                                String[] strArrM15566a = C5076b.m15566a(this.f14382b, strOptString2);
                                for (int i15 = 0; i15 < strArrM15566a.length; i15++) {
                                    String str12 = strArrM15566a[i15];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str12)) {
                                        String[] strArrM15264a2 = C5029b.m15264a(str12);
                                        stringBuffer2.append(strArrM15264a2[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM15264a2[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM15264a2[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM15264a2[3]);
                                    }
                                    jSONObject5.put(String.valueOf(i15 + 10), stringBuffer2.toString());
                                }
                            }
                        } else {
                            str = str4;
                            i11 = iOptInt;
                            str2 = str5;
                            i12 = iOptInt2;
                            str3 = str6;
                            jSONObject = jSONObject3;
                            jSONObject5.put("1", str2);
                        }
                        JSONObject jSONObject10 = jSONObject;
                        jSONObject10.put(str3, jSONObject5);
                        jSONObject3 = jSONObject10;
                        iOptInt2 = i12;
                        itKeys = it;
                        jSONObject2 = jSONObject4;
                        strOptString = str7;
                        strValueOf = str8;
                        str4 = str;
                        str5 = str2;
                        iOptInt = i11;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("3", jSONObject3);
                jSONObject11.put(str5, strValueOf);
                jSONObject11.put("5", strOptString);
                jSONObject11.put("8", EngineImpl.getInstance(this.f14382b).getPropertyByType("mod"));
                jSONArray.put(jSONObject11);
                C5036a.m15291b("handleNativeCollect: upArray=" + jSONArray);
                C5081d.m15604b(this.f14382b, jSONArray, "1001159");
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }
    }

    /* renamed from: a */
    public static void m15570a(Context context) {
        try {
            C5100a c5100a = new C5100a(context);
            String strM15715c = c5100a.m15715c("plc115");
            C5036a.m15291b("handleCollectRoutine: policy=" + strM15715c);
            if (TextUtils.isEmpty(strM15715c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM15715c);
            boolean z11 = true;
            if (jSONObject.optInt("1", 0) != 1) {
                z11 = false;
            }
            C5036a.m15291b("handleCollectRoutine: sw=" + z11);
            if (z11) {
                if (System.currentTimeMillis() - c5100a.m15734h() < jSONObject.optInt("3", 24) * 3600000) {
                    C5036a.m15291b("handleCollectRoutine not time");
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv4");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                    if ((jSONObjectOptJSONObject.has("7") ? jSONObjectOptJSONObject.optJSONObject("7").optInt("2", 0) : 0) == 0) {
                        f14380b = f14379a;
                    } else {
                        f14380b = jSONObjectOptJSONObject.optString("2");
                    }
                    if (TextUtils.isEmpty(f14380b)) {
                        return;
                    }
                    new Timer().schedule(new a(jSONObjectOptJSONObject, context), iOptInt * 1000);
                }
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }
}
