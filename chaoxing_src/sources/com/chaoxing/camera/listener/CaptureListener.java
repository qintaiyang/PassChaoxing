package com.chaoxing.camera.listener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface CaptureListener {
    boolean hasAudioPermission();

    void onCaptureModeChange(int i11);

    void onRecordTimeChange(long j11);

    void onlyRecordToast();

    void onlyTakePicturesToast();

    void recordEnd(long j11);

    void recordError(String str);

    void recordShort(long j11);

    void recordStart();

    void recordZoom(float f11);

    void takePictures();
}
