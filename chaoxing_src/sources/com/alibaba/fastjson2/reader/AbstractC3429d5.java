package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3429d5<T> implements InterfaceC3618u3<T> {

    /* renamed from: b */
    public final Class f6326b;

    /* renamed from: c */
    public final Supplier<T> f6327c;

    /* renamed from: d */
    public final Function f6328d;

    /* renamed from: e */
    public final long f6329e;

    /* renamed from: f */
    public final String f6330f;

    /* renamed from: g */
    public final long f6331g;

    /* renamed from: h */
    public AbstractC3504k f6332h;

    /* renamed from: i */
    public boolean f6333i;

    /* renamed from: j */
    public boolean f6334j;

    /* renamed from: k */
    public final JSONSchema f6335k;

    /* renamed from: c */
    public void m7493c(Object obj, String str, Object obj2) {
        AbstractC3504k abstractC3504k = this.f6332h;
        if (abstractC3504k == null || obj == null) {
            return;
        }
        abstractC3504k.mo7605n(obj, str, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013e A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object obj2;
        long j10;
        long j11;
        InterfaceC3618u3 interfaceC3618u3Mo6482w;
        String strMo6751D0;
        Class clsC;
        if (jSONReader.mo6780S0()) {
            return (T) mo6463K(jSONReader, type, obj, j9);
        }
        char c10 = ',';
        if (jSONReader.mo6857p1()) {
            jSONReader.mo6837k1(',');
            return null;
        }
        long jM6856p0 = jSONReader.m6856p0(mo6469b() | j9);
        if (jSONReader.mo6767L0()) {
            return (JSONReader.Feature.SupportArrayToBean.mask & jM6856p0) != 0 ? (T) mo6461D(jSONReader, type, obj, j9) : m7497m(jSONReader, type, obj, jM6856p0);
        }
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
        int i9 = 0;
        Object objMo6462I = null;
        for (char c11 = '}'; !jSONReader.mo6837k1(c11); c11 = '}') {
            JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
            long jMo6854o2 = jSONReader.mo6854o2();
            JSONReader.a aVarM6898f = c3311bM6871t0.m6898f();
            if (i9 == 0 && jMo6854o2 == mo6460A()) {
                long jMo6469b = j9 | mo6469b() | c3311bM6871t0.m6902j();
                if ((JSONReader.Feature.SupportAutoType.mask & jMo6469b) != 0 || aVarM6898f != null) {
                    long jMo6826g3 = jSONReader.mo6826g3();
                    if (aVarM6898f != null) {
                        Class clsE = aVarM6898f.e(jMo6826g3, this.f6326b, jMo6469b);
                        obj2 = objMo6462I;
                        j10 = jMo6826g3;
                        j11 = jMo6469b;
                        if (clsE == null && (clsC = aVarM6898f.c(jSONReader.mo6751D0(), this.f6326b, j11)) != null) {
                            interfaceC3618u3Mo6482w = c3311bM6871t0.m6904l(clsC);
                        }
                        if (interfaceC3618u3Mo6482w == null) {
                            interfaceC3618u3Mo6482w = mo6482w(c3311bM6871t0, j10);
                        }
                        if (interfaceC3618u3Mo6482w != null) {
                            String strMo6751D02 = jSONReader.mo6751D0();
                            InterfaceC3618u3 interfaceC3618u3M6907o = c3311bM6871t0.m6907o(strMo6751D02, this.f6326b, j11);
                            if (interfaceC3618u3M6907o == null) {
                                throw new JSONException(jSONReader.mo6765K0("No suitable ObjectReader found for" + strMo6751D02));
                            }
                            strMo6751D0 = strMo6751D02;
                            interfaceC3618u3Mo6482w = interfaceC3618u3M6907o;
                        } else {
                            strMo6751D0 = null;
                        }
                        if (interfaceC3618u3Mo6482w == this) {
                            AbstractC3504k abstractC3504kMo6474k = interfaceC3618u3Mo6482w.mo6474k(jMo6854o2);
                            if (abstractC3504kMo6474k != null && strMo6751D0 == null) {
                                strMo6751D0 = jSONReader.mo6751D0();
                            }
                            String str = strMo6751D0;
                            T t9 = (T) interfaceC3618u3Mo6482w.mo6470e(jSONReader, null, null, j9 | mo6469b());
                            if (abstractC3504kMo6474k != null) {
                                abstractC3504kMo6474k.mo7409i(t9, str);
                            }
                            return t9;
                        }
                        objMo6462I = obj2;
                    } else {
                        obj2 = objMo6462I;
                        j10 = jMo6826g3;
                        j11 = jMo6469b;
                    }
                    interfaceC3618u3Mo6482w = null;
                    if (interfaceC3618u3Mo6482w == null) {
                    }
                    if (interfaceC3618u3Mo6482w != null) {
                    }
                    if (interfaceC3618u3Mo6482w == this) {
                    }
                }
            } else {
                Object obj3 = objMo6462I;
                AbstractC3504k abstractC3504kMo6474k2 = mo6474k(jMo6854o2);
                AbstractC3504k abstractC3504kMo6475n = abstractC3504kMo6474k2;
                if (abstractC3504kMo6474k2 == null) {
                    abstractC3504kMo6475n = abstractC3504kMo6474k2;
                    if (jSONReader.m6817e1(j9 | mo6469b())) {
                        abstractC3504kMo6475n = mo6475n(jSONReader.mo6889z0());
                    }
                }
                objMo6462I = obj3 == null ? mo6462I(jSONReader.m6871t0().m6902j() | j9) : obj3;
                if (abstractC3504kMo6475n == 0) {
                    m7496l(jSONReader, objMo6462I);
                } else {
                    abstractC3504kMo6475n.mo7406I(jSONReader, objMo6462I);
                }
            }
            i9++;
            c10 = ',';
        }
        if (objMo6462I == null) {
            objMo6462I = (T) mo6462I(jSONReader.m6871t0().m6902j() | j9);
        }
        jSONReader.mo6837k1(c10);
        Function functionMo6473i = mo6473i();
        if (functionMo6473i != null) {
            objMo6462I = (T) functionMo6473i.apply(objMo6462I);
        }
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(objMo6462I);
        }
        return (T) objMo6462I;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class<T> mo6471f() {
        return this.f6326b;
    }

    /* renamed from: h */
    public InterfaceC3618u3 m7494h(JSONReader jSONReader, Class cls, long j9) {
        if (!jSONReader.mo6834j1(InterfaceC3351j.a.f6096c)) {
            return null;
        }
        long jMo6826g3 = jSONReader.mo6826g3();
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        JSONReader.a aVarM6898f = c3311bM6871t0.m6898f();
        if (aVarM6898f != null) {
            Class clsE = aVarM6898f.e(jMo6826g3, cls, j9);
            if (clsE == null) {
                clsE = aVarM6898f.c(jSONReader.mo6751D0(), cls, j9);
            }
            if (clsE != null) {
                return c3311bM6871t0.m6904l(clsE);
            }
        }
        InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
        if (interfaceC3618u3M6905m == null) {
            interfaceC3618u3M6905m = c3311bM6871t0.m6907o(jSONReader.mo6751D0(), cls, j9);
        }
        if (interfaceC3618u3M6905m == null) {
            throw new JSONException(jSONReader.mo6765K0("auotype not support"));
        }
        if (jMo6826g3 == this.f6331g) {
            return this;
        }
        if (((c3311bM6871t0.m6902j() | j9) & JSONReader.Feature.SupportAutoType.mask) != 0) {
            return interfaceC3618u3M6905m;
        }
        return null;
    }

    /* renamed from: l */
    public void m7496l(JSONReader jSONReader, Object obj) {
        AbstractC3504k abstractC3504k = this.f6332h;
        if (abstractC3504k != null && obj != null) {
            abstractC3504k.mo7603G(jSONReader, obj);
            return;
        }
        a1.n nVarM6901i = jSONReader.m6871t0().m6901i();
        if (nVarM6901i == null) {
            jSONReader.mo6855o3();
        } else {
            String strMo6874u0 = jSONReader.mo6874u0();
            nVarM6901i.g(obj, strMo6874u0, jSONReader.mo6786U1(nVarM6901i.getType(strMo6874u0)));
        }
    }

    /* renamed from: m */
    public T m7497m(JSONReader jSONReader, Type type, Object obj, long j9) {
        String str = "expect {, but [, class " + this.f6330f;
        if (obj != null) {
            str = str + ", parent fieldName " + obj;
        }
        String strMo6765K0 = jSONReader.mo6765K0(str);
        if ((jSONReader.m6856p0(j9) & JSONReader.Feature.SupportSmartMatch.mask) != 0) {
            if (type == null) {
                type = this.f6326b;
            }
            List listMo6809b2 = jSONReader.mo6809b2(type);
            if (listMo6809b2.size() == 1) {
                return (T) listMo6809b2.get(0);
            }
        }
        throw new JSONException(strMo6765K0);
    }

    public AbstractC3429d5(Class cls, Supplier<T> supplier, String str, long j9, JSONSchema jSONSchema, Function function) {
        long jM7964a;
        boolean z9;
        if (str == null && cls != null) {
            str = C3745s0.m7914l(cls);
        }
        this.f6326b = cls;
        this.f6327c = supplier;
        this.f6328d = function;
        this.f6329e = j9;
        this.f6330f = str;
        if (str != null) {
            jM7964a = C3753x.m7964a(str);
        } else {
            jM7964a = 0;
        }
        this.f6331g = jM7964a;
        this.f6335k = jSONSchema;
        if (cls != null && Serializable.class.isAssignableFrom(cls)) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f6334j = z9;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: A */
    public /* synthetic */ long mo6460A() {
        return C3475h3.m7565p(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: D */
    public /* synthetic */ Object mo6461D(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7567r(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* synthetic */ Object mo6462I(long j9) {
        return C3475h3.m7553d(this, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public /* synthetic */ Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7568s(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: L */
    public /* synthetic */ Object mo6464L() {
        return C3475h3.m7552c(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: O */
    public /* synthetic */ Object mo6465O(JSONReader jSONReader) {
        return C3475h3.m7569t(this, jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: P */
    public /* synthetic */ Object mo6466P(JSONReader jSONReader, long j9) {
        return C3475h3.m7570u(this, jSONReader, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: Q */
    public /* synthetic */ String mo6467Q() {
        return C3475h3.m7564o(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: S */
    public /* synthetic */ Object mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7566q(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: b */
    public /* synthetic */ long mo6469b() {
        return C3475h3.m7559j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: g */
    public /* synthetic */ Object mo6472g(Map map, JSONReader.Feature... featureArr) {
        return C3475h3.m7556g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public /* synthetic */ Function mo6473i() {
        return C3475h3.m7558i(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return C3475h3.m7560k(this, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
    }

    /* renamed from: o */
    public void m7498o(JSONReader jSONReader, Object obj, long j9) {
        jSONReader.mo6780S0();
        if (jSONReader.mo6857p1()) {
            jSONReader.mo6837k1(',');
            return;
        }
        if (jSONReader.mo6767L0()) {
            jSONReader.m6811c1(mo6469b() | j9);
        }
        if (jSONReader.mo6837k1('{')) {
            while (!jSONReader.mo6837k1('}')) {
                AbstractC3504k abstractC3504kMo6474k = mo6474k(jSONReader.mo6854o2());
                if (abstractC3504kMo6474k == null && jSONReader.m6817e1(mo6469b() | j9)) {
                    abstractC3504kMo6474k = mo6475n(jSONReader.mo6889z0());
                }
                if (abstractC3504kMo6474k == null) {
                    m7496l(jSONReader, obj);
                } else {
                    abstractC3504kMo6474k.mo7406I(jSONReader, obj);
                }
            }
            jSONReader.mo6837k1(',');
            JSONSchema jSONSchema = this.f6335k;
            if (jSONSchema != null) {
                jSONSchema.m7736j(obj);
                return;
            }
            return;
        }
        throw new JSONException(jSONReader.m6763J0());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public /* synthetic */ Object mo6476p(Collection collection) {
        return C3475h3.m7554e(this, collection);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: q */
    public /* synthetic */ Object mo6477q(Map map) {
        return C3475h3.m7557h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC3618u3 mo6478r(ObjectReaderProvider objectReaderProvider, long j9) {
        return C3475h3.m7551b(this, objectReaderProvider, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public /* synthetic */ Object mo6479s(Map map, long j9) {
        return C3475h3.m7555f(this, map, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: u */
    public /* synthetic */ AbstractC3504k mo6480u(String str) {
        return C3475h3.m7561l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: v */
    public /* synthetic */ boolean mo6481v(Object obj, String str, long j9, long j10) {
        return C3475h3.m7572w(this, obj, str, j9, j10);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC3618u3 mo6482w(JSONReader.C3311b c3311b, long j9) {
        return C3475h3.m7550a(this, c3311b, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: x */
    public /* synthetic */ boolean mo6483x(Object obj, String str, long j9, int i9) {
        return C3475h3.m7571v(this, obj, str, j9, i9);
    }

    /* renamed from: j */
    public void mo7495j(T t9) {
    }
}
