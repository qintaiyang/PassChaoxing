package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3873i;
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
public final class C4172w9<T> extends C4155v3<T> {
    public C4172w9(Class cls, String str, String str2, long j11, Supplier supplier, Function function, AbstractC4030k[] abstractC4030kArr) {
        super(cls, str, str2, j11, null, supplier, function, abstractC4030kArr);
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public T mo9750I(long j11) {
        return (T) Proxy.newProxyInstance(this.f8053b.getClassLoader(), new Class[]{this.f8053b}, new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        long j12;
        long j13;
        InterfaceC4144u3 interfaceC4144u3M10189o;
        String strMo10033D0;
        Class<?> clsMo121c;
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, j11);
        }
        char c11 = ',';
        if (jSONReader.mo10139p1()) {
            jSONReader.mo10119k1(',');
            return null;
        }
        if (jSONReader.mo10049L0() && jSONReader.m10093c1(mo9757b() | j11)) {
            return mo9749D(jSONReader, type, obj, j11);
        }
        JSONObject jSONObject = new JSONObject();
        if (!jSONReader.mo10119k1('{')) {
            char cM10126m0 = jSONReader.m10126m0();
            if (cM10126m0 == 't' || cM10126m0 == 'f') {
                jSONReader.mo10117j2();
                return null;
            }
            if (cM10126m0 != '\"' && cM10126m0 != '\'' && cM10126m0 != '}') {
                throw new JSONException(jSONReader.m10045J0());
            }
        }
        char c12 = 0;
        int i11 = 0;
        while (!jSONReader.mo10119k1('}')) {
            JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
            long jMo10136o2 = jSONReader.mo10136o2();
            JSONReader.InterfaceC3836a interfaceC3836aM10180f = c3837bM10153t0.m10180f();
            if (i11 == 0 && jMo10136o2 == mo9748A()) {
                long jMo9757b = j11 | mo9757b() | c3837bM10153t0.m10184j();
                if ((JSONReader.Feature.SupportAutoType.mask & jMo9757b) != 0 || interfaceC3836aM10180f != null) {
                    long jMo10108g3 = jSONReader.mo10108g3();
                    if (interfaceC3836aM10180f != null) {
                        Class<?> clsMo122e = interfaceC3836aM10180f.mo122e(jMo10108g3, this.f8053b, jMo9757b);
                        j12 = jMo10108g3;
                        j13 = jMo9757b;
                        if (clsMo122e == null && (clsMo121c = interfaceC3836aM10180f.mo121c(jSONReader.mo10033D0(), this.f8053b, j13)) != null) {
                            interfaceC4144u3M10189o = c3837bM10153t0.m10186l(clsMo121c);
                        }
                        if (interfaceC4144u3M10189o == null) {
                            interfaceC4144u3M10189o = mo9770w(c3837bM10153t0, j12);
                        }
                        if (interfaceC4144u3M10189o != null) {
                            strMo10033D0 = jSONReader.mo10033D0();
                            interfaceC4144u3M10189o = c3837bM10153t0.m10189o(strMo10033D0, this.f8053b, j13);
                            if (interfaceC4144u3M10189o == null) {
                                throw new JSONException(jSONReader.mo10047K0("No suitable ObjectReader found for" + strMo10033D0));
                            }
                        } else {
                            strMo10033D0 = null;
                        }
                        if (interfaceC4144u3M10189o == this) {
                            AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3M10189o.mo9762k(jMo10136o2);
                            if (abstractC4030kMo9762k != null && strMo10033D0 == null) {
                                strMo10033D0 = jSONReader.mo10033D0();
                            }
                            Object obj2 = strMo10033D0;
                            T t11 = (T) interfaceC4144u3M10189o.mo9758e(jSONReader, null, null, j11 | mo9757b());
                            if (abstractC4030kMo9762k != null) {
                                abstractC4030kMo9762k.mo10691i(t11, obj2);
                            }
                            return t11;
                        }
                    } else {
                        j12 = jMo10108g3;
                        j13 = jMo9757b;
                    }
                    interfaceC4144u3M10189o = null;
                    if (interfaceC4144u3M10189o == null) {
                    }
                    if (interfaceC4144u3M10189o != null) {
                    }
                    if (interfaceC4144u3M10189o == this) {
                    }
                }
            } else {
                AbstractC4030k abstractC4030kMo9762k2 = mo9762k(jMo10136o2);
                if (abstractC4030kMo9762k2 == null && jSONReader.m10099e1(j11 | mo9757b())) {
                    abstractC4030kMo9762k2 = mo9763n(jSONReader.mo10171z0());
                }
                if (abstractC4030kMo9762k2 == null) {
                    jSONObject.put(jSONReader.mo10156u0(), jSONReader.mo10083Z1());
                } else {
                    jSONObject.put(abstractC4030kMo9762k2.f8270b, abstractC4030kMo9762k2.mo10687H(jSONReader));
                }
            }
            i11++;
            c11 = ',';
            c12 = 0;
        }
        jSONReader.mo10119k1(c11);
        ClassLoader classLoader = this.f8053b.getClassLoader();
        Class[] clsArr = new Class[1];
        clsArr[c12] = this.f8053b;
        T t12 = (T) Proxy.newProxyInstance(classLoader, clsArr, jSONObject);
        Function functionMo9761i = mo9761i();
        if (functionMo9761i != null) {
            t12 = (T) functionMo9761i.apply(t12);
        }
        JSONSchema jSONSchema = this.f8062k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(t12);
        }
        return t12;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public T mo9767s(Map map, long j11) {
        return (T) Proxy.newProxyInstance(this.f8053b.getClassLoader(), new Class[]{this.f8053b}, map instanceof JSONObject ? (JSONObject) map : new JSONObject(map));
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8053b, this.f8058g, this.f8056e | j11);
        if (interfaceC4144u3Mo10122l0 != null && interfaceC4144u3Mo10122l0.mo9759f() != this.f8053b) {
            return (T) interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
        }
        if (jSONReader.mo10049L0()) {
            if (jSONReader.m10090b1()) {
                return mo9756S(jSONReader, type, obj, j11);
            }
            throw new JSONException(jSONReader.mo10047K0("expect object, but " + C3873i.m10555M(jSONReader.mo10037F0())));
        }
        jSONReader.mo10146r1();
        JSONObject jSONObject = new JSONObject();
        int i11 = 0;
        while (!jSONReader.mo10143q1()) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == this.f8643m && i11 == 0) {
                long jMo10115i3 = jSONReader.mo10115i3();
                JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                InterfaceC4144u3 interfaceC4144u3Mo9770w = mo9770w(c3837bM10153t0, jMo10115i3);
                if (interfaceC4144u3Mo9770w == null) {
                    String strMo10033D0 = jSONReader.mo10033D0();
                    InterfaceC4144u3 interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, null);
                    if (interfaceC4144u3M10188n != null) {
                        interfaceC4144u3Mo9770w = interfaceC4144u3M10188n;
                    } else {
                        throw new JSONException(jSONReader.mo10047K0("auotype not support : " + strMo10033D0));
                    }
                }
                if (interfaceC4144u3Mo9770w != this) {
                    jSONReader.m10125l3(true);
                    return (T) interfaceC4144u3Mo9770w.mo9751K(jSONReader, type, obj, j11);
                }
            } else if (jMo10136o2 != 0) {
                AbstractC4030k abstractC4030kMo9762k = mo9762k(jMo10136o2);
                if (abstractC4030kMo9762k == null && jSONReader.m10099e1(this.f8056e | j11)) {
                    long jMo10171z0 = jSONReader.mo10171z0();
                    if (jMo10171z0 != jMo10136o2) {
                        abstractC4030kMo9762k = mo9763n(jMo10171z0);
                    }
                }
                if (abstractC4030kMo9762k == null) {
                    jSONObject.put(jSONReader.mo10156u0(), jSONReader.mo10083Z1());
                } else {
                    jSONObject.put(abstractC4030kMo9762k.f8270b, abstractC4030kMo9762k.mo10687H(jSONReader));
                }
            }
            i11++;
        }
        T t11 = (T) Proxy.newProxyInstance(this.f8053b.getClassLoader(), new Class[]{this.f8053b}, jSONObject);
        JSONSchema jSONSchema = this.f8062k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(t11);
        }
        return t11;
    }
}
