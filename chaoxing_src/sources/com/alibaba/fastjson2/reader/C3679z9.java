package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.C3359l;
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
public class C3679z9<T> extends C3629v3<T> {

    /* renamed from: u */
    public final String[] f6962u;

    /* renamed from: v */
    public final AbstractC3504k[] f6963v;

    /* renamed from: w */
    public Function<Map<Long, Object>, T> f6964w;

    /* renamed from: x */
    public List<Constructor> f6965x;

    public C3679z9(Class cls, String str, String str2, long j9, Function<Map<Long, Object>, T> function, List<Constructor> list, String[] strArr, AbstractC3504k[] abstractC3504kArr, AbstractC3504k[] abstractC3504kArr2) {
        super(cls, str, str2, j9, null, null, null, m7710B(abstractC3504kArr, abstractC3504kArr2));
        this.f6962u = strArr;
        this.f6964w = function;
        this.f6963v = abstractC3504kArr2;
        this.f6965x = list;
    }

    /* renamed from: B */
    public static AbstractC3504k[] m7710B(AbstractC3504k[] abstractC3504kArr, AbstractC3504k[] abstractC3504kArr2) {
        if (abstractC3504kArr2 == null) {
            return abstractC3504kArr;
        }
        int length = abstractC3504kArr.length;
        AbstractC3504k[] abstractC3504kArr3 = (AbstractC3504k[]) Arrays.copyOf(abstractC3504kArr, abstractC3504kArr2.length + length);
        System.arraycopy(abstractC3504kArr2, 0, abstractC3504kArr3, length, abstractC3504kArr2.length);
        return abstractC3504kArr3;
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
    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        ?? linkedHashMap;
        InterfaceC3618u3 interfaceC3618u3M6906n;
        JSONReader jSONReader2;
        Object obj2;
        long j10;
        Type type2;
        InterfaceC3618u3 interfaceC3618u3Mo6840l0;
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        byte bMo6755F0 = jSONReader.mo6755F0();
        HashMap map = null;
        if (bMo6755F0 == -81) {
            jSONReader.mo6824g1();
            return null;
        }
        if (bMo6755F0 == -110 && (interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6326b, this.f6331g, this.f6329e | j9)) != this) {
            return (T) interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
        }
        if (!jSONReader.mo6767L0()) {
            jSONReader.mo6864r1();
            HashMap map2 = null;
            linkedHashMap = 0;
            int i9 = 0;
            while (!jSONReader.mo6861q1()) {
                long jMo6854o2 = jSONReader.mo6854o2();
                if (jMo6854o2 != 0) {
                    if (jMo6854o2 == InterfaceC3618u3.f6899a && i9 == 0) {
                        long jMo6826g3 = jSONReader.mo6826g3();
                        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                        InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
                        if (interfaceC3618u3M6905m == null) {
                            String strMo6751D0 = jSONReader.mo6751D0();
                            interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, this.f6326b);
                            if (interfaceC3618u3M6906n == null) {
                                throw new JSONException(jSONReader.mo6765K0("auotype not support : " + strMo6751D0));
                            }
                            jSONReader2 = jSONReader;
                            type2 = type;
                            obj2 = obj;
                            j10 = j9;
                        } else {
                            interfaceC3618u3M6906n = interfaceC3618u3M6905m;
                            jSONReader2 = jSONReader;
                            obj2 = obj;
                            j10 = j9;
                            type2 = type;
                        }
                        T t9 = (T) interfaceC3618u3M6906n.mo6463K(jSONReader2, type2, obj2, j10);
                        jSONReader.mo6837k1(',');
                        return t9;
                    }
                    AbstractC3504k abstractC3504kMo6474k = mo6474k(jMo6854o2);
                    if (abstractC3504kMo6474k == null) {
                        m7496l(jSONReader, null);
                    } else if (jSONReader.mo6797Y0()) {
                        jSONReader.mo6824g1();
                        String strMo6819e3 = jSONReader.mo6819e3();
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(Long.valueOf(jMo6854o2), strMo6819e3);
                    } else {
                        Object objMo7405H = abstractC3504kMo6474k.mo7405H(jSONReader);
                        linkedHashMap = linkedHashMap;
                        if (linkedHashMap == 0) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        linkedHashMap.put(Long.valueOf(abstractC3504kMo6474k.f6554m), objMo7405H);
                    }
                }
                i9++;
                linkedHashMap = linkedHashMap;
            }
            map = map2;
        } else {
            if (!jSONReader.m6808b1()) {
                throw new JSONException(jSONReader.mo6765K0("expect object, but " + C3347i.m7273M(jSONReader.mo6755F0())));
            }
            int iMo6859p3 = jSONReader.mo6859p3();
            linkedHashMap = 0;
            int i10 = 0;
            while (i10 < iMo6859p3) {
                AbstractC3504k abstractC3504k = this.f6917n[i10];
                Object objMo7405H2 = abstractC3504k.mo7405H(jSONReader);
                if (linkedHashMap == 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(Long.valueOf(abstractC3504k.f6554m), objMo7405H2);
                i10++;
                linkedHashMap = linkedHashMap;
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = Collections.EMPTY_MAP;
        }
        T t10 = (T) mo6477q(linkedHashMap);
        AbstractC3504k[] abstractC3504kArr = this.f6963v;
        if (abstractC3504kArr != null) {
            for (AbstractC3504k abstractC3504k2 : abstractC3504kArr) {
                abstractC3504k2.mo7409i(t10, linkedHashMap.get(Long.valueOf(abstractC3504k2.f6554m)));
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Long l9 = (Long) entry.getKey();
                String str = (String) entry.getValue();
                AbstractC3504k abstractC3504kMo6474k2 = mo6474k(l9.longValue());
                if ("..".equals(str)) {
                    abstractC3504kMo6474k2.mo7409i(t10, t10);
                } else {
                    abstractC3504kMo6474k2.m7606o(jSONReader, t10, str);
                }
            }
        }
        return t10;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        LinkedHashMap linkedHashMap;
        InterfaceC3618u3 interfaceC3618u3M6906n;
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        char c10 = ',';
        int i9 = 0;
        LinkedHashMap linkedHashMap2 = null;
        if (jSONReader.mo6767L0() && jSONReader.m6811c1(j9 | this.f6329e)) {
            jSONReader.mo6824g1();
            while (true) {
                AbstractC3504k[] abstractC3504kArr = this.f6917n;
                if (i9 >= abstractC3504kArr.length) {
                    break;
                }
                Object objMo7405H = abstractC3504kArr[i9].mo7405H(jSONReader);
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                linkedHashMap2.put(Long.valueOf(this.f6917n[i9].f6554m), objMo7405H);
                i9++;
                linkedHashMap2 = linkedHashMap2;
            }
            if (!jSONReader.mo6837k1(']')) {
                throw new JSONException(jSONReader.mo6765K0("array not end, " + jSONReader.m6844m0()));
            }
            jSONReader.mo6837k1(',');
            Map<Long, Object> map = linkedHashMap2;
            if (linkedHashMap2 == null) {
                map = Collections.EMPTY_MAP;
            }
            return mo6477q(map);
        }
        if (!jSONReader.mo6864r1() && !jSONReader.m6820f1() && jSONReader.mo6828h1()) {
            return null;
        }
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        long jM6902j = this.f6329e | j9 | c3311bM6871t0.m6902j();
        LinkedHashMap linkedHashMap3 = null;
        int i10 = 0;
        while (!jSONReader.mo6837k1('}')) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == 0) {
                linkedHashMap = linkedHashMap3;
                linkedHashMap3 = linkedHashMap;
            } else if (jMo6854o2 == this.f6916m && i10 == 0) {
                long jMo6826g3 = jSONReader.mo6826g3();
                if (jMo6826g3 != this.f6331g) {
                    if ((JSONReader.Feature.SupportAutoType.mask & jM6902j) != 0) {
                        interfaceC3618u3M6906n = c3311bM6871t0.m6905m(jMo6826g3);
                        if (interfaceC3618u3M6906n == null) {
                            interfaceC3618u3M6906n = c3311bM6871t0.m6907o(jSONReader.mo6751D0(), this.f6326b, this.f6329e);
                        }
                    } else {
                        interfaceC3618u3M6906n = c3311bM6871t0.m6906n(jSONReader.mo6751D0(), this.f6326b);
                    }
                    if (interfaceC3618u3M6906n == null) {
                        interfaceC3618u3M6906n = c3311bM6871t0.m6907o(jSONReader.mo6751D0(), this.f6326b, this.f6329e);
                    }
                    if (interfaceC3618u3M6906n != null) {
                        T t9 = (T) interfaceC3618u3M6906n.mo6470e(jSONReader, type, obj, 0L);
                        jSONReader.mo6837k1(c10);
                        return t9;
                    }
                }
                linkedHashMap = linkedHashMap3;
                linkedHashMap3 = linkedHashMap;
            } else {
                AbstractC3504k abstractC3504kMo6474k = mo6474k(jMo6854o2);
                if (abstractC3504kMo6474k == null) {
                    linkedHashMap = linkedHashMap3;
                    if ((JSONReader.Feature.SupportSmartMatch.mask & jM6902j) != 0) {
                        long jMo6889z0 = jSONReader.mo6889z0();
                        if (jMo6889z0 != jMo6854o2) {
                            abstractC3504kMo6474k = mo6475n(jMo6889z0);
                        }
                    }
                } else {
                    linkedHashMap = linkedHashMap3;
                }
                if (abstractC3504kMo6474k == null) {
                    m7496l(jSONReader, null);
                    linkedHashMap3 = linkedHashMap;
                } else {
                    Object objMo7405H2 = abstractC3504kMo6474k.mo7405H(jSONReader);
                    linkedHashMap3 = linkedHashMap == null ? new LinkedHashMap() : linkedHashMap;
                    linkedHashMap3.put(Long.valueOf(abstractC3504kMo6474k instanceof C3403b3 ? ((C3403b3) abstractC3504kMo6474k).f6264y : abstractC3504kMo6474k.f6554m), objMo7405H2);
                }
            }
            i10++;
            c10 = ',';
        }
        T tMo6477q = mo6477q(linkedHashMap3 == null ? Collections.EMPTY_MAP : linkedHashMap3);
        if (this.f6963v != null && linkedHashMap3 != null) {
            while (true) {
                AbstractC3504k[] abstractC3504kArr2 = this.f6963v;
                if (i9 >= abstractC3504kArr2.length) {
                    break;
                }
                AbstractC3504k abstractC3504k = abstractC3504kArr2[i9];
                Object obj2 = linkedHashMap3.get(Long.valueOf(abstractC3504k.f6554m));
                if (obj2 != null) {
                    abstractC3504k.mo7409i(tMo6477q, obj2);
                }
                i9++;
            }
        }
        jSONReader.mo6837k1(c10);
        return tMo6477q;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: q */
    public T mo6477q(Map<Long, Object> map) {
        return (T) this.f6964w.apply(map);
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
    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public T mo6479s(Map map, long j9) {
        long j10;
        Class<?> cls;
        Class<?> cls2;
        Function functionM7396s;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        ?? linkedHashMap = 0;
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            AbstractC3504k abstractC3504kMo6480u = mo6480u(string);
            if (abstractC3504kMo6480u != null) {
                if (value != null && (cls = value.getClass()) != (cls2 = abstractC3504kMo6480u.f6544c) && (functionM7396s = objectReaderProviderM7331q.m7396s(cls, cls2)) != null) {
                    value = functionM7396s.apply(value);
                }
                if (linkedHashMap == 0) {
                    linkedHashMap = new LinkedHashMap();
                }
                if (abstractC3504kMo6480u instanceof C3403b3) {
                    j10 = ((C3403b3) abstractC3504kMo6480u).f6264y;
                } else {
                    j10 = abstractC3504kMo6480u.f6554m;
                }
                linkedHashMap.put(Long.valueOf(j10), value);
            }
        }
        if (linkedHashMap == 0) {
            linkedHashMap = Collections.EMPTY_MAP;
        }
        T t9 = (T) mo6477q(linkedHashMap);
        int i9 = 0;
        while (true) {
            AbstractC3504k[] abstractC3504kArr = this.f6963v;
            if (i9 < abstractC3504kArr.length) {
                AbstractC3504k abstractC3504k = abstractC3504kArr[i9];
                Object objMo6479s = map.get(abstractC3504k.f6543b);
                if (objMo6479s != null) {
                    Class<?> cls3 = objMo6479s.getClass();
                    Class<?> cls4 = abstractC3504k.f6544c;
                    if (cls3 != cls4) {
                        Function functionM7396s2 = objectReaderProviderM7331q.m7396s(cls3, cls4);
                        if (functionM7396s2 != null) {
                            objMo6479s = functionM7396s2.apply(objMo6479s);
                        } else if (objMo6479s instanceof Map) {
                            objMo6479s = abstractC3504k.mo7425A(C3359l.m7320f(objectReaderProviderM7331q, new JSONReader.Feature[0])).mo6479s((Map) objMo6479s, abstractC3504k.f6546e | j9);
                        }
                    }
                    abstractC3504k.mo7409i(t9, objMo6479s);
                }
                i9++;
            } else {
                return t9;
            }
        }
    }
}
