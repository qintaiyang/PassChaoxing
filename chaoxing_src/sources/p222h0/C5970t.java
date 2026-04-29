package p222h0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p232i0.C6005i;
import p232i0.C6006j;
import p342s4.C7181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5970t {

    /* renamed from: a */
    public static final float f18637a = 100.0f;

    /* renamed from: c */
    public static SparseArrayCompat<WeakReference<Interpolator>> f18639c;

    /* renamed from: b */
    public static final Interpolator f18638b = new LinearInterpolator();

    /* renamed from: d */
    public static JsonReader.C3168a f18640d = JsonReader.C3168a.m6257a(DispatchConstants.TIMESTAMP, "s", "e", "o", "i", "h", TypedValues.TransitionType.S_TO, C7181c.f22533T);

    /* renamed from: e */
    public static JsonReader.C3168a f18641e = JsonReader.C3168a.m6257a("x", "y");

    @Nullable
    /* renamed from: a */
    public static WeakReference<Interpolator> m20079a(int i9) {
        WeakReference<Interpolator> weakReference;
        synchronized (C5970t.class) {
            weakReference = m20085g().get(i9);
        }
        return weakReference;
    }

    /* renamed from: b */
    public static Interpolator m20080b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = C6005i.m20228c(pointF.x, -1.0f, 1.0f);
        pointF.y = C6005i.m20228c(pointF.y, -100.0f, 100.0f);
        pointF2.x = C6005i.m20228c(pointF2.x, -1.0f, 1.0f);
        float fM20228c = C6005i.m20228c(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM20228c;
        int iM20247i = C6006j.m20247i(pointF.x, pointF.y, pointF2.x, fM20228c);
        WeakReference<Interpolator> weakReferenceM20079a = m20079a(iM20247i);
        Interpolator interpolator = weakReferenceM20079a != null ? weakReferenceM20079a.get() : null;
        if (weakReferenceM20079a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            m20086h(iM20247i, new WeakReference(interpolatorCreate));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorCreate;
    }

    /* renamed from: c */
    public static <T> a<T> m20081c(JsonReader jsonReader, C3152k c3152k, float f10, InterfaceC5963n0<T> interfaceC5963n0, boolean z9, boolean z10) throws IOException {
        return (z9 && z10) ? m20083e(c3152k, jsonReader, f10, interfaceC5963n0) : z9 ? m20082d(c3152k, jsonReader, f10, interfaceC5963n0) : m20084f(jsonReader, f10, interfaceC5963n0);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> a<T> m20083e(C3152k c3152k, JsonReader jsonReader, float f10, InterfaceC5963n0<T> interfaceC5963n0) throws IOException {
        Interpolator interpolatorM20080b;
        Interpolator interpolatorM20080b2;
        Interpolator interpolatorM20080b3;
        T t9;
        Interpolator interpolator;
        PointF pointF;
        PointF pointF2;
        a<T> aVar;
        PointF pointF3;
        boolean z9;
        float f11;
        jsonReader.mo6245h();
        boolean z10 = false;
        PointF pointFM20076e = null;
        PointF pointFM20076e2 = null;
        PointF pointF4 = null;
        T tMo20014a = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        PointF pointFM20076e3 = null;
        PointF pointFM20076e4 = null;
        float fMo6256v = 0.0f;
        T tMo20014a2 = null;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18640d)) {
                case 0:
                    fMo6256v = (float) jsonReader.mo6256v();
                    break;
                case 1:
                    tMo20014a = interfaceC5963n0.mo20014a(jsonReader, f10);
                    break;
                case 2:
                    tMo20014a2 = interfaceC5963n0.mo20014a(jsonReader, f10);
                    break;
                case 3:
                    boolean z11 = z10;
                    if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_OBJECT) {
                        jsonReader.mo6245h();
                        float fMo6256v2 = 0.0f;
                        float fMo6256v3 = 0.0f;
                        float fMo6256v4 = 0.0f;
                        float fMo6256v5 = 0.0f;
                        while (jsonReader.mo6252p()) {
                            int iMo6250n0 = jsonReader.mo6250n0(f18641e);
                            if (iMo6250n0 == 0) {
                                pointF3 = pointF6;
                                JsonReader.Token tokenMo6248l0 = jsonReader.mo6248l0();
                                JsonReader.Token token = JsonReader.Token.NUMBER;
                                if (tokenMo6248l0 == token) {
                                    fMo6256v4 = (float) jsonReader.mo6256v();
                                    fMo6256v2 = fMo6256v4;
                                } else {
                                    jsonReader.mo6244g();
                                    fMo6256v2 = (float) jsonReader.mo6256v();
                                    fMo6256v4 = jsonReader.mo6248l0() == token ? (float) jsonReader.mo6256v() : fMo6256v2;
                                    jsonReader.mo6246i();
                                }
                            } else if (iMo6250n0 != 1) {
                                jsonReader.mo6253p0();
                            } else {
                                JsonReader.Token tokenMo6248l02 = jsonReader.mo6248l0();
                                JsonReader.Token token2 = JsonReader.Token.NUMBER;
                                if (tokenMo6248l02 == token2) {
                                    pointF3 = pointF6;
                                    fMo6256v5 = (float) jsonReader.mo6256v();
                                    fMo6256v3 = fMo6256v5;
                                } else {
                                    pointF3 = pointF6;
                                    jsonReader.mo6244g();
                                    fMo6256v3 = (float) jsonReader.mo6256v();
                                    fMo6256v5 = jsonReader.mo6248l0() == token2 ? (float) jsonReader.mo6256v() : fMo6256v3;
                                    jsonReader.mo6246i();
                                }
                            }
                            pointF6 = pointF3;
                        }
                        pointF4 = new PointF(fMo6256v2, fMo6256v3);
                        pointF5 = new PointF(fMo6256v4, fMo6256v5);
                        jsonReader.mo6247j();
                    } else {
                        pointFM20076e = C5969s.m20076e(jsonReader, f10);
                    }
                    z10 = z11;
                    break;
                case 4:
                    if (jsonReader.mo6248l0() != JsonReader.Token.BEGIN_OBJECT) {
                        pointFM20076e2 = C5969s.m20076e(jsonReader, f10);
                        break;
                    } else {
                        jsonReader.mo6245h();
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        float fMo6256v6 = 0.0f;
                        float fMo6256v7 = 0.0f;
                        while (jsonReader.mo6252p()) {
                            int iMo6250n02 = jsonReader.mo6250n0(f18641e);
                            if (iMo6250n02 != 0) {
                                z9 = z10;
                                if (iMo6250n02 != 1) {
                                    jsonReader.mo6253p0();
                                } else {
                                    JsonReader.Token tokenMo6248l03 = jsonReader.mo6248l0();
                                    JsonReader.Token token3 = JsonReader.Token.NUMBER;
                                    if (tokenMo6248l03 == token3) {
                                        fMo6256v7 = (float) jsonReader.mo6256v();
                                        f13 = fMo6256v7;
                                    } else {
                                        jsonReader.mo6244g();
                                        PointF pointF8 = pointFM20076e3;
                                        float fMo6256v8 = (float) jsonReader.mo6256v();
                                        fMo6256v7 = jsonReader.mo6248l0() == token3 ? (float) jsonReader.mo6256v() : fMo6256v8;
                                        jsonReader.mo6246i();
                                        pointFM20076e3 = pointF8;
                                        f13 = fMo6256v8;
                                    }
                                }
                            } else {
                                z9 = z10;
                                PointF pointF9 = pointFM20076e3;
                                JsonReader.Token tokenMo6248l04 = jsonReader.mo6248l0();
                                JsonReader.Token token4 = JsonReader.Token.NUMBER;
                                if (tokenMo6248l04 == token4) {
                                    pointFM20076e3 = pointF9;
                                    fMo6256v6 = (float) jsonReader.mo6256v();
                                    f12 = fMo6256v6;
                                } else {
                                    pointFM20076e3 = pointF9;
                                    jsonReader.mo6244g();
                                    float fMo6256v9 = (float) jsonReader.mo6256v();
                                    if (jsonReader.mo6248l0() == token4) {
                                        f11 = fMo6256v9;
                                        fMo6256v6 = (float) jsonReader.mo6256v();
                                    } else {
                                        f11 = fMo6256v9;
                                        fMo6256v6 = f11;
                                    }
                                    jsonReader.mo6246i();
                                    f12 = f11;
                                }
                            }
                            z10 = z9;
                        }
                        PointF pointF10 = new PointF(f12, f13);
                        PointF pointF11 = new PointF(fMo6256v6, fMo6256v7);
                        jsonReader.mo6247j();
                        pointF7 = pointF11;
                        pointF6 = pointF10;
                        break;
                    }
                case 5:
                    if (jsonReader.mo6241D() != 1) {
                        z10 = false;
                        break;
                    } else {
                        z10 = true;
                        break;
                    }
                case 6:
                    pointFM20076e3 = C5969s.m20076e(jsonReader, f10);
                    break;
                case 7:
                    pointFM20076e4 = C5969s.m20076e(jsonReader, f10);
                    break;
                default:
                    jsonReader.mo6253p0();
                    break;
            }
        }
        boolean z12 = z10;
        PointF pointF12 = pointF6;
        jsonReader.mo6247j();
        if (z12) {
            interpolator = f18638b;
            t9 = tMo20014a;
        } else {
            if (pointFM20076e != null && pointFM20076e2 != null) {
                interpolatorM20080b = m20080b(pointFM20076e, pointFM20076e2);
            } else {
                if (pointF4 != null && pointF5 != null && pointF12 != null && pointF7 != null) {
                    interpolatorM20080b2 = m20080b(pointF4, pointF12);
                    interpolatorM20080b3 = m20080b(pointF5, pointF7);
                    t9 = tMo20014a2;
                    interpolator = null;
                    if (interpolatorM20080b2 != null || interpolatorM20080b3 == null) {
                        pointF = pointFM20076e3;
                        pointF2 = pointFM20076e4;
                        aVar = new a<>(c3152k, tMo20014a, t9, interpolator, fMo6256v, (Float) null);
                    } else {
                        pointF2 = pointFM20076e4;
                        pointF = pointFM20076e3;
                        aVar = new a<>(c3152k, tMo20014a, t9, interpolatorM20080b2, interpolatorM20080b3, fMo6256v, (Float) null);
                    }
                    aVar.o = pointF;
                    aVar.p = pointF2;
                    return aVar;
                }
                interpolatorM20080b = f18638b;
            }
            interpolator = interpolatorM20080b;
            t9 = tMo20014a2;
        }
        interpolatorM20080b2 = null;
        interpolatorM20080b3 = null;
        if (interpolatorM20080b2 != null) {
            pointF = pointFM20076e3;
            pointF2 = pointFM20076e4;
            aVar = new a<>(c3152k, tMo20014a, t9, interpolator, fMo6256v, (Float) null);
        }
        aVar.o = pointF;
        aVar.p = pointF2;
        return aVar;
    }

    /* renamed from: g */
    public static SparseArrayCompat<WeakReference<Interpolator>> m20085g() {
        if (f18639c == null) {
            f18639c = new SparseArrayCompat<>();
        }
        return f18639c;
    }

    /* renamed from: h */
    public static void m20086h(int i9, WeakReference<Interpolator> weakReference) {
        synchronized (C5970t.class) {
            f18639c.put(i9, weakReference);
        }
    }

    /* renamed from: d */
    public static <T> a<T> m20082d(C3152k c3152k, JsonReader jsonReader, float f10, InterfaceC5963n0<T> interfaceC5963n0) throws IOException {
        Interpolator interpolatorM20080b;
        Interpolator interpolator;
        T t9;
        jsonReader.mo6245h();
        PointF pointFM20076e = null;
        PointF pointFM20076e2 = null;
        T tMo20014a = null;
        T tMo20014a2 = null;
        PointF pointFM20076e3 = null;
        PointF pointFM20076e4 = null;
        boolean z9 = false;
        float fMo6256v = 0.0f;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18640d)) {
                case 0:
                    fMo6256v = (float) jsonReader.mo6256v();
                    break;
                case 1:
                    tMo20014a2 = interfaceC5963n0.mo20014a(jsonReader, f10);
                    break;
                case 2:
                    tMo20014a = interfaceC5963n0.mo20014a(jsonReader, f10);
                    break;
                case 3:
                    pointFM20076e = C5969s.m20076e(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFM20076e2 = C5969s.m20076e(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.mo6241D() == 1) {
                        z9 = true;
                        break;
                    } else {
                        z9 = false;
                        break;
                    }
                case 6:
                    pointFM20076e3 = C5969s.m20076e(jsonReader, f10);
                    break;
                case 7:
                    pointFM20076e4 = C5969s.m20076e(jsonReader, f10);
                    break;
                default:
                    jsonReader.mo6253p0();
                    break;
            }
        }
        jsonReader.mo6247j();
        if (z9) {
            interpolator = f18638b;
            t9 = tMo20014a2;
        } else {
            if (pointFM20076e != null && pointFM20076e2 != null) {
                interpolatorM20080b = m20080b(pointFM20076e, pointFM20076e2);
            } else {
                interpolatorM20080b = f18638b;
            }
            interpolator = interpolatorM20080b;
            t9 = tMo20014a;
        }
        a<T> aVar = new a<>(c3152k, tMo20014a2, t9, interpolator, fMo6256v, (Float) null);
        aVar.o = pointFM20076e3;
        aVar.p = pointFM20076e4;
        return aVar;
    }

    /* renamed from: f */
    public static <T> a<T> m20084f(JsonReader jsonReader, float f10, InterfaceC5963n0<T> interfaceC5963n0) throws IOException {
        return new a<>(interfaceC5963n0.mo20014a(jsonReader, f10));
    }
}
