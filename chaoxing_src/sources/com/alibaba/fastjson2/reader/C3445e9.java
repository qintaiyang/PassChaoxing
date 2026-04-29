package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3727j0;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3445e9 implements InterfaceC3618u3 {

    /* renamed from: b */
    public final Class f6353b;

    /* renamed from: c */
    public final Class f6354c;

    /* renamed from: d */
    public final Type f6355d;

    /* renamed from: e */
    public final Type f6356e;

    /* renamed from: f */
    public final Class f6357f;

    /* renamed from: g */
    public final long f6358g;

    /* renamed from: h */
    public final Function f6359h;

    /* renamed from: i */
    public final Constructor f6360i;

    /* renamed from: j */
    public InterfaceC3618u3 f6361j;

    /* renamed from: k */
    public InterfaceC3618u3 f6362k;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        Class cls = this.f6354c;
        if (cls == null || cls.isInterface()) {
            return new HashMap();
        }
        try {
            Constructor constructor = this.f6360i;
            return constructor != null ? constructor.newInstance(null) : this.f6354c.newInstance();
        } catch (Exception e10) {
            throw new JSONException("create map error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        InterfaceC3618u3 interfaceC3618u3;
        Object objMo6850n2;
        Object obj2;
        Object objMo6463K;
        Type type2;
        Function functionMo6473i = this.f6359h;
        if (jSONReader.mo6755F0() == -110) {
            InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6353b, 0L, this.f6358g | j9);
            if (interfaceC3618u3Mo6840l0 != null && interfaceC3618u3Mo6840l0 != this) {
                functionMo6473i = interfaceC3618u3Mo6840l0.mo6473i();
                if (!(interfaceC3618u3Mo6840l0 instanceof C3409b9) && !(interfaceC3618u3Mo6840l0 instanceof C3445e9)) {
                    return interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
                }
            }
            interfaceC3618u3 = interfaceC3618u3Mo6840l0;
        } else {
            interfaceC3618u3 = null;
        }
        byte bMo6755F0 = jSONReader.mo6755F0();
        if (bMo6755F0 == -81) {
            jSONReader.mo6824g1();
            return null;
        }
        if (bMo6755F0 == -90) {
            jSONReader.mo6824g1();
        }
        Map map = interfaceC3618u3 != null ? (Map) interfaceC3618u3.mo6462I(jSONReader.m6871t0().m6902j() | j9) : this.f6354c == HashMap.class ? new HashMap() : (Map) mo6464L();
        int i9 = 0;
        while (jSONReader.mo6755F0() != -91) {
            if (this.f6355d == String.class || jSONReader.mo6800Z0()) {
                objMo6850n2 = jSONReader.mo6850n2();
            } else if (jSONReader.mo6797Y0()) {
                String strMo6816d3 = jSONReader.mo6816d3();
                objMo6850n2 = new C3727j0(i9);
                jSONReader.m6823g(map, objMo6850n2, JSONPath.m6641B(strMo6816d3));
            } else {
                if (this.f6362k == null && (type2 = this.f6355d) != null) {
                    this.f6362k = jSONReader.m6746B0(type2);
                }
                InterfaceC3618u3 interfaceC3618u32 = this.f6362k;
                objMo6850n2 = interfaceC3618u32 == null ? jSONReader.mo6801Z1() : interfaceC3618u32.mo6463K(jSONReader, null, null, j9);
            }
            Object obj3 = objMo6850n2;
            if (jSONReader.mo6797Y0()) {
                String strMo6816d32 = jSONReader.mo6816d3();
                if ("..".equals(strMo6816d32)) {
                    map.put(obj3, map);
                } else {
                    jSONReader.m6823g(map, obj3, JSONPath.m6641B(strMo6816d32));
                    if (!(map instanceof ConcurrentMap)) {
                        map.put(obj3, null);
                    }
                }
            } else if (jSONReader.mo6857p1()) {
                map.put(obj3, null);
            } else {
                if (this.f6356e == Object.class) {
                    objMo6463K = jSONReader.mo6801Z1();
                    obj2 = obj3;
                } else {
                    InterfaceC3618u3 interfaceC3618u3Mo6840l02 = jSONReader.mo6840l0(this.f6357f, 0L, j9);
                    if (interfaceC3618u3Mo6840l02 != null) {
                        obj2 = obj3;
                        objMo6463K = interfaceC3618u3Mo6840l02.mo6463K(jSONReader, this.f6356e, obj2, j9);
                    } else {
                        obj2 = obj3;
                        if (this.f6361j == null) {
                            this.f6361j = jSONReader.m6746B0(this.f6356e);
                        }
                        objMo6463K = this.f6361j.mo6463K(jSONReader, this.f6356e, obj2, j9);
                    }
                }
                map.put(obj2, objMo6463K);
            }
            i9++;
        }
        jSONReader.mo6824g1();
        return functionMo6473i != null ? functionMo6473i.apply(map) : map;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Map map;
        Map map2;
        Object objMo6786U1;
        Map mapM7911i;
        Object obj2 = null;
        if (!jSONReader.mo6837k1('{')) {
            if (jSONReader.mo6857p1()) {
                return null;
            }
            throw new JSONException(jSONReader.mo6765K0("expect '{', but '['"));
        }
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        long jM6902j = c3311bM6871t0.m6902j() | j9;
        if (this.f6354c == HashMap.class) {
            Supplier<Map> supplierM6908p = c3311bM6871t0.m6908p();
            if (this.f6353b != Map.class || supplierM6908p == null) {
                map = new HashMap();
                mapM7911i = null;
            } else {
                map = (Map) supplierM6908p.get();
                mapM7911i = C3745s0.m7911i(map);
            }
            map2 = mapM7911i;
        } else {
            map = (Map) mo6462I(jM6902j);
            map2 = null;
        }
        Map map3 = map;
        int i9 = 0;
        while (!jSONReader.mo6837k1('}') && !jSONReader.m6773O0()) {
            if (!jSONReader.mo6857p1()) {
                Type type2 = this.f6355d;
                if (type2 == String.class) {
                    objMo6786U1 = jSONReader.mo6850n2();
                    if (i9 == 0 && (JSONReader.Feature.SupportAutoType.mask & jM6902j) != 0 && objMo6786U1.equals(mo6467Q())) {
                        InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jSONReader.mo6826g3());
                        if (interfaceC3618u3M6905m == null) {
                            interfaceC3618u3M6905m = c3311bM6871t0.m6907o(jSONReader.mo6751D0(), this.f6353b, j9);
                        }
                        if (interfaceC3618u3M6905m != null && (interfaceC3618u3M6905m instanceof C3409b9) && !map3.getClass().equals(((C3409b9) interfaceC3618u3M6905m).f6282d)) {
                            map3 = (Map) interfaceC3618u3M6905m.mo6462I(j9);
                        }
                    } else if (objMo6786U1 == null) {
                        objMo6786U1 = jSONReader.mo6819e3();
                        if (!jSONReader.mo6837k1(':')) {
                            throw new JSONException(jSONReader.mo6765K0("illegal json"));
                        }
                    }
                } else {
                    objMo6786U1 = jSONReader.mo6786U1(type2);
                    if (i9 != 0 || (JSONReader.Feature.SupportAutoType.mask & jM6902j) == 0 || !objMo6786U1.equals(mo6467Q())) {
                        jSONReader.mo6837k1(':');
                    }
                }
                i9++;
                obj2 = null;
            } else {
                if (!jSONReader.mo6837k1(':')) {
                    throw new JSONException(jSONReader.mo6765K0("illegal json"));
                }
                objMo6786U1 = obj2;
            }
            if (this.f6361j == null) {
                this.f6361j = jSONReader.m6746B0(this.f6356e);
            }
            Object obj3 = objMo6786U1;
            Object objMo6470e = this.f6361j.mo6470e(jSONReader, type, obj, 0L);
            Object objPut = map2 != null ? map2.put(obj3, objMo6470e) : map3.put(obj3, objMo6470e);
            if (objPut != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & jM6902j) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(objMo6470e);
                    map3.put(obj3, objMo6470e);
                } else {
                    map3.put(obj3, JSONArray.m6625of(objPut, objMo6470e));
                }
            }
            i9++;
            obj2 = null;
        }
        jSONReader.mo6837k1(',');
        Function function = this.f6359h;
        return function != null ? function.apply(map3) : map3;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return this.f6353b;
    }

    public C3445e9(Class cls, Class cls2, Type type, Type type2, long j9, Function function) throws SecurityException {
        Constructor<?> constructor = null;
        type = type == Object.class ? null : type;
        this.f6353b = cls;
        this.f6354c = cls2;
        this.f6355d = type;
        this.f6356e = type2;
        this.f6357f = C3745s0.m7908f(type2);
        this.f6358g = j9;
        this.f6359h = function;
        Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            Constructor<?> constructor2 = declaredConstructors[i9];
            if (constructor2.getParameterCount() == 0 && !Modifier.isPublic(constructor2.getModifiers())) {
                constructor2.setAccessible(true);
                constructor = constructor2;
                break;
            }
            i9++;
        }
        this.f6360i = constructor;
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
    public Object mo6479s(Map map, long j9) {
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        Map map2 = (Map) mo6464L();
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            Class<?> cls = value.getClass();
            Function functionM7396s = objectReaderProviderM7331q.m7396s(cls, this.f6356e);
            if (functionM7396s != null) {
                value = functionM7396s.apply(value);
            } else if (value instanceof Map) {
                Map map3 = (Map) value;
                if (this.f6361j == null) {
                    this.f6361j = objectReaderProviderM7331q.m7393p(this.f6356e);
                }
                value = this.f6361j.mo6479s(map3, j9);
            } else if (value instanceof Collection) {
                if (this.f6361j == null) {
                    this.f6361j = objectReaderProviderM7331q.m7393p(this.f6356e);
                }
                value = this.f6361j.mo6476p((Collection) value);
            } else if (!cls.isInstance(value)) {
                throw new JSONException("can not convert from " + cls + " to " + this.f6356e);
            }
            map2.put(string, value);
        }
        Function function = this.f6359h;
        if (function != null) {
            return function.apply(map2);
        }
        return map2;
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
