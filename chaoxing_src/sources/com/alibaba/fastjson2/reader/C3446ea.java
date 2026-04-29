package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongFunction;
import java.util.function.ObjDoubleConsumer;
import java.util.function.ObjIntConsumer;
import java.util.function.ObjLongConsumer;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.ea */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3446ea {
    /* renamed from: a */
    public static <T, U, R> InterfaceC3618u3<T> m7501a(BiFunction<T, U, R> biFunction, AbstractC3504k abstractC3504k, AbstractC3504k abstractC3504k2) {
        throw new JSONException("TODO");
    }

    /* renamed from: b */
    public static <T> InterfaceC3618u3<T> m7502b(Function<Map<Long, Object>, T> function, AbstractC3504k... abstractC3504kArr) {
        return C3532m5.f6650a.m7642P(null, function, abstractC3504kArr);
    }

    /* renamed from: c */
    public static AbstractC3504k m7503c(String str, Class cls) {
        return C3532m5.f6650a.m7653l(null, str, cls, cls, null);
    }

    /* renamed from: d */
    public static <T, V> AbstractC3504k m7504d(String str, Class<V> cls, BiConsumer<T, V> biConsumer) {
        return C3532m5.f6650a.m7658q(str, cls, cls, null, biConsumer);
    }

    /* renamed from: e */
    public static <T, U> AbstractC3504k m7505e(String str, Type type, BiConsumer<T, U> biConsumer, InterfaceC3618u3<U> interfaceC3618u3) {
        return new C3672z2(interfaceC3618u3, biConsumer, type, str);
    }

    /* renamed from: f */
    public static <T> AbstractC3504k m7506f(String str, b1.a<T> aVar) {
        return new C3448f0(str, 0, null, null, aVar);
    }

    /* renamed from: g */
    public static <T> AbstractC3504k m7507g(String str, b1.b<T> bVar) {
        return new C3474h2(str, 0, null, null, bVar);
    }

    /* renamed from: h */
    public static <T> AbstractC3504k m7508h(String str, b1.c<T> cVar) {
        return new C3494j0(str, 0, null, null, null, null, cVar);
    }

    /* renamed from: i */
    public static <T> AbstractC3504k m7509i(String str, ObjDoubleConsumer<T> objDoubleConsumer) {
        return new C3604t0(str, 0, null, null, null, objDoubleConsumer);
    }

    /* renamed from: j */
    public static <T> AbstractC3504k m7510j(String str, b1.d<T> dVar) {
        return new C3659y0(str, 0, null, null, null, dVar);
    }

    /* renamed from: k */
    public static <T> AbstractC3504k m7511k(String str, ObjIntConsumer<T> objIntConsumer) {
        return new C3583r1(str, 0, null, null, null, objIntConsumer);
    }

    /* renamed from: l */
    public static <T, V> AbstractC3504k m7512l(String str, Type type, Supplier<List<V>> supplier, BiConsumer<T, List<V>> biConsumer) {
        return new C3518l2(supplier, null, biConsumer, type, str);
    }

    /* renamed from: m */
    public static <T, V> AbstractC3504k m7513m(String str, Type type, Supplier<List<V>> supplier, BiConsumer<T, List<V>> biConsumer, InterfaceC3618u3<V> interfaceC3618u3) {
        return new C3518l2(supplier, interfaceC3618u3, biConsumer, type, str);
    }

    /* renamed from: n */
    public static <T> AbstractC3504k m7514n(String str, ObjLongConsumer<T> objLongConsumer) {
        return new C3390a2(str, 0, null, null, null, objLongConsumer);
    }

    /* renamed from: o */
    public static <T> AbstractC3504k m7515o(String str, b1.e<T> eVar) {
        return new C3484i1(str, 0, 0L, null, null, null, null, null, eVar);
    }

    /* renamed from: p */
    public static <T> AbstractC3504k m7516p(String str, BiConsumer<T, String> biConsumer) {
        return C3532m5.f6650a.m7658q(str, String.class, String.class, null, biConsumer);
    }

    /* renamed from: q */
    public static <T> InterfaceC3618u3<T> m7517q(Class<T> cls, Supplier<T> supplier, AbstractC3504k... abstractC3504kArr) {
        return C3532m5.f6650a.m7636J(cls, supplier, abstractC3504kArr);
    }

    /* renamed from: r */
    public static <T> InterfaceC3618u3<T> m7518r(Class<T> cls) {
        return C3532m5.f6650a.m7632F(cls);
    }

    /* renamed from: s */
    public static <T> InterfaceC3618u3<T> m7519s(Class<T> cls, Supplier<T> supplier, AbstractC3504k... abstractC3504kArr) {
        return C3532m5.f6650a.m7636J(cls, supplier, abstractC3504kArr);
    }

    /* renamed from: t */
    public static <T> InterfaceC3618u3<T> m7520t(Supplier<T> supplier, AbstractC3504k... abstractC3504kArr) {
        return C3532m5.f6650a.m7636J(null, supplier, abstractC3504kArr);
    }

    /* renamed from: u */
    public static <T> InterfaceC3618u3<T> m7521u(IntFunction<T> intFunction) {
        return new C3643w6(null, intFunction);
    }

    /* renamed from: v */
    public static <T> InterfaceC3618u3<T> m7522v(LongFunction<T> longFunction) {
        return new C3665y6(null, longFunction);
    }

    /* renamed from: w */
    public static <T> InterfaceC3618u3<T> m7523w(Class<T> cls) {
        return C3532m5.f6650a.m7632F(cls);
    }

    /* renamed from: x */
    public static <T> InterfaceC3618u3<T> m7524x(Function<String, T> function) {
        return new C3676z6(null, function);
    }
}
