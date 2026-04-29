package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.text.C36700v0;
import p002a1.AbstractC0019a;
import p002a1.AbstractC0023c;
import p002a1.C0021b;
import p002a1.C0030f0;
import p002a1.C0046u;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0036k;
import p002a1.InterfaceC0037l;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0041p;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41018p2<T> implements InterfaceC41010o2<T> {

    /* renamed from: x */
    public static final String f149107x = "@type";

    /* renamed from: b */
    public InterfaceC0050y f149108b;

    /* renamed from: c */
    public InterfaceC0049x f149109c;

    /* renamed from: d */
    public InterfaceC0047v f149110d;

    /* renamed from: e */
    public InterfaceC0032g0 f149111e;

    /* renamed from: f */
    public final Class f149112f;

    /* renamed from: g */
    public final List<AbstractC40927e> f149113g;

    /* renamed from: h */
    public final AbstractC40927e[] f149114h;

    /* renamed from: i */
    public final String f149115i;

    /* renamed from: j */
    public byte[] f149116j;

    /* renamed from: k */
    public final String f149117k;

    /* renamed from: l */
    public final long f149118l;

    /* renamed from: m */
    public byte[] f149119m;

    /* renamed from: n */
    public byte[] f149120n;

    /* renamed from: o */
    public char[] f149121o;

    /* renamed from: p */
    public final long f149122p;

    /* renamed from: q */
    public final long[] f149123q;

    /* renamed from: r */
    public final short[] f149124r;

    /* renamed from: s */
    public final boolean f149125s;

    /* renamed from: t */
    public final boolean f149126t;

    /* renamed from: u */
    public final boolean f149127u;

    /* renamed from: v */
    public final boolean f149128v;

    /* renamed from: w */
    public byte[] f149129w;

    public C41018p2(Class<T> cls, List<AbstractC40927e> list) {
        this(cls, null, null, 0L, list);
    }

    public C41018p2(Class<T> cls, String str, String str2, long j11, List<AbstractC40927e> list) {
        if (str2 == null && cls != null) {
            str2 = (!Enum.class.isAssignableFrom(cls) || cls.isEnum()) ? C4271s0.m11196l(cls) : cls.getSuperclass().getName();
        }
        this.f149112f = cls;
        this.f149115i = (str == null || str.isEmpty()) ? f149107x : str;
        this.f149117k = str2;
        this.f149118l = str2 != null ? C4279x.m11246a(str2) : 0L;
        this.f149122p = j11;
        this.f149113g = list;
        this.f149126t = Serializable.class.isAssignableFrom(cls);
        this.f149128v = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(str2) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(str2);
        AbstractC40927e[] abstractC40927eArr = new AbstractC40927e[list.size()];
        this.f149114h = abstractC40927eArr;
        list.toArray(abstractC40927eArr);
        this.f149125s = abstractC40927eArr.length == 1 && (abstractC40927eArr[0].f148903d & C41821c.f151788o) != 0;
        int length = abstractC40927eArr.length;
        long[] jArr = new long[length];
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            AbstractC40927e[] abstractC40927eArr2 = this.f149114h;
            if (i11 >= abstractC40927eArr2.length) {
                break;
            }
            AbstractC40927e abstractC40927e = abstractC40927eArr2[i11];
            jArr[i11] = C4279x.m11246a(abstractC40927e.f148900a);
            if (abstractC40927e.f148908i != null && (abstractC40927e.f148903d & 4503599627370496L) == 0) {
                z11 = true;
            }
            i11++;
        }
        this.f149127u = z11;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f149123q = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f149124r = new short[jArrCopyOf.length];
        for (int i12 = 0; i12 < length; i12++) {
            this.f149124r[Arrays.binarySearch(this.f149123q, jArr[i12])] = (short) i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        InterfaceC0050y interfaceC0050y;
        InterfaceC0047v interfaceC0047v;
        InterfaceC0041p interfaceC0041p;
        int i11;
        InterfaceC0036k interfaceC0036k;
        long j12;
        C0021b c0021b;
        boolean z11;
        String str;
        C41018p2<T> c41018p2 = this;
        if (!jSONWriter.m10236I0(obj, type, j11)) {
            jSONWriter.mo10276g1();
        } else if (jSONWriter.mo10326w0()) {
            m166133f(jSONWriter);
            jSONWriter.mo10276g1();
        } else {
            jSONWriter.mo10276g1();
            mo9780G(jSONWriter);
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        boolean z12 = ((c3839aM10265c0.m10358j() | j11) & JSONWriter.Feature.IgnoreNonFieldGetter.mask) != 0;
        AbstractC0023c abstractC0023cM10353e = c3839aM10265c0.m10353e();
        if (abstractC0023cM10353e != null) {
            abstractC0023cM10353e.m103k(jSONWriter, obj);
        }
        InterfaceC0050y interfaceC0050yM10364p = c3839aM10265c0.m10364p();
        if (interfaceC0050yM10364p == null) {
            interfaceC0050yM10364p = c41018p2.f149108b;
        }
        InterfaceC0050y interfaceC0050y2 = interfaceC0050yM10364p;
        InterfaceC0047v interfaceC0047vM10360l = c3839aM10265c0.m10360l();
        if (interfaceC0047vM10360l == null) {
            interfaceC0047vM10360l = c41018p2.f149110d;
        } else {
            InterfaceC0047v interfaceC0047v2 = c41018p2.f149110d;
            if (interfaceC0047v2 != null) {
                interfaceC0047vM10360l = C0046u.m132a(interfaceC0047v2, interfaceC0047vM10360l);
            }
        }
        InterfaceC0047v interfaceC0047v3 = interfaceC0047vM10360l;
        InterfaceC0036k interfaceC0036kM10354f = c3839aM10265c0.m10354f();
        InterfaceC0032g0 interfaceC0032g0M10366r = c3839aM10265c0.m10366r();
        if (interfaceC0032g0M10366r == null) {
            interfaceC0032g0M10366r = c41018p2.f149111e;
        } else {
            InterfaceC0032g0 interfaceC0032g0 = c41018p2.f149111e;
            if (interfaceC0032g0 != null) {
                interfaceC0032g0M10366r = C0030f0.m109a(interfaceC0032g0, interfaceC0032g0M10366r);
            }
        }
        InterfaceC0032g0 interfaceC0032g02 = interfaceC0032g0M10366r;
        InterfaceC0037l interfaceC0037lM10355g = c3839aM10265c0.m10355g();
        InterfaceC0049x interfaceC0049xM10363o = c3839aM10265c0.m10363o();
        if (interfaceC0049xM10363o == null) {
            interfaceC0049xM10363o = c41018p2.f149109c;
        }
        InterfaceC0049x interfaceC0049x = interfaceC0049xM10363o;
        InterfaceC0041p interfaceC0041pM10359k = c3839aM10265c0.m10359k();
        int size = c41018p2.f149113g.size();
        boolean z13 = z12;
        int i12 = 0;
        while (i12 < size) {
            AbstractC40927e abstractC40927e = c41018p2.f149113g.get(i12);
            Field field = abstractC40927e.f148907h;
            if (!z13 || abstractC40927e.f148908i == null || (abstractC40927e.f148903d & 4503599627370496L) != 0) {
                String str2 = abstractC40927e.f148900a;
                if ((interfaceC0050y2 == null || interfaceC0050y2.mo139j(jSONWriter, obj, str2)) && (interfaceC0041pM10359k == null || (str = abstractC40927e.f148906g) == null || str.isEmpty() || interfaceC0041pM10359k.mo128d(str))) {
                    if (interfaceC0047v3 == null && interfaceC0049x == null && interfaceC0032g02 == null && interfaceC0037lM10355g == null && interfaceC0036kM10354f == null && interfaceC0032g02 == null) {
                        abstractC40927e.mo165992q(jSONWriter, obj);
                    } else {
                        try {
                            Object objMo165991a = abstractC40927e.mo165991a(obj);
                            if (objMo165991a != null || jSONWriter.m10226D0()) {
                                String strMo131f = interfaceC0047v3 != null ? interfaceC0047v3.mo131f(obj, str2, objMo165991a) : str2;
                                if (interfaceC0036kM10354f != null) {
                                    interfaceC0050y = interfaceC0050y2;
                                    interfaceC0041p = interfaceC0041pM10359k;
                                    i11 = i12;
                                    c0021b = new C0021b(c41018p2.f149112f, abstractC40927e.f148908i, field, abstractC40927e.f148900a, abstractC40927e.f148906g, abstractC40927e.f148902c, abstractC40927e.f148901b, abstractC40927e.f148903d, abstractC40927e.f148905f);
                                    strMo131f = interfaceC0036kM10354f.m124b(c0021b, obj, strMo131f, objMo165991a);
                                } else {
                                    interfaceC0050y = interfaceC0050y2;
                                    interfaceC0041p = interfaceC0041pM10359k;
                                    i11 = i12;
                                    c0021b = null;
                                }
                                if (interfaceC0049x == null || interfaceC0049x.m138a(obj, str2, objMo165991a)) {
                                    boolean z14 = (strMo131f == null || strMo131f == str2) ? false : true;
                                    Object objMo102a = interfaceC0032g02 != null ? interfaceC0032g02.mo102a(obj, str2, objMo165991a) : objMo165991a;
                                    if (interfaceC0037lM10355g != null) {
                                        if (c0021b == null) {
                                            z11 = z14;
                                            c0021b = new C0021b(c41018p2.f149112f, abstractC40927e.f148908i, field, abstractC40927e.f148900a, abstractC40927e.f148906g, abstractC40927e.f148902c, abstractC40927e.f148901b, abstractC40927e.f148903d, abstractC40927e.f148905f);
                                        } else {
                                            z11 = z14;
                                        }
                                        objMo102a = interfaceC0037lM10355g.mo125b(c0021b, obj, strMo131f, objMo102a);
                                    } else {
                                        z11 = z14;
                                    }
                                    if (objMo102a != objMo165991a) {
                                        if (z11) {
                                            jSONWriter.mo10258Z1(strMo131f);
                                            jSONWriter.mo10324v1();
                                        } else {
                                            abstractC40927e.m166061B(jSONWriter);
                                        }
                                        if (objMo102a == null) {
                                            jSONWriter.mo10277g2();
                                        } else {
                                            interfaceC0047v = interfaceC0047v3;
                                            interfaceC0036k = interfaceC0036kM10354f;
                                            abstractC40927e.mo166075h(jSONWriter, objMo102a.getClass()).mo9787c(jSONWriter, objMo102a, obj2, type, j11);
                                        }
                                    } else {
                                        interfaceC0047v = interfaceC0047v3;
                                        interfaceC0036k = interfaceC0036kM10354f;
                                        if (z11) {
                                            if (z11) {
                                                jSONWriter.mo10258Z1(strMo131f);
                                                jSONWriter.mo10324v1();
                                            } else {
                                                abstractC40927e.m166061B(jSONWriter);
                                            }
                                            if (objMo165991a == null) {
                                                abstractC40927e.mo166075h(jSONWriter, abstractC40927e.f148902c).mo9787c(jSONWriter, null, obj2, type, j11);
                                            } else {
                                                abstractC40927e.mo166075h(jSONWriter, objMo165991a.getClass()).mo9787c(jSONWriter, objMo165991a, obj2, type, j11);
                                            }
                                        } else {
                                            abstractC40927e.mo165992q(jSONWriter, obj);
                                        }
                                    }
                                }
                                interfaceC0047v = interfaceC0047v3;
                            }
                            interfaceC0036k = interfaceC0036kM10354f;
                        } finally {
                            if ((j12 > j ? 1 : (j12 == j ? 0 : -1)) != 0) {
                            }
                        }
                    }
                    interfaceC0050y = interfaceC0050y2;
                    interfaceC0047v = interfaceC0047v3;
                    interfaceC0041p = interfaceC0041pM10359k;
                    i11 = i12;
                    interfaceC0036k = interfaceC0036kM10354f;
                } else {
                    interfaceC0050y = interfaceC0050y2;
                    interfaceC0047v = interfaceC0047v3;
                    interfaceC0041p = interfaceC0041pM10359k;
                    i11 = i12;
                    interfaceC0036k = interfaceC0036kM10354f;
                }
            }
            i12 = i11 + 1;
            interfaceC0047v3 = interfaceC0047v;
            interfaceC0036kM10354f = interfaceC0036k;
            interfaceC0050y2 = interfaceC0050y;
            interfaceC0041pM10359k = interfaceC0041p;
            c41018p2 = this;
        }
        AbstractC0019a abstractC0019aM10352d = c3839aM10265c0.m10352d();
        if (abstractC0019aM10352d != null) {
            abstractC0019aM10352d.m87k(jSONWriter, obj);
        }
        jSONWriter.mo10281i();
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: F */
    public final boolean mo9779F(JSONWriter jSONWriter) {
        if (this.f149108b == null && this.f149109c == null && this.f149110d == null && this.f149111e == null) {
            return this.f149127u ? jSONWriter.m10303p0(JSONWriter.Feature.IgnoreNonFieldGetter.mask) : jSONWriter.m10299o0();
        }
        return true;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: J */
    public List<AbstractC40927e> mo9782J() {
        return this.f149113g;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: M */
    public void mo9783M(InterfaceC0047v interfaceC0047v) {
        this.f149110d = interfaceC0047v;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: N */
    public AbstractC40927e mo9784N(long j11) {
        int iBinarySearch = Arrays.binarySearch(this.f149123q, j11);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f149114h[this.f149124r[iBinarySearch]];
    }

    /* renamed from: a */
    public void m166130a() {
        throw new JSONException("not support none serializable class " + this.f149112f.getName());
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: b */
    public long mo9786b() {
        return this.f149122p;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (this.f149125s) {
            this.f149114h[0].mo165990P(jSONWriter, obj);
            return;
        }
        long jM10272f0 = j11 | this.f149122p | jSONWriter.m10272f0();
        boolean z11 = (JSONWriter.Feature.BeanToArray.mask & jM10272f0) != 0;
        if (jSONWriter.mo10326w0()) {
            if (z11) {
                mo9795z(jSONWriter, obj, obj2, type, j11);
                return;
            } else {
                mo9791m(jSONWriter, obj, obj2, type, j11);
                return;
            }
        }
        if (this.f149128v) {
            C40964i4.f148980d.mo9787c(jSONWriter, (Collection) obj, obj2, type, j11);
            return;
        }
        if (z11) {
            mo9781H(jSONWriter, obj, obj2, type, j11);
            return;
        }
        if (!this.f149126t) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & jM10272f0) != 0) {
                m166130a();
                return;
            } else if ((jM10272f0 & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
                jSONWriter.mo10277g2();
                return;
            }
        }
        if (mo9779F(jSONWriter)) {
            mo9777C(jSONWriter, obj, obj2, type, j11);
            return;
        }
        jSONWriter.mo10276g1();
        if (((this.f149122p | j11) & JSONWriter.Feature.WriteClassName.mask) != 0 || jSONWriter.m10230F0(obj, j11)) {
            mo9780G(jSONWriter);
        }
        int size = this.f149113g.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f149113g.get(i11).mo165992q(jSONWriter, obj);
        }
        jSONWriter.mo10281i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public JSONObject m166131d(T t11) {
        JSONObject jSONObject = new JSONObject();
        for (AbstractC40927e abstractC40927e : this.f149113g) {
            Object objMo165991a = abstractC40927e.mo165991a(t11);
            if ((abstractC40927e.f148903d & C41821c.f151789p) == 0) {
                jSONObject.put(abstractC40927e.f148900a, objMo165991a);
            } else if (objMo165991a instanceof Map) {
                jSONObject.putAll((Map) objMo165991a);
            } else {
                InterfaceC41010o2 interfaceC41010o2Mo166071b = abstractC40927e.mo166071b();
                if (interfaceC41010o2Mo166071b == null) {
                    interfaceC41010o2Mo166071b = C3885l.m10615s().m166026g(abstractC40927e.f148902c);
                }
                for (AbstractC40927e abstractC40927e2 : interfaceC41010o2Mo166071b.mo9782J()) {
                    jSONObject.put(abstractC40927e2.f148900a, abstractC40927e2.mo165991a(objMo165991a));
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: e */
    public Map<String, Object> m166132e(Object obj) {
        JSONObject jSONObject = new JSONObject(this.f149113g.size());
        for (int i11 = 0; i11 < this.f149113g.size(); i11++) {
            AbstractC40927e abstractC40927e = this.f149113g.get(i11);
            jSONObject.put(abstractC40927e.f148900a, abstractC40927e.mo165991a(obj));
        }
        return jSONObject;
    }

    /* renamed from: f */
    public void m166133f(JSONWriter jSONWriter) {
        if (this.f149119m == null) {
            this.f149119m = C3873i.m10550H(this.f149117k);
        }
        jSONWriter.mo10328w2(this.f149119m, this.f149118l);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: h */
    public void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
        this.f149111e = interfaceC0032g0;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: j */
    public void mo9789j(InterfaceC0050y interfaceC0050y) {
        this.f149108b = interfaceC0050y;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        long jM10272f0 = this.f149122p | j11 | jSONWriter.m10272f0();
        if (!this.f149126t) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & jM10272f0) != 0) {
                m166130a();
                return;
            } else if ((JSONWriter.Feature.IgnoreNoneSerializable.mask & jM10272f0) != 0) {
                jSONWriter.mo10277g2();
                return;
            }
        }
        if ((jM10272f0 & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
            mo9777C(jSONWriter, obj, obj2, type, j11);
            return;
        }
        int length = this.f149114h.length;
        if (jSONWriter.m10236I0(obj, type, j11)) {
            m166133f(jSONWriter);
        }
        jSONWriter.mo10276g1();
        for (int i11 = 0; i11 < length; i11++) {
            this.f149113g.get(i11).mo165992q(jSONWriter, obj);
        }
        jSONWriter.mo10281i();
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: o */
    public void mo9792o(InterfaceC0049x interfaceC0049x) {
        this.f149109c = interfaceC0049x;
    }

    public String toString() {
        return this.f149112f.getName();
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: E */
    public /* synthetic */ AbstractC40927e mo9778E(String str) {
        return C40903b2.m166000c(this, str);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: G */
    public boolean mo9780G(JSONWriter jSONWriter) {
        if (jSONWriter.mo10219A0()) {
            if (this.f149120n == null) {
                byte[] bArr = new byte[this.f149115i.length() + this.f149117k.length() + 5];
                bArr[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                String str = this.f149115i;
                str.getBytes(0, str.length(), bArr, 1);
                bArr[this.f149115i.length() + 1] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                bArr[this.f149115i.length() + 2] = 58;
                bArr[this.f149115i.length() + 3] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                String str2 = this.f149117k;
                str2.getBytes(0, str2.length(), bArr, this.f149115i.length() + 4);
                bArr[this.f149115i.length() + this.f149117k.length() + 4] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                this.f149120n = bArr;
            }
            jSONWriter.mo10264b2(this.f149120n);
            return true;
        }
        if (jSONWriter.mo10335z0()) {
            if (this.f149121o == null) {
                char[] cArr = new char[this.f149115i.length() + this.f149117k.length() + 5];
                cArr[0] = C36700v0.f136558b;
                String str3 = this.f149115i;
                str3.getChars(0, str3.length(), cArr, 1);
                cArr[this.f149115i.length() + 1] = C36700v0.f136558b;
                cArr[this.f149115i.length() + 2] = ':';
                cArr[this.f149115i.length() + 3] = C36700v0.f136558b;
                String str4 = this.f149117k;
                str4.getChars(0, str4.length(), cArr, this.f149115i.length() + 4);
                cArr[this.f149115i.length() + this.f149117k.length() + 4] = C36700v0.f136558b;
                this.f149121o = cArr;
            }
            jSONWriter.mo10271e2(this.f149121o);
            return true;
        }
        if (jSONWriter.mo10326w0()) {
            if (this.f149119m == null) {
                this.f149119m = C3873i.m10550H(this.f149117k);
            }
            if (this.f149116j == null) {
                this.f149116j = C3873i.m10550H(this.f149115i);
            }
            jSONWriter.mo10292l2(this.f149116j);
            jSONWriter.mo10292l2(this.f149119m);
            return true;
        }
        jSONWriter.mo10305p2(this.f149115i);
        jSONWriter.mo10324v1();
        jSONWriter.mo10305p2(this.f149117k);
        return true;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: H */
    public /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C40903b2.m166009l(this, jSONWriter, obj, obj2, type, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: R */
    public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
        C40903b2.m166003f(this, interfaceC0040o);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: l */
    public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166014q(this, jSONWriter, obj);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: t */
    public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166010m(this, jSONWriter, obj);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: y */
    public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166008k(this, jSONWriter, obj);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: z */
    public void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.m10236I0(obj, type, j11)) {
            m166133f(jSONWriter);
        }
        int size = this.f149113g.size();
        jSONWriter.mo10270e1(size);
        for (int i11 = 0; i11 < size; i11++) {
            this.f149113g.get(i11).mo165990P(jSONWriter, obj);
        }
    }

    public C41018p2(Class<T> cls, long j11, AbstractC40927e... abstractC40927eArr) {
        String strM11196l;
        this.f149112f = cls;
        this.f149115i = f149107x;
        this.f149113g = Arrays.asList(abstractC40927eArr);
        this.f149114h = abstractC40927eArr;
        this.f149122p = j11;
        this.f149125s = abstractC40927eArr.length == 1 && (abstractC40927eArr[0].f148903d & C41821c.f151788o) != 0;
        this.f149126t = cls == null || Serializable.class.isAssignableFrom(cls);
        if (cls == null) {
            strM11196l = null;
        } else if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            strM11196l = cls.getSuperclass().getName();
        } else {
            strM11196l = C4271s0.m11196l(cls);
        }
        this.f149117k = strM11196l;
        this.f149118l = strM11196l != null ? C4279x.m11246a(strM11196l) : 0L;
        this.f149128v = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(strM11196l) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(strM11196l);
        int length = abstractC40927eArr.length;
        long[] jArr = new long[length];
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            AbstractC40927e[] abstractC40927eArr2 = this.f149114h;
            if (i11 >= abstractC40927eArr2.length) {
                break;
            }
            AbstractC40927e abstractC40927e = abstractC40927eArr2[i11];
            jArr[i11] = C4279x.m11246a(abstractC40927e.f148900a);
            if (abstractC40927e.f148908i != null && (abstractC40927e.f148903d & 4503599627370496L) == 0) {
                z11 = true;
            }
            i11++;
        }
        this.f149127u = z11;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f149123q = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f149124r = new short[jArrCopyOf.length];
        for (int i12 = 0; i12 < length; i12++) {
            this.f149124r[Arrays.binarySearch(this.f149123q, jArr[i12])] = (short) i12;
        }
    }
}
