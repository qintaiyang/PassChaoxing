package com.rkcloud.data;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CameraCaptureConfig {

    /* renamed from: a */
    public VideoResolution f113633a = VideoResolution.R720P;

    /* renamed from: b */
    public CameraDirection f113634b = CameraDirection.FRONT;

    /* renamed from: c */
    public int f113635c = 15;

    /* renamed from: d */
    public int f113636d = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CameraDirection {
        FRONT,
        BACK
    }

    public String toString() {
        return "CameraCaptureConfig{resolution=" + this.f113633a + ", direction=" + this.f113634b + ", targetFps=" + this.f113635c + ", targetBitrateBps=" + this.f113636d + '}';
    }
}
