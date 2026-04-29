package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Supplier;
import p379w1.C7585p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3492i9 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3492i9 f6469c = new C3492i9();

    public C3492i9() {
        super(Object.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0135  */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        long j10;
        long j11;
        String strMo6819e3;
        long jMo6854o2;
        Map map;
        Map map2;
        Object objMo6850n2;
        Object objMo6819e3;
        InterfaceC3618u3 interfaceC3618u3M6906n;
        Class clsMo6471f;
        Class<?> clsLoadClass;
        if (jSONReader.mo6780S0()) {
            return jSONReader.mo6801Z1();
        }
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        char c10 = '[';
        char c11 = 'S';
        if (!jSONReader.mo6794X0()) {
            char cM6844m0 = jSONReader.m6844m0();
            if (cM6844m0 == '\"' || cM6844m0 == '\'') {
                return jSONReader.mo6819e3();
            }
            if (cM6844m0 != '+') {
                if (cM6844m0 == 'S') {
                    if (!jSONReader.mo6868s1()) {
                        throw new JSONException(jSONReader.m6763J0());
                    }
                    HashSet hashSet = new HashSet();
                    jSONReader.m6789V1(hashSet);
                    return hashSet;
                }
                if (cM6844m0 == '[') {
                    return jSONReader.mo6805a2();
                }
                if (cM6844m0 != 'f') {
                    if (cM6844m0 == 'n') {
                        return jSONReader.mo6790V2();
                    }
                    if (cM6844m0 != 't') {
                        if (cM6844m0 != '-' && cM6844m0 != '.') {
                            switch (cM6844m0) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    break;
                                default:
                                    throw new JSONException(jSONReader.m6763J0());
                            }
                        }
                    }
                }
                return Boolean.valueOf(jSONReader.mo6835j2());
            }
            return jSONReader.mo6793W2();
        }
        jSONReader.mo6864r1();
        Object obj2 = null;
        if (jSONReader.mo6800Z0()) {
            jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == InterfaceC3618u3.f6899a) {
                if (c3311bM6871t0.m6912t(JSONReader.Feature.SupportAutoType)) {
                    j11 = 0;
                    interfaceC3618u3M6906n = c3311bM6871t0.m6905m(jSONReader.mo6826g3());
                    if (interfaceC3618u3M6906n == null || (clsMo6471f = interfaceC3618u3M6906n.mo6471f()) == null) {
                        strMo6819e3 = null;
                        if (interfaceC3618u3M6906n == null) {
                            strMo6819e3 = jSONReader.mo6751D0();
                            interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6819e3, null);
                        }
                    } else {
                        ClassLoader classLoader = clsMo6471f.getClassLoader();
                        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                        if (classLoader != contextClassLoader) {
                            strMo6819e3 = jSONReader.mo6751D0();
                            try {
                                clsLoadClass = contextClassLoader.loadClass(strMo6819e3);
                            } catch (ClassNotFoundException unused) {
                                clsLoadClass = null;
                            }
                            if (!clsMo6471f.equals(clsLoadClass)) {
                                interfaceC3618u3M6906n = c3311bM6871t0.m6904l(clsLoadClass);
                            }
                        }
                        if (interfaceC3618u3M6906n == null) {
                        }
                    }
                } else {
                    j11 = 0;
                    strMo6819e3 = jSONReader.mo6819e3();
                    interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6819e3, null);
                    if (interfaceC3618u3M6906n == null && jSONReader.m6871t0().m6912t(JSONReader.Feature.ErrorOnNotSupportAutoType)) {
                        throw new JSONException(jSONReader.mo6765K0("autoType not support : " + strMo6819e3));
                    }
                }
                if (interfaceC3618u3M6906n != null) {
                    jSONReader.m6843l3(true);
                    return interfaceC3618u3M6906n.mo6470e(jSONReader, type, obj, j9);
                }
                j10 = j9;
            } else {
                j10 = j9;
                j11 = 0;
                strMo6819e3 = null;
            }
        } else {
            j10 = j9;
            j11 = 0;
            strMo6819e3 = null;
            jMo6854o2 = 0;
        }
        Supplier<Map> supplierM6908p = jSONReader.m6871t0().m6908p();
        if (supplierM6908p != null) {
            map2 = (Map) supplierM6908p.get();
        } else {
            if (((j10 | c3311bM6871t0.m6902j()) & JSONReader.Feature.UseNativeObject.mask) == j11) {
                map = (Map) C3409b9.f6279q.mo6462I(jSONReader.m6856p0(j10));
                if (strMo6819e3 != null) {
                    if (!strMo6819e3.equals("java.util.ImmutableCollections$Map1") && !strMo6819e3.equals("java.util.ImmutableCollections$MapN")) {
                        map.put(C7585p2.f23450x, strMo6819e3);
                    }
                    jMo6854o2 = j11;
                }
                int i9 = 0;
                while (!jSONReader.mo6837k1('}')) {
                    if (i9 == 0 && strMo6819e3 == null && jMo6854o2 != j11) {
                        objMo6850n2 = jSONReader.mo6874u0();
                    } else if (jSONReader.mo6791W0()) {
                        objMo6850n2 = jSONReader.mo6793W2();
                        jSONReader.mo6837k1(':');
                    } else {
                        objMo6850n2 = jSONReader.mo6850n2();
                    }
                    if (objMo6850n2 == null) {
                        objMo6850n2 = jSONReader.m6862q2();
                        if (jSONReader.m6844m0() == ':') {
                            jSONReader.mo6824g1();
                        }
                    }
                    Object obj3 = objMo6850n2;
                    char cM6844m02 = jSONReader.m6844m0();
                    if (cM6844m02 == '\"' || cM6844m02 == '\'') {
                        objMo6819e3 = jSONReader.mo6819e3();
                    } else if (cM6844m02 == '+') {
                        objMo6819e3 = jSONReader.mo6793W2();
                    } else if (cM6844m02 != c11) {
                        if (cM6844m02 == c10) {
                            objMo6819e3 = jSONReader.mo6805a2();
                        } else if (cM6844m02 == 'f') {
                            objMo6819e3 = Boolean.valueOf(jSONReader.mo6835j2());
                        } else if (cM6844m02 == 'n') {
                            jSONReader.mo6787U2();
                            objMo6819e3 = obj2;
                        } else if (cM6844m02 != 't') {
                            if (cM6844m02 != '{') {
                                if (cM6844m02 != '-' && cM6844m02 != '.') {
                                    switch (cM6844m02) {
                                        case '0':
                                        case '1':
                                        case '2':
                                        case '3':
                                        case '4':
                                        case '5':
                                        case '6':
                                        case '7':
                                        case '8':
                                        case '9':
                                            break;
                                        default:
                                            throw new JSONException(jSONReader.m6763J0());
                                    }
                                }
                                objMo6819e3 = jSONReader.mo6793W2();
                            } else {
                                objMo6819e3 = jSONReader.mo6802Z2();
                            }
                        }
                    } else {
                        if (!jSONReader.mo6868s1()) {
                            throw new JSONException(jSONReader.m6763J0());
                        }
                        objMo6819e3 = jSONReader.mo6783T1(HashSet.class);
                    }
                    Object objPut = map.put(obj3, objMo6819e3);
                    if (objPut != null && ((j10 | c3311bM6871t0.m6902j()) & JSONReader.Feature.DuplicateKeyValueAsArray.mask) != j11) {
                        if (objPut instanceof Collection) {
                            ((Collection) objPut).add(objMo6819e3);
                            map.put(obj3, objMo6819e3);
                        } else {
                            map.put(obj3, JSONArray.m6625of(objPut, objMo6819e3));
                        }
                    }
                    i9++;
                    c10 = '[';
                    c11 = 'S';
                    obj2 = null;
                }
                jSONReader.mo6837k1(',');
                return map;
            }
            map2 = new HashMap();
        }
        map = map2;
        if (strMo6819e3 != null) {
        }
        int i92 = 0;
        while (!jSONReader.mo6837k1('}')) {
        }
        jSONReader.mo6837k1(',');
        return map;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        byte bMo6755F0 = jSONReader.mo6755F0();
        if (bMo6755F0 >= 73 && bMo6755F0 <= 125) {
            return jSONReader.mo6819e3();
        }
        if (bMo6755F0 == -110) {
            return jSONReader.mo6840l0(Object.class, 0L, j9).mo6463K(jSONReader, type, obj, j9);
        }
        if (bMo6755F0 == -81) {
            jSONReader.mo6824g1();
            return null;
        }
        return jSONReader.mo6801Z1();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo6471f() {
        return super.mo6471f();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return super.mo6474k(j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public Object mo6479s(Map map, long j9) {
        InterfaceC3618u3 interfaceC3618u3M7392o;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        Object obj = map.get(mo6467Q());
        if (obj instanceof String) {
            String str = (String) obj;
            long jM7964a = C3753x.m7964a(str);
            if ((JSONReader.Feature.SupportAutoType.mask & j9) != 0) {
                interfaceC3618u3M7392o = mo6478r(objectReaderProviderM7331q, jM7964a);
            } else {
                interfaceC3618u3M7392o = null;
            }
            if (interfaceC3618u3M7392o == null && (interfaceC3618u3M7392o = objectReaderProviderM7331q.m7392o(str, mo6471f(), mo6469b() | j9)) == null) {
                throw new JSONException("No suitable ObjectReader found for" + str);
            }
            if (interfaceC3618u3M7392o != this) {
                return interfaceC3618u3M7392o.mo6479s(map, j9);
            }
            return map;
        }
        return map;
    }
}
