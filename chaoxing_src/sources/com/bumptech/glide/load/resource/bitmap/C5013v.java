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
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.InterfaceC4982c0;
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
import p028c4.C2665h;
import p028c4.C2669l;
import p028c4.C2671n;
import p275m3.C6225d;
import p275m3.C6226e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5013v {

    /* renamed from: f */
    public static final String f14566f = "Downsampler";

    /* renamed from: g */
    public static final C6225d<DecodeFormat> f14567g = C6225d.m20703g("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: h */
    public static final C6225d<PreferredColorSpace> f14568h = C6225d.m20702f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* renamed from: i */
    @Deprecated
    public static final C6225d<DownsampleStrategy> f14569i = DownsampleStrategy.f14451h;

    /* renamed from: j */
    public static final C6225d<Boolean> f14570j;

    /* renamed from: k */
    public static final C6225d<Boolean> f14571k;

    /* renamed from: l */
    public static final String f14572l = "image/vnd.wap.wbmp";

    /* renamed from: m */
    public static final String f14573m = "image/x-ico";

    /* renamed from: n */
    public static final Set<String> f14574n;

    /* renamed from: o */
    public static final b f14575o;

    /* renamed from: p */
    public static final Set<ImageHeaderParser.ImageType> f14576p;

    /* renamed from: q */
    public static final Queue<BitmapFactory.Options> f14577q;

    /* renamed from: a */
    public final InterfaceC4921e f14578a;

    /* renamed from: b */
    public final DisplayMetrics f14579b;

    /* renamed from: c */
    public final InterfaceC4918b f14580c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f14581d;

    /* renamed from: e */
    public final C4980b0 f14582e = C4980b0.m14698d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$b */
    public interface b {
        /* renamed from: a */
        void mo14749a();

        /* renamed from: b */
        void mo14750b(InterfaceC4921e interfaceC4921e, Bitmap bitmap) throws IOException;
    }

    /* renamed from: c */
    public static void m14790c(ImageHeaderParser.ImageType imageType, InterfaceC4982c0 interfaceC4982c0, b bVar, InterfaceC4921e interfaceC4921e, DownsampleStrategy downsampleStrategy, int i9, int i10, int i11, int i12, int i13, BitmapFactory.Options options) throws IOException {
        int i14;
        int i15;
        int i16;
        int i17;
        int iFloor;
        double dFloor;
        int iRound;
        if (i10 <= 0 || i11 <= 0) {
            if (Log.isLoggable(f14566f, 3)) {
                Log.d(f14566f, "Unable to determine dimensions for: " + imageType + " with target [" + i12 + "x" + i13 + "]");
                return;
            }
            return;
        }
        if (m14797u(i9)) {
            i15 = i10;
            i14 = i11;
        } else {
            i14 = i10;
            i15 = i11;
        }
        float fMo14669b = downsampleStrategy.mo14669b(i14, i15, i12, i13);
        if (fMo14669b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo14669b + " from: " + downsampleStrategy + ", source: [" + i10 + "x" + i11 + "], target: [" + i12 + "x" + i13 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingMo14668a = downsampleStrategy.mo14668a(i14, i15, i12, i13);
        if (sampleSizeRoundingMo14668a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i14;
        float f11 = i15;
        int i18 = i14;
        int i19 = i15;
        int iM14787A = i18 / m14787A(fMo14669b * f10);
        int iM14787A2 = i19 / m14787A(fMo14669b * f11);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = sampleSizeRoundingMo14668a == sampleSizeRounding ? Math.max(iM14787A, iM14787A2) : Math.min(iM14787A, iM14787A2);
        int i20 = Build.VERSION.SDK_INT;
        int i21 = iMax;
        if (i20 > 23 || !f14574n.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(i21));
            i16 = (sampleSizeRoundingMo14668a != sampleSizeRounding || ((float) iMax2) >= 1.0f / fMo14669b) ? iMax2 : iMax2 << 1;
        } else {
            i16 = 1;
        }
        options.inSampleSize = i16;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i16, 8);
            i17 = 0;
            iFloor = (int) Math.ceil(f10 / fMin);
            iRound = (int) Math.ceil(f11 / fMin);
            int i22 = i16 / 8;
            if (i22 > 0) {
                iFloor /= i22;
                iRound /= i22;
            }
        } else {
            i17 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f12 = i16;
                iFloor = (int) Math.floor(f10 / f12);
                dFloor = Math.floor(f11 / f12);
            } else if (imageType.isWebp()) {
                if (i20 >= 24) {
                    float f13 = i16;
                    iFloor = Math.round(f10 / f13);
                    iRound = Math.round(f11 / f13);
                } else {
                    float f14 = i16;
                    iFloor = (int) Math.floor(f10 / f14);
                    dFloor = Math.floor(f11 / f14);
                }
            } else if (i18 % i16 == 0 && i19 % i16 == 0) {
                iFloor = i18 / i16;
                iRound = i19 / i16;
            } else {
                int[] iArrM14795p = m14795p(interfaceC4982c0, options, bVar, interfaceC4921e);
                iFloor = iArrM14795p[0];
                iRound = iArrM14795p[1];
            }
            iRound = (int) dFloor;
        }
        double dMo14669b = downsampleStrategy.mo14669b(iFloor, iRound, i12, i13);
        options.inTargetDensity = m14789a(dMo14669b);
        options.inDensity = m14794o(dMo14669b);
        if (m14798v(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = i17;
            options.inDensity = i17;
        }
        if (Log.isLoggable(f14566f, 2)) {
            Log.v(f14566f, "Calculate scaling, source: [" + i10 + "x" + i11 + "], degreesToRotate: " + i9 + ", target: [" + i12 + "x" + i13 + "], power of two scaled: [" + iFloor + "x" + iRound + "], exact scale factor: " + fMo14669b + ", power of 2 sample size: " + i16 + ", adjusted scale factor: " + dMo14669b + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* renamed from: p */
    public static int[] m14795p(InterfaceC4982c0 interfaceC4982c0, BitmapFactory.Options options, b bVar, InterfaceC4921e interfaceC4921e) throws IOException {
        options.inJustDecodeBounds = true;
        m14791l(interfaceC4982c0, options, bVar, interfaceC4921e);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: z */
    public static void m14802z(BitmapFactory.Options options) {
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
    public final boolean m14803C(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* renamed from: s */
    public boolean m14814s(InputStream inputStream) {
        return true;
    }

    /* renamed from: t */
    public boolean m14815t(ByteBuffer byteBuffer) {
        return true;
    }

    static {
        Boolean bool = Boolean.FALSE;
        f14570j = C6225d.m20703g("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f14571k = C6225d.m20703g("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f14574n = Collections.unmodifiableSet(new HashSet(Arrays.asList(f14572l, f14573m)));
        f14575o = new a();
        f14576p = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f14577q = C2671n.m2158f(0);
    }

    /* renamed from: A */
    public static int m14787A(double d10) {
        return (int) (d10 + 0.5d);
    }

    @TargetApi(26)
    /* renamed from: B */
    public static void m14788B(BitmapFactory.Options options, InterfaceC4921e interfaceC4921e, int i9, int i10) {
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
        options.inBitmap = interfaceC4921e.mo14448g(i9, i10, config);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m14791l(InterfaceC4982c0 interfaceC4982c0, BitmapFactory.Options options, b bVar, InterfaceC4921e interfaceC4921e) throws IOException {
        Bitmap bitmapM14791l;
        if (!options.inJustDecodeBounds) {
            bVar.mo14749a();
            interfaceC4982c0.mo14710a();
        }
        int i9 = options.outWidth;
        int i10 = options.outHeight;
        String str = options.outMimeType;
        C4998k0.m14761i().lock();
        try {
            try {
                bitmapM14791l = interfaceC4982c0.mo14712c(options);
            } catch (IllegalArgumentException e10) {
                IOException iOExceptionM14800x = m14800x(e10, i9, i10, str, options);
                if (Log.isLoggable(f14566f, 3)) {
                    Log.d(f14566f, "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionM14800x);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionM14800x;
                }
                try {
                    interfaceC4921e.mo14445d(bitmap);
                    options.inBitmap = null;
                    bitmapM14791l = m14791l(interfaceC4982c0, options, bVar, interfaceC4921e);
                } catch (IOException unused) {
                    throw iOExceptionM14800x;
                }
            }
            return bitmapM14791l;
        } finally {
            C4998k0.m14761i().unlock();
        }
    }

    @Nullable
    @TargetApi(19)
    /* renamed from: m */
    public static String m14792m(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: n */
    public static synchronized BitmapFactory.Options m14793n() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f14577q;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            m14802z(optionsPoll);
        }
        return optionsPoll;
    }

    /* renamed from: o */
    public static int m14794o(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    /* renamed from: q */
    public static String m14796q(BitmapFactory.Options options) {
        return m14792m(options.inBitmap);
    }

    /* renamed from: u */
    public static boolean m14797u(int i9) {
        return i9 == 90 || i9 == 270;
    }

    /* renamed from: v */
    public static boolean m14798v(BitmapFactory.Options options) {
        int i9;
        int i10 = options.inTargetDensity;
        return i10 > 0 && (i9 = options.inDensity) > 0 && i10 != i9;
    }

    /* renamed from: w */
    public static void m14799w(int i9, int i10, String str, BitmapFactory.Options options, Bitmap bitmap, int i11, int i12, long j9) {
        Log.v(f14566f, "Decoded " + m14792m(bitmap) + " from [" + i9 + "x" + i10 + "] " + str + " with inBitmap " + m14796q(options) + " for [" + i11 + "x" + i12 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C2665h.m2130a(j9));
    }

    /* renamed from: x */
    public static IOException m14800x(IllegalArgumentException illegalArgumentException, int i9, int i10, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i9 + ", outHeight: " + i10 + ", outMimeType: " + str + ", inBitmap: " + m14796q(options), illegalArgumentException);
    }

    /* renamed from: b */
    public final void m14804b(InterfaceC4982c0 interfaceC4982c0, DecodeFormat decodeFormat, boolean z9, boolean z10, BitmapFactory.Options options, int i9, int i10) {
        boolean zHasAlpha;
        if (this.f14582e.m14708k(i9, i10, options, z9, z10)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC4982c0.mo14713d().hasAlpha();
        } catch (IOException e10) {
            if (Log.isLoggable(f14566f, 3)) {
                Log.d(f14566f, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e10);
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
    public InterfaceC4956s<Bitmap> m14805d(ParcelFileDescriptor parcelFileDescriptor, int i9, int i10, C6226e c6226e) throws IOException {
        return m14806e(new InterfaceC4982c0.e(parcelFileDescriptor, this.f14581d, this.f14580c), i9, i10, c6226e, f14575o);
    }

    /* renamed from: e */
    public final InterfaceC4956s<Bitmap> m14806e(InterfaceC4982c0 interfaceC4982c0, int i9, int i10, C6226e c6226e, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f14580c.mo14425c(65536, byte[].class);
        BitmapFactory.Options optionsM14793n = m14793n();
        optionsM14793n.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) c6226e.m20708c(f14567g);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) c6226e.m20708c(f14568h);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) c6226e.m20708c(DownsampleStrategy.f14451h);
        boolean zBooleanValue = ((Boolean) c6226e.m20708c(f14570j)).booleanValue();
        C6225d<Boolean> c6225d = f14571k;
        try {
            return C4991h.m14734c(m14812k(interfaceC4982c0, optionsM14793n, downsampleStrategy, decodeFormat, preferredColorSpace, c6226e.m20708c(c6225d) != null && ((Boolean) c6226e.m20708c(c6225d)).booleanValue(), i9, i10, zBooleanValue, bVar), this.f14578a);
        } finally {
            m14801y(optionsM14793n);
            this.f14580c.put(bArr);
        }
    }

    /* renamed from: f */
    public InterfaceC4956s<Bitmap> m14807f(InputStream inputStream, int i9, int i10, C6226e c6226e) throws IOException {
        return m14808g(inputStream, i9, i10, c6226e, f14575o);
    }

    /* renamed from: g */
    public InterfaceC4956s<Bitmap> m14808g(InputStream inputStream, int i9, int i10, C6226e c6226e, b bVar) throws IOException {
        return m14806e(new InterfaceC4982c0.d(inputStream, this.f14581d, this.f14580c), i9, i10, c6226e, bVar);
    }

    /* renamed from: h */
    public InterfaceC4956s<Bitmap> m14809h(ByteBuffer byteBuffer, int i9, int i10, C6226e c6226e) throws IOException {
        return m14806e(new InterfaceC4982c0.b(byteBuffer, this.f14581d, this.f14580c), i9, i10, c6226e, f14575o);
    }

    @VisibleForTesting
    /* renamed from: i */
    public void m14810i(File file, int i9, int i10, C6226e c6226e) throws IOException {
        m14806e(new InterfaceC4982c0.c(file, this.f14581d, this.f14580c), i9, i10, c6226e, f14575o);
    }

    @VisibleForTesting
    /* renamed from: j */
    public void m14811j(byte[] bArr, int i9, int i10, C6226e c6226e) throws IOException {
        m14806e(new InterfaceC4982c0.a(bArr, this.f14581d, this.f14580c), i9, i10, c6226e, f14575o);
    }

    /* renamed from: k */
    public final Bitmap m14812k(InterfaceC4982c0 interfaceC4982c0, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z9, int i9, int i10, boolean z10, b bVar) throws IOException {
        int i11;
        String str;
        int i12;
        long jM2131b = C2665h.m2131b();
        int[] iArrM14795p = m14795p(interfaceC4982c0, options, bVar, this.f14578a);
        int i13 = iArrM14795p[0];
        int i14 = iArrM14795p[1];
        String str2 = options.outMimeType;
        boolean z11 = (i13 == -1 || i14 == -1) ? false : z9;
        int iMo14711b = interfaceC4982c0.mo14711b();
        int iM14762j = C4998k0.m14762j(iMo14711b);
        boolean zM14765m = C4998k0.m14765m(iMo14711b);
        int i15 = i9;
        if (i15 != Integer.MIN_VALUE) {
            i11 = i10;
        } else if (m14797u(iM14762j)) {
            i11 = i10;
            i15 = i14;
        } else {
            i11 = i10;
            i15 = i13;
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = m14797u(iM14762j) ? i13 : i14;
        }
        ImageHeaderParser.ImageType imageTypeMo14713d = interfaceC4982c0.mo14713d();
        m14790c(imageTypeMo14713d, interfaceC4982c0, bVar, this.f14578a, downsampleStrategy, iM14762j, i13, i14, i15, i11, options);
        int i16 = i15;
        int i17 = i11;
        m14804b(interfaceC4982c0, decodeFormat, z11, zM14765m, options, i16, i17);
        int i18 = Build.VERSION.SDK_INT;
        if (m14803C(imageTypeMo14713d)) {
            if (i13 < 0 || i14 < 0 || !z10) {
                float f10 = m14798v(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i19 = options.inSampleSize;
                float f11 = i19;
                int iCeil = (int) Math.ceil(i13 / f11);
                int iCeil2 = (int) Math.ceil(i14 / f11);
                int iRound = Math.round(iCeil * f10);
                int iRound2 = Math.round(iCeil2 * f10);
                str = f14566f;
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(iRound);
                    sb.append("x");
                    sb.append(iRound2);
                    i12 = iRound;
                    sb.append("] for source [");
                    sb.append(i13);
                    sb.append("x");
                    sb.append(i14);
                    sb.append("], sampleSize: ");
                    sb.append(i19);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f10);
                    Log.v(str, sb.toString());
                } else {
                    i12 = iRound;
                }
                i16 = i12;
                i17 = iRound2;
            } else {
                str = f14566f;
            }
            if (i16 > 0 && i17 > 0) {
                m14788B(options, this.f14578a, i16, i17);
            }
        } else {
            str = f14566f;
        }
        if (preferredColorSpace != null) {
            if (i18 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i18 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM14791l = m14791l(interfaceC4982c0, options, bVar, this.f14578a);
        bVar.mo14750b(this.f14578a, bitmapM14791l);
        if (Log.isLoggable(str, 2)) {
            m14799w(i13, i14, str2, options, bitmapM14791l, i9, i10, jM2131b);
        }
        if (bitmapM14791l == null) {
            return null;
        }
        bitmapM14791l.setDensity(this.f14579b.densityDpi);
        Bitmap bitmapM14767o = C4998k0.m14767o(this.f14578a, bitmapM14791l, iMo14711b);
        if (!bitmapM14791l.equals(bitmapM14767o)) {
            this.f14578a.mo14445d(bitmapM14791l);
        }
        return bitmapM14767o;
    }

    public C5013v(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC4921e interfaceC4921e, InterfaceC4918b interfaceC4918b) {
        this.f14581d = list;
        this.f14579b = (DisplayMetrics) C2669l.m2151d(displayMetrics);
        this.f14578a = (InterfaceC4921e) C2669l.m2151d(interfaceC4921e);
        this.f14580c = (InterfaceC4918b) C2669l.m2151d(interfaceC4918b);
    }

    /* renamed from: a */
    public static int m14789a(double d10) {
        return m14787A((d10 / (r1 / r0)) * m14787A(m14794o(d10) * d10));
    }

    /* renamed from: y */
    public static void m14801y(BitmapFactory.Options options) {
        m14802z(options);
        Queue<BitmapFactory.Options> queue = f14577q;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: r */
    public boolean m14813r(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m14351c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$a */
    public class a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.C5013v.b
        /* renamed from: a */
        public void mo14749a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C5013v.b
        /* renamed from: b */
        public void mo14750b(InterfaceC4921e interfaceC4921e, Bitmap bitmap) {
        }
    }
}
