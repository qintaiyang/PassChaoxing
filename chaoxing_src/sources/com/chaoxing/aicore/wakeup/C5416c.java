package com.chaoxing.aicore.wakeup;

import android.util.Log;
import com.baidu.speech.EventListener;
import com.baidu.speech.asr.SpeechConstant;
import p374v6.InterfaceC7439a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.wakeup.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5416c implements EventListener {

    /* renamed from: b */
    public static final String f15736b = "WakeUpEvent";

    /* renamed from: a */
    public final InterfaceC7439a f15737a;

    @Override // com.baidu.speech.EventListener
    public void onEvent(String name, String params, byte[] data, int offset, int length) {
        Log.d(f15736b, "wakeup name:" + name + "; params:" + params);
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS.equals(name)) {
            C5415b c5415bM16966g = C5415b.m16966g(name, params);
            int iM16968b = c5415bM16966g.m16968b();
            if (c5415bM16966g.m16972f()) {
                this.f15737a.mo24919c(iM16968b, "", c5415bM16966g);
                return;
            } else {
                this.f15737a.mo24918b(c5415bM16966g.m16971e(), c5415bM16966g);
                return;
            }
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR.equals(name)) {
            C5415b c5415bM16966g2 = C5415b.m16966g(name, params);
            int iM16968b2 = c5415bM16966g2.m16968b();
            if (c5415bM16966g2.m16972f()) {
                this.f15737a.mo24919c(iM16968b2, "", c5415bM16966g2);
                return;
            }
            return;
        }
        if (SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED.equals(name)) {
            this.f15737a.onStop();
        } else if (SpeechConstant.CALLBACK_EVENT_WAKEUP_AUDIO.equals(name)) {
            this.f15737a.mo24917a(data, offset, length);
        }
    }

    public C5416c(InterfaceC7439a listener) {
        this.f15737a = listener;
    }
}
