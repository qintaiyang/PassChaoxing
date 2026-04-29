package com.chaoxing.camera.view;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface CameraView {
    void confirmState(int i11);

    boolean handlerFoucs(float f11, float f12);

    void playVideo(Bitmap bitmap, String str);

    void resetState(int i11);

    void setTip(String str);

    void showPicture(Bitmap bitmap, boolean z11, int i11);

    void startPreviewCallback();

    void stopVideo();

    void takePictureError();
}
