package p222h0;

import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.List;
import p178d0.C5655a;
import p178d0.C5656b;
import p178d0.C5657c;
import p178d0.C5658d;
import p178d0.C5660f;
import p178d0.C5661g;
import p178d0.C5662h;
import p178d0.C5664j;
import p232i0.C6006j;
import p242j0.C6049k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5942d {
    /* renamed from: a */
    public static <T> List<a<T>> m20027a(JsonReader jsonReader, float f10, C3152k c3152k, InterfaceC5963n0<T> interfaceC5963n0) throws IOException {
        return C5971u.m20087a(jsonReader, c3152k, f10, interfaceC5963n0, false);
    }

    /* renamed from: e */
    public static C5656b m20031e(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return m20032f(jsonReader, c3152k, true);
    }

    /* renamed from: b */
    public static <T> List<a<T>> m20028b(JsonReader jsonReader, C3152k c3152k, InterfaceC5963n0<T> interfaceC5963n0) throws IOException {
        return C5971u.m20087a(jsonReader, c3152k, 1.0f, interfaceC5963n0, false);
    }

    /* renamed from: c */
    public static C5655a m20029c(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return new C5655a(m20028b(jsonReader, c3152k, C5948g.f18599a));
    }

    /* renamed from: d */
    public static C5664j m20030d(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return new C5664j(m20028b(jsonReader, c3152k, C5952i.f18604a));
    }

    /* renamed from: f */
    public static C5656b m20032f(JsonReader jsonReader, C3152k c3152k, boolean z9) throws IOException {
        return new C5656b(m20027a(jsonReader, z9 ? C6006j.m20243e() : 1.0f, c3152k, C5958l.f18621a));
    }

    /* renamed from: g */
    public static C5657c m20033g(JsonReader jsonReader, C3152k c3152k, int i9) throws IOException {
        return new C5657c(m20028b(jsonReader, c3152k, new C5964o(i9)));
    }

    /* renamed from: h */
    public static C5658d m20034h(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return new C5658d(m20028b(jsonReader, c3152k, C5968r.f18634a));
    }

    /* renamed from: i */
    public static C5660f m20035i(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return new C5660f(C5971u.m20087a(jsonReader, c3152k, C6006j.m20243e(), C5939b0.f18589a, true));
    }

    /* renamed from: j */
    public static C5661g m20036j(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return new C5661g((List<a<C6049k>>) m20028b(jsonReader, c3152k, C5949g0.f18600a));
    }

    /* renamed from: k */
    public static C5662h m20037k(JsonReader jsonReader, C3152k c3152k) throws IOException {
        return new C5662h(m20027a(jsonReader, C6006j.m20243e(), c3152k, C5951h0.f18602a));
    }
}
