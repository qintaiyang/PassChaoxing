package com.tencent.aai.task.listener;

import com.tencent.aai.exception.ClientException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface AudioRecognizerListener {
    void audioDatas(short[] sArr, int i11);

    void onError(ClientException clientException);

    void onFinish();

    void onStart();

    void onVoiceDb(float f11);

    void onVolume(int i11);
}
