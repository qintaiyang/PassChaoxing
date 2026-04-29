package p232i0;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.baidu.mapapi.map.WeightedLatLng;
import java.util.List;
import p024c0.C2635a;
import p024c0.C2638d;
import p190e0.C5786i;
import p407z.InterfaceC7850k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6005i {

    /* renamed from: a */
    public static final PointF f18714a = new PointF();

    /* renamed from: g */
    public static int m20232g(float f10, float f11) {
        return m20233h((int) f10, (int) f11);
    }

    /* renamed from: j */
    public static double m20235j(double d10, double d11, @FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) double d12) {
        return d10 + (d12 * (d11 - d10));
    }

    /* renamed from: k */
    public static float m20236k(float f10, float f11, @FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* renamed from: l */
    public static int m20237l(int i9, int i10, @FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        return (int) (i9 + (f10 * (i10 - i9)));
    }

    /* renamed from: a */
    public static PointF m20226a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: e */
    public static boolean m20230e(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    /* renamed from: f */
    public static int m20231f(int i9, int i10) {
        int i11 = i9 / i10;
        return (((i9 ^ i10) >= 0) || i9 % i10 == 0) ? i11 : i11 - 1;
    }

    /* renamed from: b */
    public static double m20227b(double d10, double d11, double d12) {
        return Math.max(d11, Math.min(d12, d10));
    }

    /* renamed from: c */
    public static float m20228c(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    /* renamed from: d */
    public static int m20229d(int i9, int i10, int i11) {
        return Math.max(i10, Math.min(i11, i9));
    }

    /* renamed from: h */
    public static int m20233h(int i9, int i10) {
        return i9 - (i10 * m20231f(i9, i10));
    }

    /* renamed from: i */
    public static void m20234i(C5786i c5786i, Path path) {
        Path path2;
        path.reset();
        PointF pointFM19386b = c5786i.m19386b();
        path.moveTo(pointFM19386b.x, pointFM19386b.y);
        f18714a.set(pointFM19386b.x, pointFM19386b.y);
        int i9 = 0;
        while (i9 < c5786i.m19385a().size()) {
            C2635a c2635a = c5786i.m19385a().get(i9);
            PointF pointFM2022a = c2635a.m2022a();
            PointF pointFM2023b = c2635a.m2023b();
            PointF pointFM2024c = c2635a.m2024c();
            PointF pointF = f18714a;
            if (pointFM2022a.equals(pointF) && pointFM2023b.equals(pointFM2024c)) {
                path.lineTo(pointFM2024c.x, pointFM2024c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM2022a.x, pointFM2022a.y, pointFM2023b.x, pointFM2023b.y, pointFM2024c.x, pointFM2024c.y);
            }
            pointF.set(pointFM2024c.x, pointFM2024c.y);
            i9++;
            path = path2;
        }
        Path path3 = path;
        if (c5786i.m19388d()) {
            path3.close();
        }
    }

    /* renamed from: m */
    public static void m20238m(C2638d c2638d, int i9, List<C2638d> list, C2638d c2638d2, InterfaceC7850k interfaceC7850k) {
        if (c2638d.m2040c(interfaceC7850k.getName(), i9)) {
            list.add(c2638d2.m2038a(interfaceC7850k.getName()).m2047j(interfaceC7850k));
        }
    }
}
