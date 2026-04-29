package io.agora.rtc2.video;

import android.view.View;
import io.agora.base.internal.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IVideoCaptureCamera extends IVideoCapture {
    @CalledByNative
    float getMaxZoom();

    @CalledByNative
    boolean isAutoFaceFocusSupported();

    @CalledByNative
    boolean isCameraExposureSupported();

    @CalledByNative
    boolean isExposureSupported();

    @CalledByNative
    boolean isFaceDetectSupported();

    @CalledByNative
    boolean isFocusSupported();

    @CalledByNative
    boolean isTorchSupported();

    @CalledByNative
    boolean isZoomSupported();

    boolean needFallback();

    @CalledByNative
    int setAutoFaceFocus(boolean z11);

    @CalledByNative
    int setExposure(float f11, float f12);

    @CalledByNative
    int setExposureCompensation(int i11);

    @CalledByNative
    int setFaceDetection(boolean z11);

    @CalledByNative
    int setFocus(float f11, float f12);

    @CalledByNative
    int setMirror(boolean z11);

    @CalledByNative
    void setPreviewInfo(View view, boolean z11, int i11);

    @CalledByNative
    int setTorchMode(boolean z11);

    @CalledByNative
    int setVideoEdgeMode(int i11);

    @CalledByNative
    int setVideoStabilityMode(int i11);

    @CalledByNative
    int setZoom(float f11);
}
