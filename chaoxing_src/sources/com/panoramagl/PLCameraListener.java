package com.panoramagl;

import com.panoramagl.enumerations.PLCameraAnimationType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLCameraListener {
    void didBeginAnimation(Object obj, PLICamera pLICamera, PLCameraAnimationType pLCameraAnimationType);

    void didEndAnimation(Object obj, PLICamera pLICamera, PLCameraAnimationType pLCameraAnimationType);

    void didFov(Object obj, PLICamera pLICamera, float f11, boolean z11);

    void didLookAt(Object obj, PLICamera pLICamera, float f11, float f12, boolean z11);

    void didReset(Object obj, PLICamera pLICamera);

    void didRotate(Object obj, PLICamera pLICamera, float f11, float f12, float f13);
}
