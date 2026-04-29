package io.agora.metachat;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatUserPositionInfo {
    public float[] mForward;
    public float[] mPosition;
    public float[] mRight;
    public float[] mUp;

    @CalledByNative
    public MetachatUserPositionInfo(float[] position, float[] forward, float[] right, float[] up2) {
        this.mPosition = position;
        this.mForward = forward;
        this.mRight = right;
        this.mUp = up2;
    }
}
