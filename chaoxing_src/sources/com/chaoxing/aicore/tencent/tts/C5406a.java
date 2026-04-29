package com.chaoxing.aicore.tencent.tts;

import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener;
import com.tencent.cloud.stream.tts.SpeechSynthesizerResponse;
import java.nio.ByteBuffer;
import p372v4.C7430a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.tencent.tts.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5406a extends FlowingSpeechSynthesizerListener {

    /* renamed from: a */
    public final C5407b f15691a;

    /* renamed from: b */
    public String f15692b;

    public void onAudioResult(ByteBuffer buffer) {
        this.f15691a.m16922d(buffer);
    }

    public void onSynthesisCancel() {
        C7430a.m24875a(TencentFlowingTTS.f15680h, "onSynthesisCancel::sessionId=" + this.f15692b);
        TencentFlowingTTS.m16905j().m16912k(this.f15692b, TencentFlowingTTS.State.cancel);
    }

    public void onSynthesisEnd(SpeechSynthesizerResponse response) throws IllegalStateException {
        C7430a.m24875a(TencentFlowingTTS.f15680h, "onSynthesisEnd::sessionId=" + response.getSessionId());
        this.f15691a.m16921c();
        TencentFlowingTTS.m16905j().m16912k(this.f15692b, TencentFlowingTTS.State.end);
    }

    public void onSynthesisFail(SpeechSynthesizerResponse response) {
        C7430a.m24875a(TencentFlowingTTS.f15680h, "onSynthesisFail::sessionId=" + response.getSessionId() + ",code=" + response.getCode() + ",msg=" + response.getMessage());
        TencentFlowingTTS.m16905j().m16912k(response.getSessionId(), TencentFlowingTTS.State.failed);
    }

    public void onSynthesisStart(SpeechSynthesizerResponse response) throws IllegalStateException {
        C7430a.m24875a(TencentFlowingTTS.f15680h, "onSynthesisStart::sessionId=" + response.getSessionId());
        this.f15692b = response.getSessionId();
        this.f15691a.m16920b();
        TencentFlowingTTS.m16905j().m16912k(this.f15692b, TencentFlowingTTS.State.start);
    }

    public C5406a(C5407b ttsAudio) {
        this.f15691a = ttsAudio;
    }

    public void onTextResult(SpeechSynthesizerResponse response) {
    }
}
