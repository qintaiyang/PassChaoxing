package com.chaoxing.aicore.recognize;

import com.iflytek.cloud.SpeechConstant;
import com.tencent.open.SocialConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.recognize.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5874c {

    /* renamed from: j */
    public static final int f17181j = 0;

    /* renamed from: a */
    public String f17182a;

    /* renamed from: b */
    public String[] f17183b;

    /* renamed from: c */
    public String f17184c;

    /* renamed from: d */
    public String f17185d;

    /* renamed from: e */
    public String f17186e;

    /* renamed from: f */
    public String f17187f;

    /* renamed from: g */
    public String f17188g;

    /* renamed from: h */
    public int f17189h = -1;

    /* renamed from: i */
    public int f17190i = -1;

    /* renamed from: n */
    public static C5874c m19702n(String jsonStr) {
        C5874c c5874c = new C5874c();
        c5874c.m19719r(jsonStr);
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            int iOptInt = jSONObject.optInt("error");
            int iOptInt2 = jSONObject.optInt("sub_error");
            c5874c.m19718q(iOptInt);
            c5874c.m19717p(jSONObject.optString(SocialConstants.PARAM_APP_DESC));
            c5874c.m19721t(jSONObject.optString(SpeechConstant.RESULT_TYPE));
            c5874c.m19716o(jSONObject.optString("best_result"));
            c5874c.m19724w(iOptInt2);
            if (iOptInt == 0) {
                c5874c.m19720s(jSONObject.getString("origin_result"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results_recognition");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    String[] strArr = new String[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        strArr[i11] = jSONArrayOptJSONArray.getString(i11);
                    }
                    c5874c.m19722u(strArr);
                }
            }
            return c5874c;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return c5874c;
        }
    }

    /* renamed from: a */
    public String m19703a() {
        return this.f17188g;
    }

    /* renamed from: b */
    public String m19704b() {
        return this.f17186e;
    }

    /* renamed from: c */
    public int m19705c() {
        return this.f17189h;
    }

    /* renamed from: d */
    public String m19706d() {
        return this.f17182a;
    }

    /* renamed from: e */
    public String m19707e() {
        return this.f17184c;
    }

    /* renamed from: f */
    public String m19708f() {
        return this.f17187f;
    }

    /* renamed from: g */
    public String[] m19709g() {
        return this.f17183b;
    }

    /* renamed from: h */
    public String m19710h() {
        return this.f17185d;
    }

    /* renamed from: i */
    public int m19711i() {
        return this.f17190i;
    }

    /* renamed from: j */
    public boolean m19712j() {
        return this.f17189h != 0;
    }

    /* renamed from: k */
    public boolean m19713k() {
        return "final_result".equals(this.f17187f);
    }

    /* renamed from: l */
    public boolean m19714l() {
        return "nlu_result".equals(this.f17187f);
    }

    /* renamed from: m */
    public boolean m19715m() {
        return "partial_result".equals(this.f17187f);
    }

    /* renamed from: o */
    public void m19716o(String best_result) {
        this.f17188g = best_result;
    }

    /* renamed from: p */
    public void m19717p(String desc) {
        this.f17186e = desc;
    }

    /* renamed from: q */
    public void m19718q(int error) {
        this.f17189h = error;
    }

    /* renamed from: r */
    public void m19719r(String origalJson) {
        this.f17182a = origalJson;
    }

    /* renamed from: s */
    public void m19720s(String origalResult) {
        this.f17184c = origalResult;
    }

    /* renamed from: t */
    public void m19721t(String resultType) {
        this.f17187f = resultType;
    }

    /* renamed from: u */
    public void m19722u(String[] resultsRecognition) {
        this.f17183b = resultsRecognition;
    }

    /* renamed from: v */
    public void m19723v(String sn2) {
        this.f17185d = sn2;
    }

    /* renamed from: w */
    public void m19724w(int subError) {
        this.f17190i = subError;
    }
}
