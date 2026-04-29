package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.chaoxing.android.util.C6515e;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12266e {
    /* renamed from: a */
    public static Bitmap m47323a(Bitmap sentBitmap, int radius, boolean canReuseInBitmap) {
        int i11;
        int i12 = radius;
        Bitmap bitmapCopy = canReuseInBitmap ? sentBitmap : sentBitmap.copy(sentBitmap.getConfig(), true);
        if (i12 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i13 = width * height;
        int[] iArr = new int[i13];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i14 = width - 1;
        int i15 = height - 1;
        int i16 = i12 + i12;
        int i17 = i16 + 1;
        int[] iArr2 = new int[i13];
        int[] iArr3 = new int[i13];
        int[] iArr4 = new int[i13];
        int[] iArr5 = new int[Math.max(width, height)];
        int i18 = (i16 + 2) >> 1;
        int i19 = i18 * i18;
        int i21 = i19 * 256;
        int[] iArr6 = new int[i21];
        for (int i22 = 0; i22 < i21; i22++) {
            iArr6[i22] = i22 / i19;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i17, 3);
        int i23 = i12 + 1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        while (i24 < height) {
            int[] iArr8 = iArr6;
            int i27 = -i12;
            int i28 = 0;
            int i29 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            while (i27 <= i12) {
                int[] iArr9 = iArr4;
                Bitmap bitmap = bitmapCopy;
                int i38 = iArr[i25 + Math.min(i14, Math.max(i27, 0))];
                int[] iArr10 = iArr7[i27 + i12];
                iArr10[0] = (i38 & 16711680) >> 16;
                iArr10[1] = (i38 & 65280) >> 8;
                iArr10[2] = i38 & 255;
                int iAbs = i23 - Math.abs(i27);
                int i39 = iArr10[0];
                i37 += i39 * iAbs;
                int i41 = iArr10[1];
                i28 += i41 * iAbs;
                int i42 = iArr10[2];
                i29 += iAbs * i42;
                if (i27 > 0) {
                    i34 += i39;
                    i35 += i41;
                    i36 += i42;
                } else {
                    i31 += i39;
                    i32 += i41;
                    i33 += i42;
                }
                i27++;
                iArr4 = iArr9;
                bitmapCopy = bitmap;
            }
            int[] iArr11 = iArr4;
            Bitmap bitmap2 = bitmapCopy;
            int i43 = i12;
            int i44 = 0;
            while (i44 < width) {
                iArr2[i25] = iArr8[i37];
                iArr3[i25] = iArr8[i28];
                iArr11[i25] = iArr8[i29];
                int i45 = i37 - i31;
                int i46 = i28 - i32;
                int i47 = i29 - i33;
                int[] iArr12 = iArr7[((i43 - i12) + i17) % i17];
                int i48 = i31 - iArr12[0];
                int i49 = i32 - iArr12[1];
                int i51 = i33 - iArr12[2];
                if (i24 == 0) {
                    i11 = i44;
                    iArr5[i11] = Math.min(i44 + i12 + 1, i14);
                } else {
                    i11 = i44;
                }
                int i52 = iArr[i26 + iArr5[i11]];
                int i53 = (i52 & 16711680) >> 16;
                iArr12[0] = i53;
                int i54 = (i52 & 65280) >> 8;
                iArr12[1] = i54;
                int i55 = i52 & 255;
                iArr12[2] = i55;
                int i56 = i34 + i53;
                int i57 = i35 + i54;
                int i58 = i36 + i55;
                i37 = i45 + i56;
                i28 = i46 + i57;
                i29 = i47 + i58;
                i43 = (i43 + 1) % i17;
                int[] iArr13 = iArr7[i43 % i17];
                int i59 = iArr13[0];
                i31 = i48 + i59;
                int i61 = iArr13[1];
                i32 = i49 + i61;
                int i62 = iArr13[2];
                i33 = i51 + i62;
                i34 = i56 - i59;
                i35 = i57 - i61;
                i36 = i58 - i62;
                i25++;
                i44 = i11 + 1;
            }
            i26 += width;
            i24++;
            iArr6 = iArr8;
            iArr4 = iArr11;
            bitmapCopy = bitmap2;
        }
        int[] iArr14 = iArr6;
        int[] iArr15 = iArr4;
        Bitmap bitmap3 = bitmapCopy;
        int i63 = 0;
        while (i63 < width) {
            int i64 = -i12;
            int i65 = i63;
            int i66 = i64 * width;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            int i71 = 0;
            int i72 = 0;
            int i73 = 0;
            int i74 = 0;
            int i75 = 0;
            int i76 = 0;
            while (i64 <= i12) {
                int iMax = Math.max(0, i66) + i65;
                int[] iArr16 = iArr7[i64 + radius];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr15[iMax];
                int iAbs2 = i23 - Math.abs(i64);
                i76 += iArr2[iMax] * iAbs2;
                i67 += iArr3[iMax] * iAbs2;
                i68 += iArr15[iMax] * iAbs2;
                if (i64 > 0) {
                    i73 += iArr16[0];
                    i74 += iArr16[1];
                    i75 += iArr16[2];
                } else {
                    i69 += iArr16[0];
                    i71 += iArr16[1];
                    i72 += iArr16[2];
                }
                if (i64 < i15) {
                    i66 += width;
                }
                i64++;
                i12 = radius;
            }
            int i77 = i76;
            int i78 = i65;
            int i79 = radius;
            for (int i81 = 0; i81 < height; i81++) {
                iArr[i78] = (iArr[i78] & (-16777216)) | (iArr14[i77] << 16) | (iArr14[i67] << 8) | iArr14[i68];
                int i82 = i77 - i69;
                int i83 = i67 - i71;
                int i84 = i68 - i72;
                int[] iArr17 = iArr7[((i79 - radius) + i17) % i17];
                int i85 = i69 - iArr17[0];
                int i86 = i71 - iArr17[1];
                int i87 = i72 - iArr17[2];
                int i88 = i78;
                if (i65 == 0) {
                    iArr5[i81] = Math.min(i81 + i23, i15) * width;
                }
                int i89 = i65 + iArr5[i81];
                int i91 = iArr2[i89];
                iArr17[0] = i91;
                int i92 = iArr3[i89];
                iArr17[1] = i92;
                int i93 = iArr15[i89];
                iArr17[2] = i93;
                int i94 = i73 + i91;
                int i95 = i74 + i92;
                int i96 = i75 + i93;
                i77 = i82 + i94;
                i67 = i83 + i95;
                i68 = i84 + i96;
                i79 = (i79 + 1) % i17;
                int[] iArr18 = iArr7[i79];
                int i97 = iArr18[0];
                i69 = i85 + i97;
                int i98 = iArr18[1];
                i71 = i86 + i98;
                int i99 = iArr18[2];
                i72 = i87 + i99;
                i73 = i94 - i97;
                i74 = i95 - i98;
                i75 = i96 - i99;
                i78 = i88 + width;
            }
            i63 = i65 + 1;
            i12 = radius;
        }
        bitmap3.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmap3;
    }

    /* renamed from: b */
    public static Bitmap m47324b(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getDrawingCache(true), 0, 0, C6515e.m23596a(activity).getWidth(), C6515e.m23596a(activity).getHeight());
        decorView.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    /* renamed from: c */
    public static Bitmap m47325c(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        Bitmap drawingCache = decorView.getDrawingCache();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, i11, C6515e.m23596a(activity).getWidth(), C6515e.m23596a(activity).getHeight() - i11);
        decorView.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    /* renamed from: d */
    public static Bitmap m47326d(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        Bitmap drawingCache = decorView.getDrawingCache();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, i11, C6515e.m23596a(activity).getHeight() - i11, C6515e.m23596a(activity).getWidth());
        decorView.destroyDrawingCache();
        return bitmapCreateBitmap;
    }
}
