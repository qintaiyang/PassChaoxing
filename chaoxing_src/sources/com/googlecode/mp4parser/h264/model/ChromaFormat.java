package com.googlecode.mp4parser.h264.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ChromaFormat {
    public static ChromaFormat MONOCHROME = new ChromaFormat(0, 0, 0);
    public static ChromaFormat YUV_420 = new ChromaFormat(1, 2, 2);
    public static ChromaFormat YUV_422 = new ChromaFormat(2, 2, 1);
    public static ChromaFormat YUV_444 = new ChromaFormat(3, 1, 1);

    /* renamed from: id */
    private int f101980id;
    private int subHeight;
    private int subWidth;

    public static ChromaFormat fromId(int i11) {
        ChromaFormat chromaFormat = MONOCHROME;
        if (i11 == chromaFormat.f101980id) {
            return chromaFormat;
        }
        ChromaFormat chromaFormat2 = YUV_420;
        if (i11 == chromaFormat2.f101980id) {
            return chromaFormat2;
        }
        ChromaFormat chromaFormat3 = YUV_422;
        if (i11 == chromaFormat3.f101980id) {
            return chromaFormat3;
        }
        ChromaFormat chromaFormat4 = YUV_444;
        if (i11 == chromaFormat4.f101980id) {
            return chromaFormat4;
        }
        return null;
    }

    public int getId() {
        return this.f101980id;
    }

    public int getSubHeight() {
        return this.subHeight;
    }

    public int getSubWidth() {
        return this.subWidth;
    }

    public String toString() {
        return "ChromaFormat{\nid=" + this.f101980id + ",\n subWidth=" + this.subWidth + ",\n subHeight=" + this.subHeight + '}';
    }

    public ChromaFormat(int i11, int i12, int i13) {
        this.f101980id = i11;
        this.subWidth = i12;
        this.subHeight = i13;
    }
}
