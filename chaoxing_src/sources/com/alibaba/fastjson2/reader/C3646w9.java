package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.w9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3646w9<T> extends C3629v3<T> {
    public C3646w9(Class cls, String str, String str2, long j9, Supplier supplier, Function function, AbstractC3504k[] abstractC3504kArr) {
        super(cls, str, str2, j9, null, supplier, function, abstractC3504kArr);
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public T mo6462I(long j9) {
        return (T) Proxy.newProxyInstance(this.f6326b.getClassLoader(), new Class[]{this.f6326b}, new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        long j10;
        long j11;
        InterfaceC3618u3 interfaceC3618u3M6907o;
        String strMo6751D0;
        Class clsC;
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, j9);
        }
        char c10 = ',';
        if (jSONReader.mo6857p1()) {
            jSONReader.mo6837k1(',');
            return null;
        }
        if (jSONReader.mo6767L0() && jSONReader.m6811c1(mo6469b() | j9)) {
            return mo6461D(jSONReader, type, obj, j9);
        }
        JSONObject jSONObject = new JSONObject();
        if (!jSONReader.mo6837k1('{')) {
            char cM6844m0 = jSONReader.m6844m0();
            if (cM6844m0 == 't' || cM6844m0 == 'f') {
                jSONReader.mo6835j2();
                return null;
            }
            if (cM6844m0 != '\"' && cM6844m0 != '\'' && cM6844m0 != '}') {
                throw new JSONException(jSONReader.m6763J0());
            }
        }
        char c11 = 0;
        int i9 = 0;
        while (!jSONReader.mo6837k1('}')) {
            JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
            long jMo6854o2 = jSONReader.mo6854o2();
            JSONReader.a aVarM6898f = c3311bM6871t0.m6898f();
            if (i9 == 0 && jMo6854o2 == mo6460A()) {
                long jMo6469b = j9 | mo6469b() | c3311bM6871t0.m6902j();
                if ((JSONReader.Feature.SupportAutoType.mask & jMo6469b) != 0 || aVarM6898f != null) {
                    long jMo6826g3 = jSONReader.mo6826g3();
                    if (aVarM6898f != null) {
                        Class clsE = aVarM6898f.e(jMo6826g3, this.f6326b, jMo6469b);
                        j10 = jMo6826g3;
                        j11 = jMo6469b;
                        if (clsE == null && (clsC = aVarM6898f.c(jSONReader.mo6751D0(), this.f6326b, j11)) != null) {
                            interfaceC3618u3M6907o = c3311bM6871t0.m6904l(clsC);
                        }
                        if (interfaceC3618u3M6907o == null) {
                            interfaceC3618u3M6907o = mo6482w(c3311bM6871t0, j10);
                        }
                        if (interfaceC3618u3M6907o != null) {
                            strMo6751D0 = jSONReader.mo6751D0();
                            interfaceC3618u3M6907o = c3311bM6871t0.m6907o(strMo6751D0, this.f6326b, j11);
                            if (interfaceC3618u3M6907o == null) {
                                throw new JSONException(jSONReader.mo6765K0("No suitable ObjectReader found for" + strMo6751D0));
                            }
                        } else {
                            strMo6751D0 = null;
                        }
                        if (interfaceC3618u3M6907o == this) {
                            AbstractC3504k abstractC3504kMo6474k = interfaceC3618u3M6907o.mo6474k(jMo6854o2);
                            if (abstractC3504kMo6474k != null && strMo6751D0 == null) {
                                strMo6751D0 = jSONReader.mo6751D0();
                            }
                            Object obj2 = strMo6751D0;
                            T t9 = (T) interfaceC3618u3M6907o.mo6470e(jSONReader, null, null, j9 | mo6469b());
                            if (abstractC3504kMo6474k != null) {
                                abstractC3504kMo6474k.mo7409i(t9, obj2);
                            }
                            return t9;
                        }
                    } else {
                        j10 = jMo6826g3;
                        j11 = jMo6469b;
                    }
                    interfaceC3618u3M6907o = null;
                    if (interfaceC3618u3M6907o == null) {
                    }
                    if (interfaceC3618u3M6907o != null) {
                    }
                    if (interfaceC3618u3M6907o == this) {
                    }
                }
            } else {
                AbstractC3504k abstractC3504kMo6474k2 = mo6474k(jMo6854o2);
                if (abstractC3504kMo6474k2 == null && jSONReader.m6817e1(j9 | mo6469b())) {
                    abstractC3504kMo6474k2 = mo6475n(jSONReader.mo6889z0());
                }
                if (abstractC3504kMo6474k2 == null) {
                    jSONObject.put(jSONReader.mo6874u0(), jSONReader.mo6801Z1());
                } else {
                    jSONObject.put(abstractC3504kMo6474k2.f6543b, abstractC3504kMo6474k2.mo7405H(jSONReader));
                }
            }
            i9++;
            c10 = ',';
            c11 = 0;
        }
        jSONReader.mo6837k1(c10);
        ClassLoader classLoader = this.f6326b.getClassLoader();
        Class[] clsArr = new Class[1];
        clsArr[c11] = this.f6326b;
        T t10 = (T) Proxy.newProxyInstance(classLoader, clsArr, jSONObject);
        Function functionMo6473i = mo6473i();
        if (functionMo6473i != null) {
            t10 = (T) functionMo6473i.apply(t10);
        }
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(t10);
        }
        return t10;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public T mo6479s(Map map, long j9) {
        return (T) Proxy.newProxyInstance(this.f6326b.getClassLoader(), new Class[]{this.f6326b}, map instanceof JSONObject ? (JSONObject) map : new JSONObject(map));
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6857p1()) {
            return null;
        }
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6326b, this.f6331g, this.f6329e | j9);
        if (interfaceC3618u3Mo6840l0 != null && interfaceC3618u3Mo6840l0.mo6471f() != this.f6326b) {
            return (T) interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
        }
        if (jSONReader.mo6767L0()) {
            if (jSONReader.m6808b1()) {
                return mo6468S(jSONReader, type, obj, j9);
            }
            throw new JSONException(jSONReader.mo6765K0("expect object, but " + C3347i.m7273M(jSONReader.mo6755F0())));
        }
        jSONReader.mo6864r1();
        JSONObject jSONObject = new JSONObject();
        int i9 = 0;
        while (!jSONReader.mo6861q1()) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == this.f6916m && i9 == 0) {
                long jMo6833i3 = jSONReader.mo6833i3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3Mo6482w = mo6482w(c3311bM6871t0, jMo6833i3);
                if (interfaceC3618u3Mo6482w == null) {
                    String strMo6751D0 = jSONReader.mo6751D0();
                    InterfaceC3618u3 interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, null);
                    if (interfaceC3618u3M6906n != null) {
                        interfaceC3618u3Mo6482w = interfaceC3618u3M6906n;
                    } else {
                        throw new JSONException(jSONReader.mo6765K0("auotype not support : " + strMo6751D0));
                    }
                }
                if (interfaceC3618u3Mo6482w != this) {
                    jSONReader.m6843l3(true);
                    return (T) interfaceC3618u3Mo6482w.mo6463K(jSONReader, type, obj, j9);
                }
            } else if (jMo6854o2 != 0) {
                AbstractC3504k abstractC3504kMo6474k = mo6474k(jMo6854o2);
                if (abstractC3504kMo6474k == null && jSONReader.m6817e1(this.f6329e | j9)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 != jMo6854o2) {
                        abstractC3504kMo6474k = mo6475n(jMo6889z0);
                    }
                }
                if (abstractC3504kMo6474k == null) {
                    jSONObject.put(jSONReader.mo6874u0(), jSONReader.mo6801Z1());
                } else {
                    jSONObject.put(abstractC3504kMo6474k.f6543b, abstractC3504kMo6474k.mo7405H(jSONReader));
                }
            }
            i9++;
        }
        T t9 = (T) Proxy.newProxyInstance(this.f6326b.getClassLoader(), new Class[]{this.f6326b}, jSONObject);
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(t9);
        }
        return t9;
    }
}
