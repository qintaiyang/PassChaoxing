package com.googlecode.mp4parser.h264.model;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScalingMatrix {
    public ScalingList[] ScalingList4x4;
    public ScalingList[] ScalingList8x8;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ScalingMatrix{ScalingList4x4=");
        ScalingList[] scalingListArr = this.ScalingList4x4;
        sb2.append(scalingListArr == null ? null : Arrays.asList(scalingListArr));
        sb2.append("\n");
        sb2.append(", ScalingList8x8=");
        ScalingList[] scalingListArr2 = this.ScalingList8x8;
        sb2.append(scalingListArr2 != null ? Arrays.asList(scalingListArr2) : null);
        sb2.append("\n");
        sb2.append('}');
        return sb2.toString();
    }
}
