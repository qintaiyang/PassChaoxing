package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3889m;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4150u9<I, T> implements InterfaceC4144u3<T> {

    /* renamed from: b */
    public final Type f8633b;

    /* renamed from: c */
    public final Class<I> f8634c;

    /* renamed from: d */
    public final long f8635d;

    /* renamed from: e */
    public final Constructor<T> f8636e;

    /* renamed from: f */
    public final Method f8637f;

    /* renamed from: g */
    public final Function<I, T> f8638g;

    /* renamed from: h */
    public final JSONSchema f8639h;

    /* renamed from: i */
    public final Object f8640i;

    /* renamed from: j */
    public InterfaceC4144u3 f8641j;

    /* renamed from: c */
    public static <I, T> C4150u9<I, T> m10975c(Class<T> cls, Class<I> cls2, Method method) {
        return new C4150u9<>(cls, cls2, cls2, 0L, null, null, null, null, method, null);
    }

    /* renamed from: h */
    public static <I, T> C4150u9<I, T> m10976h(Class<T> cls, Class<I> cls2, Function<I, T> function) {
        return new C4150u9<>(cls, cls2, cls2, 0L, null, null, null, null, null, function);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (this.f8641j == null) {
            this.f8641j = jSONReader.m10028B0(this.f8633b);
        }
        Object objMo9758e = this.f8641j.mo9758e(jSONReader, type, obj, j11 | this.f8635d);
        if (objMo9758e == null) {
            return null;
        }
        JSONSchema jSONSchema = this.f8639h;
        if (jSONSchema != null) {
            jSONSchema.mo11011I(objMo9758e);
        }
        Function<I, T> function = this.f8638g;
        if (function != null) {
            try {
                return (T) function.apply(objMo9758e);
            } catch (Exception e11) {
                throw new JSONException(jSONReader.mo10047K0("create object error"), e11);
            }
        }
        Constructor<T> constructor = this.f8636e;
        if (constructor != null) {
            try {
                return constructor.newInstance(objMo9758e);
            } catch (Exception e12) {
                throw new JSONException(jSONReader.mo10047K0("create object error"), e12);
            }
        }
        Method method = this.f8637f;
        if (method == null) {
            throw new JSONException(jSONReader.mo10047K0("create object error"));
        }
        try {
            Object obj2 = this.f8640i;
            return obj2 != null ? (T) method.invoke(null, objMo9758e, obj2) : (T) method.invoke(null, objMo9758e);
        } catch (Exception e13) {
            throw new JSONException(jSONReader.mo10047K0("create object error"), e13);
        }
    }

    public C4150u9(Class<T> cls, Type type, Class<I> cls2, long j11, String str, Object obj, JSONSchema jSONSchema, Constructor<T> constructor, Method method, Function<I, T> function) {
        this.f8633b = type;
        this.f8634c = cls2;
        this.f8635d = j11;
        this.f8639h = jSONSchema;
        this.f8636e = constructor;
        this.f8637f = method;
        this.f8638g = function;
        if (method != null && C3889m.m10632a(method) == 2) {
            this.f8640i = Array.newInstance(method.getParameterTypes()[1].getComponentType(), 0);
        } else {
            this.f8640i = null;
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: A */
    public /* synthetic */ long mo9748A() {
        return C4001h3.m10847p(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: D */
    public /* synthetic */ Object mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10849r(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* synthetic */ Object mo9750I(long j11) {
        return C4001h3.m10835d(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        return mo9758e(jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: L */
    public /* synthetic */ Object mo9752L() {
        return C4001h3.m10834c(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: O */
    public /* synthetic */ Object mo9753O(JSONReader jSONReader) {
        return C4001h3.m10851t(this, jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: P */
    public /* synthetic */ Object mo9754P(JSONReader jSONReader, long j11) {
        return C4001h3.m10852u(this, jSONReader, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: Q */
    public /* synthetic */ String mo9755Q() {
        return C4001h3.m10846o(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: S */
    public /* synthetic */ Object mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10848q(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: b */
    public /* synthetic */ long mo9757b() {
        return C4001h3.m10841j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* synthetic */ Class mo9759f() {
        return C4001h3.m10845n(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: g */
    public /* synthetic */ Object mo9760g(Map map, JSONReader.Feature... featureArr) {
        return C4001h3.m10838g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public /* synthetic */ Function mo9761i() {
        return C4001h3.m10840i(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return C4001h3.m10842k(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public /* synthetic */ Object mo9764p(Collection collection) {
        return C4001h3.m10836e(this, collection);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: q */
    public /* synthetic */ Object mo9765q(Map map) {
        return C4001h3.m10839h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11) {
        return C4001h3.m10833b(this, objectReaderProvider, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public /* synthetic */ Object mo9767s(Map map, long j11) {
        return C4001h3.m10837f(this, map, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: u */
    public /* synthetic */ AbstractC4030k mo9768u(String str) {
        return C4001h3.m10843l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: v */
    public /* synthetic */ boolean mo9769v(Object obj, String str, long j11, long j12) {
        return C4001h3.m10854w(this, obj, str, j11, j12);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC4144u3 mo9770w(JSONReader.C3837b c3837b, long j11) {
        return C4001h3.m10832a(this, c3837b, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: x */
    public /* synthetic */ boolean mo9771x(Object obj, String str, long j11, int i11) {
        return C4001h3.m10853v(this, obj, str, j11, i11);
    }
}
