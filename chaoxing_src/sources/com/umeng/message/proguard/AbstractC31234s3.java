package com.umeng.message.proguard;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.fanzhou.document.SpeechInfo;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31234s3 {
    /* renamed from: a */
    public static void m126816a(Application application) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        boolean z11 = false;
        String strImprintProperty = null;
        try {
            AbstractC31244t2.m126823a(application);
            strImprintProperty = UMEnvelopeBuild.imprintProperty(AbstractC31236s5.m126817a(), "autoad", null);
            if (!TextUtils.isEmpty(strImprintProperty)) {
                strImprintProperty = new String(C30997a5.m126642a(strImprintProperty));
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AutoLoad"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
        if (TextUtils.isEmpty(strImprintProperty)) {
            AbstractC31238s7.f120234a.getClass();
            C31240s9.m126819b(C31118h8.m126746b().f119942a.m126820a("auto"), String.valueOf(false));
            return;
        }
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("AutoLoad"), AbstractC31242t0.m126822a("cfg: ", strImprintProperty));
        if (!TextUtils.equals(C31240s9.m126818a(C31118h8.m126746b().f119942a.m126820a(C30869a.f118761l), ""), strImprintProperty)) {
            C31094f6.m126724b().m126725a();
        }
        C31240s9.m126819b(C31118h8.m126746b().f119942a.m126820a(C30869a.f118761l), String.valueOf(strImprintProperty));
        try {
            JSONObject jSONObject = new JSONObject(strImprintProperty);
            String strValueOf = String.valueOf(AbstractC31135j3.m126757a(EnumC31232s1.f120226a));
            if (jSONObject.has(strValueOf) && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject(strValueOf)) != null) {
                String strOptString = jSONObjectOptJSONObject3.optString(SpeechInfo.SCORE);
                if (!TextUtils.isEmpty(strOptString)) {
                    C31092f4 c31092f4 = new C31092f4();
                    c31092f4.f119897a = strOptString;
                    C31239s8 c31239s8 = AbstractC31238s7.f120234a;
                    c31239s8.f120236b = c31092f4;
                    if (!c31239s8.f120238d) {
                        c31239s8.f120238d = true;
                        C31063c8.f119840g.m126696b().f119839a.add(C31070d4.f119853b);
                    }
                    z11 = true;
                }
            }
            String strValueOf2 = String.valueOf(AbstractC31135j3.m126757a(EnumC31232s1.f120227b));
            if (jSONObject.has(strValueOf2) && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject(strValueOf2)) != null) {
                String strOptString2 = jSONObjectOptJSONObject2.optString(SpeechInfo.SCORE);
                if (!TextUtils.isEmpty(strOptString2)) {
                    C31092f4 c31092f42 = new C31092f4();
                    c31092f42.f119897a = strOptString2;
                    C31239s8 c31239s82 = AbstractC31238s7.f120234a;
                    c31239s82.f120235a = c31092f42;
                    if (!c31239s82.f120238d) {
                        c31239s82.f120238d = true;
                        C31063c8.f119840g.m126696b().f119839a.add(C31070d4.f119853b);
                    }
                    z11 = true;
                }
            }
            String strValueOf3 = String.valueOf(AbstractC31135j3.m126757a(EnumC31232s1.f120228c));
            if (jSONObject.has(strValueOf3) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(strValueOf3)) != null) {
                String strOptString3 = jSONObjectOptJSONObject.optString(SpeechInfo.SCORE);
                if (!TextUtils.isEmpty(strOptString3)) {
                    C31092f4 c31092f43 = new C31092f4();
                    c31092f43.f119897a = strOptString3;
                    C31239s8 c31239s83 = AbstractC31238s7.f120234a;
                    c31239s83.f120237c = c31092f43;
                    if (!c31239s83.f120238d) {
                        c31239s83.f120238d = true;
                        C31063c8.f119840g.m126696b().f119839a.add(C31070d4.f119853b);
                    }
                    z11 = true;
                }
            }
            if (z11) {
                AbstractC31238s7.f120234a.getClass();
                C31240s9.m126819b(C31118h8.m126746b().f119942a.m126820a("auto"), String.valueOf(true));
            }
        } catch (Throwable unused) {
        }
    }
}
