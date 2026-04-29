package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3363m;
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
public class C3624u9<I, T> implements InterfaceC3618u3<T> {

    /* renamed from: b */
    public final Type f6906b;

    /* renamed from: c */
    public final Class<I> f6907c;

    /* renamed from: d */
    public final long f6908d;

    /* renamed from: e */
    public final Constructor<T> f6909e;

    /* renamed from: f */
    public final Method f6910f;

    /* renamed from: g */
    public final Function<I, T> f6911g;

    /* renamed from: h */
    public final JSONSchema f6912h;

    /* renamed from: i */
    public final Object f6913i;

    /* renamed from: j */
    public InterfaceC3618u3 f6914j;

    /* renamed from: c */
    public static <I, T> C3624u9<I, T> m7693c(Class<T> cls, Class<I> cls2, Method method) {
        return new C3624u9<>(cls, cls2, cls2, 0L, null, null, null, null, method, null);
    }

    /* renamed from: h */
    public static <I, T> C3624u9<I, T> m7694h(Class<T> cls, Class<I> cls2, Function<I, T> function) {
        return new C3624u9<>(cls, cls2, cls2, 0L, null, null, null, null, null, function);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (this.f6914j == null) {
            this.f6914j = jSONReader.m6746B0(this.f6906b);
        }
        Object objMo6470e = this.f6914j.mo6470e(jSONReader, type, obj, j9 | this.f6908d);
        if (objMo6470e == null) {
            return null;
        }
        JSONSchema jSONSchema = this.f6912h;
        if (jSONSchema != null) {
            jSONSchema.mo7729I(objMo6470e);
        }
        Function<I, T> function = this.f6911g;
        if (function != null) {
            try {
                return (T) function.apply(objMo6470e);
            } catch (Exception e10) {
                throw new JSONException(jSONReader.mo6765K0("create object error"), e10);
            }
        }
        Constructor<T> constructor = this.f6909e;
        if (constructor != null) {
            try {
                return constructor.newInstance(objMo6470e);
            } catch (Exception e11) {
                throw new JSONException(jSONReader.mo6765K0("create object error"), e11);
            }
        }
        Method method = this.f6910f;
        if (method == null) {
            throw new JSONException(jSONReader.mo6765K0("create object error"));
        }
        try {
            Object obj2 = this.f6913i;
            return obj2 != null ? (T) method.invoke(null, objMo6470e, obj2) : (T) method.invoke(null, objMo6470e);
        } catch (Exception e12) {
            throw new JSONException(jSONReader.mo6765K0("create object error"), e12);
        }
    }

    public C3624u9(Class<T> cls, Type type, Class<I> cls2, long j9, String str, Object obj, JSONSchema jSONSchema, Constructor<T> constructor, Method method, Function<I, T> function) {
        this.f6906b = type;
        this.f6907c = cls2;
        this.f6908d = j9;
        this.f6912h = jSONSchema;
        this.f6909e = constructor;
        this.f6910f = method;
        this.f6911g = function;
        if (method != null && C3363m.m7350a(method) == 2) {
            this.f6913i = Array.newInstance(method.getParameterTypes()[1].getComponentType(), 0);
        } else {
            this.f6913i = null;
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: A */
    public /* synthetic */ long mo6460A() {
        return C3475h3.m7565p(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: D */
    public /* synthetic */ Object mo6461D(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7567r(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* synthetic */ Object mo6462I(long j9) {
        return C3475h3.m7553d(this, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        return mo6470e(jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: L */
    public /* synthetic */ Object mo6464L() {
        return C3475h3.m7552c(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: O */
    public /* synthetic */ Object mo6465O(JSONReader jSONReader) {
        return C3475h3.m7569t(this, jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: P */
    public /* synthetic */ Object mo6466P(JSONReader jSONReader, long j9) {
        return C3475h3.m7570u(this, jSONReader, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: Q */
    public /* synthetic */ String mo6467Q() {
        return C3475h3.m7564o(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: S */
    public /* synthetic */ Object mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7566q(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: b */
    public /* synthetic */ long mo6469b() {
        return C3475h3.m7559j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* synthetic */ Class mo6471f() {
        return C3475h3.m7563n(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: g */
    public /* synthetic */ Object mo6472g(Map map, JSONReader.Feature... featureArr) {
        return C3475h3.m7556g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public /* synthetic */ Function mo6473i() {
        return C3475h3.m7558i(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return C3475h3.m7560k(this, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public /* synthetic */ Object mo6476p(Collection collection) {
        return C3475h3.m7554e(this, collection);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: q */
    public /* synthetic */ Object mo6477q(Map map) {
        return C3475h3.m7557h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC3618u3 mo6478r(ObjectReaderProvider objectReaderProvider, long j9) {
        return C3475h3.m7551b(this, objectReaderProvider, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public /* synthetic */ Object mo6479s(Map map, long j9) {
        return C3475h3.m7555f(this, map, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: u */
    public /* synthetic */ AbstractC3504k mo6480u(String str) {
        return C3475h3.m7561l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: v */
    public /* synthetic */ boolean mo6481v(Object obj, String str, long j9, long j10) {
        return C3475h3.m7572w(this, obj, str, j9, j10);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC3618u3 mo6482w(JSONReader.C3311b c3311b, long j9) {
        return C3475h3.m7550a(this, c3311b, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: x */
    public /* synthetic */ boolean mo6483x(Object obj, String str, long j9, int i9) {
        return C3475h3.m7571v(this, obj, str, j9, i9);
    }
}
