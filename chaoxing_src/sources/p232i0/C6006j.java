package p232i0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.airbnb.lottie.C3140e;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p397y.C7793a;
import p407z.C7861v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6006j {

    /* renamed from: a */
    public static final int f18715a = 1000000000;

    /* renamed from: b */
    public static final ThreadLocal<PathMeasure> f18716b = new a();

    /* renamed from: c */
    public static final ThreadLocal<Path> f18717c = new b();

    /* renamed from: d */
    public static final ThreadLocal<Path> f18718d = new c();

    /* renamed from: e */
    public static final ThreadLocal<float[]> f18719e = new d();

    /* renamed from: f */
    public static final float f18720f = (float) (Math.sqrt(2.0d) / 2.0d);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i0.j$a */
    public class a extends ThreadLocal<PathMeasure> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i0.j$b */
    public class b extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i0.j$c */
    public class c extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i0.j$d */
    public class d extends ThreadLocal<float[]> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* renamed from: i */
    public static int m20247i(float f10, float f11, float f12, float f13) {
        int i9 = f10 != 0.0f ? (int) (527 * f10) : 17;
        if (f11 != 0.0f) {
            i9 = (int) (i9 * 31 * f11);
        }
        if (f12 != 0.0f) {
            i9 = (int) (i9 * 31 * f12);
        }
        return f13 != 0.0f ? (int) (i9 * 31 * f13) : i9;
    }

    /* renamed from: j */
    public static boolean m20248j(int i9, int i10, int i11, int i12, int i13, int i14) {
        if (i9 < i12) {
            return false;
        }
        if (i9 > i12) {
            return true;
        }
        if (i10 < i13) {
            return false;
        }
        return i10 > i13 || i11 >= i14;
    }

    /* renamed from: a */
    public static void m20239a(Path path, float f10, float f11, float f12) {
        C3140e.m6071a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f18716b.get();
        Path path2 = f18717c.get();
        Path path3 = f18718d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            C3140e.m6072b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            C3140e.m6072b("applyTrimPathIfNeeded");
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = C6005i.m20232g(fMin, length);
            fMax = C6005i.m20232g(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = C6005i.m20232g(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = C6005i.m20232g(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C3140e.m6072b("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        C3140e.m6072b("applyTrimPathIfNeeded");
    }

    /* renamed from: b */
    public static void m20240b(Path path, @Nullable C7861v c7861v) {
        if (c7861v == null || c7861v.m25933k()) {
            return;
        }
        m20239a(path, c7861v.m25931i().p() / 100.0f, c7861v.m25928d().p() / 100.0f, c7861v.m25930g().p() / 360.0f);
    }

    /* renamed from: c */
    public static void m20241c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static Path m20242d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f10 = pointF.x + pointF3.x;
        float f11 = pointF.y + pointF3.y;
        float f12 = pointF2.x;
        float f13 = f12 + pointF4.x;
        float f14 = pointF2.y;
        path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        return path;
    }

    /* renamed from: g */
    public static float m20245g(Matrix matrix) {
        float[] fArr = f18719e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f18720f;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* renamed from: h */
    public static boolean m20246h(Matrix matrix) {
        float[] fArr = f18719e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* renamed from: k */
    public static boolean m20249k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* renamed from: l */
    public static Bitmap m20250l(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) rectF.right, (int) rectF.bottom, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        C7793a c7793a = new C7793a();
        c7793a.setAntiAlias(true);
        c7793a.setColor(-16776961);
        canvas.drawPath(path, c7793a);
        return bitmapCreateBitmap;
    }

    /* renamed from: n */
    public static void m20252n(Canvas canvas, RectF rectF, Paint paint) {
        m20253o(canvas, rectF, paint, 31);
    }

    /* renamed from: o */
    public static void m20253o(Canvas canvas, RectF rectF, Paint paint, int i9) {
        C3140e.m6071a("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i9);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        C3140e.m6072b("Utils#saveLayer");
    }

    /* renamed from: e */
    public static float m20243e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public static float m20244f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* renamed from: m */
    public static Bitmap m20251m(Bitmap bitmap, int i9, int i10) {
        if (bitmap.getWidth() == i9 && bitmap.getHeight() == i10) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i9, i10, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }
}
