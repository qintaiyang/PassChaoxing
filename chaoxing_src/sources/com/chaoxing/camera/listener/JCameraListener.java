package com.chaoxing.camera.listener;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface JCameraListener {
    void captureSuccess(Bitmap bitmap);

    void captureSuccess(ArrayList<Uri> arrayList);

    void editImage(Bitmap bitmap);

    boolean hasAudioPermission();

    void onCaptureMultipleImages(List<Uri> list);

    void onCaptureOcr(Bitmap bitmap, boolean z11, int i11);

    void onQuickCapture(Bitmap bitmap);

    void openGallery();

    void openHistoryView();

    void openPreviewActivity(ArrayList arrayList);

    void quit();

    void recordSuccess(String str, Bitmap bitmap);
}
