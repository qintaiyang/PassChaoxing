package io.agora.rtc2.video;

import io.agora.base.internal.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class VideoCaptureParameter {
    final boolean autoWhiteBalance;
    final int camera1FocusMode;
    final boolean camera1FpsRange;
    final int camera2FocusMode;
    final boolean extraSurface;
    final boolean faceFocusing;
    final int hardwareLevelSelected;
    final int lowCameraSelected;
    final int noiseReduce;
    final int templateType;

    @CalledByNative
    public VideoCaptureParameter(int i11, int i12, int i13, int i14, boolean z11, boolean z12, int i15, int i16, boolean z13, boolean z14) {
        this.lowCameraSelected = i11;
        this.hardwareLevelSelected = i12;
        this.templateType = i13;
        this.noiseReduce = i14;
        this.faceFocusing = z11;
        this.extraSurface = z12;
        this.camera1FocusMode = i15;
        this.camera2FocusMode = i16;
        this.autoWhiteBalance = z13;
        this.camera1FpsRange = z14;
    }
}
