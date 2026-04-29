package p1035w1;

import com.alibaba.fastjson2.util.C4251i0;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p037b1.InterfaceC2842g;
import p037b1.InterfaceC2844i;
import p037b1.InterfaceC2845j;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.d7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40926d7 {

    /* renamed from: a */
    public static C41043s3 f148899a = C41043s3.f149170a;

    /* renamed from: a */
    public static <T> AbstractC40927e m166040a(String str, InterfaceC2842g<T> interfaceC2842g) {
        return f148899a.m166159j(str, interfaceC2842g);
    }

    /* renamed from: b */
    public static <T> AbstractC40927e m166041b(String str, InterfaceC2844i<T> interfaceC2844i) {
        return f148899a.m166160k(str, interfaceC2844i);
    }

    /* renamed from: c */
    public static <T> AbstractC40927e m166042c(String str, InterfaceC2845j<T> interfaceC2845j) {
        return f148899a.m166161l(str, interfaceC2845j);
    }

    /* renamed from: d */
    public static <T, V> AbstractC40927e m166043d(String str, Class<V> cls, Function<T, V> function) {
        return f148899a.m166162m(str, cls, function);
    }

    /* renamed from: e */
    public static <T, V> AbstractC40927e m166044e(String str, Type type, Class<V> cls, Function<T, V> function) {
        return f148899a.m166164o(str, type, cls, function);
    }

    /* renamed from: f */
    public static <T> AbstractC40927e m166045f(String str, Function<T, String> function) {
        return f148899a.m166162m(str, String.class, function);
    }

    /* renamed from: g */
    public static <T> AbstractC40927e m166046g(String str, Predicate<T> predicate) {
        return f148899a.m166165p(str, predicate);
    }

    /* renamed from: h */
    public static <T> AbstractC40927e m166047h(String str, ToDoubleFunction<T> toDoubleFunction) {
        return f148899a.m166166q(str, toDoubleFunction);
    }

    /* renamed from: i */
    public static <T> AbstractC40927e m166048i(String str, ToIntFunction<T> toIntFunction) {
        return f148899a.m166167r(str, toIntFunction);
    }

    /* renamed from: j */
    public static <T> AbstractC40927e m166049j(String str, ToLongFunction<T> toLongFunction) {
        return f148899a.m166168s(str, toLongFunction);
    }

    /* renamed from: k */
    public static <T, V> AbstractC40927e m166050k(String str, Class<V> cls, Function<T, List<V>> function) {
        return f148899a.m166164o(str, new C4251i0(List.class, cls), List.class, function);
    }

    /* renamed from: l */
    public static InterfaceC41010o2 m166051l(Class cls) {
        return f148899a.m166172w(cls);
    }

    /* renamed from: m */
    public static InterfaceC41010o2 m166052m(Class cls, long j11, AbstractC40927e... abstractC40927eArr) {
        return f148899a.m166175z(cls, j11, abstractC40927eArr);
    }

    /* renamed from: n */
    public static InterfaceC41010o2 m166053n(Class cls, AbstractC40927e... abstractC40927eArr) {
        return f148899a.m166148A(cls, abstractC40927eArr);
    }

    /* renamed from: o */
    public static InterfaceC41010o2 m166054o(AbstractC40927e... abstractC40927eArr) {
        return f148899a.m166150C(abstractC40927eArr);
    }

    /* renamed from: p */
    public static InterfaceC41010o2 m166055p(Class cls, AbstractC40927e... abstractC40927eArr) {
        return f148899a.m166148A(cls, abstractC40927eArr);
    }

    /* renamed from: q */
    public static InterfaceC41010o2 m166056q(Class cls) {
        return C41043s3.f149170a.m166172w(cls);
    }

    /* renamed from: r */
    public static <T> InterfaceC41010o2 m166057r(ToIntFunction toIntFunction) {
        return f148899a.m166150C(new C41040s0("toInt", 0, C41821c.f151788o, null, null, null, toIntFunction));
    }

    /* renamed from: s */
    public static <T> InterfaceC41010o2 m166058s(ToLongFunction toLongFunction) {
        return f148899a.m166150C(new C40893a1("toLong", 0, C41821c.f151788o, null, null, null, toLongFunction));
    }

    /* renamed from: t */
    public static <T> InterfaceC41010o2 m166059t(Function<T, String> function) {
        C41043s3 c41043s3 = f148899a;
        return c41043s3.m166150C(c41043s3.m166170u(null, null, "toString", 0, C41821c.f151788o, null, null, String.class, String.class, null, function));
    }
}
