package com.chaoxing.aicore.recognize;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.recognize.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5348c {

    /* renamed from: j */
    public static final int f15454j = 0;

    /* renamed from: a */
    public String f15455a;

    /* renamed from: b */
    public String[] f15456b;

    /* renamed from: c */
    public String f15457c;

    /* renamed from: d */
    public String f15458d;

    /* renamed from: e */
    public String f15459e;

    /* renamed from: f */
    public String f15460f;

    /* renamed from: g */
    public String f15461g;

    /* renamed from: h */
    public int f15462h = -1;

    /* renamed from: i */
    public int f15463i = -1;

    /* renamed from: n */
    public static C5348c m16442n(String jsonStr) {
        C5348c c5348c = new C5348c();
        c5348c.m16459r(jsonStr);
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            int iOptInt = jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            int iOptInt2 = jSONObject.optInt("sub_error");
            c5348c.m16458q(iOptInt);
            c5348c.m16457p(jSONObject.optString("desc"));
            c5348c.m16461t(jSONObject.optString("result_type"));
            c5348c.m16456o(jSONObject.optString("best_result"));
            c5348c.m16464w(iOptInt2);
            if (iOptInt == 0) {
                c5348c.m16460s(jSONObject.getString("origin_result"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results_recognition");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    String[] strArr = new String[length];
                    for (int i9 = 0; i9 < length; i9++) {
                        strArr[i9] = jSONArrayOptJSONArray.getString(i9);
                    }
                    c5348c.m16462u(strArr);
                }
            }
            return c5348c;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return c5348c;
        }
    }

    /* renamed from: a */
    public String m16443a() {
        return this.f15461g;
    }

    /* renamed from: b */
    public String m16444b() {
        return this.f15459e;
    }

    /* renamed from: c */
    public int m16445c() {
        return this.f15462h;
    }

    /* renamed from: d */
    public String m16446d() {
        return this.f15455a;
    }

    /* renamed from: e */
    public String m16447e() {
        return this.f15457c;
    }

    /* renamed from: f */
    public String m16448f() {
        return this.f15460f;
    }

    /* renamed from: g */
    public String[] m16449g() {
        return this.f15456b;
    }

    /* renamed from: h */
    public String m16450h() {
        return this.f15458d;
    }

    /* renamed from: i */
    public int m16451i() {
        return this.f15463i;
    }

    /* renamed from: j */
    public boolean m16452j() {
        return this.f15462h != 0;
    }

    /* renamed from: k */
    public boolean m16453k() {
        return "final_result".equals(this.f15460f);
    }

    /* renamed from: l */
    public boolean m16454l() {
        return "nlu_result".equals(this.f15460f);
    }

    /* renamed from: m */
    public boolean m16455m() {
        return "partial_result".equals(this.f15460f);
    }

    /* renamed from: o */
    public void m16456o(String best_result) {
        this.f15461g = best_result;
    }

    /* renamed from: p */
    public void m16457p(String desc) {
        this.f15459e = desc;
    }

    /* renamed from: q */
    public void m16458q(int error) {
        this.f15462h = error;
    }

    /* renamed from: r */
    public void m16459r(String origalJson) {
        this.f15455a = origalJson;
    }

    /* renamed from: s */
    public void m16460s(String origalResult) {
        this.f15457c = origalResult;
    }

    /* renamed from: t */
    public void m16461t(String resultType) {
        this.f15460f = resultType;
    }

    /* renamed from: u */
    public void m16462u(String[] resultsRecognition) {
        this.f15456b = resultsRecognition;
    }

    /* renamed from: v */
    public void m16463v(String sn) {
        this.f15458d = sn;
    }

    /* renamed from: w */
    public void m16464w(int subError) {
        this.f15463i = subError;
    }
}
