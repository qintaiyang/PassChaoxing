package p379w1;

import b1.g;
import b1.i;
import b1.j;
import com.alibaba.fastjson2.util.C3725i0;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.d7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7493d7 {

    /* renamed from: a */
    public static C7610s3 f23242a = C7610s3.f23513a;

    /* renamed from: a */
    public static <T> AbstractC7494e m24984a(String str, g<T> gVar) {
        return f23242a.m25103j(str, gVar);
    }

    /* renamed from: b */
    public static <T> AbstractC7494e m24985b(String str, i<T> iVar) {
        return f23242a.m25104k(str, iVar);
    }

    /* renamed from: c */
    public static <T> AbstractC7494e m24986c(String str, j<T> jVar) {
        return f23242a.m25105l(str, jVar);
    }

    /* renamed from: d */
    public static <T, V> AbstractC7494e m24987d(String str, Class<V> cls, Function<T, V> function) {
        return f23242a.m25106m(str, cls, function);
    }

    /* renamed from: e */
    public static <T, V> AbstractC7494e m24988e(String str, Type type, Class<V> cls, Function<T, V> function) {
        return f23242a.m25108o(str, type, cls, function);
    }

    /* renamed from: f */
    public static <T> AbstractC7494e m24989f(String str, Function<T, String> function) {
        return f23242a.m25106m(str, String.class, function);
    }

    /* renamed from: g */
    public static <T> AbstractC7494e m24990g(String str, Predicate<T> predicate) {
        return f23242a.m25109p(str, predicate);
    }

    /* renamed from: h */
    public static <T> AbstractC7494e m24991h(String str, ToDoubleFunction<T> toDoubleFunction) {
        return f23242a.m25110q(str, toDoubleFunction);
    }

    /* renamed from: i */
    public static <T> AbstractC7494e m24992i(String str, ToIntFunction<T> toIntFunction) {
        return f23242a.m25111r(str, toIntFunction);
    }

    /* renamed from: j */
    public static <T> AbstractC7494e m24993j(String str, ToLongFunction<T> toLongFunction) {
        return f23242a.m25112s(str, toLongFunction);
    }

    /* renamed from: k */
    public static <T, V> AbstractC7494e m24994k(String str, Class<V> cls, Function<T, List<V>> function) {
        return f23242a.m25108o(str, new C3725i0(List.class, cls), List.class, function);
    }

    /* renamed from: l */
    public static InterfaceC7577o2 m24995l(Class cls) {
        return f23242a.m25116w(cls);
    }

    /* renamed from: m */
    public static InterfaceC7577o2 m24996m(Class cls, long j9, AbstractC7494e... abstractC7494eArr) {
        return f23242a.m25119z(cls, j9, abstractC7494eArr);
    }

    /* renamed from: n */
    public static InterfaceC7577o2 m24997n(Class cls, AbstractC7494e... abstractC7494eArr) {
        return f23242a.m25092A(cls, abstractC7494eArr);
    }

    /* renamed from: o */
    public static InterfaceC7577o2 m24998o(AbstractC7494e... abstractC7494eArr) {
        return f23242a.m25094C(abstractC7494eArr);
    }

    /* renamed from: p */
    public static InterfaceC7577o2 m24999p(Class cls, AbstractC7494e... abstractC7494eArr) {
        return f23242a.m25092A(cls, abstractC7494eArr);
    }

    /* renamed from: q */
    public static InterfaceC7577o2 m25000q(Class cls) {
        return C7610s3.f23513a.m25116w(cls);
    }

    /* renamed from: r */
    public static <T> InterfaceC7577o2 m25001r(ToIntFunction toIntFunction) {
        return f23242a.m25094C(new C7607s0("toInt", 0, C7865c.f24528o, null, null, null, toIntFunction));
    }

    /* renamed from: s */
    public static <T> InterfaceC7577o2 m25002s(ToLongFunction toLongFunction) {
        return f23242a.m25094C(new C7460a1("toLong", 0, C7865c.f24528o, null, null, null, toLongFunction));
    }

    /* renamed from: t */
    public static <T> InterfaceC7577o2 m25003t(Function<T, String> function) {
        C7610s3 c7610s3 = f23242a;
        return c7610s3.m25094C(c7610s3.m25114u(null, null, "toString", 0, C7865c.f24528o, null, null, String.class, String.class, null, function));
    }
}
