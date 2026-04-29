package jp.wasabeef.blurry;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class Blur {
    /* renamed from: of */
    public static Bitmap m139780of(View view, BlurFactor blurFactor) throws Throwable {
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.setDrawingCacheQuality(524288);
        Bitmap drawingCache = view.getDrawingCache();
        Bitmap bitmapM139779of = m139779of(view.getContext(), drawingCache, blurFactor);
        drawingCache.recycle();
        return bitmapM139779of;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.renderscript.BaseObj, android.renderscript.ScriptIntrinsicBlur] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: rs */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap m139781rs(Context context, Bitmap bitmap, int i11) throws Throwable {
        Allocation allocation;
        Allocation allocationCreateFromBitmap;
        Allocation allocationCreateTyped;
        RenderScript renderScriptCreate;
        RenderScript renderScript = null;
        ?? Create = 0;
        try {
            renderScriptCreate = RenderScript.create(context);
            try {
                renderScriptCreate.setMessageHandler(new RenderScript.RSMessageHandler());
                allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                try {
                    allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                } catch (Throwable th2) {
                    th = th2;
                    allocationCreateTyped = null;
                    renderScript = renderScriptCreate;
                    allocation = allocationCreateTyped;
                    if (renderScript != null) {
                        renderScript.destroy();
                    }
                    if (allocationCreateFromBitmap != null) {
                        allocationCreateFromBitmap.destroy();
                    }
                    if (allocationCreateTyped != null) {
                        allocationCreateTyped.destroy();
                    }
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                allocationCreateFromBitmap = null;
                allocationCreateTyped = null;
            }
        } catch (Throwable th4) {
            th = th4;
            allocation = null;
            allocationCreateFromBitmap = null;
            allocationCreateTyped = null;
        }
        try {
            Create = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Create.setInput(allocationCreateFromBitmap);
            Create.setRadius(i11);
            Create.forEach(allocationCreateTyped);
            allocationCreateTyped.copyTo(bitmap);
            renderScriptCreate.destroy();
            allocationCreateFromBitmap.destroy();
            allocationCreateTyped.destroy();
            Create.destroy();
            return bitmap;
        } catch (Throwable th5) {
            th = th5;
            Allocation allocation2 = Create;
            renderScript = renderScriptCreate;
            allocation = allocation2;
            if (renderScript != null) {
            }
            if (allocationCreateFromBitmap != null) {
            }
            if (allocationCreateTyped != null) {
            }
            if (allocation != null) {
            }
            throw th;
        }
    }

    private static Bitmap stack(Bitmap bitmap, int i11, boolean z11) {
        int i12;
        int i13 = i11;
        Bitmap bitmapCopy = z11 ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i13 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i14 = width * height;
        int[] iArr = new int[i14];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i15 = width - 1;
        int i16 = height - 1;
        int i17 = i13 + i13;
        int i18 = i17 + 1;
        int[] iArr2 = new int[i14];
        int[] iArr3 = new int[i14];
        int[] iArr4 = new int[i14];
        int[] iArr5 = new int[Math.max(width, height)];
        int i19 = (i17 + 2) >> 1;
        int i21 = i19 * i19;
        int i22 = i21 * 256;
        int[] iArr6 = new int[i22];
        for (int i23 = 0; i23 < i22; i23++) {
            iArr6[i23] = i23 / i21;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i18, 3);
        int i24 = i13 + 1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i25 < height) {
            int[] iArr8 = iArr6;
            int i28 = -i13;
            int i29 = 0;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            int i38 = 0;
            while (i28 <= i13) {
                int[] iArr9 = iArr4;
                Bitmap bitmap2 = bitmapCopy;
                int i39 = iArr[i26 + Math.min(i15, Math.max(i28, 0))];
                int[] iArr10 = iArr7[i28 + i13];
                iArr10[0] = (i39 & 16711680) >> 16;
                iArr10[1] = (i39 & 65280) >> 8;
                iArr10[2] = i39 & 255;
                int iAbs = i24 - Math.abs(i28);
                int i41 = iArr10[0];
                i38 += i41 * iAbs;
                int i42 = iArr10[1];
                i29 += i42 * iAbs;
                int i43 = iArr10[2];
                i31 += iAbs * i43;
                if (i28 > 0) {
                    i35 += i41;
                    i36 += i42;
                    i37 += i43;
                } else {
                    i32 += i41;
                    i33 += i42;
                    i34 += i43;
                }
                i28++;
                iArr4 = iArr9;
                bitmapCopy = bitmap2;
            }
            int[] iArr11 = iArr4;
            Bitmap bitmap3 = bitmapCopy;
            int i44 = i13;
            int i45 = 0;
            while (i45 < width) {
                iArr2[i26] = iArr8[i38];
                iArr3[i26] = iArr8[i29];
                iArr11[i26] = iArr8[i31];
                int i46 = i38 - i32;
                int i47 = i29 - i33;
                int i48 = i31 - i34;
                int[] iArr12 = iArr7[((i44 - i13) + i18) % i18];
                int i49 = i32 - iArr12[0];
                int i51 = i33 - iArr12[1];
                int i52 = i34 - iArr12[2];
                if (i25 == 0) {
                    i12 = i45;
                    iArr5[i12] = Math.min(i45 + i13 + 1, i15);
                } else {
                    i12 = i45;
                }
                int i53 = iArr[i27 + iArr5[i12]];
                int i54 = (i53 & 16711680) >> 16;
                iArr12[0] = i54;
                int i55 = (i53 & 65280) >> 8;
                iArr12[1] = i55;
                int i56 = i53 & 255;
                iArr12[2] = i56;
                int i57 = i35 + i54;
                int i58 = i36 + i55;
                int i59 = i37 + i56;
                i38 = i46 + i57;
                i29 = i47 + i58;
                i31 = i48 + i59;
                i44 = (i44 + 1) % i18;
                int[] iArr13 = iArr7[i44 % i18];
                int i61 = iArr13[0];
                i32 = i49 + i61;
                int i62 = iArr13[1];
                i33 = i51 + i62;
                int i63 = iArr13[2];
                i34 = i52 + i63;
                i35 = i57 - i61;
                i36 = i58 - i62;
                i37 = i59 - i63;
                i26++;
                i45 = i12 + 1;
            }
            i27 += width;
            i25++;
            iArr6 = iArr8;
            iArr4 = iArr11;
            bitmapCopy = bitmap3;
        }
        int[] iArr14 = iArr6;
        int[] iArr15 = iArr4;
        Bitmap bitmap4 = bitmapCopy;
        int i64 = 0;
        while (i64 < width) {
            int i65 = -i13;
            int i66 = i64;
            int i67 = i65 * width;
            int i68 = 0;
            int i69 = 0;
            int i71 = 0;
            int i72 = 0;
            int i73 = 0;
            int i74 = 0;
            int i75 = 0;
            int i76 = 0;
            int i77 = 0;
            while (i65 <= i13) {
                int iMax = Math.max(0, i67) + i66;
                int[] iArr16 = iArr7[i65 + i11];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr15[iMax];
                int iAbs2 = i24 - Math.abs(i65);
                i77 += iArr2[iMax] * iAbs2;
                i68 += iArr3[iMax] * iAbs2;
                i69 += iArr15[iMax] * iAbs2;
                if (i65 > 0) {
                    i74 += iArr16[0];
                    i75 += iArr16[1];
                    i76 += iArr16[2];
                } else {
                    i71 += iArr16[0];
                    i72 += iArr16[1];
                    i73 += iArr16[2];
                }
                if (i65 < i16) {
                    i67 += width;
                }
                i65++;
                i13 = i11;
            }
            int i78 = i77;
            int i79 = i66;
            int i81 = i11;
            for (int i82 = 0; i82 < height; i82++) {
                iArr[i79] = (iArr[i79] & (-16777216)) | (iArr14[i78] << 16) | (iArr14[i68] << 8) | iArr14[i69];
                int i83 = i78 - i71;
                int i84 = i68 - i72;
                int i85 = i69 - i73;
                int[] iArr17 = iArr7[((i81 - i11) + i18) % i18];
                int i86 = i71 - iArr17[0];
                int i87 = i72 - iArr17[1];
                int i88 = i73 - iArr17[2];
                int i89 = i79;
                if (i66 == 0) {
                    iArr5[i82] = Math.min(i82 + i24, i16) * width;
                }
                int i91 = i66 + iArr5[i82];
                int i92 = iArr2[i91];
                iArr17[0] = i92;
                int i93 = iArr3[i91];
                iArr17[1] = i93;
                int i94 = iArr15[i91];
                iArr17[2] = i94;
                int i95 = i74 + i92;
                int i96 = i75 + i93;
                int i97 = i76 + i94;
                i78 = i83 + i95;
                i68 = i84 + i96;
                i69 = i85 + i97;
                i81 = (i81 + 1) % i18;
                int[] iArr18 = iArr7[i81];
                int i98 = iArr18[0];
                i71 = i86 + i98;
                int i99 = iArr18[1];
                i72 = i87 + i99;
                int i100 = iArr18[2];
                i73 = i88 + i100;
                i74 = i95 - i98;
                i75 = i96 - i99;
                i76 = i97 - i100;
                i79 = i89 + width;
            }
            i64 = i66 + 1;
            i13 = i11;
        }
        bitmap4.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmap4;
    }

    /* renamed from: of */
    public static Bitmap m139779of(Context context, Bitmap bitmap, BlurFactor blurFactor) throws Throwable {
        Bitmap bitmapStack;
        int i11 = blurFactor.width;
        int i12 = blurFactor.sampling;
        int i13 = i11 / i12;
        int i14 = blurFactor.height / i12;
        if (Helper.hasZero(i13, i14)) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i15 = blurFactor.sampling;
        canvas.scale(1.0f / i15, 1.0f / i15);
        Paint paint = new Paint();
        paint.setFlags(3);
        paint.setColorFilter(new PorterDuffColorFilter(blurFactor.color, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            bitmapStack = m139781rs(context, bitmapCreateBitmap, blurFactor.radius);
        } catch (RSRuntimeException unused) {
            bitmapStack = stack(bitmapCreateBitmap, blurFactor.radius, true);
        }
        if (blurFactor.sampling == 1) {
            return bitmapStack;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapStack, blurFactor.width, blurFactor.height, true);
        bitmapStack.recycle();
        return bitmapCreateScaledBitmap;
    }
}
