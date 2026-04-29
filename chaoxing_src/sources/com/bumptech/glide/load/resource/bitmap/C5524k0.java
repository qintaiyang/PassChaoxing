package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5524k0 {

    /* renamed from: a */
    public static final String f16271a = "TransformationUtils";

    /* renamed from: b */
    public static final int f16272b = 6;

    /* renamed from: d */
    public static final int f16274d = 7;

    /* renamed from: f */
    public static final Paint f16276f;

    /* renamed from: g */
    public static final Set<String> f16277g;

    /* renamed from: h */
    public static final Lock f16278h;

    /* renamed from: c */
    public static final Paint f16273c = new Paint(6);

    /* renamed from: e */
    public static final Paint f16275e = new Paint(7);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$a */
    public class a implements c {

        /* renamed from: a */
        public final /* synthetic */ int f16279a;

        public a(int i11) {
            this.f16279a = i11;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C5524k0.c
        /* renamed from: a */
        public void mo18043a(Canvas canvas, Paint paint, RectF rectF) {
            int i11 = this.f16279a;
            canvas.drawRoundRect(rectF, i11, i11, paint);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$b */
    public class b implements c {

        /* renamed from: a */
        public final /* synthetic */ float f16280a;

        /* renamed from: b */
        public final /* synthetic */ float f16281b;

        /* renamed from: c */
        public final /* synthetic */ float f16282c;

        /* renamed from: d */
        public final /* synthetic */ float f16283d;

        public b(float f11, float f12, float f13, float f14) {
            this.f16280a = f11;
            this.f16281b = f12;
            this.f16282c = f13;
            this.f16283d = f14;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C5524k0.c
        /* renamed from: a */
        public void mo18043a(Canvas canvas, Paint paint, RectF rectF) {
            Path path = new Path();
            float f11 = this.f16280a;
            float f12 = this.f16281b;
            float f13 = this.f16282c;
            float f14 = this.f16283d;
            path.addRoundRect(rectF, new float[]{f11, f11, f12, f12, f13, f13, f14, f14}, Path.Direction.CW);
            canvas.drawPath(path, paint);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$c */
    public interface c {
        /* renamed from: a */
        void mo18043a(Canvas canvas, Paint paint, RectF rectF);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$d */
    public static final class d implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        @NonNull
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    /* renamed from: e */
    public static void m18027e(Canvas canvas) {
        canvas.setBitmap(null);
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f16277g = hashSet;
        f16278h = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new d();
        Paint paint = new Paint(7);
        f16276f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public static void m18023a(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2, Matrix matrix) {
        Lock lock = f16278h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f16273c);
            m18027e(canvas);
            lock.unlock();
        } catch (Throwable th2) {
            f16278h.unlock();
            throw th2;
        }
    }

    @NonNull
    /* renamed from: h */
    public static Bitmap.Config m18030h(@NonNull Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    /* renamed from: i */
    public static Lock m18031i() {
        return f16278h;
    }

    @VisibleForTesting
    /* renamed from: l */
    public static void m18034l(int i11, Matrix matrix) {
        switch (i11) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    /* renamed from: n */
    public static Bitmap m18036n(@NonNull Bitmap bitmap, int i11) {
        Bitmap bitmap2;
        Matrix matrix;
        if (i11 == 0) {
            return bitmap;
        }
        try {
            matrix = new Matrix();
            matrix.setRotate(i11);
            bitmap2 = bitmap;
        } catch (Exception e11) {
            e = e11;
            bitmap2 = bitmap;
        }
        try {
            return Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e12) {
            e = e12;
            Exception exc = e;
            if (!Log.isLoggable(f16271a, 6)) {
                return bitmap2;
            }
            Log.e(f16271a, "Exception when trying to orient image", exc);
            return bitmap2;
        }
    }

    /* renamed from: p */
    public static Bitmap m18038p(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, float f11, float f12, float f13, float f14) {
        return m18041s(interfaceC5447e, bitmap, new b(f11, f12, f13, f14));
    }

    /* renamed from: q */
    public static Bitmap m18039q(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11) {
        C3114l.m5079a(i11 > 0, "roundingRadius must be greater than 0.");
        return m18041s(interfaceC5447e, bitmap, new a(i11));
    }

    /* renamed from: b */
    public static Bitmap m18024b(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        float width;
        float height;
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i12 > bitmap.getHeight() * i11) {
            width = i12 / bitmap.getHeight();
            width2 = (i11 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i11 / bitmap.getWidth();
            height = (i12 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo17717f = interfaceC5447e.mo17717f(i11, i12, m18033k(bitmap));
        m18042t(bitmap, bitmapMo17717f);
        m18023a(bitmap, bitmapMo17717f, matrix);
        return bitmapMo17717f;
    }

    /* renamed from: c */
    public static Bitmap m18025c(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() <= i11 && bitmap.getHeight() <= i12) {
            if (Log.isLoggable(f16271a, 2)) {
                Log.v(f16271a, "requested target size larger or equal to input, returning input");
            }
            return bitmap;
        }
        if (Log.isLoggable(f16271a, 2)) {
            Log.v(f16271a, "requested target size too big for input, fit centering instead");
        }
        return m18028f(interfaceC5447e, bitmap, i11, i12);
    }

    /* renamed from: d */
    public static Bitmap m18026d(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        int iMin = Math.min(i11, i12);
        float f11 = iMin;
        float f12 = f11 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f11 / width, f11 / height);
        float f13 = width * fMax;
        float f14 = fMax * height;
        float f15 = (f11 - f13) / 2.0f;
        float f16 = (f11 - f14) / 2.0f;
        RectF rectF = new RectF(f15, f16, f13 + f15, f14 + f16);
        Bitmap bitmapM18029g = m18029g(interfaceC5447e, bitmap);
        Bitmap bitmapMo17717f = interfaceC5447e.mo17717f(iMin, iMin, m18030h(bitmap));
        bitmapMo17717f.setHasAlpha(true);
        Lock lock = f16278h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo17717f);
            canvas.drawCircle(f12, f12, f12, f16275e);
            canvas.drawBitmap(bitmapM18029g, (Rect) null, rectF, f16276f);
            m18027e(canvas);
            lock.unlock();
            if (!bitmapM18029g.equals(bitmap)) {
                interfaceC5447e.mo17715d(bitmapM18029g);
            }
            return bitmapMo17717f;
        } catch (Throwable th2) {
            f16278h.unlock();
            throw th2;
        }
    }

    /* renamed from: f */
    public static Bitmap m18028f(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            if (Log.isLoggable(f16271a, 2)) {
                Log.v(f16271a, "requested target size matches input, returning input");
                return bitmap;
            }
        } else {
            float fMin = Math.min(i11 / bitmap.getWidth(), i12 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
                if (Log.isLoggable(f16271a, 2)) {
                    Log.v(f16271a, "adjusted target size matches input, returning input");
                }
            } else {
                Bitmap bitmapMo17717f = interfaceC5447e.mo17717f((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m18033k(bitmap));
                m18042t(bitmap, bitmapMo17717f);
                if (Log.isLoggable(f16271a, 2)) {
                    Log.v(f16271a, "request: " + i11 + "x" + i12);
                    Log.v(f16271a, "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    Log.v(f16271a, "toReuse: " + bitmapMo17717f.getWidth() + "x" + bitmapMo17717f.getHeight());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("minPct:   ");
                    sb2.append(fMin);
                    Log.v(f16271a, sb2.toString());
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                m18023a(bitmap, bitmapMo17717f, matrix);
                return bitmapMo17717f;
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    public static Bitmap m18029g(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap) {
        Bitmap.Config configM18030h = m18030h(bitmap);
        if (configM18030h.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo17717f = interfaceC5447e.mo17717f(bitmap.getWidth(), bitmap.getHeight(), configM18030h);
        new Canvas(bitmapMo17717f).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo17717f;
    }

    /* renamed from: j */
    public static int m18032j(int i11) {
        switch (i11) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    @NonNull
    /* renamed from: k */
    public static Bitmap.Config m18033k(@NonNull Bitmap bitmap) {
        if (bitmap.getConfig() != null) {
            return bitmap.getConfig();
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* renamed from: m */
    public static boolean m18035m(int i11) {
        switch (i11) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: o */
    public static Bitmap m18037o(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11) {
        if (!m18035m(i11)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m18034l(i11, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapMo17717f = interfaceC5447e.mo17717f(Math.round(rectF.width()), Math.round(rectF.height()), m18033k(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapMo17717f.setHasAlpha(bitmap.hasAlpha());
        m18023a(bitmap, bitmapMo17717f, matrix);
        return bitmapMo17717f;
    }

    @Deprecated
    /* renamed from: r */
    public static Bitmap m18040r(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12, int i13) {
        return m18039q(interfaceC5447e, bitmap, i13);
    }

    /* renamed from: s */
    public static Bitmap m18041s(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, c cVar) {
        Bitmap.Config configM18030h = m18030h(bitmap);
        Bitmap bitmapM18029g = m18029g(interfaceC5447e, bitmap);
        Bitmap bitmapMo17717f = interfaceC5447e.mo17717f(bitmapM18029g.getWidth(), bitmapM18029g.getHeight(), configM18030h);
        bitmapMo17717f.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM18029g, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo17717f.getWidth(), bitmapMo17717f.getHeight());
        Lock lock = f16278h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo17717f);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            cVar.mo18043a(canvas, paint, rectF);
            m18027e(canvas);
            lock.unlock();
            if (!bitmapM18029g.equals(bitmap)) {
                interfaceC5447e.mo17715d(bitmapM18029g);
            }
            return bitmapMo17717f;
        } catch (Throwable th2) {
            f16278h.unlock();
            throw th2;
        }
    }

    /* renamed from: t */
    public static void m18042t(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
