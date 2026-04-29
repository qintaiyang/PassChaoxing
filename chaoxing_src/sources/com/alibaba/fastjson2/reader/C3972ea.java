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
import p037b1.InterfaceC2836a;
import p037b1.InterfaceC2837b;
import p037b1.InterfaceC2838c;
import p037b1.InterfaceC2839d;
import p037b1.InterfaceC2840e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.ea */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3972ea {
    /* renamed from: a */
    public static <T, U, R> InterfaceC4144u3<T> m10783a(BiFunction<T, U, R> biFunction, AbstractC4030k abstractC4030k, AbstractC4030k abstractC4030k2) {
        throw new JSONException("TODO");
    }

    /* renamed from: b */
    public static <T> InterfaceC4144u3<T> m10784b(Function<Map<Long, Object>, T> function, AbstractC4030k... abstractC4030kArr) {
        return C4058m5.f8377a.m10924P(null, function, abstractC4030kArr);
    }

    /* renamed from: c */
    public static AbstractC4030k m10785c(String str, Class cls) {
        return C4058m5.f8377a.m10935l(null, str, cls, cls, null);
    }

    /* renamed from: d */
    public static <T, V> AbstractC4030k m10786d(String str, Class<V> cls, BiConsumer<T, V> biConsumer) {
        return C4058m5.f8377a.m10940q(str, cls, cls, null, biConsumer);
    }

    /* renamed from: e */
    public static <T, U> AbstractC4030k m10787e(String str, Type type, BiConsumer<T, U> biConsumer, InterfaceC4144u3<U> interfaceC4144u3) {
        return new C4198z2(interfaceC4144u3, biConsumer, type, str);
    }

    /* renamed from: f */
    public static <T> AbstractC4030k m10788f(String str, InterfaceC2836a<T> interfaceC2836a) {
        return new C3974f0(str, 0, null, null, interfaceC2836a);
    }

    /* renamed from: g */
    public static <T> AbstractC4030k m10789g(String str, InterfaceC2837b<T> interfaceC2837b) {
        return new C4000h2(str, 0, null, null, interfaceC2837b);
    }

    /* renamed from: h */
    public static <T> AbstractC4030k m10790h(String str, InterfaceC2838c<T> interfaceC2838c) {
        return new C4020j0(str, 0, null, null, null, null, interfaceC2838c);
    }

    /* renamed from: i */
    public static <T> AbstractC4030k m10791i(String str, ObjDoubleConsumer<T> objDoubleConsumer) {
        return new C4130t0(str, 0, null, null, null, objDoubleConsumer);
    }

    /* renamed from: j */
    public static <T> AbstractC4030k m10792j(String str, InterfaceC2839d<T> interfaceC2839d) {
        return new C4185y0(str, 0, null, null, null, interfaceC2839d);
    }

    /* renamed from: k */
    public static <T> AbstractC4030k m10793k(String str, ObjIntConsumer<T> objIntConsumer) {
        return new C4109r1(str, 0, null, null, null, objIntConsumer);
    }

    /* renamed from: l */
    public static <T, V> AbstractC4030k m10794l(String str, Type type, Supplier<List<V>> supplier, BiConsumer<T, List<V>> biConsumer) {
        return new C4044l2(supplier, null, biConsumer, type, str);
    }

    /* renamed from: m */
    public static <T, V> AbstractC4030k m10795m(String str, Type type, Supplier<List<V>> supplier, BiConsumer<T, List<V>> biConsumer, InterfaceC4144u3<V> interfaceC4144u3) {
        return new C4044l2(supplier, interfaceC4144u3, biConsumer, type, str);
    }

    /* renamed from: n */
    public static <T> AbstractC4030k m10796n(String str, ObjLongConsumer<T> objLongConsumer) {
        return new C3916a2(str, 0, null, null, null, objLongConsumer);
    }

    /* renamed from: o */
    public static <T> AbstractC4030k m10797o(String str, InterfaceC2840e<T> interfaceC2840e) {
        return new C4010i1(str, 0, 0L, null, null, null, null, null, interfaceC2840e);
    }

    /* renamed from: p */
    public static <T> AbstractC4030k m10798p(String str, BiConsumer<T, String> biConsumer) {
        return C4058m5.f8377a.m10940q(str, String.class, String.class, null, biConsumer);
    }

    /* renamed from: q */
    public static <T> InterfaceC4144u3<T> m10799q(Class<T> cls, Supplier<T> supplier, AbstractC4030k... abstractC4030kArr) {
        return C4058m5.f8377a.m10918J(cls, supplier, abstractC4030kArr);
    }

    /* renamed from: r */
    public static <T> InterfaceC4144u3<T> m10800r(Class<T> cls) {
        return C4058m5.f8377a.m10914F(cls);
    }

    /* renamed from: s */
    public static <T> InterfaceC4144u3<T> m10801s(Class<T> cls, Supplier<T> supplier, AbstractC4030k... abstractC4030kArr) {
        return C4058m5.f8377a.m10918J(cls, supplier, abstractC4030kArr);
    }

    /* renamed from: t */
    public static <T> InterfaceC4144u3<T> m10802t(Supplier<T> supplier, AbstractC4030k... abstractC4030kArr) {
        return C4058m5.f8377a.m10918J(null, supplier, abstractC4030kArr);
    }

    /* renamed from: u */
    public static <T> InterfaceC4144u3<T> m10803u(IntFunction<T> intFunction) {
        return new C4169w6(null, intFunction);
    }

    /* renamed from: v */
    public static <T> InterfaceC4144u3<T> m10804v(LongFunction<T> longFunction) {
        return new C4191y6(null, longFunction);
    }

    /* renamed from: w */
    public static <T> InterfaceC4144u3<T> m10805w(Class<T> cls) {
        return C4058m5.f8377a.m10914F(cls);
    }

    /* renamed from: x */
    public static <T> InterfaceC4144u3<T> m10806x(Function<String, T> function) {
        return new C4202z6(null, function);
    }
}
