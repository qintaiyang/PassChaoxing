package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import p379w1.C7585p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.h3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3475h3 {
    /* renamed from: g */
    public static Object m7556g(InterfaceC3618u3 interfaceC3618u3, Map map, JSONReader.Feature... featureArr) {
        long j9 = 0;
        for (JSONReader.Feature feature : featureArr) {
            j9 |= feature.mask;
        }
        return interfaceC3618u3.mo6479s(map, j9);
    }

    /* renamed from: i */
    public static Function m7558i(InterfaceC3618u3 interfaceC3618u3) {
        return null;
    }

    /* renamed from: k */
    public static AbstractC3504k m7560k(InterfaceC3618u3 interfaceC3618u3, long j9) {
        return null;
    }

    /* renamed from: m */
    public static AbstractC3504k m7562m(InterfaceC3618u3 interfaceC3618u3, long j9) {
        return null;
    }

    /* renamed from: n */
    public static Class m7563n(InterfaceC3618u3 interfaceC3618u3) {
        return null;
    }

    /* renamed from: t */
    public static Object m7569t(InterfaceC3618u3 interfaceC3618u3, JSONReader jSONReader) {
        return interfaceC3618u3.mo6470e(jSONReader, null, null, interfaceC3618u3.mo6469b());
    }

    /* renamed from: u */
    public static Object m7570u(InterfaceC3618u3 interfaceC3618u3, JSONReader jSONReader, long j9) {
        return interfaceC3618u3.mo6470e(jSONReader, null, null, j9);
    }

    /* renamed from: c */
    public static Object m7552c(InterfaceC3618u3 interfaceC3618u3) {
        return interfaceC3618u3.mo6462I(0L);
    }

    /* renamed from: d */
    public static Object m7553d(InterfaceC3618u3 interfaceC3618u3, long j9) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public static Object m7554e(InterfaceC3618u3 interfaceC3618u3, Collection collection) {
        throw new UnsupportedOperationException(interfaceC3618u3.getClass().getName());
    }

    /* renamed from: f */
    public static Object m7555f(InterfaceC3618u3 interfaceC3618u3, Map map, long j9) {
        Class<?> cls;
        Class<?> cls2;
        Function functionM7396s;
        long j10 = j9;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        Object obj = map.get(interfaceC3618u3.mo6467Q());
        if (obj instanceof String) {
            String str = (String) obj;
            InterfaceC3618u3 interfaceC3618u3Mo6478r = ((JSONReader.Feature.SupportAutoType.mask & j10) != 0 || (interfaceC3618u3 instanceof C3434da)) ? interfaceC3618u3.mo6478r(objectReaderProviderM7331q, C3753x.m7964a(str)) : null;
            if (interfaceC3618u3Mo6478r == null && (interfaceC3618u3Mo6478r = objectReaderProviderM7331q.m7392o(str, interfaceC3618u3.mo6471f(), interfaceC3618u3.mo6469b() | j10)) == null) {
                throw new JSONException("No suitable ObjectReader found for" + str);
            }
            if (interfaceC3618u3Mo6478r != interfaceC3618u3) {
                return interfaceC3618u3Mo6478r.mo6479s(map, j10);
            }
        }
        Object objMo6462I = interfaceC3618u3.mo6462I(0L);
        for (Map.Entry entry : map.entrySet()) {
            AbstractC3504k abstractC3504kMo6480u = interfaceC3618u3.mo6480u(entry.getKey().toString());
            if (abstractC3504kMo6480u != null) {
                Object value = entry.getValue();
                Class cls3 = abstractC3504kMo6480u.f6544c;
                Type type = abstractC3504kMo6480u.f6545d;
                if (value != null && (cls = value.getClass()) != (cls2 = abstractC3504kMo6480u.f6544c) && (functionM7396s = objectReaderProviderM7331q.m7396s(cls, cls2)) != null) {
                    value = functionM7396s.apply(value);
                }
                if (value != null && type != value.getClass()) {
                    if (value instanceof JSONObject) {
                        value = ((JSONObject) value).m6637to(type, new JSONReader.Feature[0]);
                    } else if (value instanceof JSONArray) {
                        value = ((JSONArray) value).m6629to(type);
                    } else if (j10 == 0 && !cls3.isInstance(value) && abstractC3504kMo6480u.f6547f == null) {
                        value = C3745s0.m7904b(value, cls3, objectReaderProviderM7331q);
                    } else {
                        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(C3327d.m7180Z0(value));
                        try {
                            Object objMo6470e = abstractC3504kMo6480u.mo7426B(jSONReaderM6709A1).mo6470e(jSONReaderM6709A1, null, entry.getKey(), j10);
                            if (jSONReaderM6709A1 != null) {
                                jSONReaderM6709A1.close();
                            }
                            value = objMo6470e;
                        } finally {
                        }
                    }
                }
                abstractC3504kMo6480u.mo7409i(objMo6462I, value);
                j10 = j9;
            }
        }
        Function functionMo6473i = interfaceC3618u3.mo6473i();
        return functionMo6473i != null ? functionMo6473i.apply(objMo6462I) : objMo6462I;
    }

    /* renamed from: h */
    public static Object m7557h(InterfaceC3618u3 interfaceC3618u3, Map map) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: j */
    public static long m7559j(InterfaceC3618u3 interfaceC3618u3) {
        return 0L;
    }

    /* renamed from: o */
    public static String m7564o(InterfaceC3618u3 interfaceC3618u3) {
        return C7585p2.f23450x;
    }

    /* renamed from: p */
    public static long m7565p(InterfaceC3618u3 interfaceC3618u3) {
        return InterfaceC3618u3.f6899a;
    }

    /* renamed from: q */
    public static Object m7566q(InterfaceC3618u3 interfaceC3618u3, JSONReader jSONReader, Type type, Object obj, long j9) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: r */
    public static Object m7567r(InterfaceC3618u3 interfaceC3618u3, JSONReader jSONReader, Type type, Object obj, long j9) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static InterfaceC3618u3 m7550a(InterfaceC3618u3 interfaceC3618u3, JSONReader.C3311b c3311b, long j9) {
        return c3311b.m6905m(j9);
    }

    /* renamed from: b */
    public static InterfaceC3618u3 m7551b(InterfaceC3618u3 interfaceC3618u3, ObjectReaderProvider objectReaderProvider, long j9) {
        return objectReaderProvider.m7391n(j9);
    }

    /* renamed from: l */
    public static AbstractC3504k m7561l(InterfaceC3618u3 interfaceC3618u3, String str) {
        long jM7964a = C3753x.m7964a(str);
        AbstractC3504k abstractC3504kMo6474k = interfaceC3618u3.mo6474k(jM7964a);
        if (abstractC3504kMo6474k == null) {
            long jM7966c = C3753x.m7966c(str);
            if (jM7966c != jM7964a) {
                return interfaceC3618u3.mo6475n(jM7966c);
            }
        }
        return abstractC3504kMo6474k;
    }

    /* renamed from: s */
    public static Object m7568s(InterfaceC3618u3 interfaceC3618u3, JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6767L0() && jSONReader.m6808b1()) {
            return interfaceC3618u3.mo6468S(jSONReader, type, obj, j9);
        }
        jSONReader.mo6864r1();
        Object objMo6462I = null;
        int i9 = 0;
        while (!jSONReader.mo6861q1()) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == interfaceC3618u3.mo6460A() && i9 == 0) {
                long jMo6826g3 = jSONReader.mo6826g3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3Mo6482w = interfaceC3618u3.mo6482w(c3311bM6871t0, jMo6826g3);
                if (interfaceC3618u3Mo6482w == null) {
                    String strMo6751D0 = jSONReader.mo6751D0();
                    InterfaceC3618u3 interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, null);
                    if (interfaceC3618u3M6906n != null) {
                        interfaceC3618u3Mo6482w = interfaceC3618u3M6906n;
                    } else {
                        throw new JSONException(jSONReader.mo6765K0("No suitable ObjectReader found for" + strMo6751D0));
                    }
                }
                if (interfaceC3618u3Mo6482w != interfaceC3618u3) {
                    return interfaceC3618u3Mo6482w.mo6463K(jSONReader, type, obj, j9);
                }
            } else if (jMo6854o2 != 0) {
                AbstractC3504k abstractC3504kMo6474k = interfaceC3618u3.mo6474k(jMo6854o2);
                if (abstractC3504kMo6474k == null && jSONReader.m6817e1(interfaceC3618u3.mo6469b() | j9)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 != jMo6854o2) {
                        abstractC3504kMo6474k = interfaceC3618u3.mo6475n(jMo6889z0);
                    }
                }
                if (abstractC3504kMo6474k == null) {
                    jSONReader.mo6855o3();
                } else {
                    if (objMo6462I == null) {
                        objMo6462I = interfaceC3618u3.mo6462I(jSONReader.m6871t0().m6902j() | j9);
                    }
                    abstractC3504kMo6474k.mo7406I(jSONReader, objMo6462I);
                }
            }
            i9++;
        }
        if (objMo6462I == null) {
            return interfaceC3618u3.mo6462I(jSONReader.m6871t0().m6902j() | j9);
        }
        return objMo6462I;
    }

    /* renamed from: v */
    public static boolean m7571v(InterfaceC3618u3 interfaceC3618u3, Object obj, String str, long j9, int i9) {
        AbstractC3504k abstractC3504kMo6474k = interfaceC3618u3.mo6474k(j9);
        if (abstractC3504kMo6474k == null) {
            return false;
        }
        abstractC3504kMo6474k.mo7407e(obj, i9);
        return true;
    }

    /* renamed from: w */
    public static boolean m7572w(InterfaceC3618u3 interfaceC3618u3, Object obj, String str, long j9, long j10) {
        AbstractC3504k abstractC3504kMo6474k = interfaceC3618u3.mo6474k(j9);
        if (abstractC3504kMo6474k == null) {
            return false;
        }
        abstractC3504kMo6474k.mo7408h(obj, j10);
        return true;
    }
}
