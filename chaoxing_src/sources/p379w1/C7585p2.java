package p379w1;

import a1.a;
import a1.b;
import a1.c;
import a1.f0;
import a1.g0;
import a1.k;
import a1.l;
import a1.o;
import a1.p;
import a1.u;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7585p2<T> implements InterfaceC7577o2<T> {

    /* renamed from: x */
    public static final String f23450x = "@type";

    /* renamed from: b */
    public y f23451b;

    /* renamed from: c */
    public x f23452c;

    /* renamed from: d */
    public v f23453d;

    /* renamed from: e */
    public g0 f23454e;

    /* renamed from: f */
    public final Class f23455f;

    /* renamed from: g */
    public final List<AbstractC7494e> f23456g;

    /* renamed from: h */
    public final AbstractC7494e[] f23457h;

    /* renamed from: i */
    public final String f23458i;

    /* renamed from: j */
    public byte[] f23459j;

    /* renamed from: k */
    public final String f23460k;

    /* renamed from: l */
    public final long f23461l;

    /* renamed from: m */
    public byte[] f23462m;

    /* renamed from: n */
    public byte[] f23463n;

    /* renamed from: o */
    public char[] f23464o;

    /* renamed from: p */
    public final long f23465p;

    /* renamed from: q */
    public final long[] f23466q;

    /* renamed from: r */
    public final short[] f23467r;

    /* renamed from: s */
    public final boolean f23468s;

    /* renamed from: t */
    public final boolean f23469t;

    /* renamed from: u */
    public final boolean f23470u;

    /* renamed from: v */
    public final boolean f23471v;

    /* renamed from: w */
    public byte[] f23472w;

    public C7585p2(Class<T> cls, List<AbstractC7494e> list) {
        this(cls, null, null, 0L, list);
    }

    public C7585p2(Class<T> cls, String str, String str2, long j9, List<AbstractC7494e> list) {
        if (str2 == null && cls != null) {
            str2 = (!Enum.class.isAssignableFrom(cls) || cls.isEnum()) ? C3745s0.m7914l(cls) : cls.getSuperclass().getName();
        }
        this.f23455f = cls;
        this.f23458i = (str == null || str.isEmpty()) ? f23450x : str;
        this.f23460k = str2;
        this.f23461l = str2 != null ? C3753x.m7964a(str2) : 0L;
        this.f23465p = j9;
        this.f23456g = list;
        this.f23469t = Serializable.class.isAssignableFrom(cls);
        this.f23471v = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(str2) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(str2);
        AbstractC7494e[] abstractC7494eArr = new AbstractC7494e[list.size()];
        this.f23457h = abstractC7494eArr;
        list.toArray(abstractC7494eArr);
        this.f23468s = abstractC7494eArr.length == 1 && (abstractC7494eArr[0].f23246d & C7865c.f24528o) != 0;
        int length = abstractC7494eArr.length;
        long[] jArr = new long[length];
        int i9 = 0;
        boolean z9 = false;
        while (true) {
            AbstractC7494e[] abstractC7494eArr2 = this.f23457h;
            if (i9 >= abstractC7494eArr2.length) {
                break;
            }
            AbstractC7494e abstractC7494e = abstractC7494eArr2[i9];
            jArr[i9] = C3753x.m7964a(abstractC7494e.f23243a);
            if (abstractC7494e.f23251i != null && (abstractC7494e.f23246d & 4503599627370496L) == 0) {
                z9 = true;
            }
            i9++;
        }
        this.f23470u = z9;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f23466q = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f23467r = new short[jArrCopyOf.length];
        for (int i10 = 0; i10 < length; i10++) {
            this.f23467r[Arrays.binarySearch(this.f23466q, jArr[i10])] = (short) i10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    @Override // p379w1.InterfaceC7577o2
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        y yVar;
        v vVar;
        p pVar;
        int i9;
        k kVar;
        long j10;
        b bVar;
        boolean z9;
        String str;
        C7585p2<T> c7585p2 = this;
        if (!jSONWriter.m6954I0(obj, type, j9)) {
            jSONWriter.mo6994g1();
        } else if (jSONWriter.mo7044w0()) {
            m25077f(jSONWriter);
            jSONWriter.mo6994g1();
        } else {
            jSONWriter.mo6994g1();
            mo6492G(jSONWriter);
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        boolean z10 = ((c3313aM6983c0.m7076j() | j9) & JSONWriter.Feature.IgnoreNonFieldGetter.mask) != 0;
        c cVarM7071e = c3313aM6983c0.m7071e();
        if (cVarM7071e != null) {
            cVarM7071e.k(jSONWriter, obj);
        }
        y yVarM7082p = c3313aM6983c0.m7082p();
        if (yVarM7082p == null) {
            yVarM7082p = c7585p2.f23451b;
        }
        y yVar2 = yVarM7082p;
        v vVarM7078l = c3313aM6983c0.m7078l();
        if (vVarM7078l == null) {
            vVarM7078l = c7585p2.f23453d;
        } else {
            v vVar2 = c7585p2.f23453d;
            if (vVar2 != null) {
                vVarM7078l = u.a(vVar2, vVarM7078l);
            }
        }
        v vVar3 = vVarM7078l;
        k kVarM7072f = c3313aM6983c0.m7072f();
        g0 g0VarM7084r = c3313aM6983c0.m7084r();
        if (g0VarM7084r == null) {
            g0VarM7084r = c7585p2.f23454e;
        } else {
            g0 g0Var = c7585p2.f23454e;
            if (g0Var != null) {
                g0VarM7084r = f0.a(g0Var, g0VarM7084r);
            }
        }
        g0 g0Var2 = g0VarM7084r;
        l lVarM7073g = c3313aM6983c0.m7073g();
        x xVarM7081o = c3313aM6983c0.m7081o();
        if (xVarM7081o == null) {
            xVarM7081o = c7585p2.f23452c;
        }
        x xVar = xVarM7081o;
        p pVarM7077k = c3313aM6983c0.m7077k();
        int size = c7585p2.f23456g.size();
        boolean z11 = z10;
        int i10 = 0;
        while (i10 < size) {
            AbstractC7494e abstractC7494e = c7585p2.f23456g.get(i10);
            Field field = abstractC7494e.f23250h;
            if (!z11 || abstractC7494e.f23251i == null || (abstractC7494e.f23246d & 4503599627370496L) != 0) {
                String str2 = abstractC7494e.f23243a;
                if ((yVar2 == null || yVar2.j(jSONWriter, obj, str2)) && (pVarM7077k == null || (str = abstractC7494e.f23249g) == null || str.isEmpty() || pVarM7077k.d(str))) {
                    if (vVar3 == null && xVar == null && g0Var2 == null && lVarM7073g == null && kVarM7072f == null && g0Var2 == null) {
                        abstractC7494e.mo24936q(jSONWriter, obj);
                    } else {
                        try {
                            Object objMo24935a = abstractC7494e.mo24935a(obj);
                            if (objMo24935a != null || jSONWriter.m6944D0()) {
                                String strF = vVar3 != null ? vVar3.f(obj, str2, objMo24935a) : str2;
                                if (kVarM7072f != null) {
                                    yVar = yVar2;
                                    pVar = pVarM7077k;
                                    i9 = i10;
                                    bVar = new b(c7585p2.f23455f, abstractC7494e.f23251i, field, abstractC7494e.f23243a, abstractC7494e.f23249g, abstractC7494e.f23245c, abstractC7494e.f23244b, abstractC7494e.f23246d, abstractC7494e.f23248f);
                                    strF = kVarM7072f.b(bVar, obj, strF, objMo24935a);
                                } else {
                                    yVar = yVar2;
                                    pVar = pVarM7077k;
                                    i9 = i10;
                                    bVar = null;
                                }
                                if (xVar == null || xVar.a(obj, str2, objMo24935a)) {
                                    boolean z12 = (strF == null || strF == str2) ? false : true;
                                    Object objA = g0Var2 != null ? g0Var2.a(obj, str2, objMo24935a) : objMo24935a;
                                    if (lVarM7073g != null) {
                                        if (bVar == null) {
                                            z9 = z12;
                                            bVar = new b(c7585p2.f23455f, abstractC7494e.f23251i, field, abstractC7494e.f23243a, abstractC7494e.f23249g, abstractC7494e.f23245c, abstractC7494e.f23244b, abstractC7494e.f23246d, abstractC7494e.f23248f);
                                        } else {
                                            z9 = z12;
                                        }
                                        objA = lVarM7073g.b(bVar, obj, strF, objA);
                                    } else {
                                        z9 = z12;
                                    }
                                    if (objA != objMo24935a) {
                                        if (z9) {
                                            jSONWriter.mo6976Z1(strF);
                                            jSONWriter.mo7042v1();
                                        } else {
                                            abstractC7494e.m25005B(jSONWriter);
                                        }
                                        if (objA == null) {
                                            jSONWriter.mo6995g2();
                                        } else {
                                            vVar = vVar3;
                                            kVar = kVarM7072f;
                                            abstractC7494e.mo25019h(jSONWriter, objA.getClass()).mo6499c(jSONWriter, objA, obj2, type, j9);
                                        }
                                    } else {
                                        vVar = vVar3;
                                        kVar = kVarM7072f;
                                        if (z9) {
                                            if (z9) {
                                                jSONWriter.mo6976Z1(strF);
                                                jSONWriter.mo7042v1();
                                            } else {
                                                abstractC7494e.m25005B(jSONWriter);
                                            }
                                            if (objMo24935a == null) {
                                                abstractC7494e.mo25019h(jSONWriter, abstractC7494e.f23245c).mo6499c(jSONWriter, null, obj2, type, j9);
                                            } else {
                                                abstractC7494e.mo25019h(jSONWriter, objMo24935a.getClass()).mo6499c(jSONWriter, objMo24935a, obj2, type, j9);
                                            }
                                        } else {
                                            abstractC7494e.mo24936q(jSONWriter, obj);
                                        }
                                    }
                                }
                                vVar = vVar3;
                            }
                            kVar = kVarM7072f;
                        } finally {
                            if ((j10 > j ? 1 : (j10 == j ? 0 : -1)) != 0) {
                            }
                        }
                    }
                    yVar = yVar2;
                    vVar = vVar3;
                    pVar = pVarM7077k;
                    i9 = i10;
                    kVar = kVarM7072f;
                } else {
                    yVar = yVar2;
                    vVar = vVar3;
                    pVar = pVarM7077k;
                    i9 = i10;
                    kVar = kVarM7072f;
                }
            }
            i10 = i9 + 1;
            vVar3 = vVar;
            kVarM7072f = kVar;
            yVar2 = yVar;
            pVarM7077k = pVar;
            c7585p2 = this;
        }
        a aVarM7070d = c3313aM6983c0.m7070d();
        if (aVarM7070d != null) {
            aVarM7070d.k(jSONWriter, obj);
        }
        jSONWriter.mo6999i();
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: F */
    public final boolean mo6491F(JSONWriter jSONWriter) {
        if (this.f23451b == null && this.f23452c == null && this.f23453d == null && this.f23454e == null) {
            return this.f23470u ? jSONWriter.m7021p0(JSONWriter.Feature.IgnoreNonFieldGetter.mask) : jSONWriter.m7017o0();
        }
        return true;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: J */
    public List<AbstractC7494e> mo6494J() {
        return this.f23456g;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: M */
    public void mo6495M(v vVar) {
        this.f23453d = vVar;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: N */
    public AbstractC7494e mo6496N(long j9) {
        int iBinarySearch = Arrays.binarySearch(this.f23466q, j9);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f23457h[this.f23467r[iBinarySearch]];
    }

    /* renamed from: a */
    public void m25074a() {
        throw new JSONException("not support none serializable class " + this.f23455f.getName());
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: b */
    public long mo6498b() {
        return this.f23465p;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (this.f23468s) {
            this.f23457h[0].mo24934P(jSONWriter, obj);
            return;
        }
        long jM6990f0 = j9 | this.f23465p | jSONWriter.m6990f0();
        boolean z9 = (JSONWriter.Feature.BeanToArray.mask & jM6990f0) != 0;
        if (jSONWriter.mo7044w0()) {
            if (z9) {
                mo6507z(jSONWriter, obj, obj2, type, j9);
                return;
            } else {
                mo6503m(jSONWriter, obj, obj2, type, j9);
                return;
            }
        }
        if (this.f23471v) {
            C7531i4.f23323d.mo6499c(jSONWriter, (Collection) obj, obj2, type, j9);
            return;
        }
        if (z9) {
            mo6493H(jSONWriter, obj, obj2, type, j9);
            return;
        }
        if (!this.f23469t) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & jM6990f0) != 0) {
                m25074a();
                return;
            } else if ((jM6990f0 & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
                jSONWriter.mo6995g2();
                return;
            }
        }
        if (mo6491F(jSONWriter)) {
            mo6489C(jSONWriter, obj, obj2, type, j9);
            return;
        }
        jSONWriter.mo6994g1();
        if (((this.f23465p | j9) & JSONWriter.Feature.WriteClassName.mask) != 0 || jSONWriter.m6948F0(obj, j9)) {
            mo6492G(jSONWriter);
        }
        int size = this.f23456g.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.f23456g.get(i9).mo24936q(jSONWriter, obj);
        }
        jSONWriter.mo6999i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public JSONObject m25075d(T t9) {
        JSONObject jSONObject = new JSONObject();
        for (AbstractC7494e abstractC7494e : this.f23456g) {
            Object objMo24935a = abstractC7494e.mo24935a(t9);
            if ((abstractC7494e.f23246d & C7865c.f24529p) == 0) {
                jSONObject.put(abstractC7494e.f23243a, objMo24935a);
            } else if (objMo24935a instanceof Map) {
                jSONObject.putAll((Map) objMo24935a);
            } else {
                InterfaceC7577o2 interfaceC7577o2Mo25015b = abstractC7494e.mo25015b();
                if (interfaceC7577o2Mo25015b == null) {
                    interfaceC7577o2Mo25015b = C3359l.m7333s().m24970g(abstractC7494e.f23245c);
                }
                for (AbstractC7494e abstractC7494e2 : interfaceC7577o2Mo25015b.mo6494J()) {
                    jSONObject.put(abstractC7494e2.f23243a, abstractC7494e2.mo24935a(objMo24935a));
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public Map<String, Object> m25076e(Object obj) {
        JSONObject jSONObject = new JSONObject(this.f23456g.size());
        for (int i9 = 0; i9 < this.f23456g.size(); i9++) {
            AbstractC7494e abstractC7494e = this.f23456g.get(i9);
            jSONObject.put(abstractC7494e.f23243a, abstractC7494e.mo24935a(obj));
        }
        return jSONObject;
    }

    /* renamed from: f */
    public void m25077f(JSONWriter jSONWriter) {
        if (this.f23462m == null) {
            this.f23462m = C3347i.m7268H(this.f23460k);
        }
        jSONWriter.mo7046w2(this.f23462m, this.f23461l);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: h */
    public void mo6500h(g0 g0Var) {
        this.f23454e = g0Var;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: j */
    public void mo6501j(y yVar) {
        this.f23451b = yVar;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        long jM6990f0 = this.f23465p | j9 | jSONWriter.m6990f0();
        if (!this.f23469t) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & jM6990f0) != 0) {
                m25074a();
                return;
            } else if ((JSONWriter.Feature.IgnoreNoneSerializable.mask & jM6990f0) != 0) {
                jSONWriter.mo6995g2();
                return;
            }
        }
        if ((jM6990f0 & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
            mo6489C(jSONWriter, obj, obj2, type, j9);
            return;
        }
        int length = this.f23457h.length;
        if (jSONWriter.m6954I0(obj, type, j9)) {
            m25077f(jSONWriter);
        }
        jSONWriter.mo6994g1();
        for (int i9 = 0; i9 < length; i9++) {
            this.f23456g.get(i9).mo24936q(jSONWriter, obj);
        }
        jSONWriter.mo6999i();
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: o */
    public void mo6504o(x xVar) {
        this.f23452c = xVar;
    }

    public String toString() {
        return this.f23455f.getName();
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: E */
    public /* synthetic */ AbstractC7494e mo6490E(String str) {
        return C7470b2.m24944c(this, str);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: G */
    public boolean mo6492G(JSONWriter jSONWriter) {
        if (jSONWriter.mo6937A0()) {
            if (this.f23463n == null) {
                byte[] bArr = new byte[this.f23458i.length() + this.f23460k.length() + 5];
                bArr[0] = 34;
                String str = this.f23458i;
                str.getBytes(0, str.length(), bArr, 1);
                bArr[this.f23458i.length() + 1] = 34;
                bArr[this.f23458i.length() + 2] = 58;
                bArr[this.f23458i.length() + 3] = 34;
                String str2 = this.f23460k;
                str2.getBytes(0, str2.length(), bArr, this.f23458i.length() + 4);
                bArr[this.f23458i.length() + this.f23460k.length() + 4] = 34;
                this.f23463n = bArr;
            }
            jSONWriter.mo6982b2(this.f23463n);
            return true;
        }
        if (jSONWriter.mo7053z0()) {
            if (this.f23464o == null) {
                char[] cArr = new char[this.f23458i.length() + this.f23460k.length() + 5];
                cArr[0] = '\"';
                String str3 = this.f23458i;
                str3.getChars(0, str3.length(), cArr, 1);
                cArr[this.f23458i.length() + 1] = '\"';
                cArr[this.f23458i.length() + 2] = ':';
                cArr[this.f23458i.length() + 3] = '\"';
                String str4 = this.f23460k;
                str4.getChars(0, str4.length(), cArr, this.f23458i.length() + 4);
                cArr[this.f23458i.length() + this.f23460k.length() + 4] = '\"';
                this.f23464o = cArr;
            }
            jSONWriter.mo6989e2(this.f23464o);
            return true;
        }
        if (jSONWriter.mo7044w0()) {
            if (this.f23462m == null) {
                this.f23462m = C3347i.m7268H(this.f23460k);
            }
            if (this.f23459j == null) {
                this.f23459j = C3347i.m7268H(this.f23458i);
            }
            jSONWriter.mo7010l2(this.f23459j);
            jSONWriter.mo7010l2(this.f23462m);
            return true;
        }
        jSONWriter.mo7023p2(this.f23458i);
        jSONWriter.mo7042v1();
        jSONWriter.mo7023p2(this.f23460k);
        return true;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: H */
    public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: R */
    public /* synthetic */ void mo6497R(o oVar) {
        C7470b2.m24947f(this, oVar);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: l */
    public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
        C7470b2.m24958q(this, jSONWriter, obj);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: t */
    public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
        C7470b2.m24954m(this, jSONWriter, obj);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: y */
    public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
        C7470b2.m24952k(this, jSONWriter, obj);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: z */
    public void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.m6954I0(obj, type, j9)) {
            m25077f(jSONWriter);
        }
        int size = this.f23456g.size();
        jSONWriter.mo6988e1(size);
        for (int i9 = 0; i9 < size; i9++) {
            this.f23456g.get(i9).mo24934P(jSONWriter, obj);
        }
    }

    public C7585p2(Class<T> cls, long j9, AbstractC7494e... abstractC7494eArr) {
        String strM7914l;
        this.f23455f = cls;
        this.f23458i = f23450x;
        this.f23456g = Arrays.asList(abstractC7494eArr);
        this.f23457h = abstractC7494eArr;
        this.f23465p = j9;
        this.f23468s = abstractC7494eArr.length == 1 && (abstractC7494eArr[0].f23246d & C7865c.f24528o) != 0;
        this.f23469t = cls == null || Serializable.class.isAssignableFrom(cls);
        if (cls == null) {
            strM7914l = null;
        } else if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            strM7914l = cls.getSuperclass().getName();
        } else {
            strM7914l = C3745s0.m7914l(cls);
        }
        this.f23460k = strM7914l;
        this.f23461l = strM7914l != null ? C3753x.m7964a(strM7914l) : 0L;
        this.f23471v = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(strM7914l) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(strM7914l);
        int length = abstractC7494eArr.length;
        long[] jArr = new long[length];
        int i9 = 0;
        boolean z9 = false;
        while (true) {
            AbstractC7494e[] abstractC7494eArr2 = this.f23457h;
            if (i9 >= abstractC7494eArr2.length) {
                break;
            }
            AbstractC7494e abstractC7494e = abstractC7494eArr2[i9];
            jArr[i9] = C3753x.m7964a(abstractC7494e.f23243a);
            if (abstractC7494e.f23251i != null && (abstractC7494e.f23246d & 4503599627370496L) == 0) {
                z9 = true;
            }
            i9++;
        }
        this.f23470u = z9;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f23466q = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f23467r = new short[jArrCopyOf.length];
        for (int i10 = 0; i10 < length; i10++) {
            this.f23467r[Arrays.binarySearch(this.f23466q, jArr[i10])] = (short) i10;
        }
    }
}
