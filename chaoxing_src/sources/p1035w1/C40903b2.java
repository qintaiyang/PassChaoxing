package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C40903b2 {
    /* renamed from: b */
    public static AbstractC40927e m165999b(InterfaceC41010o2 interfaceC41010o2, long j11) {
        return null;
    }

    /* renamed from: k */
    public static void m166008k(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj) {
        interfaceC41010o2.mo9787c(jSONWriter, obj, null, null, 0L);
    }

    /* renamed from: m */
    public static void m166010m(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj) {
        interfaceC41010o2.mo9795z(jSONWriter, obj, null, null, 0L);
    }

    /* renamed from: p */
    public static boolean m166013p(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter) {
        return false;
    }

    /* renamed from: q */
    public static void m166014q(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj) {
        interfaceC41010o2.mo9777C(jSONWriter, obj, null, null, 0L);
    }

    /* renamed from: a */
    public static long m165998a(InterfaceC41010o2 interfaceC41010o2) {
        return 0L;
    }

    /* renamed from: d */
    public static List m166001d(InterfaceC41010o2 interfaceC41010o2) {
        return Collections.EMPTY_LIST;
    }

    /* renamed from: e */
    public static boolean m166002e(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter) {
        return jSONWriter.m10303p0(JSONWriter.Feature.IgnoreNonFieldGetter.mask);
    }

    /* renamed from: f */
    public static void m166003f(InterfaceC41010o2 interfaceC41010o2, InterfaceC0040o interfaceC0040o) {
        if (interfaceC0040o instanceof InterfaceC0049x) {
            interfaceC41010o2.mo9792o((InterfaceC0049x) interfaceC0040o);
        }
        if (interfaceC0040o instanceof InterfaceC0032g0) {
            interfaceC41010o2.mo9788h((InterfaceC0032g0) interfaceC0040o);
        }
        if (interfaceC0040o instanceof InterfaceC0047v) {
            interfaceC41010o2.mo9783M((InterfaceC0047v) interfaceC0040o);
        }
        if (interfaceC0040o instanceof InterfaceC0050y) {
            interfaceC41010o2.mo9789j((InterfaceC0050y) interfaceC0040o);
        }
    }

    /* renamed from: r */
    public static void m166015r(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public static AbstractC40927e m166000c(InterfaceC41010o2 interfaceC41010o2, String str) {
        long jM11246a = C4279x.m11246a(str);
        AbstractC40927e abstractC40927eMo9784N = interfaceC41010o2.mo9784N(jM11246a);
        if (abstractC40927eMo9784N == null) {
            long jM11248c = C4279x.m11248c(str);
            if (jM11248c != jM11246a) {
                return interfaceC41010o2.mo9784N(jM11248c);
            }
        }
        return abstractC40927eMo9784N;
    }

    /* renamed from: l */
    public static void m166009l(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.mo10326w0()) {
            interfaceC41010o2.mo9795z(jSONWriter, obj, obj2, type, j11);
            return;
        }
        List<AbstractC40927e> listMo9782J = interfaceC41010o2.mo9782J();
        jSONWriter.mo10268d1();
        int i11 = 0;
        if (!interfaceC41010o2.mo9779F(jSONWriter)) {
            int size = listMo9782J.size();
            while (i11 < size) {
                if (i11 != 0) {
                    jSONWriter.mo10327w1();
                }
                listMo9782J.get(i11).mo165990P(jSONWriter, obj);
                i11++;
            }
        } else {
            JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
            InterfaceC0050y interfaceC0050yM10364p = c3839aM10265c0.m10364p();
            InterfaceC0032g0 interfaceC0032g0M10366r = c3839aM10265c0.m10366r();
            InterfaceC0049x interfaceC0049xM10363o = c3839aM10265c0.m10363o();
            int size2 = listMo9782J.size();
            while (i11 < size2) {
                if (i11 != 0) {
                    jSONWriter.mo10327w1();
                }
                AbstractC40927e abstractC40927e = listMo9782J.get(i11);
                if (interfaceC0050yM10364p != null && !interfaceC0050yM10364p.mo139j(jSONWriter, obj, abstractC40927e.f148900a)) {
                    jSONWriter.mo10277g2();
                } else {
                    Object objMo165991a = abstractC40927e.mo165991a(obj);
                    if (interfaceC0049xM10363o != null && !interfaceC0049xM10363o.m138a(obj, abstractC40927e.f148900a, objMo165991a)) {
                        jSONWriter.mo10277g2();
                    } else if (interfaceC0032g0M10366r != null) {
                        Object objMo102a = interfaceC0032g0M10366r.mo102a(obj, abstractC40927e.f148900a, objMo165991a);
                        if (objMo102a == null) {
                            jSONWriter.mo10277g2();
                        } else {
                            abstractC40927e.mo166075h(jSONWriter, objMo102a.getClass()).mo9794y(jSONWriter, objMo165991a);
                        }
                    } else if (objMo165991a == null) {
                        jSONWriter.mo10277g2();
                    } else {
                        abstractC40927e.mo166075h(jSONWriter, objMo165991a.getClass()).mo9794y(jSONWriter, objMo165991a);
                    }
                }
                i11++;
            }
        }
        jSONWriter.mo10278h();
    }

    /* renamed from: n */
    public static void m166011n(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        List<AbstractC40927e> listMo9782J = interfaceC41010o2.mo9782J();
        int size = listMo9782J.size();
        jSONWriter.mo10270e1(size);
        for (int i11 = 0; i11 < size; i11++) {
            listMo9782J.get(i11).mo165990P(jSONWriter, obj);
        }
    }

    /* renamed from: o */
    public static void m166012o(InterfaceC41010o2 interfaceC41010o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        interfaceC41010o2.mo9787c(jSONWriter, obj, obj2, type, j11);
    }

    /* renamed from: g */
    public static void m166004g(InterfaceC41010o2 interfaceC41010o2, InterfaceC0047v interfaceC0047v) {
    }

    /* renamed from: h */
    public static void m166005h(InterfaceC41010o2 interfaceC41010o2, InterfaceC0049x interfaceC0049x) {
    }

    /* renamed from: i */
    public static void m166006i(InterfaceC41010o2 interfaceC41010o2, InterfaceC0050y interfaceC0050y) {
    }

    /* renamed from: j */
    public static void m166007j(InterfaceC41010o2 interfaceC41010o2, InterfaceC0032g0 interfaceC0032g0) {
    }
}
