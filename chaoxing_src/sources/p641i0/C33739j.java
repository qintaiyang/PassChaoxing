package p641i0;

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
import com.airbnb.lottie.C3665e;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p001a0.C0003d;
import p1105y.C41500a;
import p1140z.C41817v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C33739j {

    /* renamed from: a */
    public static final int f129093a = 1000000000;

    /* renamed from: b */
    public static final ThreadLocal<PathMeasure> f129094b = new a();

    /* renamed from: c */
    public static final ThreadLocal<Path> f129095c = new b();

    /* renamed from: d */
    public static final ThreadLocal<Path> f129096d = new c();

    /* renamed from: e */
    public static final ThreadLocal<float[]> f129097e = new d();

    /* renamed from: f */
    public static final float f129098f = (float) (Math.sqrt(2.0d) / 2.0d);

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
    public static int m136676i(float f11, float f12, float f13, float f14) {
        int i11 = f11 != 0.0f ? (int) (527 * f11) : 17;
        if (f12 != 0.0f) {
            i11 = (int) (i11 * 31 * f12);
        }
        if (f13 != 0.0f) {
            i11 = (int) (i11 * 31 * f13);
        }
        return f14 != 0.0f ? (int) (i11 * 31 * f14) : i11;
    }

    /* renamed from: j */
    public static boolean m136677j(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i11 < i14) {
            return false;
        }
        if (i11 > i14) {
            return true;
        }
        if (i12 < i15) {
            return false;
        }
        return i12 > i15 || i13 >= i16;
    }

    /* renamed from: a */
    public static void m136668a(Path path, float f11, float f12, float f13) {
        C3665e.m9360a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f129094b.get();
        Path path2 = f129095c.get();
        Path path3 = f129096d.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f11 == 1.0f && f12 == 0.0f) {
            C3665e.m9361b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f12 - f11) - 1.0f) < 0.01d) {
            C3665e.m9361b("applyTrimPathIfNeeded");
            return;
        }
        float f14 = f11 * length;
        float f15 = f12 * length;
        float f16 = f13 * length;
        float fMin = Math.min(f14, f15) + f16;
        float fMax = Math.max(f14, f15) + f16;
        if (fMin >= length && fMax >= length) {
            fMin = C33738i.m136661g(fMin, length);
            fMax = C33738i.m136661g(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = C33738i.m136661g(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = C33738i.m136661g(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C3665e.m9361b("applyTrimPathIfNeeded");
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
        C3665e.m9361b("applyTrimPathIfNeeded");
    }

    /* renamed from: b */
    public static void m136669b(Path path, @Nullable C41817v c41817v) {
        if (c41817v == null || c41817v.m169104k()) {
            return;
        }
        m136668a(path, ((C0003d) c41817v.m169102i()).m49p() / 100.0f, ((C0003d) c41817v.m169100d()).m49p() / 100.0f, ((C0003d) c41817v.m169101g()).m49p() / 360.0f);
    }

    /* renamed from: c */
    public static void m136670c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static Path m136671d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f11 = pointF.x + pointF3.x;
        float f12 = pointF.y + pointF3.y;
        float f13 = pointF2.x;
        float f14 = f13 + pointF4.x;
        float f15 = pointF2.y;
        path.cubicTo(f11, f12, f14, f15 + pointF4.y, f13, f15);
        return path;
    }

    /* renamed from: g */
    public static float m136674g(Matrix matrix) {
        float[] fArr = f129097e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f11 = f129098f;
        fArr[2] = f11;
        fArr[3] = f11;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* renamed from: h */
    public static boolean m136675h(Matrix matrix) {
        float[] fArr = f129097e.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* renamed from: k */
    public static boolean m136678k(Throwable th2) {
        return (th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException);
    }

    /* renamed from: l */
    public static Bitmap m136679l(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) rectF.right, (int) rectF.bottom, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        C41500a c41500a = new C41500a();
        c41500a.setAntiAlias(true);
        c41500a.setColor(-16776961);
        canvas.drawPath(path, c41500a);
        return bitmapCreateBitmap;
    }

    /* renamed from: n */
    public static void m136681n(Canvas canvas, RectF rectF, Paint paint) {
        m136682o(canvas, rectF, paint, 31);
    }

    /* renamed from: o */
    public static void m136682o(Canvas canvas, RectF rectF, Paint paint, int i11) {
        C3665e.m9360a("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i11);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        C3665e.m9361b("Utils#saveLayer");
    }

    /* renamed from: e */
    public static float m136672e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public static float m136673f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* renamed from: m */
    public static Bitmap m136680m(Bitmap bitmap, int i11, int i12) {
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i12, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }
}
