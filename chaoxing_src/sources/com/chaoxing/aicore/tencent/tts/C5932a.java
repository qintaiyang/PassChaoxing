package com.chaoxing.aicore.tencent.tts;

import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener;
import com.tencent.cloud.stream.tts.SpeechSynthesizerResponse;
import java.nio.ByteBuffer;
import p1008v4.C40644a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.tencent.tts.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5932a extends FlowingSpeechSynthesizerListener {

    /* renamed from: a */
    public final C5933b f17418a;

    /* renamed from: b */
    public String f17419b;

    @Override // com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener
    public void onAudioResult(ByteBuffer buffer) {
        this.f17418a.m20181d(buffer);
    }

    @Override // com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener
    public void onSynthesisCancel() {
        C40644a.m165326a(TencentFlowingTTS.f17407h, "onSynthesisCancel::sessionId=" + this.f17419b);
        TencentFlowingTTS.m20164j().m20171k(this.f17419b, TencentFlowingTTS.State.cancel);
    }

    @Override // com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener
    public void onSynthesisEnd(SpeechSynthesizerResponse response) throws IllegalStateException {
        C40644a.m165326a(TencentFlowingTTS.f17407h, "onSynthesisEnd::sessionId=" + response.getSessionId());
        this.f17418a.m20180c();
        TencentFlowingTTS.m20164j().m20171k(this.f17419b, TencentFlowingTTS.State.end);
    }

    @Override // com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener
    public void onSynthesisFail(SpeechSynthesizerResponse response) {
        C40644a.m165326a(TencentFlowingTTS.f17407h, "onSynthesisFail::sessionId=" + response.getSessionId() + ",code=" + response.getCode() + ",msg=" + response.getMessage());
        TencentFlowingTTS.m20164j().m20171k(response.getSessionId(), TencentFlowingTTS.State.failed);
    }

    @Override // com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener
    public void onSynthesisStart(SpeechSynthesizerResponse response) throws IllegalStateException {
        C40644a.m165326a(TencentFlowingTTS.f17407h, "onSynthesisStart::sessionId=" + response.getSessionId());
        this.f17419b = response.getSessionId();
        this.f17418a.m20179b();
        TencentFlowingTTS.m20164j().m20171k(this.f17419b, TencentFlowingTTS.State.start);
    }

    public C5932a(C5933b ttsAudio) {
        this.f17418a = ttsAudio;
    }

    @Override // com.tencent.cloud.stream.tts.FlowingSpeechSynthesizerListener
    public void onTextResult(SpeechSynthesizerResponse response) {
    }
}
