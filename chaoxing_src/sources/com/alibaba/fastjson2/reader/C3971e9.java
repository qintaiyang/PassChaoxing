package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4253j0;
import com.alibaba.fastjson2.util.C4271s0;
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
public class C3971e9 implements InterfaceC4144u3 {

    /* renamed from: b */
    public final Class f8080b;

    /* renamed from: c */
    public final Class f8081c;

    /* renamed from: d */
    public final Type f8082d;

    /* renamed from: e */
    public final Type f8083e;

    /* renamed from: f */
    public final Class f8084f;

    /* renamed from: g */
    public final long f8085g;

    /* renamed from: h */
    public final Function f8086h;

    /* renamed from: i */
    public final Constructor f8087i;

    /* renamed from: j */
    public InterfaceC4144u3 f8088j;

    /* renamed from: k */
    public InterfaceC4144u3 f8089k;

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        Class cls = this.f8081c;
        if (cls == null || cls.isInterface()) {
            return new HashMap();
        }
        try {
            Constructor constructor = this.f8087i;
            return constructor != null ? constructor.newInstance(null) : this.f8081c.newInstance();
        } catch (Exception e11) {
            throw new JSONException("create map error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        InterfaceC4144u3 interfaceC4144u3;
        Object objMo10132n2;
        Object obj2;
        Object objMo9751K;
        Type type2;
        Function functionMo9761i = this.f8086h;
        if (jSONReader.mo10037F0() == -110) {
            InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8080b, 0L, this.f8085g | j11);
            if (interfaceC4144u3Mo10122l0 != null && interfaceC4144u3Mo10122l0 != this) {
                functionMo9761i = interfaceC4144u3Mo10122l0.mo9761i();
                if (!(interfaceC4144u3Mo10122l0 instanceof C3935b9) && !(interfaceC4144u3Mo10122l0 instanceof C3971e9)) {
                    return interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
                }
            }
            interfaceC4144u3 = interfaceC4144u3Mo10122l0;
        } else {
            interfaceC4144u3 = null;
        }
        byte bMo10037F0 = jSONReader.mo10037F0();
        if (bMo10037F0 == -81) {
            jSONReader.mo10106g1();
            return null;
        }
        if (bMo10037F0 == -90) {
            jSONReader.mo10106g1();
        }
        Map map = interfaceC4144u3 != null ? (Map) interfaceC4144u3.mo9750I(jSONReader.m10153t0().m10184j() | j11) : this.f8081c == HashMap.class ? new HashMap() : (Map) mo9752L();
        int i11 = 0;
        while (jSONReader.mo10037F0() != -91) {
            if (this.f8082d == String.class || jSONReader.mo10082Z0()) {
                objMo10132n2 = jSONReader.mo10132n2();
            } else if (jSONReader.mo10079Y0()) {
                String strMo10098d3 = jSONReader.mo10098d3();
                objMo10132n2 = new C4253j0(i11);
                jSONReader.m10105g(map, objMo10132n2, JSONPath.m9923B(strMo10098d3));
            } else {
                if (this.f8089k == null && (type2 = this.f8082d) != null) {
                    this.f8089k = jSONReader.m10028B0(type2);
                }
                InterfaceC4144u3 interfaceC4144u32 = this.f8089k;
                objMo10132n2 = interfaceC4144u32 == null ? jSONReader.mo10083Z1() : interfaceC4144u32.mo9751K(jSONReader, null, null, j11);
            }
            Object obj3 = objMo10132n2;
            if (jSONReader.mo10079Y0()) {
                String strMo10098d32 = jSONReader.mo10098d3();
                if ("..".equals(strMo10098d32)) {
                    map.put(obj3, map);
                } else {
                    jSONReader.m10105g(map, obj3, JSONPath.m9923B(strMo10098d32));
                    if (!(map instanceof ConcurrentMap)) {
                        map.put(obj3, null);
                    }
                }
            } else if (jSONReader.mo10139p1()) {
                map.put(obj3, null);
            } else {
                if (this.f8083e == Object.class) {
                    objMo9751K = jSONReader.mo10083Z1();
                    obj2 = obj3;
                } else {
                    InterfaceC4144u3 interfaceC4144u3Mo10122l02 = jSONReader.mo10122l0(this.f8084f, 0L, j11);
                    if (interfaceC4144u3Mo10122l02 != null) {
                        obj2 = obj3;
                        objMo9751K = interfaceC4144u3Mo10122l02.mo9751K(jSONReader, this.f8083e, obj2, j11);
                    } else {
                        obj2 = obj3;
                        if (this.f8088j == null) {
                            this.f8088j = jSONReader.m10028B0(this.f8083e);
                        }
                        objMo9751K = this.f8088j.mo9751K(jSONReader, this.f8083e, obj2, j11);
                    }
                }
                map.put(obj2, objMo9751K);
            }
            i11++;
        }
        jSONReader.mo10106g1();
        return functionMo9761i != null ? functionMo9761i.apply(map) : map;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Map map;
        Map map2;
        Object objMo10068U1;
        Map mapM11193i;
        Object obj2 = null;
        if (!jSONReader.mo10119k1('{')) {
            if (jSONReader.mo10139p1()) {
                return null;
            }
            throw new JSONException(jSONReader.mo10047K0("expect '{', but '['"));
        }
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        long jM10184j = c3837bM10153t0.m10184j() | j11;
        if (this.f8081c == HashMap.class) {
            Supplier<Map> supplierM10190p = c3837bM10153t0.m10190p();
            if (this.f8080b != Map.class || supplierM10190p == null) {
                map = new HashMap();
                mapM11193i = null;
            } else {
                map = (Map) supplierM10190p.get();
                mapM11193i = C4271s0.m11193i(map);
            }
            map2 = mapM11193i;
        } else {
            map = (Map) mo9750I(jM10184j);
            map2 = null;
        }
        Map map3 = map;
        int i11 = 0;
        while (!jSONReader.mo10119k1('}') && !jSONReader.m10055O0()) {
            if (!jSONReader.mo10139p1()) {
                Type type2 = this.f8082d;
                if (type2 == String.class) {
                    objMo10068U1 = jSONReader.mo10132n2();
                    if (i11 == 0 && (JSONReader.Feature.SupportAutoType.mask & jM10184j) != 0 && objMo10068U1.equals(mo9755Q())) {
                        InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jSONReader.mo10108g3());
                        if (interfaceC4144u3M10187m == null) {
                            interfaceC4144u3M10187m = c3837bM10153t0.m10189o(jSONReader.mo10033D0(), this.f8080b, j11);
                        }
                        if (interfaceC4144u3M10187m != null && (interfaceC4144u3M10187m instanceof C3935b9) && !map3.getClass().equals(((C3935b9) interfaceC4144u3M10187m).f8009d)) {
                            map3 = (Map) interfaceC4144u3M10187m.mo9750I(j11);
                        }
                    } else if (objMo10068U1 == null) {
                        objMo10068U1 = jSONReader.mo10101e3();
                        if (!jSONReader.mo10119k1(':')) {
                            throw new JSONException(jSONReader.mo10047K0("illegal json"));
                        }
                    }
                } else {
                    objMo10068U1 = jSONReader.mo10068U1(type2);
                    if (i11 != 0 || (JSONReader.Feature.SupportAutoType.mask & jM10184j) == 0 || !objMo10068U1.equals(mo9755Q())) {
                        jSONReader.mo10119k1(':');
                    }
                }
                i11++;
                obj2 = null;
            } else {
                if (!jSONReader.mo10119k1(':')) {
                    throw new JSONException(jSONReader.mo10047K0("illegal json"));
                }
                objMo10068U1 = obj2;
            }
            if (this.f8088j == null) {
                this.f8088j = jSONReader.m10028B0(this.f8083e);
            }
            Object obj3 = objMo10068U1;
            Object objMo9758e = this.f8088j.mo9758e(jSONReader, type, obj, 0L);
            Object objPut = map2 != null ? map2.put(obj3, objMo9758e) : map3.put(obj3, objMo9758e);
            if (objPut != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & jM10184j) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(objMo9758e);
                    map3.put(obj3, objMo9758e);
                } else {
                    map3.put(obj3, JSONArray.m9907of(objPut, objMo9758e));
                }
            }
            i11++;
            obj2 = null;
        }
        jSONReader.mo10119k1(',');
        Function function = this.f8086h;
        return function != null ? function.apply(map3) : map3;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return this.f8080b;
    }

    public C3971e9(Class cls, Class cls2, Type type, Type type2, long j11, Function function) throws SecurityException {
        Constructor<?> constructor = null;
        type = type == Object.class ? null : type;
        this.f8080b = cls;
        this.f8081c = cls2;
        this.f8082d = type;
        this.f8083e = type2;
        this.f8084f = C4271s0.m11190f(type2);
        this.f8085g = j11;
        this.f8086h = function;
        Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Constructor<?> constructor2 = declaredConstructors[i11];
            if (constructor2.getParameterCount() == 0 && !Modifier.isPublic(constructor2.getModifiers())) {
                constructor2.setAccessible(true);
                constructor = constructor2;
                break;
            }
            i11++;
        }
        this.f8087i = constructor;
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
    public Object mo9767s(Map map, long j11) {
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Map map2 = (Map) mo9752L();
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            Class<?> cls = value.getClass();
            Function functionM10678s = objectReaderProviderM10613q.m10678s(cls, this.f8083e);
            if (functionM10678s != null) {
                value = functionM10678s.apply(value);
            } else if (value instanceof Map) {
                Map map3 = (Map) value;
                if (this.f8088j == null) {
                    this.f8088j = objectReaderProviderM10613q.m10675p(this.f8083e);
                }
                value = this.f8088j.mo9767s(map3, j11);
            } else if (value instanceof Collection) {
                if (this.f8088j == null) {
                    this.f8088j = objectReaderProviderM10613q.m10675p(this.f8083e);
                }
                value = this.f8088j.mo9764p((Collection) value);
            } else if (!cls.isInstance(value)) {
                throw new JSONException("can not convert from " + cls + " to " + this.f8083e);
            }
            map2.put(string, value);
        }
        Function function = this.f8086h;
        if (function != null) {
            return function.apply(map2);
        }
        return map2;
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
