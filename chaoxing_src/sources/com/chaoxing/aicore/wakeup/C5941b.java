package com.chaoxing.aicore.wakeup;

import android.util.Log;
import com.baidu.speech.asr.SpeechConstant;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.wakeup.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5941b {

    /* renamed from: f */
    public static int f17456f = 0;

    /* renamed from: g */
    public static final String f17457g = "WakeUpResult";

    /* renamed from: a */
    public String f17458a;

    /* renamed from: b */
    public String f17459b;

    /* renamed from: c */
    public String f17460c;

    /* renamed from: d */
    public String f17461d;

    /* renamed from: e */
    public int f17462e;

    /* renamed from: g */
    public static C5941b m20225g(String name, String jsonStr) {
        C5941b c5941b = new C5941b();
        c5941b.m20235k(jsonStr);
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if (!SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS.equals(name)) {
                c5941b.m20233i(jSONObject.optInt("error"));
                c5941b.m20232h(jSONObject.optString(SocialConstants.PARAM_APP_DESC));
                return c5941b;
            }
            c5941b.m20233i(jSONObject.optInt(Constants.KEY_ERROR_CODE));
            c5941b.m20232h(jSONObject.optString("errorDesc"));
            if (c5941b.m20231f()) {
                return c5941b;
            }
            c5941b.m20236l(jSONObject.optString("word"));
            return c5941b;
        } catch (JSONException e11) {
            Log.e(f17457g, "Json parse error" + jsonStr);
            e11.printStackTrace();
            return c5941b;
        }
    }

    /* renamed from: a */
    public String m20226a() {
        return this.f17461d;
    }

    /* renamed from: b */
    public int m20227b() {
        return this.f17462e;
    }

    /* renamed from: c */
    public String m20228c() {
        return this.f17458a;
    }

    /* renamed from: d */
    public String m20229d() {
        return this.f17459b;
    }

    /* renamed from: e */
    public String m20230e() {
        return this.f17460c;
    }

    /* renamed from: f */
    public boolean m20231f() {
        return this.f17462e != f17456f;
    }

    /* renamed from: h */
    public void m20232h(String desc) {
        this.f17461d = desc;
    }

    /* renamed from: i */
    public void m20233i(int errorCode) {
        this.f17462e = errorCode;
    }

    /* renamed from: j */
    public void m20234j(String name) {
        this.f17458a = name;
    }

    /* renamed from: k */
    public void m20235k(String origalJson) {
        this.f17459b = origalJson;
    }

    /* renamed from: l */
    public void m20236l(String word) {
        this.f17460c = word;
    }
}
