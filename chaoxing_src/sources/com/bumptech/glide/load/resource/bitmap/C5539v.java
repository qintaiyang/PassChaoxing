package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.InterfaceC5508c0;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import p058c4.C3110h;
import p058c4.C3114l;
import p058c4.C3116n;
import p758m3.C37614d;
import p758m3.C37615e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5539v {

    /* renamed from: f */
    public static final String f16293f = "Downsampler";

    /* renamed from: g */
    public static final C37614d<DecodeFormat> f16294g = C37614d.m154612g("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: h */
    public static final C37614d<PreferredColorSpace> f16295h = C37614d.m154611f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* renamed from: i */
    @Deprecated
    public static final C37614d<DownsampleStrategy> f16296i = DownsampleStrategy.f16178h;

    /* renamed from: j */
    public static final C37614d<Boolean> f16297j;

    /* renamed from: k */
    public static final C37614d<Boolean> f16298k;

    /* renamed from: l */
    public static final String f16299l = "image/vnd.wap.wbmp";

    /* renamed from: m */
    public static final String f16300m = "image/x-ico";

    /* renamed from: n */
    public static final Set<String> f16301n;

    /* renamed from: o */
    public static final b f16302o;

    /* renamed from: p */
    public static final Set<ImageHeaderParser.ImageType> f16303p;

    /* renamed from: q */
    public static final Queue<BitmapFactory.Options> f16304q;

    /* renamed from: a */
    public final InterfaceC5447e f16305a;

    /* renamed from: b */
    public final DisplayMetrics f16306b;

    /* renamed from: c */
    public final InterfaceC5444b f16307c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f16308d;

    /* renamed from: e */
    public final C5506b0 f16309e = C5506b0.m17968d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$b */
    public interface b {
        /* renamed from: a */
        void mo18019a();

        /* renamed from: b */
        void mo18020b(InterfaceC5447e interfaceC5447e, Bitmap bitmap) throws IOException;
    }

    /* renamed from: c */
    public static void m18060c(ImageHeaderParser.ImageType imageType, InterfaceC5508c0 interfaceC5508c0, b bVar, InterfaceC5447e interfaceC5447e, DownsampleStrategy downsampleStrategy, int i11, int i12, int i13, int i14, int i15, BitmapFactory.Options options) throws IOException {
        int i16;
        int i17;
        int i18;
        int i19;
        int iFloor;
        double dFloor;
        int iRound;
        if (i12 <= 0 || i13 <= 0) {
            if (Log.isLoggable(f16293f, 3)) {
                Log.d(f16293f, "Unable to determine dimensions for: " + imageType + " with target [" + i14 + "x" + i15 + "]");
                return;
            }
            return;
        }
        if (m18067u(i11)) {
            i17 = i12;
            i16 = i13;
        } else {
            i16 = i12;
            i17 = i13;
        }
        float fMo17939b = downsampleStrategy.mo17939b(i16, i17, i14, i15);
        if (fMo17939b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo17939b + " from: " + downsampleStrategy + ", source: [" + i12 + "x" + i13 + "], target: [" + i14 + "x" + i15 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingMo17938a = downsampleStrategy.mo17938a(i16, i17, i14, i15);
        if (sampleSizeRoundingMo17938a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f11 = i16;
        float f12 = i17;
        int i21 = i16;
        int i22 = i17;
        int iM18057A = i21 / m18057A(fMo17939b * f11);
        int iM18057A2 = i22 / m18057A(fMo17939b * f12);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = sampleSizeRoundingMo17938a == sampleSizeRounding ? Math.max(iM18057A, iM18057A2) : Math.min(iM18057A, iM18057A2);
        int i23 = Build.VERSION.SDK_INT;
        int i24 = iMax;
        if (i23 > 23 || !f16301n.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(i24));
            i18 = (sampleSizeRoundingMo17938a != sampleSizeRounding || ((float) iMax2) >= 1.0f / fMo17939b) ? iMax2 : iMax2 << 1;
        } else {
            i18 = 1;
        }
        options.inSampleSize = i18;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i18, 8);
            i19 = 0;
            iFloor = (int) Math.ceil(f11 / fMin);
            iRound = (int) Math.ceil(f12 / fMin);
            int i25 = i18 / 8;
            if (i25 > 0) {
                iFloor /= i25;
                iRound /= i25;
            }
        } else {
            i19 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f13 = i18;
                iFloor = (int) Math.floor(f11 / f13);
                dFloor = Math.floor(f12 / f13);
            } else if (imageType.isWebp()) {
                if (i23 >= 24) {
                    float f14 = i18;
                    iFloor = Math.round(f11 / f14);
                    iRound = Math.round(f12 / f14);
                } else {
                    float f15 = i18;
                    iFloor = (int) Math.floor(f11 / f15);
                    dFloor = Math.floor(f12 / f15);
                }
            } else if (i21 % i18 == 0 && i22 % i18 == 0) {
                iFloor = i21 / i18;
                iRound = i22 / i18;
            } else {
                int[] iArrM18065p = m18065p(interfaceC5508c0, options, bVar, interfaceC5447e);
                iFloor = iArrM18065p[0];
                iRound = iArrM18065p[1];
            }
            iRound = (int) dFloor;
        }
        double dMo17939b = downsampleStrategy.mo17939b(iFloor, iRound, i14, i15);
        options.inTargetDensity = m18059a(dMo17939b);
        options.inDensity = m18064o(dMo17939b);
        if (m18068v(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = i19;
            options.inDensity = i19;
        }
        if (Log.isLoggable(f16293f, 2)) {
            Log.v(f16293f, "Calculate scaling, source: [" + i12 + "x" + i13 + "], degreesToRotate: " + i11 + ", target: [" + i14 + "x" + i15 + "], power of two scaled: [" + iFloor + "x" + iRound + "], exact scale factor: " + fMo17939b + ", power of 2 sample size: " + i18 + ", adjusted scale factor: " + dMo17939b + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* renamed from: p */
    public static int[] m18065p(InterfaceC5508c0 interfaceC5508c0, BitmapFactory.Options options, b bVar, InterfaceC5447e interfaceC5447e) throws IOException {
        options.inJustDecodeBounds = true;
        m18061l(interfaceC5508c0, options, bVar, interfaceC5447e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: z */
    public static void m18072z(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: C */
    public final boolean m18073C(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* renamed from: s */
    public boolean m18084s(InputStream inputStream) {
        return true;
    }

    /* renamed from: t */
    public boolean m18085t(ByteBuffer byteBuffer) {
        return true;
    }

    static {
        Boolean bool = Boolean.FALSE;
        f16297j = C37614d.m154612g("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f16298k = C37614d.m154612g("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f16301n = Collections.unmodifiableSet(new HashSet(Arrays.asList(f16299l, f16300m)));
        f16302o = new a();
        f16303p = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f16304q = C3116n.m5089f(0);
    }

    /* renamed from: A */
    public static int m18057A(double d11) {
        return (int) (d11 + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: B */
    public static void m18058B(BitmapFactory.Options options, InterfaceC5447e interfaceC5447e, int i11, int i12) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = interfaceC5447e.mo17718g(i11, i12, config);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m18061l(InterfaceC5508c0 interfaceC5508c0, BitmapFactory.Options options, b bVar, InterfaceC5447e interfaceC5447e) throws IOException {
        Bitmap bitmapM18061l;
        if (!options.inJustDecodeBounds) {
            bVar.mo18019a();
            interfaceC5508c0.mo17980a();
        }
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        String str = options.outMimeType;
        C5524k0.m18031i().lock();
        try {
            try {
                bitmapM18061l = interfaceC5508c0.mo17982c(options);
            } catch (IllegalArgumentException e11) {
                IOException iOExceptionM18070x = m18070x(e11, i11, i12, str, options);
                if (Log.isLoggable(f16293f, 3)) {
                    Log.d(f16293f, "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionM18070x);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionM18070x;
                }
                try {
                    interfaceC5447e.mo17715d(bitmap);
                    options.inBitmap = null;
                    bitmapM18061l = m18061l(interfaceC5508c0, options, bVar, interfaceC5447e);
                } catch (IOException unused) {
                    throw iOExceptionM18070x;
                }
            }
            return bitmapM18061l;
        } finally {
            C5524k0.m18031i().unlock();
        }
    }

    @Nullable
    @TargetApi(19)
    /* renamed from: m */
    public static String m18062m(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: n */
    public static synchronized BitmapFactory.Options m18063n() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f16304q;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            m18072z(optionsPoll);
        }
        return optionsPoll;
    }

    /* renamed from: o */
    public static int m18064o(double d11) {
        if (d11 > 1.0d) {
            d11 = 1.0d / d11;
        }
        return (int) Math.round(d11 * 2.147483647E9d);
    }

    /* renamed from: q */
    public static String m18066q(BitmapFactory.Options options) {
        return m18062m(options.inBitmap);
    }

    /* renamed from: u */
    public static boolean m18067u(int i11) {
        return i11 == 90 || i11 == 270;
    }

    /* renamed from: v */
    public static boolean m18068v(BitmapFactory.Options options) {
        int i11;
        int i12 = options.inTargetDensity;
        return i12 > 0 && (i11 = options.inDensity) > 0 && i12 != i11;
    }

    /* renamed from: w */
    public static void m18069w(int i11, int i12, String str, BitmapFactory.Options options, Bitmap bitmap, int i13, int i14, long j11) {
        Log.v(f16293f, "Decoded " + m18062m(bitmap) + " from [" + i11 + "x" + i12 + "] " + str + " with inBitmap " + m18066q(options) + " for [" + i13 + "x" + i14 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C3110h.m5061a(j11));
    }

    /* renamed from: x */
    public static IOException m18070x(IllegalArgumentException illegalArgumentException, int i11, int i12, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i11 + ", outHeight: " + i12 + ", outMimeType: " + str + ", inBitmap: " + m18066q(options), illegalArgumentException);
    }

    /* renamed from: b */
    public final void m18074b(InterfaceC5508c0 interfaceC5508c0, DecodeFormat decodeFormat, boolean z11, boolean z12, BitmapFactory.Options options, int i11, int i12) {
        boolean zHasAlpha;
        if (this.f16309e.m17978k(i11, i12, options, z11, z12)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC5508c0.mo17983d().hasAlpha();
        } catch (IOException e11) {
            if (Log.isLoggable(f16293f, 3)) {
                Log.d(f16293f, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e11);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    @RequiresApi(21)
    /* renamed from: d */
    public InterfaceC5482s<Bitmap> m18075d(ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, C37615e c37615e) throws IOException {
        return m18076e(new InterfaceC5508c0.e(parcelFileDescriptor, this.f16308d, this.f16307c), i11, i12, c37615e, f16302o);
    }

    /* renamed from: e */
    public final InterfaceC5482s<Bitmap> m18076e(InterfaceC5508c0 interfaceC5508c0, int i11, int i12, C37615e c37615e, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f16307c.mo17695c(65536, byte[].class);
        BitmapFactory.Options optionsM18063n = m18063n();
        optionsM18063n.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) c37615e.m154617c(f16294g);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) c37615e.m154617c(f16295h);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c37615e.m154617c(DownsampleStrategy.f16178h);
        boolean zBooleanValue = ((Boolean) c37615e.m154617c(f16297j)).booleanValue();
        C37614d<Boolean> c37614d = f16298k;
        try {
            return C5517h.m18004c(m18082k(interfaceC5508c0, optionsM18063n, downsampleStrategy, decodeFormat, preferredColorSpace, c37615e.m154617c(c37614d) != null && ((Boolean) c37615e.m154617c(c37614d)).booleanValue(), i11, i12, zBooleanValue, bVar), this.f16305a);
        } finally {
            m18071y(optionsM18063n);
            this.f16307c.put(bArr);
        }
    }

    /* renamed from: f */
    public InterfaceC5482s<Bitmap> m18077f(InputStream inputStream, int i11, int i12, C37615e c37615e) throws IOException {
        return m18078g(inputStream, i11, i12, c37615e, f16302o);
    }

    /* renamed from: g */
    public InterfaceC5482s<Bitmap> m18078g(InputStream inputStream, int i11, int i12, C37615e c37615e, b bVar) throws IOException {
        return m18076e(new InterfaceC5508c0.d(inputStream, this.f16308d, this.f16307c), i11, i12, c37615e, bVar);
    }

    /* renamed from: h */
    public InterfaceC5482s<Bitmap> m18079h(ByteBuffer byteBuffer, int i11, int i12, C37615e c37615e) throws IOException {
        return m18076e(new InterfaceC5508c0.b(byteBuffer, this.f16308d, this.f16307c), i11, i12, c37615e, f16302o);
    }

    @VisibleForTesting
    /* renamed from: i */
    public void m18080i(File file, int i11, int i12, C37615e c37615e) throws IOException {
        m18076e(new InterfaceC5508c0.c(file, this.f16308d, this.f16307c), i11, i12, c37615e, f16302o);
    }

    @VisibleForTesting
    /* renamed from: j */
    public void m18081j(byte[] bArr, int i11, int i12, C37615e c37615e) throws IOException {
        m18076e(new InterfaceC5508c0.a(bArr, this.f16308d, this.f16307c), i11, i12, c37615e, f16302o);
    }

    /* renamed from: k */
    public final Bitmap m18082k(InterfaceC5508c0 interfaceC5508c0, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z11, int i11, int i12, boolean z12, b bVar) throws IOException {
        int i13;
        String str;
        int i14;
        long jM5062b = C3110h.m5062b();
        int[] iArrM18065p = m18065p(interfaceC5508c0, options, bVar, this.f16305a);
        int i15 = iArrM18065p[0];
        int i16 = iArrM18065p[1];
        String str2 = options.outMimeType;
        boolean z13 = (i15 == -1 || i16 == -1) ? false : z11;
        int iMo17981b = interfaceC5508c0.mo17981b();
        int iM18032j = C5524k0.m18032j(iMo17981b);
        boolean zM18035m = C5524k0.m18035m(iMo17981b);
        int i17 = i11;
        if (i17 != Integer.MIN_VALUE) {
            i13 = i12;
        } else if (m18067u(iM18032j)) {
            i13 = i12;
            i17 = i16;
        } else {
            i13 = i12;
            i17 = i15;
        }
        if (i13 == Integer.MIN_VALUE) {
            i13 = m18067u(iM18032j) ? i15 : i16;
        }
        ImageHeaderParser.ImageType imageTypeMo17983d = interfaceC5508c0.mo17983d();
        m18060c(imageTypeMo17983d, interfaceC5508c0, bVar, this.f16305a, downsampleStrategy, iM18032j, i15, i16, i17, i13, options);
        int i18 = i17;
        int i19 = i13;
        m18074b(interfaceC5508c0, decodeFormat, z13, zM18035m, options, i18, i19);
        int i21 = Build.VERSION.SDK_INT;
        if (m18073C(imageTypeMo17983d)) {
            if (i15 < 0 || i16 < 0 || !z12) {
                float f11 = m18068v(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i22 = options.inSampleSize;
                float f12 = i22;
                int iCeil = (int) Math.ceil(i15 / f12);
                int iCeil2 = (int) Math.ceil(i16 / f12);
                int iRound = Math.round(iCeil * f11);
                int iRound2 = Math.round(iCeil2 * f11);
                str = f16293f;
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Calculated target [");
                    sb2.append(iRound);
                    sb2.append("x");
                    sb2.append(iRound2);
                    i14 = iRound;
                    sb2.append("] for source [");
                    sb2.append(i15);
                    sb2.append("x");
                    sb2.append(i16);
                    sb2.append("], sampleSize: ");
                    sb2.append(i22);
                    sb2.append(", targetDensity: ");
                    sb2.append(options.inTargetDensity);
                    sb2.append(", density: ");
                    sb2.append(options.inDensity);
                    sb2.append(", density multiplier: ");
                    sb2.append(f11);
                    Log.v(str, sb2.toString());
                } else {
                    i14 = iRound;
                }
                i18 = i14;
                i19 = iRound2;
            } else {
                str = f16293f;
            }
            if (i18 > 0 && i19 > 0) {
                m18058B(options, this.f16305a, i18, i19);
            }
        } else {
            str = f16293f;
        }
        if (preferredColorSpace != null) {
            if (i21 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i21 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM18061l = m18061l(interfaceC5508c0, options, bVar, this.f16305a);
        bVar.mo18020b(this.f16305a, bitmapM18061l);
        if (Log.isLoggable(str, 2)) {
            m18069w(i15, i16, str2, options, bitmapM18061l, i11, i12, jM5062b);
        }
        if (bitmapM18061l == null) {
            return null;
        }
        bitmapM18061l.setDensity(this.f16306b.densityDpi);
        Bitmap bitmapM18037o = C5524k0.m18037o(this.f16305a, bitmapM18061l, iMo17981b);
        if (!bitmapM18061l.equals(bitmapM18037o)) {
            this.f16305a.mo17715d(bitmapM18061l);
        }
        return bitmapM18037o;
    }

    public C5539v(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC5447e interfaceC5447e, InterfaceC5444b interfaceC5444b) {
        this.f16308d = list;
        this.f16306b = (DisplayMetrics) C3114l.m5082d(displayMetrics);
        this.f16305a = (InterfaceC5447e) C3114l.m5082d(interfaceC5447e);
        this.f16307c = (InterfaceC5444b) C3114l.m5082d(interfaceC5444b);
    }

    /* renamed from: a */
    public static int m18059a(double d11) {
        return m18057A((d11 / (r1 / r0)) * m18057A(m18064o(d11) * d11));
    }

    /* renamed from: y */
    public static void m18071y(BitmapFactory.Options options) {
        m18072z(options);
        Queue<BitmapFactory.Options> queue = f16304q;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: r */
    public boolean m18083r(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m17621c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$a */
    public class a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.C5539v.b
        /* renamed from: a */
        public void mo18019a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C5539v.b
        /* renamed from: b */
        public void mo18020b(InterfaceC5447e interfaceC5447e, Bitmap bitmap) {
        }
    }
}
