package com.chaoxing.aicore.recognize;

import android.util.Log;
import com.baidu.speech.EventListener;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicore.wakeup.C5415b;
import org.json.JSONException;
import org.json.JSONObject;
import p228h6.InterfaceC5986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.recognize.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5347b implements EventListener {

    /* renamed from: b */
    public static final String f15448b = "RegEvent";

    /* renamed from: a */
    public final InterfaceC5986a f15449a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.recognize.b$b */
    public class b {

        /* renamed from: a */
        public int f15450a;

        /* renamed from: b */
        public int f15451b;

        /* renamed from: c */
        public String f15452c;

        public b() {
            this.f15450a = -1;
            this.f15451b = -1;
        }
    }

    /* renamed from: a */
    public final b m16436a(String jsonStr) {
        b bVar = new b();
        bVar.f15452c = jsonStr;
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            bVar.f15450a = jSONObject.getInt("volume-percent");
            bVar.f15451b = jSONObject.getInt("volume");
            return bVar;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return bVar;
        }
    }

    @Override // com.baidu.speech.EventListener
    public void onEvent(String name, String params, byte[] data, int offset, int length) {
        Log.i("RegEvent", "name:" + name + "; params:" + params);
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_LOADED)) {
            this.f15449a.mo20155j();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_UNLOADED)) {
            this.f15449a.mo20160o();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_READY)) {
            this.f15449a.mo20163r();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_BEGIN)) {
            this.f15449a.mo20157l();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_END)) {
            this.f15449a.mo20158m();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL)) {
            C5348c c5348cM16442n = C5348c.m16442n(params);
            String[] strArrM16449g = c5348cM16442n.m16449g();
            if (c5348cM16442n.m16453k()) {
                this.f15449a.mo20159n(strArrM16449g, c5348cM16442n);
                return;
            } else if (c5348cM16442n.m16455m()) {
                this.f15449a.mo20153h(strArrM16449g, c5348cM16442n);
                return;
            } else {
                if (c5348cM16442n.m16454l()) {
                    this.f15449a.mo20161p(new String(data, offset, length));
                    return;
                }
                return;
            }
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_FINISH)) {
            C5348c c5348cM16442n2 = C5348c.m16442n(params);
            if (!c5348cM16442n2.m16452j()) {
                this.f15449a.mo20152g(c5348cM16442n2);
                return;
            }
            int iM16445c = c5348cM16442n2.m16445c();
            int iM16451i = c5348cM16442n2.m16451i();
            Log.e("RegEvent", "asr error:" + params);
            this.f15449a.mo20162q(iM16445c, iM16451i, c5348cM16442n2.m16444b(), c5348cM16442n2);
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH)) {
            this.f15449a.mo20147b();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_EXIT)) {
            this.f15449a.mo20151f();
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_VOLUME)) {
            b bVarM16436a = m16436a(params);
            this.f15449a.mo20149d(bVarM16436a.f15450a, bVarM16436a.f15451b);
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_AUDIO)) {
            if (data.length != length) {
                Log.e("RegEvent", "internal error: asr.audio callback data length is not equal to length param");
            }
            this.f15449a.mo20146a(data, offset, length);
            return;
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS.equals(name)) {
            C5415b c5415bM16966g = C5415b.m16966g(name, params);
            int iM16968b = c5415bM16966g.m16968b();
            if (c5415bM16966g.m16972f()) {
                this.f15449a.mo20154i(iM16968b, "", c5415bM16966g);
                return;
            } else {
                this.f15449a.mo20150e(c5415bM16966g.m16971e(), c5415bM16966g);
                return;
            }
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR.equals(name)) {
            C5415b c5415bM16966g2 = C5415b.m16966g(name, params);
            int iM16968b2 = c5415bM16966g2.m16968b();
            if (c5415bM16966g2.m16972f()) {
                this.f15449a.mo20154i(iM16968b2, "", c5415bM16966g2);
            }
            this.f15449a.mo20164s();
            return;
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED.equals(name)) {
            return;
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_AUDIO.equals(name)) {
            this.f15449a.mo20148c(data, offset, length);
        } else if (SpeechConstant.CALLBACK_EVENT_ASR_ERROR.equals(name)) {
            C5348c c5348cM16442n3 = C5348c.m16442n(params);
            this.f15449a.mo20156k(c5348cM16442n3.m16445c(), "", c5348cM16442n3);
        }
    }

    public C5347b(InterfaceC5986a listener) {
        this.f15449a = listener;
    }
}
