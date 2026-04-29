package com.theartofdev.edmodo.cropper;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Log;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.theartofdev.edmodo.cropper.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30452c {

    /* renamed from: a */
    public static final Rect f115952a = new Rect();

    /* renamed from: b */
    public static final RectF f115953b = new RectF();

    /* renamed from: c */
    public static final RectF f115954c = new RectF();

    /* renamed from: d */
    public static final float[] f115955d = new float[6];

    /* renamed from: e */
    public static final float[] f115956e = new float[6];

    /* renamed from: f */
    public static int f115957f;

    /* renamed from: g */
    public static Pair<String, WeakReference<Bitmap>> f115958g;

    /* renamed from: A */
    public static b m123503A(Bitmap bitmap, Context context, Uri uri) throws IOException {
        ExifInterface exifInterface = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                ExifInterface exifInterface2 = new ExifInterface(inputStreamOpenInputStream);
                try {
                    inputStreamOpenInputStream.close();
                } catch (Exception unused) {
                }
                exifInterface = exifInterface2;
            }
        } catch (Exception unused2) {
        }
        return exifInterface != null ? m123504B(bitmap, exifInterface) : new b(bitmap, 0);
    }

    /* renamed from: C */
    public static void m123505C(Context context, Bitmap bitmap, Uri uri, Bitmap.CompressFormat compressFormat, int i11) throws IOException {
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
            bitmap.compress(compressFormat, i11, outputStreamOpenOutputStream);
        } finally {
            m123509c(outputStreamOpenOutputStream);
        }
    }

    /* renamed from: D */
    public static Uri m123506D(Context context, Bitmap bitmap, Uri uri) {
        boolean z11 = true;
        try {
            if (uri == null) {
                uri = Uri.fromFile(File.createTempFile("aic_state_store_temp", C19747o.f72588d, context.getCacheDir()));
            } else if (new File(uri.getPath()).exists()) {
                z11 = false;
            }
            if (z11) {
                m123505C(context, bitmap, uri, Bitmap.CompressFormat.JPEG, 95);
            }
            return uri;
        } catch (Exception e11) {
            Log.w("AIC", "Failed to write bitmap to temp file for image-cropper save instance state", e11);
            return null;
        }
    }

    /* renamed from: b */
    public static int m123508b(int i11, int i12, int i13, int i14) {
        int i15 = 1;
        if (i12 <= i14 && i11 <= i13) {
            return 1;
        }
        while ((i12 / 2) / i15 > i14 && (i11 / 2) / i15 > i13) {
            i15 *= 2;
        }
        return i15;
    }

    /* renamed from: d */
    public static a m123510d(Context context, Uri uri, float[] fArr, int i11, int i12, int i13, boolean z11, int i14, int i15, int i16, int i17, boolean z12, boolean z13) {
        int i18 = 1;
        Context context2 = context;
        Uri uri2 = uri;
        float[] fArr2 = fArr;
        int i19 = i11;
        int i21 = i12;
        int i22 = i13;
        boolean z14 = z11;
        int i23 = i14;
        int i24 = i15;
        int i25 = i16;
        int i26 = i17;
        boolean z15 = z12;
        boolean z16 = z13;
        while (true) {
            try {
                return m123511e(context2, uri2, fArr2, i19, i21, i22, z14, i23, i24, i25, i26, z15, z16, i18);
            } catch (OutOfMemoryError e11) {
                int i27 = i18 * 2;
                if (i27 > 16) {
                    throw new RuntimeException("Failed to handle OOM by sampling (" + i27 + "): " + uri + "\r\n" + e11.getMessage(), e11);
                }
                i18 = i27;
                uri2 = uri;
                fArr2 = fArr;
                i19 = i11;
                i21 = i12;
                i22 = i13;
                z14 = z11;
                i23 = i14;
                i24 = i15;
                i25 = i16;
                i26 = i17;
                z15 = z12;
                z16 = z13;
                context2 = context;
            }
        }
    }

    /* renamed from: g */
    public static a m123513g(Bitmap bitmap, float[] fArr, int i11, boolean z11, int i12, int i13, boolean z12, boolean z13) {
        int i14 = 1;
        do {
            try {
                return new a(m123514h(bitmap, fArr, i11, z11, i12, i13, 1.0f / i14, z12, z13), i14);
            } catch (OutOfMemoryError e11) {
                i14 *= 2;
            }
        } while (i14 <= 8);
        throw e11;
    }

    /* renamed from: j */
    public static Bitmap m123516j(ContentResolver contentResolver, Uri uri, BitmapFactory.Options options) throws IOException {
        do {
            InputStream inputStreamOpenInputStream = null;
            try {
                try {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    return NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, f115952a, options);
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                    m123509c(inputStreamOpenInputStream);
                }
            } finally {
                m123509c(inputStreamOpenInputStream);
            }
        } while (options.inSampleSize <= 512);
        throw new RuntimeException("Failed to decode image: " + uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m123519m(Context context, Uri uri, Rect rect, int i11, int i12, int i13) throws Throwable {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        int i14;
        InputStream inputStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i13 * m123508b(rect.width(), rect.height(), i11, i12);
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                do {
                    try {
                        try {
                            a aVar = new a(bitmapRegionDecoderNewInstance.decodeRegion(rect, options), options.inSampleSize);
                            m123509c(inputStreamOpenInputStream);
                            bitmapRegionDecoderNewInstance.recycle();
                            return aVar;
                        } catch (OutOfMemoryError unused) {
                            i14 = options.inSampleSize * 2;
                            options.inSampleSize = i14;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        inputStream = inputStreamOpenInputStream;
                        try {
                            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e.getMessage(), e);
                        } catch (Throwable th2) {
                            th = th2;
                            m123509c(inputStream);
                            if (bitmapRegionDecoderNewInstance != null) {
                                bitmapRegionDecoderNewInstance.recycle();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStreamOpenInputStream;
                        m123509c(inputStream);
                        if (bitmapRegionDecoderNewInstance != null) {
                        }
                        throw th;
                    }
                } while (i14 <= 512);
                m123509c(inputStreamOpenInputStream);
                if (bitmapRegionDecoderNewInstance != null) {
                    bitmapRegionDecoderNewInstance.recycle();
                }
                return new a(null, 1);
            } catch (Exception e12) {
                e = e12;
                bitmapRegionDecoderNewInstance = null;
            } catch (Throwable th4) {
                th = th4;
                bitmapRegionDecoderNewInstance = null;
            }
        } catch (Exception e13) {
            e = e13;
            bitmapRegionDecoderNewInstance = null;
        } catch (Throwable th5) {
            th = th5;
            bitmapRegionDecoderNewInstance = null;
        }
    }

    /* renamed from: p */
    public static float m123522p(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    /* renamed from: u */
    public static float m123527u(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    /* renamed from: v */
    public static float m123528v(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    /* renamed from: w */
    public static float m123529w(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.c$a */
    public static final class a {

        /* renamed from: a */
        public final Bitmap f115959a;

        /* renamed from: b */
        public final int f115960b;

        public a(Bitmap bitmap, int i11) {
            this.f115959a = bitmap;
            this.f115960b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.theartofdev.edmodo.cropper.c$b */
    public static final class b {

        /* renamed from: a */
        public final Bitmap f115961a;

        /* renamed from: b */
        public final int f115962b;

        public b(Bitmap bitmap, int i11) {
            this.f115961a = bitmap;
            this.f115962b = i11;
        }
    }

    /* renamed from: B */
    public static b m123504B(Bitmap bitmap, ExifInterface exifInterface) {
        int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        return new b(bitmap, attributeInt != 3 ? attributeInt != 6 ? attributeInt != 8 ? 0 : 270 : 90 : 180);
    }

    /* renamed from: a */
    public static int m123507a(int i11, int i12) {
        if (f115957f == 0) {
            f115957f = m123521o();
        }
        int i13 = 1;
        if (f115957f <= 0) {
            return 1;
        }
        while (true) {
            int i14 = i12 / i13;
            int i15 = f115957f;
            if (i14 <= i15 && i11 / i13 <= i15) {
                return i13;
            }
            i13 *= 2;
        }
    }

    /* renamed from: c */
    public static void m123509c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: e */
    public static a m123511e(Context context, Uri uri, float[] fArr, int i11, int i12, int i13, boolean z11, int i14, int i15, int i16, int i17, boolean z12, boolean z13, int i18) throws Throwable {
        Bitmap bitmap;
        int i19;
        Rect rectM123525s = m123525s(fArr, i12, i13, z11, i14, i15);
        int iWidth = i16 > 0 ? i16 : rectM123525s.width();
        int iHeight = i17 > 0 ? i17 : rectM123525s.height();
        Bitmap bitmap2 = null;
        try {
            a aVarM123519m = m123519m(context, uri, rectM123525s, iWidth, iHeight, i18);
            bitmap2 = aVarM123519m.f115959a;
            int i21 = aVarM123519m.f115960b;
            bitmap = bitmap2;
            i19 = i21;
        } catch (Exception unused) {
            bitmap = bitmap2;
            i19 = 1;
        }
        if (bitmap == null) {
            return m123512f(context, uri, fArr, i11, z11, i14, i15, i18, rectM123525s, iWidth, iHeight, z12, z13);
        }
        try {
            Bitmap bitmapM123532z = m123532z(bitmap, i11, z12, z13);
            if (i11 % 90 != 0) {
                bitmapM123532z = m123515i(bitmapM123532z, fArr, rectM123525s, i11, z11, i14, i15);
            }
            return new a(bitmapM123532z, i19);
        } catch (OutOfMemoryError e11) {
            if (bitmap == null) {
                throw e11;
            }
            bitmap.recycle();
            throw e11;
        }
    }

    /* renamed from: f */
    public static a m123512f(Context context, Uri uri, float[] fArr, int i11, boolean z11, int i12, int i13, int i14, Rect rect, int i15, int i16, boolean z12, boolean z13) {
        Bitmap bitmapM123514h = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int iM123508b = m123508b(rect.width(), rect.height(), i15, i16) * i14;
            options.inSampleSize = iM123508b;
            Bitmap bitmapM123516j = m123516j(context.getContentResolver(), uri, options);
            if (bitmapM123516j != null) {
                try {
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                    for (int i17 = 0; i17 < length; i17++) {
                        fArr2[i17] = fArr2[i17] / options.inSampleSize;
                    }
                    bitmapM123514h = m123514h(bitmapM123516j, fArr2, i11, z11, i12, i13, 1.0f, z12, z13);
                    if (bitmapM123514h != bitmapM123516j) {
                        bitmapM123516j.recycle();
                    }
                } catch (Throwable th2) {
                    bitmapM123516j.recycle();
                    throw th2;
                }
            }
            return new a(bitmapM123514h, iM123508b);
        } catch (Exception e11) {
            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e11.getMessage(), e11);
        } catch (OutOfMemoryError e12) {
            if (0 == 0) {
                throw e12;
            }
            bitmapM123514h.recycle();
            throw e12;
        }
    }

    /* renamed from: i */
    public static Bitmap m123515i(Bitmap bitmap, float[] fArr, Rect rect, int i11, boolean z11, int i12, int i13) {
        int iAbs;
        int iAbs2;
        int iAbs3;
        if (i11 % 90 == 0) {
            return bitmap;
        }
        double radians = Math.toRadians(i11);
        int i14 = (i11 < 90 || (i11 > 180 && i11 < 270)) ? rect.left : rect.right;
        int iAbs4 = 0;
        int i15 = 0;
        while (true) {
            if (i15 >= fArr.length) {
                iAbs = 0;
                iAbs2 = 0;
                iAbs3 = 0;
                break;
            }
            float f11 = fArr[i15];
            if (f11 >= i14 - 1 && f11 <= i14 + 1) {
                int i16 = i15 + 1;
                iAbs4 = (int) Math.abs(Math.sin(radians) * (rect.bottom - fArr[i16]));
                iAbs2 = (int) Math.abs(Math.cos(radians) * (fArr[i16] - rect.top));
                iAbs3 = (int) Math.abs((fArr[i16] - rect.top) / Math.sin(radians));
                iAbs = (int) Math.abs((rect.bottom - fArr[i16]) / Math.cos(radians));
                break;
            }
            i15 += 2;
        }
        rect.set(iAbs4, iAbs2, iAbs3 + iAbs4, iAbs + iAbs2);
        if (z11) {
            m123520n(rect, i12, i13);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* renamed from: n */
    public static void m123520n(Rect rect, int i11, int i12) {
        if (i11 != i12 || rect.width() == rect.height()) {
            return;
        }
        if (rect.height() > rect.width()) {
            rect.bottom -= rect.height() - rect.width();
        } else {
            rect.right -= rect.width() - rect.height();
        }
    }

    /* renamed from: o */
    public static int m123521o() {
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
            int[] iArr = new int[1];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
            int i11 = iArr[0];
            EGLConfig[] eGLConfigArr = new EGLConfig[i11];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, i11, iArr);
            int[] iArr2 = new int[1];
            int i12 = 0;
            for (int i13 = 0; i13 < iArr[0]; i13++) {
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i13], 12332, iArr2);
                int i14 = iArr2[0];
                if (i12 < i14) {
                    i12 = i14;
                }
            }
            egl10.eglTerminate(eGLDisplayEglGetDisplay);
            return Math.max(i12, 2048);
        } catch (Exception unused) {
            return 2048;
        }
    }

    /* renamed from: y */
    public static Bitmap m123531y(Bitmap bitmap, int i11, int i12, CropImageView.RequestSizeOptions requestSizeOptions) {
        Bitmap bitmapCreateScaledBitmap;
        if (i11 > 0 && i12 > 0) {
            try {
                CropImageView.RequestSizeOptions requestSizeOptions2 = CropImageView.RequestSizeOptions.RESIZE_FIT;
                if (requestSizeOptions == requestSizeOptions2 || requestSizeOptions == CropImageView.RequestSizeOptions.RESIZE_INSIDE || requestSizeOptions == CropImageView.RequestSizeOptions.RESIZE_EXACT) {
                    if (requestSizeOptions == CropImageView.RequestSizeOptions.RESIZE_EXACT) {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, false);
                    } else {
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        float fMax = Math.max(width / i11, height / i12);
                        bitmapCreateScaledBitmap = (fMax > 1.0f || requestSizeOptions == requestSizeOptions2) ? Bitmap.createScaledBitmap(bitmap, (int) (width / fMax), (int) (height / fMax), false) : null;
                    }
                    if (bitmapCreateScaledBitmap != null) {
                        if (bitmapCreateScaledBitmap != bitmap) {
                            bitmap.recycle();
                        }
                        return bitmapCreateScaledBitmap;
                    }
                }
            } catch (Exception e11) {
                Log.w("AIC", "Failed to resize cropped image, return bitmap before resize", e11);
            }
        }
        return bitmap;
    }

    /* renamed from: z */
    public static Bitmap m123532z(Bitmap bitmap, int i11, boolean z11, boolean z12) {
        if (i11 <= 0 && !z11 && !z12) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i11);
        matrix.postScale(z11 ? -1.0f : 1.0f, z12 ? -1.0f : 1.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* renamed from: h */
    public static Bitmap m123514h(Bitmap bitmap, float[] fArr, int i11, boolean z11, int i12, int i13, float f11, boolean z12, boolean z13) {
        float f12;
        float f13;
        Rect rectM123525s = m123525s(fArr, bitmap.getWidth(), bitmap.getHeight(), z11, i12, i13);
        Matrix matrix = new Matrix();
        matrix.setRotate(i11, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        if (z12) {
            f12 = -f11;
        } else {
            f12 = f11;
        }
        if (z13) {
            f13 = -f11;
        } else {
            f13 = f11;
        }
        matrix.postScale(f12, f13);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rectM123525s.left, rectM123525s.top, rectM123525s.width(), rectM123525s.height(), matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            bitmapCreateBitmap = bitmap.copy(bitmap.getConfig(), false);
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        if (i11 % 90 != 0) {
            return m123515i(bitmap2, fArr, rectM123525s, i11, z11, i12, i13);
        }
        return bitmap2;
    }

    /* renamed from: k */
    public static BitmapFactory.Options m123517k(ContentResolver contentResolver, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, f115952a, options);
                options.inJustDecodeBounds = false;
                m123509c(inputStreamOpenInputStream);
                return options;
            } catch (Throwable th2) {
                th = th2;
                m123509c(inputStreamOpenInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }

    /* renamed from: l */
    public static a m123518l(Context context, Uri uri, int i11, int i12) throws Throwable {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            BitmapFactory.Options optionsM123517k = m123517k(contentResolver, uri);
            int i13 = optionsM123517k.outWidth;
            if (i13 == -1 && optionsM123517k.outHeight == -1) {
                throw new RuntimeException("File is not a picture");
            }
            optionsM123517k.inSampleSize = Math.max(m123508b(i13, optionsM123517k.outHeight, i11, i12), m123507a(optionsM123517k.outWidth, optionsM123517k.outHeight));
            return new a(m123516j(contentResolver, uri, optionsM123517k), optionsM123517k.inSampleSize);
        } catch (Exception e11) {
            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e11.getMessage(), e11);
        }
    }

    /* renamed from: q */
    public static float m123523q(float[] fArr) {
        return (m123528v(fArr) + m123527u(fArr)) / 2.0f;
    }

    /* renamed from: r */
    public static float m123524r(float[] fArr) {
        return (m123522p(fArr) + m123529w(fArr)) / 2.0f;
    }

    /* renamed from: s */
    public static Rect m123525s(float[] fArr, int i11, int i12, boolean z11, int i13, int i14) {
        Rect rect = new Rect(Math.round(Math.max(0.0f, m123527u(fArr))), Math.round(Math.max(0.0f, m123529w(fArr))), Math.round(Math.min(i11, m123528v(fArr))), Math.round(Math.min(i12, m123522p(fArr))));
        if (z11) {
            m123520n(rect, i13, i14);
        }
        return rect;
    }

    /* renamed from: t */
    public static float m123526t(float[] fArr) {
        return m123522p(fArr) - m123529w(fArr);
    }

    /* renamed from: x */
    public static float m123530x(float[] fArr) {
        return m123528v(fArr) - m123527u(fArr);
    }
}
