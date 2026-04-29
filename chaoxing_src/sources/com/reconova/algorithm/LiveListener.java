package com.reconova.algorithm;

import android.graphics.RectF;
import com.chaoxing.facedetection.p211rw.FaceDetectAction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface LiveListener {
    void onActionLive(int i11);

    void onCxLiveResult(int i11);

    boolean onFace(RectF[] rectFArr, int i11, FaceDetectAction faceDetectAction, int i12);

    void onSilentLive(int i11);
}
