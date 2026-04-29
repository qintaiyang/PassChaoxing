package com.iflytek.cloud;

import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface SynthesizerListener {
    void onBufferProgress(int i11, int i12, int i13, String str);

    void onCompleted(SpeechError speechError);

    void onEvent(int i11, int i12, int i13, Bundle bundle);

    void onSpeakBegin();

    void onSpeakPaused();

    void onSpeakProgress(int i11, int i12, int i13);

    void onSpeakResumed();
}
