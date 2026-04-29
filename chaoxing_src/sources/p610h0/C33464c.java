package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import p500d0.C32330b;
import p500d0.C32332d;
import p500d0.C32333e;
import p500d0.C32335g;
import p500d0.C32337i;
import p500d0.C32340l;
import p500d0.InterfaceC32341m;
import p669j0.C34998a;
import p669j0.C35008k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33464c {

    /* renamed from: a */
    public static final JsonReader.C3693a f128184a = JsonReader.C3693a.m9545a("a", "p", "s", "rz", "r", C26024o.f99856g, "so", "eo", "sk", "sa");

    /* renamed from: b */
    public static final JsonReader.C3693a f128185b = JsonReader.C3693a.m9545a("k");

    /* renamed from: a */
    public static boolean m135572a(C32333e c32333e) {
        if (c32333e != null) {
            return c32333e.isStatic() && c32333e.mo131786b().get(0).f132434b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m135573b(InterfaceC32341m<PointF, PointF> interfaceC32341m) {
        if (interfaceC32341m != null) {
            return !(interfaceC32341m instanceof C32337i) && interfaceC32341m.isStatic() && interfaceC32341m.mo131786b().get(0).f132434b.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static boolean m135574c(C32330b c32330b) {
        if (c32330b != null) {
            return c32330b.isStatic() && ((Float) ((C34998a) c32330b.mo131786b().get(0)).f132434b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static boolean m135575d(C32335g c32335g) {
        if (c32335g != null) {
            return c32335g.isStatic() && ((C35008k) ((C34998a) c32335g.mo131786b().get(0)).f132434b).m139019a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static boolean m135576e(C32330b c32330b) {
        if (c32330b != null) {
            return c32330b.isStatic() && ((Float) ((C34998a) c32330b.mo131786b().get(0)).f132434b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static boolean m135577f(C32330b c32330b) {
        if (c32330b != null) {
            return c32330b.isStatic() && ((Float) ((C34998a) c32330b.mo131786b().get(0)).f132434b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C32340l m135578g(JsonReader jsonReader, C3677k c3677k) throws IOException {
        C32330b c32330bM135585f;
        C3677k c3677k2 = c3677k;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z11 = jsonReader.mo9536l0() == JsonReader.Token.BEGIN_OBJECT;
        if (z11) {
            jsonReader.mo9533h();
        }
        C32330b c32330b = null;
        C32333e c32333eM135565a = null;
        InterfaceC32341m<PointF, PointF> interfaceC32341mM135566b = null;
        C32335g c32335gM135589j = null;
        C32330b c32330bM135585f2 = null;
        C32330b c32330bM135585f3 = null;
        C32332d c32332dM135587h = null;
        C32330b c32330bM135585f4 = null;
        C32330b c32330bM135585f5 = null;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128184a)) {
                case 0:
                    jsonReader.mo9533h();
                    while (jsonReader.mo9540p()) {
                        if (jsonReader.mo9538n0(f128185b) != 0) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            c32333eM135565a = C33460a.m135565a(jsonReader, c3677k);
                        }
                    }
                    jsonReader.mo9535j();
                    c3677k2 = c3677k;
                    break;
                case 1:
                    interfaceC32341mM135566b = C33460a.m135566b(jsonReader, c3677k);
                    c3677k2 = c3677k;
                    break;
                case 2:
                    c32335gM135589j = C33466d.m135589j(jsonReader, c3677k);
                    c3677k2 = c3677k;
                    break;
                case 3:
                    c3677k2.m9368a("Lottie doesn't support 3D layers.");
                    c32330bM135585f = C33466d.m135585f(jsonReader, c3677k2, false);
                    if (!c32330bM135585f.mo131786b().isEmpty()) {
                        c32330bM135585f.mo131786b().add(new C34998a(c3677k2, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c3677k2.m9373f())));
                    } else if (((C34998a) c32330bM135585f.mo131786b().get(0)).f132434b == 0) {
                        c32330bM135585f.mo131786b().set(0, new C34998a(c3677k, fValueOf, fValueOf, null, 0.0f, Float.valueOf(c3677k.m9373f())));
                    }
                    c3677k2 = c3677k;
                    c32330b = c32330bM135585f;
                    break;
                case 4:
                    c32330bM135585f = C33466d.m135585f(jsonReader, c3677k2, false);
                    if (!c32330bM135585f.mo131786b().isEmpty()) {
                    }
                    c3677k2 = c3677k;
                    c32330b = c32330bM135585f;
                    break;
                case 5:
                    c32332dM135587h = C33466d.m135587h(jsonReader, c3677k);
                    break;
                case 6:
                    c32330bM135585f4 = C33466d.m135585f(jsonReader, c3677k2, false);
                    break;
                case 7:
                    c32330bM135585f5 = C33466d.m135585f(jsonReader, c3677k2, false);
                    break;
                case 8:
                    c32330bM135585f2 = C33466d.m135585f(jsonReader, c3677k2, false);
                    break;
                case 9:
                    c32330bM135585f3 = C33466d.m135585f(jsonReader, c3677k2, false);
                    break;
                default:
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                    break;
            }
        }
        if (z11) {
            jsonReader.mo9535j();
        }
        C32333e c32333e = m135572a(c32333eM135565a) ? null : c32333eM135565a;
        if (m135573b(interfaceC32341mM135566b)) {
            interfaceC32341mM135566b = null;
        }
        return new C32340l(c32333e, interfaceC32341mM135566b, m135575d(c32335gM135589j) ? null : c32335gM135589j, m135574c(c32330b) ? null : c32330b, c32332dM135587h, c32330bM135585f4, c32330bM135585f5, m135577f(c32330bM135585f2) ? null : c32330bM135585f2, m135576e(c32330bM135585f3) ? null : c32330bM135585f3);
    }
}
