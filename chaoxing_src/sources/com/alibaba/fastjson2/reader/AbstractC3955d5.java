package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import p002a1.InterfaceC0039n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3955d5<T> implements InterfaceC4144u3<T> {

    /* renamed from: b */
    public final Class f8053b;

    /* renamed from: c */
    public final Supplier<T> f8054c;

    /* renamed from: d */
    public final Function f8055d;

    /* renamed from: e */
    public final long f8056e;

    /* renamed from: f */
    public final String f8057f;

    /* renamed from: g */
    public final long f8058g;

    /* renamed from: h */
    public AbstractC4030k f8059h;

    /* renamed from: i */
    public boolean f8060i;

    /* renamed from: j */
    public boolean f8061j;

    /* renamed from: k */
    public final JSONSchema f8062k;

    /* renamed from: c */
    public void m10775c(Object obj, String str, Object obj2) {
        AbstractC4030k abstractC4030k = this.f8059h;
        if (abstractC4030k == null || obj == null) {
            return;
        }
        abstractC4030k.mo10887n(obj, str, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013e A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object obj2;
        long j12;
        long j13;
        InterfaceC4144u3 interfaceC4144u3Mo9770w;
        String strMo10033D0;
        Class<?> clsMo121c;
        if (jSONReader.mo10062S0()) {
            return (T) mo9751K(jSONReader, type, obj, j11);
        }
        char c11 = ',';
        if (jSONReader.mo10139p1()) {
            jSONReader.mo10119k1(',');
            return null;
        }
        long jM10138p0 = jSONReader.m10138p0(mo9757b() | j11);
        if (jSONReader.mo10049L0()) {
            return (JSONReader.Feature.SupportArrayToBean.mask & jM10138p0) != 0 ? (T) mo9749D(jSONReader, type, obj, j11) : m10779m(jSONReader, type, obj, jM10138p0);
        }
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
        int i11 = 0;
        Object objMo9750I = null;
        for (char c12 = '}'; !jSONReader.mo10119k1(c12); c12 = '}') {
            JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
            long jMo10136o2 = jSONReader.mo10136o2();
            JSONReader.InterfaceC3836a interfaceC3836aM10180f = c3837bM10153t0.m10180f();
            if (i11 == 0 && jMo10136o2 == mo9748A()) {
                long jMo9757b = j11 | mo9757b() | c3837bM10153t0.m10184j();
                if ((JSONReader.Feature.SupportAutoType.mask & jMo9757b) != 0 || interfaceC3836aM10180f != null) {
                    long jMo10108g3 = jSONReader.mo10108g3();
                    if (interfaceC3836aM10180f != null) {
                        Class<?> clsMo122e = interfaceC3836aM10180f.mo122e(jMo10108g3, this.f8053b, jMo9757b);
                        obj2 = objMo9750I;
                        j12 = jMo10108g3;
                        j13 = jMo9757b;
                        if (clsMo122e == null && (clsMo121c = interfaceC3836aM10180f.mo121c(jSONReader.mo10033D0(), this.f8053b, j13)) != null) {
                            interfaceC4144u3Mo9770w = c3837bM10153t0.m10186l(clsMo121c);
                        }
                        if (interfaceC4144u3Mo9770w == null) {
                            interfaceC4144u3Mo9770w = mo9770w(c3837bM10153t0, j12);
                        }
                        if (interfaceC4144u3Mo9770w != null) {
                            String strMo10033D02 = jSONReader.mo10033D0();
                            InterfaceC4144u3 interfaceC4144u3M10189o = c3837bM10153t0.m10189o(strMo10033D02, this.f8053b, j13);
                            if (interfaceC4144u3M10189o == null) {
                                throw new JSONException(jSONReader.mo10047K0("No suitable ObjectReader found for" + strMo10033D02));
                            }
                            strMo10033D0 = strMo10033D02;
                            interfaceC4144u3Mo9770w = interfaceC4144u3M10189o;
                        } else {
                            strMo10033D0 = null;
                        }
                        if (interfaceC4144u3Mo9770w == this) {
                            AbstractC4030k abstractC4030kMo9762k = interfaceC4144u3Mo9770w.mo9762k(jMo10136o2);
                            if (abstractC4030kMo9762k != null && strMo10033D0 == null) {
                                strMo10033D0 = jSONReader.mo10033D0();
                            }
                            String str = strMo10033D0;
                            T t11 = (T) interfaceC4144u3Mo9770w.mo9758e(jSONReader, null, null, j11 | mo9757b());
                            if (abstractC4030kMo9762k != null) {
                                abstractC4030kMo9762k.mo10691i(t11, str);
                            }
                            return t11;
                        }
                        objMo9750I = obj2;
                    } else {
                        obj2 = objMo9750I;
                        j12 = jMo10108g3;
                        j13 = jMo9757b;
                    }
                    interfaceC4144u3Mo9770w = null;
                    if (interfaceC4144u3Mo9770w == null) {
                    }
                    if (interfaceC4144u3Mo9770w != null) {
                    }
                    if (interfaceC4144u3Mo9770w == this) {
                    }
                }
            } else {
                Object obj3 = objMo9750I;
                AbstractC4030k abstractC4030kMo9762k2 = mo9762k(jMo10136o2);
                AbstractC4030k abstractC4030kMo9763n = abstractC4030kMo9762k2;
                if (abstractC4030kMo9762k2 == null) {
                    abstractC4030kMo9763n = abstractC4030kMo9762k2;
                    if (jSONReader.m10099e1(j11 | mo9757b())) {
                        abstractC4030kMo9763n = mo9763n(jSONReader.mo10171z0());
                    }
                }
                objMo9750I = obj3 == null ? mo9750I(jSONReader.m10153t0().m10184j() | j11) : obj3;
                if (abstractC4030kMo9763n == 0) {
                    m10778l(jSONReader, objMo9750I);
                } else {
                    abstractC4030kMo9763n.mo10688I(jSONReader, objMo9750I);
                }
            }
            i11++;
            c11 = ',';
        }
        if (objMo9750I == null) {
            objMo9750I = (T) mo9750I(jSONReader.m10153t0().m10184j() | j11);
        }
        jSONReader.mo10119k1(c11);
        Function functionMo9761i = mo9761i();
        if (functionMo9761i != null) {
            objMo9750I = (T) functionMo9761i.apply(objMo9750I);
        }
        JSONSchema jSONSchema = this.f8062k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(objMo9750I);
        }
        return (T) objMo9750I;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class<T> mo9759f() {
        return this.f8053b;
    }

    /* renamed from: h */
    public InterfaceC4144u3 m10776h(JSONReader jSONReader, Class cls, long j11) {
        if (!jSONReader.mo10116j1(InterfaceC3877j.a.f7823c)) {
            return null;
        }
        long jMo10108g3 = jSONReader.mo10108g3();
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        JSONReader.InterfaceC3836a interfaceC3836aM10180f = c3837bM10153t0.m10180f();
        if (interfaceC3836aM10180f != null) {
            Class<?> clsMo122e = interfaceC3836aM10180f.mo122e(jMo10108g3, cls, j11);
            if (clsMo122e == null) {
                clsMo122e = interfaceC3836aM10180f.mo121c(jSONReader.mo10033D0(), cls, j11);
            }
            if (clsMo122e != null) {
                return c3837bM10153t0.m10186l(clsMo122e);
            }
        }
        InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
        if (interfaceC4144u3M10187m == null) {
            interfaceC4144u3M10187m = c3837bM10153t0.m10189o(jSONReader.mo10033D0(), cls, j11);
        }
        if (interfaceC4144u3M10187m == null) {
            throw new JSONException(jSONReader.mo10047K0("auotype not support"));
        }
        if (jMo10108g3 == this.f8058g) {
            return this;
        }
        if (((c3837bM10153t0.m10184j() | j11) & JSONReader.Feature.SupportAutoType.mask) != 0) {
            return interfaceC4144u3M10187m;
        }
        return null;
    }

    /* renamed from: l */
    public void m10778l(JSONReader jSONReader, Object obj) {
        AbstractC4030k abstractC4030k = this.f8059h;
        if (abstractC4030k != null && obj != null) {
            abstractC4030k.mo10885G(jSONReader, obj);
            return;
        }
        InterfaceC0039n interfaceC0039nM10183i = jSONReader.m10153t0().m10183i();
        if (interfaceC0039nM10183i == null) {
            jSONReader.mo10137o3();
        } else {
            String strMo10156u0 = jSONReader.mo10156u0();
            interfaceC0039nM10183i.m127g(obj, strMo10156u0, jSONReader.mo10068U1(interfaceC0039nM10183i.getType(strMo10156u0)));
        }
    }

    /* renamed from: m */
    public T m10779m(JSONReader jSONReader, Type type, Object obj, long j11) {
        String str = "expect {, but [, class " + this.f8057f;
        if (obj != null) {
            str = str + ", parent fieldName " + obj;
        }
        String strMo10047K0 = jSONReader.mo10047K0(str);
        if ((jSONReader.m10138p0(j11) & JSONReader.Feature.SupportSmartMatch.mask) != 0) {
            if (type == null) {
                type = this.f8053b;
            }
            List listMo10091b2 = jSONReader.mo10091b2(type);
            if (listMo10091b2.size() == 1) {
                return (T) listMo10091b2.get(0);
            }
        }
        throw new JSONException(strMo10047K0);
    }

    public AbstractC3955d5(Class cls, Supplier<T> supplier, String str, long j11, JSONSchema jSONSchema, Function function) {
        long jM11246a;
        boolean z11;
        if (str == null && cls != null) {
            str = C4271s0.m11196l(cls);
        }
        this.f8053b = cls;
        this.f8054c = supplier;
        this.f8055d = function;
        this.f8056e = j11;
        this.f8057f = str;
        if (str != null) {
            jM11246a = C4279x.m11246a(str);
        } else {
            jM11246a = 0;
        }
        this.f8058g = jM11246a;
        this.f8062k = jSONSchema;
        if (cls != null && Serializable.class.isAssignableFrom(cls)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f8061j = z11;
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
    /* renamed from: I */
    public /* synthetic */ Object mo9750I(long j11) {
        return C4001h3.m10835d(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public /* synthetic */ Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10850s(this, jSONReader, type, obj, j11);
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

    /* renamed from: o */
    public void m10780o(JSONReader jSONReader, Object obj, long j11) {
        jSONReader.mo10062S0();
        if (jSONReader.mo10139p1()) {
            jSONReader.mo10119k1(',');
            return;
        }
        if (jSONReader.mo10049L0()) {
            jSONReader.m10093c1(mo9757b() | j11);
        }
        if (jSONReader.mo10119k1('{')) {
            while (!jSONReader.mo10119k1('}')) {
                AbstractC4030k abstractC4030kMo9762k = mo9762k(jSONReader.mo10136o2());
                if (abstractC4030kMo9762k == null && jSONReader.m10099e1(mo9757b() | j11)) {
                    abstractC4030kMo9762k = mo9763n(jSONReader.mo10171z0());
                }
                if (abstractC4030kMo9762k == null) {
                    m10778l(jSONReader, obj);
                } else {
                    abstractC4030kMo9762k.mo10688I(jSONReader, obj);
                }
            }
            jSONReader.mo10119k1(',');
            JSONSchema jSONSchema = this.f8062k;
            if (jSONSchema != null) {
                jSONSchema.m11018j(obj);
                return;
            }
            return;
        }
        throw new JSONException(jSONReader.m10045J0());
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
    public /* synthetic */ Object mo9767s(Map map, long j11) {
        return C4001h3.m10837f(this, map, j11);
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

    /* renamed from: j */
    public void mo10777j(T t11) {
    }
}
