package com.tencent.cloud.stream.tts;

import com.google.gson.Gson;
import com.tencent.cloud.stream.tts.core.p444ws.ConnectionListener;
import com.tencent.cloud.stream.tts.core.utils.AAILogger;
import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class FlowingSpeechSynthesizerListener implements ConnectionListener {
    public static final String TAG = "FlowingSpeechSynthesizerListener";
    private String status = "init";
    protected FlowingSpeechSynthesizer synthesizer;

    public abstract void onAudioResult(ByteBuffer data);

    @Override // com.tencent.cloud.stream.tts.core.p444ws.ConnectionListener
    public void onMessage(String message) {
        if (message == null || message.trim().length() == 0) {
            return;
        }
        String str = TAG;
        AAILogger.m122759d(str, "on message:" + message);
        SpeechSynthesizerResponse speechSynthesizerResponse = (SpeechSynthesizerResponse) new Gson().m107935r(message, SpeechSynthesizerResponse.class);
        if (isRecReady(speechSynthesizerResponse)) {
            onSynthesisStart(speechSynthesizerResponse);
            this.synthesizer.markReady();
            return;
        }
        if (isRecResult(speechSynthesizerResponse) && speechSynthesizerResponse.getResult() != null) {
            onTextResult(speechSynthesizerResponse);
            return;
        }
        if (isRecComplete(speechSynthesizerResponse)) {
            onSynthesisEnd(speechSynthesizerResponse);
            this.synthesizer.markComplete();
        } else if (!isTaskFailed(speechSynthesizerResponse)) {
            AAILogger.m122760e(str, message);
        } else {
            onSynthesisFail(speechSynthesizerResponse);
            this.synthesizer.markFail();
        }
    }

    public abstract void onSynthesisCancel();

    public abstract void onSynthesisEnd(SpeechSynthesizerResponse response);

    public abstract void onSynthesisFail(SpeechSynthesizerResponse response);

    public abstract void onSynthesisStart(SpeechSynthesizerResponse response);

    public abstract void onTextResult(SpeechSynthesizerResponse response);

    @Override // com.tencent.cloud.stream.tts.core.p444ws.ConnectionListener
    public void onClose(int closeCode, String reason) {
        FlowingSpeechSynthesizer flowingSpeechSynthesizer = this.synthesizer;
        if (flowingSpeechSynthesizer != null) {
            flowingSpeechSynthesizer.markClosed();
        }
        AAILogger.m122759d(TAG, String.format("connection is closed due to %s, code:%d", reason, Integer.valueOf(closeCode)));
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.ConnectionListener
    public void onOpen() {
        AAILogger.m122759d(TAG, "onOpen is ok");
    }

    public void setSpeechSynthesizer(FlowingSpeechSynthesizer synthesizer) {
        this.synthesizer = synthesizer;
    }

    private boolean isRecComplete(SpeechSynthesizerResponse response) {
        if (response.getCode().intValue() == 0 && response.getEnd().intValue() == 1) {
            this.status = "complete";
            return true;
        }
        return false;
    }

    private boolean isRecReady(SpeechSynthesizerResponse response) {
        if (response.getCode().intValue() == 0 && Objects.equals(this.status, "init") && response.getEnd().intValue() != 1) {
            this.status = "rec";
            return true;
        }
        return false;
    }

    private boolean isRecResult(SpeechSynthesizerResponse response) {
        if (response.getCode().intValue() == 0 && Objects.equals(this.status, "rec") && response.getEnd().intValue() != 1) {
            return true;
        }
        return false;
    }

    private boolean isTaskFailed(SpeechSynthesizerResponse response) {
        if (response.getCode().intValue() != 0) {
            this.status = "failed";
            return true;
        }
        return false;
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.ConnectionListener
    public void onCancel() {
        onSynthesisCancel();
        FlowingSpeechSynthesizer flowingSpeechSynthesizer = this.synthesizer;
        if (flowingSpeechSynthesizer != null) {
            flowingSpeechSynthesizer.markClosed();
        }
        AAILogger.m122759d(TAG, String.format("on cancel: connection is closed.", new Object[0]));
    }

    @Override // com.tencent.cloud.stream.tts.core.p444ws.ConnectionListener
    public void onMessage(ByteBuffer message) {
        onAudioResult(message);
    }
}
