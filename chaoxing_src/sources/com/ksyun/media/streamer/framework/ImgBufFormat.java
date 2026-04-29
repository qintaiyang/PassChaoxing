package com.ksyun.media.streamer.framework;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBufFormat {
    public static final int FMT_ARGB = 4;
    public static final int FMT_BGR8 = 6;
    public static final int FMT_I420 = 3;
    public static final int FMT_NV21 = 1;
    public static final int FMT_OPAQUE = 0;
    public static final int FMT_RGBA = 5;
    public static final int FMT_YV12 = 2;
    public int height;
    public int orientation;
    public int pixFmt;
    public int[] stride;
    public int strideNum;
    public int width;

    public ImgBufFormat(int i11, int i12, int i13, int i14) {
        this.pixFmt = i11;
        this.width = i12;
        this.height = i13;
        this.orientation = i14;
        this.stride = null;
        this.strideNum = 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ImgBufFormat)) {
            ImgBufFormat imgBufFormat = (ImgBufFormat) obj;
            if (this.pixFmt == imgBufFormat.pixFmt && this.width == imgBufFormat.width && this.height == imgBufFormat.height && this.orientation == imgBufFormat.orientation) {
                return true;
            }
        }
        return false;
    }

    public ImgBufFormat(int i11, int i12, int i13, int i14, int[] iArr) {
        this.pixFmt = i11;
        this.width = i12;
        this.height = i13;
        this.orientation = i14;
        this.stride = iArr;
        if (iArr != null) {
            this.strideNum = iArr.length;
        }
    }

    public ImgBufFormat() {
        this.pixFmt = 0;
        this.width = 0;
        this.height = 0;
        this.orientation = 0;
        this.stride = null;
        this.strideNum = 0;
    }
}
