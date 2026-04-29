package com.chaoxing.imageeditlibrary.editimage.view.mosaic;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MosaicUtil {

    /* renamed from: b */
    public static final double f24348b = 1048576.0d;

    /* renamed from: a */
    public int f24349a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Effect {
        MOSAIC,
        BLUR,
        FLOWER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.view.mosaic.MosaicUtil$b */
    public static class C7573b {

        /* renamed from: a */
        public static MosaicUtil f24350a = new MosaicUtil();
    }

    public MosaicUtil() {
        this.f24349a = -1;
    }

    /* renamed from: a */
    public final void m28386a(int[] iArr, int[] iArr2, int i11, int i12, int i13) {
        int i14 = i11;
        int i15 = i14 - 1;
        int i16 = (i13 * 2) + 1;
        int i17 = i16 * 256;
        int[] iArr3 = new int[i17];
        int i18 = 0;
        for (int i19 = 0; i19 < i17; i19++) {
            iArr3[i19] = i19 / i16;
        }
        int i21 = 0;
        int i22 = 0;
        while (i21 < i12) {
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            for (int i27 = -i13; i27 <= i13; i27++) {
                int i28 = iArr[m28388c(i27, i18, i15) + i22];
                i23 += (i28 >> 24) & 255;
                i24 += (i28 >> 16) & 255;
                i25 += (i28 >> 8) & 255;
                i26 += i28 & 255;
            }
            int i29 = i21;
            int i31 = 0;
            while (i31 < i14) {
                iArr2[i29] = (iArr3[i23] << 24) | (iArr3[i24] << 16) | (iArr3[i25] << 8) | iArr3[i26];
                int i32 = i31 + i13 + 1;
                if (i32 > i15) {
                    i32 = i15;
                }
                int i33 = i31 - i13;
                if (i33 < 0) {
                    i33 = 0;
                }
                int i34 = iArr[i32 + i22];
                int i35 = iArr[i22 + i33];
                i23 += ((i34 >> 24) & 255) - ((i35 >> 24) & 255);
                i24 += ((i34 & 16711680) - (16711680 & i35)) >> 16;
                i25 += ((i34 & 65280) - (65280 & i35)) >> 8;
                i26 += (i34 & 255) - (i35 & 255);
                i29 += i12;
                i31++;
                i14 = i11;
            }
            i22 += i11;
            i21++;
            i14 = i11;
            i18 = 0;
        }
    }

    /* renamed from: b */
    public void m28387b(int i11, int i12) {
        double d11 = i11 * i12 * 4;
        if (d11 > 1048576.0d) {
            this.f24349a = (int) Math.ceil(Math.sqrt(d11 / 1048576.0d));
        } else {
            this.f24349a = 1;
        }
    }

    /* renamed from: c */
    public final int m28388c(int i11, int i12, int i13) {
        return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
    }

    /* renamed from: e */
    public Bitmap m28390e(Bitmap bitmap) {
        MosaicUtil mosaicUtil = this;
        int width = bitmap.getWidth() / mosaicUtil.f24349a;
        int height = bitmap.getHeight() / mosaicUtil.f24349a;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i11 = 10;
        float f11 = 10;
        int iCeil = (int) Math.ceil(width / f11);
        int iCeil2 = (int) Math.ceil(height / f11);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        int i12 = 0;
        while (i12 < iCeil) {
            int i13 = 0;
            while (i13 < iCeil2) {
                int i14 = i11 * i12;
                int i15 = i11 * i13;
                int i16 = i14 + 10;
                if (i16 > width) {
                    i16 = width;
                }
                int i17 = i15 + 10;
                if (i17 > height) {
                    i17 = height;
                }
                int i18 = mosaicUtil.f24349a;
                int pixel = bitmap.getPixel(i14 * i18, i18 * i15);
                Rect rect = new Rect(i14, i15, i16, i17);
                paint.setColor(pixel);
                canvas.drawRect(rect, paint);
                i13++;
                i11 = 10;
                mosaicUtil = this;
            }
            i12++;
            i11 = 10;
            mosaicUtil = this;
        }
        canvas.save();
        return bitmapCreateBitmap;
    }

    /* renamed from: g */
    public int m28392g(int i11, int i12) {
        if (this.f24349a == -1) {
            m28387b(i11, i12);
        }
        return this.f24349a;
    }

    /* renamed from: h */
    public static MosaicUtil m28385h() {
        return C7573b.f24350a;
    }

    /* renamed from: d */
    public Bitmap m28389d(Bitmap bitmap) {
        int width = bitmap.getWidth() / this.f24349a;
        int height = bitmap.getHeight() / this.f24349a;
        int i11 = width * height;
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_4444);
        m28391f(bitmap, iArr);
        m28386a(iArr, iArr2, width, height, 8);
        m28386a(iArr2, iArr, height, width, 8);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    /* renamed from: f */
    public final void m28391f(Bitmap bitmap, int[] iArr) {
        int height = bitmap.getHeight() / this.f24349a;
        int width = bitmap.getWidth() / this.f24349a;
        int i11 = 0;
        for (int i12 = 0; i12 < height; i12++) {
            int i13 = 0;
            while (i13 < width) {
                int i14 = this.f24349a;
                iArr[i11] = bitmap.getPixel(i13 * i14, i14 * i12);
                i13++;
                i11++;
            }
        }
    }
}
