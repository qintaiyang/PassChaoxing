package com.tencent.aai.listener;

import com.tencent.aai.model.AudioRecognizeRequest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface AudioRecognizeStateListener {
    void onNextAudioData(short[] sArr, int i11);

    void onSilentDetectTimeOut();

    void onStartRecord(AudioRecognizeRequest audioRecognizeRequest);

    void onStopRecord(AudioRecognizeRequest audioRecognizeRequest);

    void onVoiceDb(float f11);

    void onVoiceVolume(AudioRecognizeRequest audioRecognizeRequest, int i11);
}
