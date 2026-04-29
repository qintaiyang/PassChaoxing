package com.chaoxing.aicore.wakeup;

import android.util.Log;
import com.baidu.speech.EventListener;
import com.baidu.speech.asr.SpeechConstant;
import p1010v6.InterfaceC40661a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.wakeup.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5942c implements EventListener {

    /* renamed from: b */
    public static final String f17463b = "WakeUpEvent";

    /* renamed from: a */
    public final InterfaceC40661a f17464a;

    @Override // com.baidu.speech.EventListener
    public void onEvent(String name, String params, byte[] data, int offset, int length) {
        Log.d(f17463b, "wakeup name:" + name + "; params:" + params);
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS.equals(name)) {
            C5941b c5941bM20225g = C5941b.m20225g(name, params);
            int iM20227b = c5941bM20225g.m20227b();
            if (c5941bM20225g.m20231f()) {
                this.f17464a.mo165531c(iM20227b, "", c5941bM20225g);
                return;
            } else {
                this.f17464a.mo165530b(c5941bM20225g.m20230e(), c5941bM20225g);
                return;
            }
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR.equals(name)) {
            C5941b c5941bM20225g2 = C5941b.m20225g(name, params);
            int iM20227b2 = c5941bM20225g2.m20227b();
            if (c5941bM20225g2.m20231f()) {
                this.f17464a.mo165531c(iM20227b2, "", c5941bM20225g2);
                return;
            }
            return;
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED.equals(name)) {
            this.f17464a.onStop();
        } else if (SpeechConstant.CALLBACK_EVENT_WAKEUP_AUDIO.equals(name)) {
            this.f17464a.mo165529a(data, offset, length);
        }
    }

    public C5942c(InterfaceC40661a listener) {
        this.f17464a = listener;
    }
}
