package com.huawei.hms.p317ml.scan;

import android.graphics.Bitmap;
import android.graphics.YuvImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsScanFrame {
    private Bitmap bitmap;
    private int height;
    private int width;
    private YuvImage yuvImage;

    public HmsScanFrame(YuvImage yuvImage) {
        if (yuvImage.getYuvData() == null || yuvImage.getYuvFormat() != 17) {
            return;
        }
        this.yuvImage = yuvImage;
        this.width = yuvImage.getWidth();
        this.height = yuvImage.getHeight();
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public YuvImage getYuvImage() {
        return this.yuvImage;
    }

    public HmsScanFrame(Bitmap bitmap) {
        this.bitmap = bitmap;
        if (bitmap == null) {
            return;
        }
        this.width = bitmap.getWidth();
        this.height = bitmap.getHeight();
    }
}
