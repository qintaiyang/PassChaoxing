package com.tencent.aai.config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ClientConfiguration {
    private static int AudioRecognizeWriteTimeout = 5000;
    private static int audioRecognizeConnectTimeout = 3000;
    private static int audioRecognizeSliceTimeout = 5000;

    public static int getAudioRecognizeConnectTimeout() {
        return audioRecognizeConnectTimeout;
    }

    public static int getAudioRecognizeReadTimeout() {
        return audioRecognizeSliceTimeout;
    }

    public static int getAudioRecognizeSliceTimeout() {
        return audioRecognizeSliceTimeout;
    }

    public static int getAudioRecognizeWriteTimeout() {
        return AudioRecognizeWriteTimeout;
    }

    public static void setAudioRecognizeConnectTimeout(int i11) {
        if (i11 < 500 || i11 > 10000) {
            return;
        }
        audioRecognizeConnectTimeout = i11;
    }

    public static void setAudioRecognizeSliceTimeout(int i11) {
        if (i11 < 500 || i11 > 10000) {
            return;
        }
        audioRecognizeSliceTimeout = i11;
    }

    public static void setAudioRecognizeWriteTimeout(int i11) {
        if (i11 < 500 || i11 > 10000) {
            return;
        }
        AudioRecognizeWriteTimeout = i11;
    }

    private ClientConfiguration() {
    }
}
