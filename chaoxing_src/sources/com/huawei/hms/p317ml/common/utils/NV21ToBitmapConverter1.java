package com.huawei.hms.p317ml.common.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.renderscript.Type;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class NV21ToBitmapConverter1 {
    private Context applicationContext;

    /* renamed from: in */
    private Allocation f103442in;
    private Allocation out;
    private RenderScript renderScript;
    private Type.Builder rgbaType;
    private ScriptIntrinsicYuvToRGB yuvToRgbIntrinsic;
    private Type.Builder yuvType;
    private int width = -1;
    private int height = -1;
    private int length = -1;

    public Bitmap convert(byte[] bArr, int i11, int i12, int i13, int i14, int i15, boolean z11, boolean z12, boolean z13) {
        recreateIfNeed(bArr, i11, i12, i15);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(convertYUVtoRGB(bArr, i11, i12), getTransformationMatrix(i11, i12, i13, i14, i15, z11, z12, z13), null);
        return bitmapCreateBitmap;
    }

    private void recreateIfNeed(byte[] bArr, int i11, int i12, int i13) {
        if (this.width == i11 && this.height == i12 && this.length == bArr.length) {
            return;
        }
        this.width = i11;
        this.height = i12;
        this.length = bArr.length;
        this.yuvType = null;
        this.rgbaType = null;
    }

    public Bitmap convertYUVtoRGB(byte[] bArr, int i11, int i12) {
        if (this.yuvType == null) {
            RenderScript renderScript = this.renderScript;
            Type.Builder x11 = new Type.Builder(renderScript, Element.U8(renderScript)).setX(bArr.length);
            this.yuvType = x11;
            this.f103442in = Allocation.createTyped(this.renderScript, x11.create(), 1);
            RenderScript renderScript2 = this.renderScript;
            Type.Builder y11 = new Type.Builder(renderScript2, Element.RGBA_8888(renderScript2)).setX(i11).setY(i12);
            this.rgbaType = y11;
            this.out = Allocation.createTyped(this.renderScript, y11.create(), 1);
        }
        this.f103442in.copyFrom(bArr);
        ScriptIntrinsicYuvToRGB scriptIntrinsicYuvToRGB = this.yuvToRgbIntrinsic;
        if (scriptIntrinsicYuvToRGB != null) {
            scriptIntrinsicYuvToRGB.setInput(this.f103442in);
            this.yuvToRgbIntrinsic.forEach(this.out);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        this.out.copyTo(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public Context getApplicationContext() {
        Context context = this.applicationContext;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("initial must be called first");
    }

    public Matrix getTransformationMatrix(int i11, int i12, int i13, int i14, int i15, boolean z11, boolean z12, boolean z13) {
        Matrix matrix = new Matrix();
        if (i15 != 0) {
            if (i15 % 90 != 0) {
                throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Rotation of %d", Integer.valueOf(i15)));
            }
            matrix.postTranslate((-i11) / 2.0f, (-i12) / 2.0f);
            matrix.postRotate(i15);
        }
        boolean z14 = (Math.abs(i15) + 90) % 180 == 0;
        int i16 = z14 ? i12 : i11;
        if (!z14) {
            i11 = i12;
        }
        int i17 = z11 ? -1 : 1;
        int i18 = z12 ? -1 : 1;
        if (i16 != i13 || i11 != i14) {
            float f11 = (i17 * i13) / i16;
            float f12 = (i18 * i14) / i11;
            if (z13) {
                float fMax = Math.max(Math.abs(f11), Math.abs(f12));
                matrix.postScale(fMax, fMax);
            } else {
                matrix.postScale(f11, f12);
            }
        }
        if (i15 != 0) {
            float f13 = i13 / 2.0f;
            float f14 = i14 / 2.0f;
            matrix.postTranslate(f13, f14);
            matrix.postScale(i17, i18, f13, f14);
        }
        return matrix;
    }

    public NV21ToBitmapConverter1(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                this.applicationContext = context;
            } else {
                this.applicationContext = applicationContext;
            }
            RenderScript renderScriptCreate = RenderScript.create(this.applicationContext);
            this.renderScript = renderScriptCreate;
            if (renderScriptCreate != null) {
                this.yuvToRgbIntrinsic = ScriptIntrinsicYuvToRGB.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public Bitmap convert(byte[] bArr, int i11, int i12, int i13, int i14, int i15) {
        return convert(bArr, i11, i12, i13, i14, i15, false, false, false);
    }
}
