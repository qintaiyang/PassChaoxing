package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.List;
import p500d0.C32329a;
import p500d0.C32330b;
import p500d0.C32331c;
import p500d0.C32332d;
import p500d0.C32334f;
import p500d0.C32335g;
import p500d0.C32336h;
import p500d0.C32338j;
import p641i0.C33739j;
import p669j0.C34998a;
import p669j0.C35008k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33466d {
    /* renamed from: a */
    public static <T> List<C34998a<T>> m135580a(JsonReader jsonReader, float f11, C3677k c3677k, InterfaceC33487n0<T> interfaceC33487n0) throws IOException {
        return C33495u.m135640a(jsonReader, c3677k, f11, interfaceC33487n0, false);
    }

    /* renamed from: e */
    public static C32330b m135584e(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return m135585f(jsonReader, c3677k, true);
    }

    /* renamed from: b */
    public static <T> List<C34998a<T>> m135581b(JsonReader jsonReader, C3677k c3677k, InterfaceC33487n0<T> interfaceC33487n0) throws IOException {
        return C33495u.m135640a(jsonReader, c3677k, 1.0f, interfaceC33487n0, false);
    }

    /* renamed from: c */
    public static C32329a m135582c(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return new C32329a(m135581b(jsonReader, c3677k, C33472g.f128193a));
    }

    /* renamed from: d */
    public static C32338j m135583d(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return new C32338j(m135581b(jsonReader, c3677k, C33476i.f128198a));
    }

    /* renamed from: f */
    public static C32330b m135585f(JsonReader jsonReader, C3677k c3677k, boolean z11) throws IOException {
        return new C32330b(m135580a(jsonReader, z11 ? C33739j.m136672e() : 1.0f, c3677k, C33482l.f128215a));
    }

    /* renamed from: g */
    public static C32331c m135586g(JsonReader jsonReader, C3677k c3677k, int i11) throws IOException {
        return new C32331c(m135581b(jsonReader, c3677k, new C33488o(i11)));
    }

    /* renamed from: h */
    public static C32332d m135587h(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return new C32332d(m135581b(jsonReader, c3677k, C33492r.f128228a));
    }

    /* renamed from: i */
    public static C32334f m135588i(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return new C32334f(C33495u.m135640a(jsonReader, c3677k, C33739j.m136672e(), C33463b0.f128183a, true));
    }

    /* renamed from: j */
    public static C32335g m135589j(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return new C32335g((List<C34998a<C35008k>>) m135581b(jsonReader, c3677k, C33473g0.f128194a));
    }

    /* renamed from: k */
    public static C32336h m135590k(JsonReader jsonReader, C3677k c3677k) throws IOException {
        return new C32336h(m135580a(jsonReader, C33739j.m136672e(), c3677k, C33475h0.f128196a));
    }
}
