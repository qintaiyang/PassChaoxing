package com.chaoxing.aicore.recognize;

import android.util.Log;
import com.baidu.speech.EventListener;
import com.chaoxing.aicore.wakeup.C5941b;
import com.iflytek.cloud.SpeechConstant;
import org.json.JSONException;
import org.json.JSONObject;
import p616h6.InterfaceC33555a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.recognize.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5873b implements EventListener {

    /* renamed from: b */
    public static final String f17175b = "RegEvent";

    /* renamed from: a */
    public final InterfaceC33555a f17176a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.recognize.b$b */
    public class b {

        /* renamed from: a */
        public int f17177a;

        /* renamed from: b */
        public int f17178b;

        /* renamed from: c */
        public String f17179c;

        public b() {
            this.f17177a = -1;
            this.f17178b = -1;
        }
    }

    /* renamed from: a */
    public final b m19696a(String jsonStr) {
        b bVar = new b();
        bVar.f17179c = jsonStr;
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            bVar.f17177a = jSONObject.getInt("volume-percent");
            bVar.f17178b = jSONObject.getInt(SpeechConstant.VOLUME);
            return bVar;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return bVar;
        }
    }

    @Override // com.baidu.speech.EventListener
    public void onEvent(String name, String params, byte[] data, int offset, int length) {
        Log.i("RegEvent", "name:" + name + "; params:" + params);
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_LOADED)) {
            this.f17176a.mo135823j();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_UNLOADED)) {
            this.f17176a.mo135828o();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_READY)) {
            this.f17176a.mo135831r();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_BEGIN)) {
            this.f17176a.mo135825l();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_END)) {
            this.f17176a.mo135826m();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL)) {
            C5874c c5874cM19702n = C5874c.m19702n(params);
            String[] strArrM19709g = c5874cM19702n.m19709g();
            if (c5874cM19702n.m19713k()) {
                this.f17176a.mo135827n(strArrM19709g, c5874cM19702n);
                return;
            } else if (c5874cM19702n.m19715m()) {
                this.f17176a.mo135821h(strArrM19709g, c5874cM19702n);
                return;
            } else {
                if (c5874cM19702n.m19714l()) {
                    this.f17176a.mo135829p(new String(data, offset, length));
                    return;
                }
                return;
            }
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_FINISH)) {
            C5874c c5874cM19702n2 = C5874c.m19702n(params);
            if (!c5874cM19702n2.m19712j()) {
                this.f17176a.mo135820g(c5874cM19702n2);
                return;
            }
            int iM19705c = c5874cM19702n2.m19705c();
            int iM19711i = c5874cM19702n2.m19711i();
            Log.e("RegEvent", "asr error:" + params);
            this.f17176a.mo135830q(iM19705c, iM19711i, c5874cM19702n2.m19704b(), c5874cM19702n2);
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH)) {
            this.f17176a.mo135815b();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_EXIT)) {
            this.f17176a.mo135819f();
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_VOLUME)) {
            b bVarM19696a = m19696a(params);
            this.f17176a.mo135817d(bVarM19696a.f17177a, bVarM19696a.f17178b);
            return;
        }
        if (name.equals(com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_AUDIO)) {
            if (data.length != length) {
                Log.e("RegEvent", "internal error: asr.audio callback data length is not equal to length param");
            }
            this.f17176a.mo135814a(data, offset, length);
            return;
        }
        if (com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS.equals(name)) {
            C5941b c5941bM20225g = C5941b.m20225g(name, params);
            int iM20227b = c5941bM20225g.m20227b();
            if (c5941bM20225g.m20231f()) {
                this.f17176a.mo135822i(iM20227b, "", c5941bM20225g);
                return;
            } else {
                this.f17176a.mo135818e(c5941bM20225g.m20230e(), c5941bM20225g);
                return;
            }
        }
        if (com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR.equals(name)) {
            C5941b c5941bM20225g2 = C5941b.m20225g(name, params);
            int iM20227b2 = c5941bM20225g2.m20227b();
            if (c5941bM20225g2.m20231f()) {
                this.f17176a.mo135822i(iM20227b2, "", c5941bM20225g2);
            }
            this.f17176a.mo135832s();
            return;
        }
        if (com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED.equals(name)) {
            return;
        }
        if (com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_WAKEUP_AUDIO.equals(name)) {
            this.f17176a.mo135816c(data, offset, length);
        } else if (com.baidu.speech.asr.SpeechConstant.CALLBACK_EVENT_ASR_ERROR.equals(name)) {
            C5874c c5874cM19702n3 = C5874c.m19702n(params);
            this.f17176a.mo135824k(c5874cM19702n3.m19705c(), "", c5874cM19702n3);
        }
    }

    public C5873b(InterfaceC33555a listener) {
        this.f17176a = listener;
    }
}
