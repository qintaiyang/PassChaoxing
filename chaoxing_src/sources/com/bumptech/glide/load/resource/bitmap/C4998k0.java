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
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p028c4.C2669l;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4998k0 {

    /* renamed from: a */
    public static final String f14544a = "TransformationUtils";

    /* renamed from: b */
    public static final int f14545b = 6;

    /* renamed from: d */
    public static final int f14547d = 7;

    /* renamed from: f */
    public static final Paint f14549f;

    /* renamed from: g */
    public static final Set<String> f14550g;

    /* renamed from: h */
    public static final Lock f14551h;

    /* renamed from: c */
    public static final Paint f14546c = new Paint(6);

    /* renamed from: e */
    public static final Paint f14548e = new Paint(7);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$a */
    public class a implements c {

        /* renamed from: a */
        public final /* synthetic */ int f14552a;

        public a(int i9) {
            this.f14552a = i9;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C4998k0.c
        /* renamed from: a */
        public void mo14773a(Canvas canvas, Paint paint, RectF rectF) {
            int i9 = this.f14552a;
            canvas.drawRoundRect(rectF, i9, i9, paint);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$b */
    public class b implements c {

        /* renamed from: a */
        public final /* synthetic */ float f14553a;

        /* renamed from: b */
        public final /* synthetic */ float f14554b;

        /* renamed from: c */
        public final /* synthetic */ float f14555c;

        /* renamed from: d */
        public final /* synthetic */ float f14556d;

        public b(float f10, float f11, float f12, float f13) {
            this.f14553a = f10;
            this.f14554b = f11;
            this.f14555c = f12;
            this.f14556d = f13;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C4998k0.c
        /* renamed from: a */
        public void mo14773a(Canvas canvas, Paint paint, RectF rectF) {
            Path path = new Path();
            float f10 = this.f14553a;
            float f11 = this.f14554b;
            float f12 = this.f14555c;
            float f13 = this.f14556d;
            path.addRoundRect(rectF, new float[]{f10, f10, f11, f11, f12, f12, f13, f13}, Path.Direction.CW);
            canvas.drawPath(path, paint);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.k0$c */
    public interface c {
        /* renamed from: a */
        void mo14773a(Canvas canvas, Paint paint, RectF rectF);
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
        public boolean tryLock(long j9, @NonNull TimeUnit timeUnit) throws InterruptedException {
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
    public static void m14757e(Canvas canvas) {
        canvas.setBitmap(null);
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        f14550g = hashSet;
        f14551h = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new d();
        Paint paint = new Paint(7);
        f14549f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    /* renamed from: a */
    public static void m14753a(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2, Matrix matrix) {
        Lock lock = f14551h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f14546c);
            m14757e(canvas);
            lock.unlock();
        } catch (Throwable th) {
            f14551h.unlock();
            throw th;
        }
    }

    @NonNull
    /* renamed from: h */
    public static Bitmap.Config m14760h(@NonNull Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    /* renamed from: i */
    public static Lock m14761i() {
        return f14551h;
    }

    @VisibleForTesting
    /* renamed from: l */
    public static void m14764l(int i9, Matrix matrix) {
        switch (i9) {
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
    public static Bitmap m14766n(@NonNull Bitmap bitmap, int i9) {
        Bitmap bitmap2;
        Matrix matrix;
        if (i9 == 0) {
            return bitmap;
        }
        try {
            matrix = new Matrix();
            matrix.setRotate(i9);
            bitmap2 = bitmap;
        } catch (Exception e10) {
            e = e10;
            bitmap2 = bitmap;
        }
        try {
            return Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e11) {
            e = e11;
            Exception exc = e;
            if (!Log.isLoggable(f14544a, 6)) {
                return bitmap2;
            }
            Log.e(f14544a, "Exception when trying to orient image", exc);
            return bitmap2;
        }
    }

    /* renamed from: p */
    public static Bitmap m14768p(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, float f10, float f11, float f12, float f13) {
        return m14771s(interfaceC4921e, bitmap, new b(f10, f11, f12, f13));
    }

    /* renamed from: q */
    public static Bitmap m14769q(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9) {
        C2669l.m2148a(i9 > 0, "roundingRadius must be greater than 0.");
        return m14771s(interfaceC4921e, bitmap, new a(i9));
    }

    /* renamed from: b */
    public static Bitmap m14754b(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        float width;
        float height;
        if (bitmap.getWidth() == i9 && bitmap.getHeight() == i10) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i10 > bitmap.getHeight() * i9) {
            width = i10 / bitmap.getHeight();
            width2 = (i9 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i9 / bitmap.getWidth();
            height = (i10 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo14447f = interfaceC4921e.mo14447f(i9, i10, m14763k(bitmap));
        m14772t(bitmap, bitmapMo14447f);
        m14753a(bitmap, bitmapMo14447f, matrix);
        return bitmapMo14447f;
    }

    /* renamed from: c */
    public static Bitmap m14755c(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        if (bitmap.getWidth() <= i9 && bitmap.getHeight() <= i10) {
            if (Log.isLoggable(f14544a, 2)) {
                Log.v(f14544a, "requested target size larger or equal to input, returning input");
            }
            return bitmap;
        }
        if (Log.isLoggable(f14544a, 2)) {
            Log.v(f14544a, "requested target size too big for input, fit centering instead");
        }
        return m14758f(interfaceC4921e, bitmap, i9, i10);
    }

    /* renamed from: d */
    public static Bitmap m14756d(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        int iMin = Math.min(i9, i10);
        float f10 = iMin;
        float f11 = f10 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f10 / width, f10 / height);
        float f12 = width * fMax;
        float f13 = fMax * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        Bitmap bitmapM14759g = m14759g(interfaceC4921e, bitmap);
        Bitmap bitmapMo14447f = interfaceC4921e.mo14447f(iMin, iMin, m14760h(bitmap));
        bitmapMo14447f.setHasAlpha(true);
        Lock lock = f14551h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo14447f);
            canvas.drawCircle(f11, f11, f11, f14548e);
            canvas.drawBitmap(bitmapM14759g, (Rect) null, rectF, f14549f);
            m14757e(canvas);
            lock.unlock();
            if (!bitmapM14759g.equals(bitmap)) {
                interfaceC4921e.mo14445d(bitmapM14759g);
            }
            return bitmapMo14447f;
        } catch (Throwable th) {
            f14551h.unlock();
            throw th;
        }
    }

    /* renamed from: f */
    public static Bitmap m14758f(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10) {
        if (bitmap.getWidth() == i9 && bitmap.getHeight() == i10) {
            if (Log.isLoggable(f14544a, 2)) {
                Log.v(f14544a, "requested target size matches input, returning input");
                return bitmap;
            }
        } else {
            float fMin = Math.min(i9 / bitmap.getWidth(), i10 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
                if (Log.isLoggable(f14544a, 2)) {
                    Log.v(f14544a, "adjusted target size matches input, returning input");
                }
            } else {
                Bitmap bitmapMo14447f = interfaceC4921e.mo14447f((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), m14763k(bitmap));
                m14772t(bitmap, bitmapMo14447f);
                if (Log.isLoggable(f14544a, 2)) {
                    Log.v(f14544a, "request: " + i9 + "x" + i10);
                    Log.v(f14544a, "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
                    Log.v(f14544a, "toReuse: " + bitmapMo14447f.getWidth() + "x" + bitmapMo14447f.getHeight());
                    StringBuilder sb = new StringBuilder();
                    sb.append("minPct:   ");
                    sb.append(fMin);
                    Log.v(f14544a, sb.toString());
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                m14753a(bitmap, bitmapMo14447f, matrix);
                return bitmapMo14447f;
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    public static Bitmap m14759g(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap) {
        Bitmap.Config configM14760h = m14760h(bitmap);
        if (configM14760h.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapMo14447f = interfaceC4921e.mo14447f(bitmap.getWidth(), bitmap.getHeight(), configM14760h);
        new Canvas(bitmapMo14447f).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapMo14447f;
    }

    /* renamed from: j */
    public static int m14762j(int i9) {
        switch (i9) {
            case 3:
            case 4:
                return InterfaceC5687r.f17547g1;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return InterfaceC5441d.f15850j;
            default:
                return 0;
        }
    }

    @NonNull
    /* renamed from: k */
    public static Bitmap.Config m14763k(@NonNull Bitmap bitmap) {
        if (bitmap.getConfig() != null) {
            return bitmap.getConfig();
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* renamed from: m */
    public static boolean m14765m(int i9) {
        switch (i9) {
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
    public static Bitmap m14767o(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9) {
        if (!m14765m(i9)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        m14764l(i9, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapMo14447f = interfaceC4921e.mo14447f(Math.round(rectF.width()), Math.round(rectF.height()), m14763k(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapMo14447f.setHasAlpha(bitmap.hasAlpha());
        m14753a(bitmap, bitmapMo14447f, matrix);
        return bitmapMo14447f;
    }

    @Deprecated
    /* renamed from: r */
    public static Bitmap m14770r(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, int i9, int i10, int i11) {
        return m14769q(interfaceC4921e, bitmap, i11);
    }

    /* renamed from: s */
    public static Bitmap m14771s(@NonNull InterfaceC4921e interfaceC4921e, @NonNull Bitmap bitmap, c cVar) {
        Bitmap.Config configM14760h = m14760h(bitmap);
        Bitmap bitmapM14759g = m14759g(interfaceC4921e, bitmap);
        Bitmap bitmapMo14447f = interfaceC4921e.mo14447f(bitmapM14759g.getWidth(), bitmapM14759g.getHeight(), configM14760h);
        bitmapMo14447f.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapM14759g, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapMo14447f.getWidth(), bitmapMo14447f.getHeight());
        Lock lock = f14551h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapMo14447f);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            cVar.mo14773a(canvas, paint, rectF);
            m14757e(canvas);
            lock.unlock();
            if (!bitmapM14759g.equals(bitmap)) {
                interfaceC4921e.mo14445d(bitmapM14759g);
            }
            return bitmapMo14447f;
        } catch (Throwable th) {
            f14551h.unlock();
            throw th;
        }
    }

    /* renamed from: t */
    public static void m14772t(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
