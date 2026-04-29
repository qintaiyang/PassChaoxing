package p222h0;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import p178d0.C5656b;
import p178d0.C5658d;
import p178d0.C5659e;
import p178d0.C5661g;
import p178d0.C5663i;
import p178d0.C5666l;
import p178d0.InterfaceC5667m;
import p242j0.C6049k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5940c {

    /* renamed from: a */
    public static final JsonReader.C3168a f18590a = JsonReader.C3168a.m6257a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b */
    public static final JsonReader.C3168a f18591b = JsonReader.C3168a.m6257a("k");

    /* renamed from: a */
    public static boolean m20019a(C5659e c5659e) {
        if (c5659e != null) {
            return c5659e.isStatic() && ((PointF) c5659e.mo19065b().get(0).b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m20020b(InterfaceC5667m<PointF, PointF> interfaceC5667m) {
        if (interfaceC5667m != null) {
            return !(interfaceC5667m instanceof C5663i) && interfaceC5667m.isStatic() && ((PointF) interfaceC5667m.mo19065b().get(0).b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m20021c(C5656b c5656b) {
        if (c5656b != null) {
            return c5656b.isStatic() && ((Float) ((a) c5656b.mo19065b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m20022d(C5661g c5661g) {
        if (c5661g != null) {
            return c5661g.isStatic() && ((C6049k) ((a) c5661g.mo19065b().get(0)).b).m20368a(1.0f, 1.0f);
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m20023e(C5656b c5656b) {
        if (c5656b != null) {
            return c5656b.isStatic() && ((Float) ((a) c5656b.mo19065b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m20024f(C5656b c5656b) {
        if (c5656b != null) {
            return c5656b.isStatic() && ((Float) ((a) c5656b.mo19065b().get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C5666l m20025g(JsonReader jsonReader, C3152k c3152k) throws IOException {
        C5656b c5656bM20032f;
        C3152k c3152k2 = c3152k;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z9 = jsonReader.mo6248l0() == JsonReader.Token.BEGIN_OBJECT;
        if (z9) {
            jsonReader.mo6245h();
        }
        C5656b c5656b = null;
        C5659e c5659eM20012a = null;
        InterfaceC5667m<PointF, PointF> interfaceC5667mM20013b = null;
        C5661g c5661gM20036j = null;
        C5656b c5656bM20032f2 = null;
        C5656b c5656bM20032f3 = null;
        C5658d c5658dM20034h = null;
        C5656b c5656bM20032f4 = null;
        C5656b c5656bM20032f5 = null;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18590a)) {
                case 0:
                    jsonReader.mo6245h();
                    while (jsonReader.mo6252p()) {
                        if (jsonReader.mo6250n0(f18591b) != 0) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            c5659eM20012a = C5936a.m20012a(jsonReader, c3152k);
                        }
                    }
                    jsonReader.mo6247j();
                    c3152k2 = c3152k;
                    break;
                case 1:
                    interfaceC5667mM20013b = C5936a.m20013b(jsonReader, c3152k);
                    c3152k2 = c3152k;
                    break;
                case 2:
                    c5661gM20036j = C5942d.m20036j(jsonReader, c3152k);
                    c3152k2 = c3152k;
                    break;
                case 3:
                    c3152k2.m6079a("Lottie doesn't support 3D layers.");
                    c5656bM20032f = C5942d.m20032f(jsonReader, c3152k2, false);
                    if (!c5656bM20032f.mo19065b().isEmpty()) {
                        c5656bM20032f.mo19065b().add(new a(c3152k2, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(c3152k2.m6084f())));
                    } else if (((a) c5656bM20032f.mo19065b().get(0)).b == null) {
                        c5656bM20032f.mo19065b().set(0, new a(c3152k, fValueOf, fValueOf, (Interpolator) null, 0.0f, Float.valueOf(c3152k.m6084f())));
                    }
                    c3152k2 = c3152k;
                    c5656b = c5656bM20032f;
                    break;
                case 4:
                    c5656bM20032f = C5942d.m20032f(jsonReader, c3152k2, false);
                    if (!c5656bM20032f.mo19065b().isEmpty()) {
                    }
                    c3152k2 = c3152k;
                    c5656b = c5656bM20032f;
                    break;
                case 5:
                    c5658dM20034h = C5942d.m20034h(jsonReader, c3152k);
                    break;
                case 6:
                    c5656bM20032f4 = C5942d.m20032f(jsonReader, c3152k2, false);
                    break;
                case 7:
                    c5656bM20032f5 = C5942d.m20032f(jsonReader, c3152k2, false);
                    break;
                case 8:
                    c5656bM20032f2 = C5942d.m20032f(jsonReader, c3152k2, false);
                    break;
                case 9:
                    c5656bM20032f3 = C5942d.m20032f(jsonReader, c3152k2, false);
                    break;
                default:
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                    break;
            }
        }
        if (z9) {
            jsonReader.mo6247j();
        }
        C5659e c5659e = m20019a(c5659eM20012a) ? null : c5659eM20012a;
        if (m20020b(interfaceC5667mM20013b)) {
            interfaceC5667mM20013b = null;
        }
        return new C5666l(c5659e, interfaceC5667mM20013b, m20022d(c5661gM20036j) ? null : c5661gM20036j, m20021c(c5656b) ? null : c5656b, c5658dM20034h, c5656bM20032f4, c5656bM20032f5, m20024f(c5656bM20032f2) ? null : c5656bM20032f2, m20023e(c5656bM20032f3) ? null : c5656bM20032f3);
    }
}
