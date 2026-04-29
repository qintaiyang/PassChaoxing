package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.z9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4205z9<T> extends C4155v3<T> {

    /* renamed from: u */
    public final String[] f8689u;

    /* renamed from: v */
    public final AbstractC4030k[] f8690v;

    /* renamed from: w */
    public Function<Map<Long, Object>, T> f8691w;

    /* renamed from: x */
    public List<Constructor> f8692x;

    public C4205z9(Class cls, String str, String str2, long j11, Function<Map<Long, Object>, T> function, List<Constructor> list, String[] strArr, AbstractC4030k[] abstractC4030kArr, AbstractC4030k[] abstractC4030kArr2) {
        super(cls, str, str2, j11, null, null, null, m10992B(abstractC4030kArr, abstractC4030kArr2));
        this.f8689u = strArr;
        this.f8691w = function;
        this.f8690v = abstractC4030kArr2;
        this.f8692x = list;
    }

    /* renamed from: B */
    public static AbstractC4030k[] m10992B(AbstractC4030k[] abstractC4030kArr, AbstractC4030k[] abstractC4030kArr2) {
        if (abstractC4030kArr2 == null) {
            return abstractC4030kArr;
        }
        int length = abstractC4030kArr.length;
        AbstractC4030k[] abstractC4030kArr3 = (AbstractC4030k[]) Arrays.copyOf(abstractC4030kArr, abstractC4030kArr2.length + length);
        System.arraycopy(abstractC4030kArr2, 0, abstractC4030kArr3, length, abstractC4030kArr2.length);
        return abstractC4030kArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.alibaba.fastjson2.reader.d5, com.alibaba.fastjson2.reader.v3, com.alibaba.fastjson2.reader.z9, com.alibaba.fastjson2.reader.z9<T>] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        ?? linkedHashMap;
        InterfaceC4144u3 interfaceC4144u3M10188n;
        JSONReader jSONReader2;
        Object obj2;
        long j12;
        Type type2;
        InterfaceC4144u3 interfaceC4144u3Mo10122l0;
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        byte bMo10037F0 = jSONReader.mo10037F0();
        HashMap map = null;
        if (bMo10037F0 == -81) {
            jSONReader.mo10106g1();
            return null;
        }
        if (bMo10037F0 == -110 && (interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8053b, this.f8058g, this.f8056e | j11)) != this) {
            return (T) interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
        }
        if (!jSONReader.mo10049L0()) {
            jSONReader.mo10146r1();
            HashMap map2 = null;
            linkedHashMap = 0;
            int i11 = 0;
            while (!jSONReader.mo10143q1()) {
                long jMo10136o2 = jSONReader.mo10136o2();
                if (jMo10136o2 != 0) {
                    if (jMo10136o2 == InterfaceC4144u3.f8626a && i11 == 0) {
                        long jMo10108g3 = jSONReader.mo10108g3();
                        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                        InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
                        if (interfaceC4144u3M10187m == null) {
                            String strMo10033D0 = jSONReader.mo10033D0();
                            interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, this.f8053b);
                            if (interfaceC4144u3M10188n == null) {
                                throw new JSONException(jSONReader.mo10047K0("auotype not support : " + strMo10033D0));
                            }
                            jSONReader2 = jSONReader;
                            type2 = type;
                            obj2 = obj;
                            j12 = j11;
                        } else {
                            interfaceC4144u3M10188n = interfaceC4144u3M10187m;
                            jSONReader2 = jSONReader;
                            obj2 = obj;
                            j12 = j11;
                            type2 = type;
                        }
                        T t11 = (T) interfaceC4144u3M10188n.mo9751K(jSONReader2, type2, obj2, j12);
                        jSONReader.mo10119k1(',');
                        return t11;
                    }
                    AbstractC4030k abstractC4030kMo9762k = mo9762k(jMo10136o2);
                    if (abstractC4030kMo9762k == null) {
                        m10778l(jSONReader, null);
                    } else if (jSONReader.mo10079Y0()) {
                        jSONReader.mo10106g1();
                        String strMo10101e3 = jSONReader.mo10101e3();
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(Long.valueOf(jMo10136o2), strMo10101e3);
                    } else {
                        Object objMo10687H = abstractC4030kMo9762k.mo10687H(jSONReader);
                        linkedHashMap = linkedHashMap;
                        if (linkedHashMap == 0) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        linkedHashMap.put(Long.valueOf(abstractC4030kMo9762k.f8281m), objMo10687H);
                    }
                }
                i11++;
                linkedHashMap = linkedHashMap;
            }
            map = map2;
        } else {
            if (!jSONReader.m10090b1()) {
                throw new JSONException(jSONReader.mo10047K0("expect object, but " + C3873i.m10555M(jSONReader.mo10037F0())));
            }
            int iMo10141p3 = jSONReader.mo10141p3();
            linkedHashMap = 0;
            int i12 = 0;
            while (i12 < iMo10141p3) {
                AbstractC4030k abstractC4030k = this.f8644n[i12];
                Object objMo10687H2 = abstractC4030k.mo10687H(jSONReader);
                if (linkedHashMap == 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(Long.valueOf(abstractC4030k.f8281m), objMo10687H2);
                i12++;
                linkedHashMap = linkedHashMap;
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = Collections.EMPTY_MAP;
        }
        T t12 = (T) mo9765q(linkedHashMap);
        AbstractC4030k[] abstractC4030kArr = this.f8690v;
        if (abstractC4030kArr != null) {
            for (AbstractC4030k abstractC4030k2 : abstractC4030kArr) {
                abstractC4030k2.mo10691i(t12, linkedHashMap.get(Long.valueOf(abstractC4030k2.f8281m)));
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Long l11 = (Long) entry.getKey();
                String str = (String) entry.getValue();
                AbstractC4030k abstractC4030kMo9762k2 = mo9762k(l11.longValue());
                if ("..".equals(str)) {
                    abstractC4030kMo9762k2.mo10691i(t12, t12);
                } else {
                    abstractC4030kMo9762k2.m10888o(jSONReader, t12, str);
                }
            }
        }
        return t12;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        LinkedHashMap linkedHashMap;
        InterfaceC4144u3 interfaceC4144u3M10188n;
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, 0L);
        }
        char c11 = ',';
        int i11 = 0;
        LinkedHashMap linkedHashMap2 = null;
        if (jSONReader.mo10049L0() && jSONReader.m10093c1(j11 | this.f8056e)) {
            jSONReader.mo10106g1();
            while (true) {
                AbstractC4030k[] abstractC4030kArr = this.f8644n;
                if (i11 >= abstractC4030kArr.length) {
                    break;
                }
                Object objMo10687H = abstractC4030kArr[i11].mo10687H(jSONReader);
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                linkedHashMap2.put(Long.valueOf(this.f8644n[i11].f8281m), objMo10687H);
                i11++;
                linkedHashMap2 = linkedHashMap2;
            }
            if (!jSONReader.mo10119k1(']')) {
                throw new JSONException(jSONReader.mo10047K0("array not end, " + jSONReader.m10126m0()));
            }
            jSONReader.mo10119k1(',');
            Map<Long, Object> map = linkedHashMap2;
            if (linkedHashMap2 == null) {
                map = Collections.EMPTY_MAP;
            }
            return mo9765q(map);
        }
        if (!jSONReader.mo10146r1() && !jSONReader.m10102f1() && jSONReader.mo10110h1()) {
            return null;
        }
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        long jM10184j = this.f8056e | j11 | c3837bM10153t0.m10184j();
        LinkedHashMap linkedHashMap3 = null;
        int i12 = 0;
        while (!jSONReader.mo10119k1('}')) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == 0) {
                linkedHashMap = linkedHashMap3;
                linkedHashMap3 = linkedHashMap;
            } else if (jMo10136o2 == this.f8643m && i12 == 0) {
                long jMo10108g3 = jSONReader.mo10108g3();
                if (jMo10108g3 != this.f8058g) {
                    if ((JSONReader.Feature.SupportAutoType.mask & jM10184j) != 0) {
                        interfaceC4144u3M10188n = c3837bM10153t0.m10187m(jMo10108g3);
                        if (interfaceC4144u3M10188n == null) {
                            interfaceC4144u3M10188n = c3837bM10153t0.m10189o(jSONReader.mo10033D0(), this.f8053b, this.f8056e);
                        }
                    } else {
                        interfaceC4144u3M10188n = c3837bM10153t0.m10188n(jSONReader.mo10033D0(), this.f8053b);
                    }
                    if (interfaceC4144u3M10188n == null) {
                        interfaceC4144u3M10188n = c3837bM10153t0.m10189o(jSONReader.mo10033D0(), this.f8053b, this.f8056e);
                    }
                    if (interfaceC4144u3M10188n != null) {
                        T t11 = (T) interfaceC4144u3M10188n.mo9758e(jSONReader, type, obj, 0L);
                        jSONReader.mo10119k1(c11);
                        return t11;
                    }
                }
                linkedHashMap = linkedHashMap3;
                linkedHashMap3 = linkedHashMap;
            } else {
                AbstractC4030k abstractC4030kMo9762k = mo9762k(jMo10136o2);
                if (abstractC4030kMo9762k == null) {
                    linkedHashMap = linkedHashMap3;
                    if ((JSONReader.Feature.SupportSmartMatch.mask & jM10184j) != 0) {
                        long jMo10171z0 = jSONReader.mo10171z0();
                        if (jMo10171z0 != jMo10136o2) {
                            abstractC4030kMo9762k = mo9763n(jMo10171z0);
                        }
                    }
                } else {
                    linkedHashMap = linkedHashMap3;
                }
                if (abstractC4030kMo9762k == null) {
                    m10778l(jSONReader, null);
                    linkedHashMap3 = linkedHashMap;
                } else {
                    Object objMo10687H2 = abstractC4030kMo9762k.mo10687H(jSONReader);
                    linkedHashMap3 = linkedHashMap == null ? new LinkedHashMap() : linkedHashMap;
                    linkedHashMap3.put(Long.valueOf(abstractC4030kMo9762k instanceof C3929b3 ? ((C3929b3) abstractC4030kMo9762k).f7991y : abstractC4030kMo9762k.f8281m), objMo10687H2);
                }
            }
            i12++;
            c11 = ',';
        }
        T tMo9765q = mo9765q(linkedHashMap3 == null ? Collections.EMPTY_MAP : linkedHashMap3);
        if (this.f8690v != null && linkedHashMap3 != null) {
            while (true) {
                AbstractC4030k[] abstractC4030kArr2 = this.f8690v;
                if (i11 >= abstractC4030kArr2.length) {
                    break;
                }
                AbstractC4030k abstractC4030k = abstractC4030kArr2[i11];
                Object obj2 = linkedHashMap3.get(Long.valueOf(abstractC4030k.f8281m));
                if (obj2 != null) {
                    abstractC4030k.mo10691i(tMo9765q, obj2);
                }
                i11++;
            }
        }
        jSONReader.mo10119k1(c11);
        return tMo9765q;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: q */
    public T mo9765q(Map<Long, Object> map) {
        return (T) this.f8691w.apply(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.alibaba.fastjson2.reader.d5, com.alibaba.fastjson2.reader.z9, com.alibaba.fastjson2.reader.z9<T>] */
    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public T mo9767s(Map map, long j11) {
        long j12;
        Class<?> cls;
        Class<?> cls2;
        Function functionM10678s;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        ?? linkedHashMap = 0;
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            AbstractC4030k abstractC4030kMo9768u = mo9768u(string);
            if (abstractC4030kMo9768u != null) {
                if (value != null && (cls = value.getClass()) != (cls2 = abstractC4030kMo9768u.f8271c) && (functionM10678s = objectReaderProviderM10613q.m10678s(cls, cls2)) != null) {
                    value = functionM10678s.apply(value);
                }
                if (linkedHashMap == 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                if (abstractC4030kMo9768u instanceof C3929b3) {
                    j12 = ((C3929b3) abstractC4030kMo9768u).f7991y;
                } else {
                    j12 = abstractC4030kMo9768u.f8281m;
                }
                linkedHashMap.put(Long.valueOf(j12), value);
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = Collections.EMPTY_MAP;
        }
        T t11 = (T) mo9765q(linkedHashMap);
        int i11 = 0;
        while (true) {
            AbstractC4030k[] abstractC4030kArr = this.f8690v;
            if (i11 < abstractC4030kArr.length) {
                AbstractC4030k abstractC4030k = abstractC4030kArr[i11];
                Object objMo9767s = map.get(abstractC4030k.f8270b);
                if (objMo9767s != null) {
                    Class<?> cls3 = objMo9767s.getClass();
                    Class<?> cls4 = abstractC4030k.f8271c;
                    if (cls3 != cls4) {
                        Function functionM10678s2 = objectReaderProviderM10613q.m10678s(cls3, cls4);
                        if (functionM10678s2 != null) {
                            objMo9767s = functionM10678s2.apply(objMo9767s);
                        } else if (objMo9767s instanceof Map) {
                            objMo9767s = abstractC4030k.mo10707A(C3885l.m10602f(objectReaderProviderM10613q, new JSONReader.Feature[0])).mo9767s((Map) objMo9767s, abstractC4030k.f8273e | j11);
                        }
                    }
                    abstractC4030k.mo10691i(t11, objMo9767s);
                }
                i11++;
            } else {
                return t11;
            }
        }
    }
}
