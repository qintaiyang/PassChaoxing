package p379w1;

import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C7470b2 {
    /* renamed from: b */
    public static AbstractC7494e m24943b(InterfaceC7577o2 interfaceC7577o2, long j9) {
        return null;
    }

    /* renamed from: k */
    public static void m24952k(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj) {
        interfaceC7577o2.mo6499c(jSONWriter, obj, null, null, 0L);
    }

    /* renamed from: m */
    public static void m24954m(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj) {
        interfaceC7577o2.mo6507z(jSONWriter, obj, null, null, 0L);
    }

    /* renamed from: p */
    public static boolean m24957p(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter) {
        return false;
    }

    /* renamed from: q */
    public static void m24958q(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj) {
        interfaceC7577o2.mo6489C(jSONWriter, obj, null, null, 0L);
    }

    /* renamed from: a */
    public static long m24942a(InterfaceC7577o2 interfaceC7577o2) {
        return 0L;
    }

    /* renamed from: d */
    public static List m24945d(InterfaceC7577o2 interfaceC7577o2) {
        return Collections.EMPTY_LIST;
    }

    /* renamed from: e */
    public static boolean m24946e(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter) {
        return jSONWriter.m7021p0(JSONWriter.Feature.IgnoreNonFieldGetter.mask);
    }

    /* renamed from: f */
    public static void m24947f(InterfaceC7577o2 interfaceC7577o2, o oVar) {
        if (oVar instanceof x) {
            interfaceC7577o2.mo6504o((x) oVar);
        }
        if (oVar instanceof g0) {
            interfaceC7577o2.mo6500h((g0) oVar);
        }
        if (oVar instanceof v) {
            interfaceC7577o2.mo6495M((v) oVar);
        }
        if (oVar instanceof y) {
            interfaceC7577o2.mo6501j((y) oVar);
        }
    }

    /* renamed from: r */
    public static void m24959r(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public static AbstractC7494e m24944c(InterfaceC7577o2 interfaceC7577o2, String str) {
        long jM7964a = C3753x.m7964a(str);
        AbstractC7494e abstractC7494eMo6496N = interfaceC7577o2.mo6496N(jM7964a);
        if (abstractC7494eMo6496N == null) {
            long jM7966c = C3753x.m7966c(str);
            if (jM7966c != jM7964a) {
                return interfaceC7577o2.mo6496N(jM7966c);
            }
        }
        return abstractC7494eMo6496N;
    }

    /* renamed from: l */
    public static void m24953l(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.mo7044w0()) {
            interfaceC7577o2.mo6507z(jSONWriter, obj, obj2, type, j9);
            return;
        }
        List<AbstractC7494e> listMo6494J = interfaceC7577o2.mo6494J();
        jSONWriter.mo6986d1();
        int i9 = 0;
        if (!interfaceC7577o2.mo6491F(jSONWriter)) {
            int size = listMo6494J.size();
            while (i9 < size) {
                if (i9 != 0) {
                    jSONWriter.mo7045w1();
                }
                listMo6494J.get(i9).mo24934P(jSONWriter, obj);
                i9++;
            }
        } else {
            JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
            y yVarM7082p = c3313aM6983c0.m7082p();
            g0 g0VarM7084r = c3313aM6983c0.m7084r();
            x xVarM7081o = c3313aM6983c0.m7081o();
            int size2 = listMo6494J.size();
            while (i9 < size2) {
                if (i9 != 0) {
                    jSONWriter.mo7045w1();
                }
                AbstractC7494e abstractC7494e = listMo6494J.get(i9);
                if (yVarM7082p != null && !yVarM7082p.j(jSONWriter, obj, abstractC7494e.f23243a)) {
                    jSONWriter.mo6995g2();
                } else {
                    Object objMo24935a = abstractC7494e.mo24935a(obj);
                    if (xVarM7081o != null && !xVarM7081o.a(obj, abstractC7494e.f23243a, objMo24935a)) {
                        jSONWriter.mo6995g2();
                    } else if (g0VarM7084r != null) {
                        Object objA = g0VarM7084r.a(obj, abstractC7494e.f23243a, objMo24935a);
                        if (objA == null) {
                            jSONWriter.mo6995g2();
                        } else {
                            abstractC7494e.mo25019h(jSONWriter, objA.getClass()).mo6506y(jSONWriter, objMo24935a);
                        }
                    } else if (objMo24935a == null) {
                        jSONWriter.mo6995g2();
                    } else {
                        abstractC7494e.mo25019h(jSONWriter, objMo24935a.getClass()).mo6506y(jSONWriter, objMo24935a);
                    }
                }
                i9++;
            }
        }
        jSONWriter.mo6996h();
    }

    /* renamed from: n */
    public static void m24955n(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        List<AbstractC7494e> listMo6494J = interfaceC7577o2.mo6494J();
        int size = listMo6494J.size();
        jSONWriter.mo6988e1(size);
        for (int i9 = 0; i9 < size; i9++) {
            listMo6494J.get(i9).mo24934P(jSONWriter, obj);
        }
    }

    /* renamed from: o */
    public static void m24956o(InterfaceC7577o2 interfaceC7577o2, JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        interfaceC7577o2.mo6499c(jSONWriter, obj, obj2, type, j9);
    }

    /* renamed from: g */
    public static void m24948g(InterfaceC7577o2 interfaceC7577o2, v vVar) {
    }

    /* renamed from: h */
    public static void m24949h(InterfaceC7577o2 interfaceC7577o2, x xVar) {
    }

    /* renamed from: i */
    public static void m24950i(InterfaceC7577o2 interfaceC7577o2, y yVar) {
    }

    /* renamed from: j */
    public static void m24951j(InterfaceC7577o2 interfaceC7577o2, g0 g0Var) {
    }
}
