package p610h0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p641i0.C33738i;
import p641i0.C33739j;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33494t {

    /* renamed from: a */
    public static final float f128231a = 100.0f;

    /* renamed from: c */
    public static SparseArrayCompat<WeakReference<Interpolator>> f128233c;

    /* renamed from: b */
    public static final Interpolator f128232b = new LinearInterpolator();

    /* renamed from: d */
    public static JsonReader.C3693a f128234d = JsonReader.C3693a.m9545a("t", "s", "e", C26024o.f99856g, "i", "h", "to", "ti");

    /* renamed from: e */
    public static JsonReader.C3693a f128235e = JsonReader.C3693a.m9545a("x", "y");

    @Nullable
    /* renamed from: a */
    public static WeakReference<Interpolator> m135632a(int i11) {
        WeakReference<Interpolator> weakReference;
        synchronized (C33494t.class) {
            weakReference = m135638g().get(i11);
        }
        return weakReference;
    }

    /* renamed from: b */
    public static Interpolator m135633b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = C33738i.m136657c(pointF.x, -1.0f, 1.0f);
        pointF.y = C33738i.m136657c(pointF.y, -100.0f, 100.0f);
        pointF2.x = C33738i.m136657c(pointF2.x, -1.0f, 1.0f);
        float fM136657c = C33738i.m136657c(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM136657c;
        int iM136676i = C33739j.m136676i(pointF.x, pointF.y, pointF2.x, fM136657c);
        WeakReference<Interpolator> weakReferenceM135632a = m135632a(iM136676i);
        Interpolator interpolator = weakReferenceM135632a != null ? weakReferenceM135632a.get() : null;
        if (weakReferenceM135632a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e11) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e11.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            m135639h(iM136676i, new WeakReference(interpolatorCreate));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorCreate;
    }

    /* renamed from: c */
    public static <T> C34998a<T> m135634c(JsonReader jsonReader, C3677k c3677k, float f11, InterfaceC33487n0<T> interfaceC33487n0, boolean z11, boolean z12) throws IOException {
        return (z11 && z12) ? m135636e(c3677k, jsonReader, f11, interfaceC33487n0) : z11 ? m135635d(c3677k, jsonReader, f11, interfaceC33487n0) : m135637f(jsonReader, f11, interfaceC33487n0);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> C34998a<T> m135636e(C3677k c3677k, JsonReader jsonReader, float f11, InterfaceC33487n0<T> interfaceC33487n0) throws IOException {
        Interpolator interpolatorM135633b;
        Interpolator interpolatorM135633b2;
        Interpolator interpolatorM135633b3;
        T t11;
        Interpolator interpolator;
        PointF pointF;
        PointF pointF2;
        C34998a<T> c34998a;
        PointF pointF3;
        boolean z11;
        float f12;
        jsonReader.mo9533h();
        boolean z12 = false;
        PointF pointFM135629e = null;
        PointF pointFM135629e2 = null;
        PointF pointF4 = null;
        T tMo135567a = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        PointF pointFM135629e3 = null;
        PointF pointFM135629e4 = null;
        float fMo9544v = 0.0f;
        T tMo135567a2 = null;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128234d)) {
                case 0:
                    fMo9544v = (float) jsonReader.mo9544v();
                    break;
                case 1:
                    tMo135567a = interfaceC33487n0.mo135567a(jsonReader, f11);
                    break;
                case 2:
                    tMo135567a2 = interfaceC33487n0.mo135567a(jsonReader, f11);
                    break;
                case 3:
                    boolean z13 = z12;
                    if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.mo9533h();
                        float fMo9544v2 = 0.0f;
                        float fMo9544v3 = 0.0f;
                        float fMo9544v4 = 0.0f;
                        float fMo9544v5 = 0.0f;
                        while (jsonReader.mo9540p()) {
                            int iMo9538n0 = jsonReader.mo9538n0(f128235e);
                            if (iMo9538n0 == 0) {
                                pointF3 = pointF6;
                                JsonReader.Token tokenMo9536l0 = jsonReader.mo9536l0();
                                JsonReader.Token token = JsonReader.Token.NUMBER;
                                if (tokenMo9536l0 == token) {
                                    fMo9544v4 = (float) jsonReader.mo9544v();
                                    fMo9544v2 = fMo9544v4;
                                } else {
                                    jsonReader.mo9532g();
                                    fMo9544v2 = (float) jsonReader.mo9544v();
                                    fMo9544v4 = jsonReader.mo9536l0() == token ? (float) jsonReader.mo9544v() : fMo9544v2;
                                    jsonReader.mo9534i();
                                }
                            } else if (iMo9538n0 != 1) {
                                jsonReader.mo9541p0();
                            } else {
                                JsonReader.Token tokenMo9536l02 = jsonReader.mo9536l0();
                                JsonReader.Token token2 = JsonReader.Token.NUMBER;
                                if (tokenMo9536l02 == token2) {
                                    pointF3 = pointF6;
                                    fMo9544v5 = (float) jsonReader.mo9544v();
                                    fMo9544v3 = fMo9544v5;
                                } else {
                                    pointF3 = pointF6;
                                    jsonReader.mo9532g();
                                    fMo9544v3 = (float) jsonReader.mo9544v();
                                    fMo9544v5 = jsonReader.mo9536l0() == token2 ? (float) jsonReader.mo9544v() : fMo9544v3;
                                    jsonReader.mo9534i();
                                }
                            }
                            pointF6 = pointF3;
                        }
                        pointF4 = new PointF(fMo9544v2, fMo9544v3);
                        pointF5 = new PointF(fMo9544v4, fMo9544v5);
                        jsonReader.mo9535j();
                    } else {
                        pointFM135629e = C33493s.m135629e(jsonReader, f11);
                    }
                    z12 = z13;
                    break;
                case 4:
                    if (jsonReader.mo9536l0() != JsonReader.Token.BEGIN_OBJECT) {
                        pointFM135629e2 = C33493s.m135629e(jsonReader, f11);
                        break;
                    } else {
                        jsonReader.mo9533h();
                        float f13 = 0.0f;
                        float f14 = 0.0f;
                        float fMo9544v6 = 0.0f;
                        float fMo9544v7 = 0.0f;
                        while (jsonReader.mo9540p()) {
                            int iMo9538n02 = jsonReader.mo9538n0(f128235e);
                            if (iMo9538n02 != 0) {
                                z11 = z12;
                                if (iMo9538n02 != 1) {
                                    jsonReader.mo9541p0();
                                } else {
                                    JsonReader.Token tokenMo9536l03 = jsonReader.mo9536l0();
                                    JsonReader.Token token3 = JsonReader.Token.NUMBER;
                                    if (tokenMo9536l03 == token3) {
                                        fMo9544v7 = (float) jsonReader.mo9544v();
                                        f14 = fMo9544v7;
                                    } else {
                                        jsonReader.mo9532g();
                                        PointF pointF8 = pointFM135629e3;
                                        float fMo9544v8 = (float) jsonReader.mo9544v();
                                        fMo9544v7 = jsonReader.mo9536l0() == token3 ? (float) jsonReader.mo9544v() : fMo9544v8;
                                        jsonReader.mo9534i();
                                        pointFM135629e3 = pointF8;
                                        f14 = fMo9544v8;
                                    }
                                }
                            } else {
                                z11 = z12;
                                PointF pointF9 = pointFM135629e3;
                                JsonReader.Token tokenMo9536l04 = jsonReader.mo9536l0();
                                JsonReader.Token token4 = JsonReader.Token.NUMBER;
                                if (tokenMo9536l04 == token4) {
                                    pointFM135629e3 = pointF9;
                                    fMo9544v6 = (float) jsonReader.mo9544v();
                                    f13 = fMo9544v6;
                                } else {
                                    pointFM135629e3 = pointF9;
                                    jsonReader.mo9532g();
                                    float fMo9544v9 = (float) jsonReader.mo9544v();
                                    if (jsonReader.mo9536l0() == token4) {
                                        f12 = fMo9544v9;
                                        fMo9544v6 = (float) jsonReader.mo9544v();
                                    } else {
                                        f12 = fMo9544v9;
                                        fMo9544v6 = f12;
                                    }
                                    jsonReader.mo9534i();
                                    f13 = f12;
                                }
                            }
                            z12 = z11;
                        }
                        PointF pointF10 = new PointF(f13, f14);
                        PointF pointF11 = new PointF(fMo9544v6, fMo9544v7);
                        jsonReader.mo9535j();
                        pointF7 = pointF11;
                        pointF6 = pointF10;
                        break;
                    }
                case 5:
                    if (jsonReader.mo9529D() != 1) {
                        z12 = false;
                        break;
                    } else {
                        z12 = true;
                        break;
                    }
                case 6:
                    pointFM135629e3 = C33493s.m135629e(jsonReader, f11);
                    break;
                case 7:
                    pointFM135629e4 = C33493s.m135629e(jsonReader, f11);
                    break;
                default:
                    jsonReader.mo9541p0();
                    break;
            }
        }
        boolean z14 = z12;
        PointF pointF12 = pointF6;
        jsonReader.mo9535j();
        if (z14) {
            interpolator = f128232b;
            t11 = tMo135567a;
        } else {
            if (pointFM135629e != null && pointFM135629e2 != null) {
                interpolatorM135633b = m135633b(pointFM135629e, pointFM135629e2);
            } else {
                if (pointF4 != null && pointF5 != null && pointF12 != null && pointF7 != null) {
                    interpolatorM135633b2 = m135633b(pointF4, pointF12);
                    interpolatorM135633b3 = m135633b(pointF5, pointF7);
                    t11 = tMo135567a2;
                    interpolator = null;
                    if (interpolatorM135633b2 != null || interpolatorM135633b3 == null) {
                        pointF = pointFM135629e3;
                        pointF2 = pointFM135629e4;
                        c34998a = new C34998a<>(c3677k, tMo135567a, t11, interpolator, fMo9544v, null);
                    } else {
                        pointF2 = pointFM135629e4;
                        pointF = pointFM135629e3;
                        c34998a = new C34998a<>(c3677k, tMo135567a, t11, interpolatorM135633b2, interpolatorM135633b3, fMo9544v, null);
                    }
                    c34998a.f132447o = pointF;
                    c34998a.f132448p = pointF2;
                    return c34998a;
                }
                interpolatorM135633b = f128232b;
            }
            interpolator = interpolatorM135633b;
            t11 = tMo135567a2;
        }
        interpolatorM135633b2 = null;
        interpolatorM135633b3 = null;
        if (interpolatorM135633b2 != null) {
            pointF = pointFM135629e3;
            pointF2 = pointFM135629e4;
            c34998a = new C34998a<>(c3677k, tMo135567a, t11, interpolator, fMo9544v, null);
        }
        c34998a.f132447o = pointF;
        c34998a.f132448p = pointF2;
        return c34998a;
    }

    /* renamed from: g */
    public static SparseArrayCompat<WeakReference<Interpolator>> m135638g() {
        if (f128233c == null) {
            f128233c = new SparseArrayCompat<>();
        }
        return f128233c;
    }

    /* renamed from: h */
    public static void m135639h(int i11, WeakReference<Interpolator> weakReference) {
        synchronized (C33494t.class) {
            f128233c.put(i11, weakReference);
        }
    }

    /* renamed from: d */
    public static <T> C34998a<T> m135635d(C3677k c3677k, JsonReader jsonReader, float f11, InterfaceC33487n0<T> interfaceC33487n0) throws IOException {
        Interpolator interpolatorM135633b;
        Interpolator interpolator;
        T t11;
        jsonReader.mo9533h();
        PointF pointFM135629e = null;
        PointF pointFM135629e2 = null;
        T tMo135567a = null;
        T tMo135567a2 = null;
        PointF pointFM135629e3 = null;
        PointF pointFM135629e4 = null;
        boolean z11 = false;
        float fMo9544v = 0.0f;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128234d)) {
                case 0:
                    fMo9544v = (float) jsonReader.mo9544v();
                    break;
                case 1:
                    tMo135567a2 = interfaceC33487n0.mo135567a(jsonReader, f11);
                    break;
                case 2:
                    tMo135567a = interfaceC33487n0.mo135567a(jsonReader, f11);
                    break;
                case 3:
                    pointFM135629e = C33493s.m135629e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFM135629e2 = C33493s.m135629e(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.mo9529D() == 1) {
                        z11 = true;
                        break;
                    } else {
                        z11 = false;
                        break;
                    }
                case 6:
                    pointFM135629e3 = C33493s.m135629e(jsonReader, f11);
                    break;
                case 7:
                    pointFM135629e4 = C33493s.m135629e(jsonReader, f11);
                    break;
                default:
                    jsonReader.mo9541p0();
                    break;
            }
        }
        jsonReader.mo9535j();
        if (z11) {
            interpolator = f128232b;
            t11 = tMo135567a2;
        } else {
            if (pointFM135629e != null && pointFM135629e2 != null) {
                interpolatorM135633b = m135633b(pointFM135629e, pointFM135629e2);
            } else {
                interpolatorM135633b = f128232b;
            }
            interpolator = interpolatorM135633b;
            t11 = tMo135567a;
        }
        C34998a<T> c34998a = new C34998a<>(c3677k, tMo135567a2, t11, interpolator, fMo9544v, null);
        c34998a.f132447o = pointFM135629e3;
        c34998a.f132448p = pointFM135629e4;
        return c34998a;
    }

    /* renamed from: f */
    public static <T> C34998a<T> m135637f(JsonReader jsonReader, float f11, InterfaceC33487n0<T> interfaceC33487n0) throws IOException {
        return new C34998a<>(interfaceC33487n0.mo135567a(jsonReader, f11));
    }
}
