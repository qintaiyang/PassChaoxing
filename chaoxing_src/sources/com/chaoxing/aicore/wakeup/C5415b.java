package com.chaoxing.aicore.wakeup;

import android.util.Log;
import com.baidu.speech.asr.SpeechConstant;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.wakeup.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5415b {

    /* renamed from: f */
    public static int f15729f = 0;

    /* renamed from: g */
    public static final String f15730g = "WakeUpResult";

    /* renamed from: a */
    public String f15731a;

    /* renamed from: b */
    public String f15732b;

    /* renamed from: c */
    public String f15733c;

    /* renamed from: d */
    public String f15734d;

    /* renamed from: e */
    public int f15735e;

    /* renamed from: g */
    public static C5415b m16966g(String name, String jsonStr) {
        C5415b c5415b = new C5415b();
        c5415b.m16976k(jsonStr);
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            if (!SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS.equals(name)) {
                c5415b.m16974i(jSONObject.optInt(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR));
                c5415b.m16973h(jSONObject.optString("desc"));
                return c5415b;
            }
            c5415b.m16974i(jSONObject.optInt("errorCode"));
            c5415b.m16973h(jSONObject.optString("errorDesc"));
            if (c5415b.m16972f()) {
                return c5415b;
            }
            c5415b.m16977l(jSONObject.optString("word"));
            return c5415b;
        } catch (JSONException e10) {
            Log.e(f15730g, "Json parse error" + jsonStr);
            e10.printStackTrace();
            return c5415b;
        }
    }

    /* renamed from: a */
    public String m16967a() {
        return this.f15734d;
    }

    /* renamed from: b */
    public int m16968b() {
        return this.f15735e;
    }

    /* renamed from: c */
    public String m16969c() {
        return this.f15731a;
    }

    /* renamed from: d */
    public String m16970d() {
        return this.f15732b;
    }

    /* renamed from: e */
    public String m16971e() {
        return this.f15733c;
    }

    /* renamed from: f */
    public boolean m16972f() {
        return this.f15735e != f15729f;
    }

    /* renamed from: h */
    public void m16973h(String desc) {
        this.f15734d = desc;
    }

    /* renamed from: i */
    public void m16974i(int errorCode) {
        this.f15735e = errorCode;
    }

    /* renamed from: j */
    public void m16975j(String name) {
        this.f15731a = name;
    }

    /* renamed from: k */
    public void m16976k(String origalJson) {
        this.f15732b = origalJson;
    }

    /* renamed from: l */
    public void m16977l(String word) {
        this.f15733c = word;
    }
}
