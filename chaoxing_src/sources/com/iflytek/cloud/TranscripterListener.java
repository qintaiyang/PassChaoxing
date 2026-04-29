package com.iflytek.cloud;

import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface TranscripterListener {
    void onBeginOfSpeech();

    void onEndOfSpeech();

    void onError(SpeechError speechError);

    void onEvent(int i11, int i12, int i13, Bundle bundle);

    void onResult(TranscripterResult transcripterResult, boolean z11);

    void onVolumeChanged(int i11, byte[] bArr);
}
