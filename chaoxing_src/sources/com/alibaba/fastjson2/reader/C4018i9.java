package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Supplier;
import p1035w1.C41018p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.i9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4018i9 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4018i9 f8196c = new C4018i9();

    public C4018i9() {
        super(Object.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0135  */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        long j12;
        long j13;
        String strMo10101e3;
        long jMo10136o2;
        Map map;
        Map map2;
        Object objMo10132n2;
        Object objMo10101e3;
        InterfaceC4144u3 interfaceC4144u3M10188n;
        Class clsMo9759f;
        Class<?> clsLoadClass;
        if (jSONReader.mo10062S0()) {
            return jSONReader.mo10083Z1();
        }
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        char c11 = '[';
        char c12 = 'S';
        if (!jSONReader.mo10076X0()) {
            char cM10126m0 = jSONReader.m10126m0();
            if (cM10126m0 == '\"' || cM10126m0 == '\'') {
                return jSONReader.mo10101e3();
            }
            if (cM10126m0 != '+') {
                if (cM10126m0 == 'S') {
                    if (!jSONReader.mo10150s1()) {
                        throw new JSONException(jSONReader.m10045J0());
                    }
                    HashSet hashSet = new HashSet();
                    jSONReader.m10071V1(hashSet);
                    return hashSet;
                }
                if (cM10126m0 == '[') {
                    return jSONReader.mo10087a2();
                }
                if (cM10126m0 != 'f') {
                    if (cM10126m0 == 'n') {
                        return jSONReader.mo10072V2();
                    }
                    if (cM10126m0 != 't') {
                        if (cM10126m0 != '-' && cM10126m0 != '.') {
                            switch (cM10126m0) {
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
                                    throw new JSONException(jSONReader.m10045J0());
                            }
                        }
                    }
                }
                return Boolean.valueOf(jSONReader.mo10117j2());
            }
            return jSONReader.mo10075W2();
        }
        jSONReader.mo10146r1();
        Object obj2 = null;
        if (jSONReader.mo10082Z0()) {
            jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == InterfaceC4144u3.f8626a) {
                if (c3837bM10153t0.m10194t(JSONReader.Feature.SupportAutoType)) {
                    j13 = 0;
                    interfaceC4144u3M10188n = c3837bM10153t0.m10187m(jSONReader.mo10108g3());
                    if (interfaceC4144u3M10188n == null || (clsMo9759f = interfaceC4144u3M10188n.mo9759f()) == null) {
                        strMo10101e3 = null;
                        if (interfaceC4144u3M10188n == null) {
                            strMo10101e3 = jSONReader.mo10033D0();
                            interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10101e3, null);
                        }
                    } else {
                        ClassLoader classLoader = clsMo9759f.getClassLoader();
                        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                        if (classLoader != contextClassLoader) {
                            strMo10101e3 = jSONReader.mo10033D0();
                            try {
                                clsLoadClass = contextClassLoader.loadClass(strMo10101e3);
                            } catch (ClassNotFoundException unused) {
                                clsLoadClass = null;
                            }
                            if (!clsMo9759f.equals(clsLoadClass)) {
                                interfaceC4144u3M10188n = c3837bM10153t0.m10186l(clsLoadClass);
                            }
                        }
                        if (interfaceC4144u3M10188n == null) {
                        }
                    }
                } else {
                    j13 = 0;
                    strMo10101e3 = jSONReader.mo10101e3();
                    interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10101e3, null);
                    if (interfaceC4144u3M10188n == null && jSONReader.m10153t0().m10194t(JSONReader.Feature.ErrorOnNotSupportAutoType)) {
                        throw new JSONException(jSONReader.mo10047K0("autoType not support : " + strMo10101e3));
                    }
                }
                if (interfaceC4144u3M10188n != null) {
                    jSONReader.m10125l3(true);
                    return interfaceC4144u3M10188n.mo9758e(jSONReader, type, obj, j11);
                }
                j12 = j11;
            } else {
                j12 = j11;
                j13 = 0;
                strMo10101e3 = null;
            }
        } else {
            j12 = j11;
            j13 = 0;
            strMo10101e3 = null;
            jMo10136o2 = 0;
        }
        Supplier<Map> supplierM10190p = jSONReader.m10153t0().m10190p();
        if (supplierM10190p != null) {
            map2 = (Map) supplierM10190p.get();
        } else {
            if (((j12 | c3837bM10153t0.m10184j()) & JSONReader.Feature.UseNativeObject.mask) == j13) {
                map = (Map) C3935b9.f8006q.mo9750I(jSONReader.m10138p0(j12));
                if (strMo10101e3 != null) {
                    if (!strMo10101e3.equals("java.util.ImmutableCollections$Map1") && !strMo10101e3.equals("java.util.ImmutableCollections$MapN")) {
                        map.put(C41018p2.f149107x, strMo10101e3);
                    }
                    jMo10136o2 = j13;
                }
                int i11 = 0;
                while (!jSONReader.mo10119k1('}')) {
                    if (i11 == 0 && strMo10101e3 == null && jMo10136o2 != j13) {
                        objMo10132n2 = jSONReader.mo10156u0();
                    } else if (jSONReader.mo10073W0()) {
                        objMo10132n2 = jSONReader.mo10075W2();
                        jSONReader.mo10119k1(':');
                    } else {
                        objMo10132n2 = jSONReader.mo10132n2();
                    }
                    if (objMo10132n2 == null) {
                        objMo10132n2 = jSONReader.m10144q2();
                        if (jSONReader.m10126m0() == ':') {
                            jSONReader.mo10106g1();
                        }
                    }
                    Object obj3 = objMo10132n2;
                    char cM10126m02 = jSONReader.m10126m0();
                    if (cM10126m02 == '\"' || cM10126m02 == '\'') {
                        objMo10101e3 = jSONReader.mo10101e3();
                    } else if (cM10126m02 == '+') {
                        objMo10101e3 = jSONReader.mo10075W2();
                    } else if (cM10126m02 != c12) {
                        if (cM10126m02 == c11) {
                            objMo10101e3 = jSONReader.mo10087a2();
                        } else if (cM10126m02 == 'f') {
                            objMo10101e3 = Boolean.valueOf(jSONReader.mo10117j2());
                        } else if (cM10126m02 == 'n') {
                            jSONReader.mo10069U2();
                            objMo10101e3 = obj2;
                        } else if (cM10126m02 != 't') {
                            if (cM10126m02 != '{') {
                                if (cM10126m02 != '-' && cM10126m02 != '.') {
                                    switch (cM10126m02) {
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
                                            throw new JSONException(jSONReader.m10045J0());
                                    }
                                }
                                objMo10101e3 = jSONReader.mo10075W2();
                            } else {
                                objMo10101e3 = jSONReader.mo10084Z2();
                            }
                        }
                    } else {
                        if (!jSONReader.mo10150s1()) {
                            throw new JSONException(jSONReader.m10045J0());
                        }
                        objMo10101e3 = jSONReader.mo10065T1(HashSet.class);
                    }
                    Object objPut = map.put(obj3, objMo10101e3);
                    if (objPut != null && ((j12 | c3837bM10153t0.m10184j()) & JSONReader.Feature.DuplicateKeyValueAsArray.mask) != j13) {
                        if (objPut instanceof Collection) {
                            ((Collection) objPut).add(objMo10101e3);
                            map.put(obj3, objMo10101e3);
                        } else {
                            map.put(obj3, JSONArray.m9907of(objPut, objMo10101e3));
                        }
                    }
                    i11++;
                    c11 = '[';
                    c12 = 'S';
                    obj2 = null;
                }
                jSONReader.mo10119k1(',');
                return map;
            }
            map2 = new HashMap();
        }
        map = map2;
        if (strMo10101e3 != null) {
        }
        int i112 = 0;
        while (!jSONReader.mo10119k1('}')) {
        }
        jSONReader.mo10119k1(',');
        return map;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        byte bMo10037F0 = jSONReader.mo10037F0();
        if (bMo10037F0 >= 73 && bMo10037F0 <= 125) {
            return jSONReader.mo10101e3();
        }
        if (bMo10037F0 == -110) {
            return jSONReader.mo10122l0(Object.class, 0L, j11).mo9751K(jSONReader, type, obj, j11);
        }
        if (bMo10037F0 == -81) {
            jSONReader.mo10106g1();
            return null;
        }
        return jSONReader.mo10083Z1();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo9759f() {
        return super.mo9759f();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return super.mo9762k(j11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public Object mo9767s(Map map, long j11) {
        InterfaceC4144u3 interfaceC4144u3M10674o;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Object obj = map.get(mo9755Q());
        if (obj instanceof String) {
            String str = (String) obj;
            long jM11246a = C4279x.m11246a(str);
            if ((JSONReader.Feature.SupportAutoType.mask & j11) != 0) {
                interfaceC4144u3M10674o = mo9766r(objectReaderProviderM10613q, jM11246a);
            } else {
                interfaceC4144u3M10674o = null;
            }
            if (interfaceC4144u3M10674o == null && (interfaceC4144u3M10674o = objectReaderProviderM10613q.m10674o(str, mo9759f(), mo9757b() | j11)) == null) {
                throw new JSONException("No suitable ObjectReader found for" + str);
            }
            if (interfaceC4144u3M10674o != this) {
                return interfaceC4144u3M10674o.mo9767s(map, j11);
            }
            return map;
        }
        return map;
    }
}
