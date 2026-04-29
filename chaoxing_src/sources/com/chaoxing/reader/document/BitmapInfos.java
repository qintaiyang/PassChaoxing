package com.chaoxing.reader.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BitmapInfos extends BitmapInfoBak {
    private BitmapInfoBak back;
    private BitmapInfoBak front;

    public BitmapInfos() {
    }

    public BitmapInfos(BitmapInfoBak front, BitmapInfoBak back) {
        this.front = front;
        this.back = back;
    }

    public BitmapInfoBak getBack() {
        return this.back;
    }

    public BitmapInfoBak getFront() {
        return this.front;
    }

    public void setBack(BitmapInfoBak back) {
        this.back = back;
    }

    public void setFront(BitmapInfoBak front) {
        this.front = front;
    }
}
