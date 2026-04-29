package com.sensetime.senseid;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Frame {

    @NonNull
    private final byte[] data;

    @NonNull
    private final VideoFormat format;
    private final int height;
    private final boolean isMirror;

    @NonNull
    private final Orientation orientation;

    @NonNull
    private final int[] stride;

    @NonNull
    private final Area2d targetRestrictArea;
    private final int width;

    public static final class Builder {
        private final byte[] data;
        private final VideoFormat format;
        private final int height;
        private Area2d targetRestrictArea;
        private final int width;
        private int[] stride = new int[0];
        private Orientation orientation = Orientation.CLOCKWISE_0;
        private boolean isMirror = false;

        public native Frame build();

        public native Builder setIsMirror(boolean z11);

        public native Builder setOrientation(Orientation orientation);

        static {
            System.loadLibrary("nllvm1728704369104");
        }

        public Builder setStride(@NonNull int[] iArr) {
            this.stride = iArr;
            return this;
        }

        public Builder setTargetRestrictArea(@NonNull Area2d area2d) {
            this.targetRestrictArea = area2d;
            return this;
        }

        public Builder(@NonNull VideoFormat videoFormat, @NonNull byte[] bArr, int i11, int i12) {
            this.format = videoFormat;
            this.data = bArr;
            this.width = i11;
            this.height = i12;
            this.targetRestrictArea = new Area2d(0, 0, i11, i12);
        }
    }

    private Frame(@NonNull VideoFormat videoFormat, @NonNull byte[] bArr, int i11, int i12, @NonNull int[] iArr, @NonNull Orientation orientation, boolean z11, @NonNull Area2d area2d) {
        this.format = videoFormat;
        this.data = bArr;
        this.width = i11;
        this.height = i12;
        this.stride = iArr;
        this.orientation = orientation;
        this.isMirror = z11;
        this.targetRestrictArea = area2d;
    }

    public native boolean equals(Object obj);

    public native int hashCode();

    public native String toString();

    static {
        System.loadLibrary("nllvm1728704369104");
    }
}
