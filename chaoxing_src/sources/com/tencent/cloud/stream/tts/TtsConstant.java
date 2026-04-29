package com.tencent.cloud.stream.tts;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TtsConstant {
    public static final String DEFAULT_HOST = "tts.cloud.tencent.com";
    public static final int DEFAULT_START_TIMEOUT_MILLISECONDS = 60000;
    public static final int DEFAULT_TTS_FLOWING_STOP_TIMEOUT_MILLISECONDS = 500;
    public static final String DEFAULT_TTS_V2_REQ_URL = "wss://tts.cloud.tencent.com/stream_wsv2";
    public static final String DEFAULT_TTS_V2_SIGN_PREFIX = "GETtts.cloud.tencent.com/stream_wsv2";
    private static final String FlowingSpeechSynthesizer_ACTION_COMPLETE = "ACTION_COMPLETE";
    private static final String FlowingSpeechSynthesizer_ACTION_SYNTHESIS = "ACTION_SYNTHESIS";

    public static String getFlowingSpeechSynthesizer_ACTION_COMPLETE() {
        return FlowingSpeechSynthesizer_ACTION_COMPLETE;
    }

    public static String getFlowingSpeechSynthesizer_ACTION_SYNTHESIS() {
        return FlowingSpeechSynthesizer_ACTION_SYNTHESIS;
    }
}
