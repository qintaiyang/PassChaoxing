package p641i0;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import java.util.List;
import p054c0.C3040a;
import p054c0.C3043d;
import p1140z.InterfaceC41806k;
import p531e0.C32678i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33738i {

    /* renamed from: a */
    public static final PointF f129092a = new PointF();

    /* renamed from: g */
    public static int m136661g(float f11, float f12) {
        return m136662h((int) f11, (int) f12);
    }

    /* renamed from: j */
    public static double m136664j(double d11, double d12, @FloatRange(from = 0.0d, m969to = 1.0d) double d13) {
        return d11 + (d13 * (d12 - d11));
    }

    /* renamed from: k */
    public static float m136665k(float f11, float f12, @FloatRange(from = 0.0d, m969to = 1.0d) float f13) {
        return f11 + (f13 * (f12 - f11));
    }

    /* renamed from: l */
    public static int m136666l(int i11, int i12, @FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        return (int) (i11 + (f11 * (i12 - i11)));
    }

    /* renamed from: a */
    public static PointF m136655a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: e */
    public static boolean m136659e(float f11, float f12, float f13) {
        return f11 >= f12 && f11 <= f13;
    }

    /* renamed from: f */
    public static int m136660f(int i11, int i12) {
        int i13 = i11 / i12;
        return (((i11 ^ i12) >= 0) || i11 % i12 == 0) ? i13 : i13 - 1;
    }

    /* renamed from: b */
    public static double m136656b(double d11, double d12, double d13) {
        return Math.max(d12, Math.min(d13, d11));
    }

    /* renamed from: c */
    public static float m136657c(float f11, float f12, float f13) {
        return Math.max(f12, Math.min(f13, f11));
    }

    /* renamed from: d */
    public static int m136658d(int i11, int i12, int i13) {
        return Math.max(i12, Math.min(i13, i11));
    }

    /* renamed from: h */
    public static int m136662h(int i11, int i12) {
        return i11 - (i12 * m136660f(i11, i12));
    }

    /* renamed from: i */
    public static void m136663i(C32678i c32678i, Path path) {
        Path path2;
        path.reset();
        PointF pointFM132868b = c32678i.m132868b();
        path.moveTo(pointFM132868b.x, pointFM132868b.y);
        f129092a.set(pointFM132868b.x, pointFM132868b.y);
        int i11 = 0;
        while (i11 < c32678i.m132867a().size()) {
            C3040a c3040a = c32678i.m132867a().get(i11);
            PointF pointFM4826a = c3040a.m4826a();
            PointF pointFM4827b = c3040a.m4827b();
            PointF pointFM4828c = c3040a.m4828c();
            PointF pointF = f129092a;
            if (pointFM4826a.equals(pointF) && pointFM4827b.equals(pointFM4828c)) {
                path.lineTo(pointFM4828c.x, pointFM4828c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM4826a.x, pointFM4826a.y, pointFM4827b.x, pointFM4827b.y, pointFM4828c.x, pointFM4828c.y);
            }
            pointF.set(pointFM4828c.x, pointFM4828c.y);
            i11++;
            path = path2;
        }
        Path path3 = path;
        if (c32678i.m132870d()) {
            path3.close();
        }
    }

    /* renamed from: m */
    public static void m136667m(C3043d c3043d, int i11, List<C3043d> list, C3043d c3043d2, InterfaceC41806k interfaceC41806k) {
        if (c3043d.m4844c(interfaceC41806k.getName(), i11)) {
            list.add(c3043d2.m4842a(interfaceC41806k.getName()).m4851j(interfaceC41806k));
        }
    }
}
