package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import p1035w1.C41018p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.h3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C4001h3 {
    /* renamed from: g */
    public static Object m10838g(InterfaceC4144u3 interfaceC4144u3, Map map, JSONReader.Feature... featureArr) {
        long j11 = 0;
        for (JSONReader.Feature feature : featureArr) {
            j11 |= feature.mask;
        }
        return interfaceC4144u3.mo9767s(map, j11);
    }

    /* renamed from: i */
    public static Function m10840i(InterfaceC4144u3 interfaceC4144u3) {
        return null;
    }

    /* renamed from: k */
    public static AbstractC4030k m10842k(InterfaceC4144u3 interfaceC4144u3, long j11) {
        return null;
    }

    /* renamed from: m */
    public static AbstractC4030k m10844m(InterfaceC4144u3 interfaceC4144u3, long j11) {
        return null;
    }

    /* renamed from: n */
    public static Class m10845n(InterfaceC4144u3 interfaceC4144u3) {
        return null;
    }

    /* renamed from: t */
    public static Object m10851t(InterfaceC4144u3 interfaceC4144u3, JSONReader jSONReader) {
        return interfaceC4144u3.mo9758e(jSONReader, null, null, interfaceC4144u3.mo9757b());
    }

    /* renamed from: u */
    public static Object m10852u(InterfaceC4144u3 interfaceC4144u3, JSONReader jSONReader, long j11) {
        return interfaceC4144u3.mo9758e(jSONReader, null, null, j11);
    }

    /* renamed from: c */
    public static Object m10834c(InterfaceC4144u3 interfaceC4144u3) {
        return interfaceC4144u3.mo9750I(0L);
    }

    /* renamed from: d */
    public static Object m10835d(InterfaceC4144u3 interfaceC4144u3, long j11) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public static Object m10836e(InterfaceC4144u3 interfaceC4144u3, Collection collection) {
        throw new UnsupportedOperationException(interfaceC4144u3.getClass().getName());
    }

    /* renamed from: f */
    public static Object m10837f(InterfaceC4144u3 interfaceC4144u3, Map map, long j11) {
        Class<?> cls;
        Class<?> cls2;
        Function functionM10678s;
        long j12 = j11;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Object obj = map.get(interfaceC4144u3.mo9755Q());
        if (obj instanceof String) {
            String str = (String) obj;
            InterfaceC4144u3 interfaceC4144u3Mo9766r = ((JSONReader.Feature.SupportAutoType.mask & j12) != 0 || (interfaceC4144u3 instanceof C3960da)) ? interfaceC4144u3.mo9766r(objectReaderProviderM10613q, C4279x.m11246a(str)) : null;
            if (interfaceC4144u3Mo9766r == null && (interfaceC4144u3Mo9766r = objectReaderProviderM10613q.m10674o(str, interfaceC4144u3.mo9759f(), interfaceC4144u3.mo9757b() | j12)) == null) {
                throw new JSONException("No suitable ObjectReader found for" + str);
            }
            if (interfaceC4144u3Mo9766r != interfaceC4144u3) {
                return interfaceC4144u3Mo9766r.mo9767s(map, j12);
            }
        }
        Object objMo9750I = interfaceC4144u3.mo9750I(0L);
        for (Map.Entry entry : map.entrySet()) {
            AbstractC4030k abstractC4030kMo9768u = interfaceC4144u3.mo9768u(entry.getKey().toString());
            if (abstractC4030kMo9768u != null) {
                Object value = entry.getValue();
                Class cls3 = abstractC4030kMo9768u.f8271c;
                Type type = abstractC4030kMo9768u.f8272d;
                if (value != null && (cls = value.getClass()) != (cls2 = abstractC4030kMo9768u.f8271c) && (functionM10678s = objectReaderProviderM10613q.m10678s(cls, cls2)) != null) {
                    value = functionM10678s.apply(value);
                }
                if (value != null && type != value.getClass()) {
                    if (value instanceof JSONObject) {
                        value = ((JSONObject) value).m9919to(type, new JSONReader.Feature[0]);
                    } else if (value instanceof JSONArray) {
                        value = ((JSONArray) value).m9911to(type);
                    } else if (j12 == 0 && !cls3.isInstance(value) && abstractC4030kMo9768u.f8274f == null) {
                        value = C4271s0.m11186b(value, cls3, objectReaderProviderM10613q);
                    } else {
                        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(C3853d.m10462Z0(value));
                        try {
                            Object objMo9758e = abstractC4030kMo9768u.mo10708B(jSONReaderM9991A1).mo9758e(jSONReaderM9991A1, null, entry.getKey(), j12);
                            if (jSONReaderM9991A1 != null) {
                                jSONReaderM9991A1.close();
                            }
                            value = objMo9758e;
                        } finally {
                        }
                    }
                }
                abstractC4030kMo9768u.mo10691i(objMo9750I, value);
                j12 = j11;
            }
        }
        Function functionMo9761i = interfaceC4144u3.mo9761i();
        return functionMo9761i != null ? functionMo9761i.apply(objMo9750I) : objMo9750I;
    }

    /* renamed from: h */
    public static Object m10839h(InterfaceC4144u3 interfaceC4144u3, Map map) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: j */
    public static long m10841j(InterfaceC4144u3 interfaceC4144u3) {
        return 0L;
    }

    /* renamed from: o */
    public static String m10846o(InterfaceC4144u3 interfaceC4144u3) {
        return C41018p2.f149107x;
    }

    /* renamed from: p */
    public static long m10847p(InterfaceC4144u3 interfaceC4144u3) {
        return InterfaceC4144u3.f8626a;
    }

    /* renamed from: q */
    public static Object m10848q(InterfaceC4144u3 interfaceC4144u3, JSONReader jSONReader, Type type, Object obj, long j11) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: r */
    public static Object m10849r(InterfaceC4144u3 interfaceC4144u3, JSONReader jSONReader, Type type, Object obj, long j11) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static InterfaceC4144u3 m10832a(InterfaceC4144u3 interfaceC4144u3, JSONReader.C3837b c3837b, long j11) {
        return c3837b.m10187m(j11);
    }

    /* renamed from: b */
    public static InterfaceC4144u3 m10833b(InterfaceC4144u3 interfaceC4144u3, ObjectReaderProvider objectReaderProvider, long j11) {
        return objectReaderProvider.m10673n(j11);
    }

    /* renamed from: l */
    public static AbstractC4030k m10843l(InterfaceC4144u3 interfaceC4144u3, String str) {
        long jM11246a = C4279x.m11246a(str);
        AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3.mo9762k(jM11246a);
        if (abstractC4030kMo9762k == null) {
            long jM11248c = C4279x.m11248c(str);
            if (jM11248c != jM11246a) {
                return interfaceC4144u3.mo9763n(jM11248c);
            }
        }
        return abstractC4030kMo9762k;
    }

    /* renamed from: s */
    public static Object m10850s(InterfaceC4144u3 interfaceC4144u3, JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10049L0() && jSONReader.m10090b1()) {
            return interfaceC4144u3.mo9756S(jSONReader, type, obj, j11);
        }
        jSONReader.mo10146r1();
        Object objMo9750I = null;
        int i11 = 0;
        while (!jSONReader.mo10143q1()) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == interfaceC4144u3.mo9748A() && i11 == 0) {
                long jMo10108g3 = jSONReader.mo10108g3();
                JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                InterfaceC4144u3 interfaceC4144u3Mo9770w = interfaceC4144u3.mo9770w(c3837bM10153t0, jMo10108g3);
                if (interfaceC4144u3Mo9770w == null) {
                    String strMo10033D0 = jSONReader.mo10033D0();
                    InterfaceC4144u3 interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, null);
                    if (interfaceC4144u3M10188n != null) {
                        interfaceC4144u3Mo9770w = interfaceC4144u3M10188n;
                    } else {
                        throw new JSONException(jSONReader.mo10047K0("No suitable ObjectReader found for" + strMo10033D0));
                    }
                }
                if (interfaceC4144u3Mo9770w != interfaceC4144u3) {
                    return interfaceC4144u3Mo9770w.mo9751K(jSONReader, type, obj, j11);
                }
            } else if (jMo10136o2 != 0) {
                AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3.mo9762k(jMo10136o2);
                if (abstractC4030kMo9762k == null && jSONReader.m10099e1(interfaceC4144u3.mo9757b() | j11)) {
                    long jMo10171z0 = jSONReader.mo10171z0();
                    if (jMo10171z0 != jMo10136o2) {
                        abstractC4030kMo9762k = interfaceC4144u3.mo9763n(jMo10171z0);
                    }
                }
                if (abstractC4030kMo9762k == null) {
                    jSONReader.mo10137o3();
                } else {
                    if (objMo9750I == null) {
                        objMo9750I = interfaceC4144u3.mo9750I(jSONReader.m10153t0().m10184j() | j11);
                    }
                    abstractC4030kMo9762k.mo10688I(jSONReader, objMo9750I);
                }
            }
            i11++;
        }
        if (objMo9750I == null) {
            return interfaceC4144u3.mo9750I(jSONReader.m10153t0().m10184j() | j11);
        }
        return objMo9750I;
    }

    /* renamed from: v */
    public static boolean m10853v(InterfaceC4144u3 interfaceC4144u3, Object obj, String str, long j11, int i11) {
        AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3.mo9762k(j11);
        if (abstractC4030kMo9762k == null) {
            return false;
        }
        abstractC4030kMo9762k.mo10689e(obj, i11);
        return true;
    }

    /* renamed from: w */
    public static boolean m10854w(InterfaceC4144u3 interfaceC4144u3, Object obj, String str, long j11, long j12) {
        AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3.mo9762k(j11);
        if (abstractC4030kMo9762k == null) {
            return false;
        }
        abstractC4030kMo9762k.mo10690h(obj, j12);
        return true;
    }
}
