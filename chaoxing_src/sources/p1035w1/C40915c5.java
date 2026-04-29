package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40915c5 extends C40939f3.a {

    /* renamed from: i */
    public static final C40915c5 f148854i = new C40915c5(null, null, null, null, 0);

    /* renamed from: j */
    public static final C40915c5 f148855j = new C40915c5(JSONArray.class, null, null, null, 0);

    /* renamed from: k */
    public static final C40915c5 f148856k;

    /* renamed from: l */
    public static final Class f148857l;

    /* renamed from: m */
    public static final String f148858m;

    /* renamed from: n */
    public static final byte[] f148859n;

    /* renamed from: o */
    public static final long f148860o;

    /* renamed from: b */
    public final Class f148861b;

    /* renamed from: c */
    public final Type f148862c;

    /* renamed from: d */
    public final Class f148863d;

    /* renamed from: e */
    public final Type f148864e;

    /* renamed from: f */
    public final long f148865f;

    /* renamed from: g */
    public final boolean f148866g;

    /* renamed from: h */
    public volatile InterfaceC41010o2 f148867h;

    static {
        Class cls = C4271s0.f8934c;
        if (cls == null) {
            f148856k = null;
        } else {
            f148856k = new C40915c5(cls, null, null, null, 0L);
        }
        f148857l = new ArrayList().subList(0, 0).getClass();
        String strM11196l = C4271s0.m11196l(ArrayList.class);
        f148858m = strM11196l;
        f148859n = C3873i.m10550H(strM11196l);
        f148860o = C4279x.m11246a(strM11196l);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        InterfaceC41010o2 interfaceC41010o2M10361m;
        boolean zM10332y0;
        InterfaceC41010o2 interfaceC41010o2;
        boolean z11;
        String strM10257Z0;
        Class<?> cls;
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        List list = (List) obj;
        Class<?> cls2 = null;
        if (jSONWriter.mo10326w0()) {
            jSONWriter.mo10270e1(list.size());
            InterfaceC41010o2 interfaceC41010o2M10290l0 = null;
            for (int i11 = 0; i11 < list.size(); i11++) {
                Object obj3 = list.get(i11);
                if (obj3 == null) {
                    jSONWriter.mo10277g2();
                } else {
                    Class<?> cls3 = obj3.getClass();
                    if (cls3 == cls2) {
                        cls = cls2;
                    } else {
                        interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls3);
                        cls = cls3;
                    }
                    interfaceC41010o2M10290l0.mo9791m(jSONWriter, obj3, Integer.valueOf(i11), this.f148864e, j11);
                    cls2 = cls;
                }
            }
            return;
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        C40917c7 c40917c7M10365q = c3839aM10265c0.m10365q();
        jSONWriter.mo10268d1();
        Class<?> cls4 = null;
        InterfaceC41010o2 interfaceC41010o22 = null;
        boolean z12 = true;
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (i12 != 0) {
                jSONWriter.mo10327w1();
            }
            Object obj4 = list.get(i12);
            if (obj4 == null) {
                jSONWriter.mo10277g2();
            } else {
                Class<?> cls5 = obj4.getClass();
                if (cls5 == String.class) {
                    jSONWriter.mo10305p2((String) obj4);
                } else if (cls5 == Integer.class) {
                    if ((c40917c7M10365q.f148881f & 2) == 0) {
                        jSONWriter.mo10244O1(((Integer) obj4).intValue());
                    } else {
                        c40917c7M10365q.m166028i(cls5, cls5, false).mo9787c(jSONWriter, obj4, Integer.valueOf(i12), Integer.class, j11);
                    }
                } else if (cls5 == Long.class) {
                    if ((c40917c7M10365q.f148881f & 4) == 0) {
                        jSONWriter.mo10246Q1(((Long) obj4).longValue());
                    } else {
                        c40917c7M10365q.m166028i(cls5, cls5, false).mo9787c(jSONWriter, obj4, Integer.valueOf(i12), Long.class, j11);
                    }
                } else if (cls5 == Boolean.class) {
                    if ((c40917c7M10365q.f148881f & 2) == 0) {
                        jSONWriter.mo10311r1(((Boolean) obj4).booleanValue());
                    } else {
                        c40917c7M10365q.m166028i(cls5, cls5, false).mo9787c(jSONWriter, obj4, Integer.valueOf(i12), Boolean.class, j11);
                    }
                } else if (cls5 != BigDecimal.class) {
                    if (cls5 != this.f148863d || this.f148867h == null) {
                        if (cls5 != cls4) {
                            if (cls5 == JSONObject.class) {
                                interfaceC41010o2M10361m = C40989l5.f149034r;
                                zM10332y0 = jSONWriter.m10329x0();
                            } else if (cls5 == C4271s0.f8932a) {
                                interfaceC41010o2M10361m = C40989l5.f149035s;
                                zM10332y0 = jSONWriter.m10329x0();
                            } else if (cls5 == JSONArray.class) {
                                interfaceC41010o2M10361m = f148855j;
                                zM10332y0 = jSONWriter.m10329x0();
                            } else if (cls5 == C4271s0.f8934c) {
                                interfaceC41010o2M10361m = f148856k;
                                zM10332y0 = jSONWriter.m10329x0();
                            } else {
                                interfaceC41010o2M10361m = c3839aM10265c0.m10361m(cls5);
                                zM10332y0 = jSONWriter.m10332y0(obj4);
                            }
                            interfaceC41010o22 = interfaceC41010o2M10361m;
                            z12 = zM10332y0;
                            if (cls5 == this.f148863d) {
                                this.f148867h = interfaceC41010o22;
                            }
                            cls4 = cls5;
                        }
                        interfaceC41010o2 = interfaceC41010o22;
                        z11 = z12;
                    } else {
                        interfaceC41010o2 = this.f148867h;
                        z11 = z12;
                        z12 = this.f148866g && jSONWriter.m10329x0();
                    }
                    if (!z12 || (strM10257Z0 = jSONWriter.m10257Z0(i12, obj4)) == null) {
                        interfaceC41010o2.mo9787c(jSONWriter, obj4, Integer.valueOf(i12), this.f148864e, this.f148865f);
                        if (z12) {
                            jSONWriter.m10253X0(obj4);
                        }
                    } else {
                        jSONWriter.mo10298n2(strM10257Z0);
                        jSONWriter.m10253X0(obj4);
                    }
                    z12 = z11;
                } else if ((c40917c7M10365q.f148881f & 8) == 0) {
                    jSONWriter.mo10224C1((BigDecimal) obj4);
                } else {
                    c40917c7M10365q.m166028i(cls5, cls5, false).mo9787c(jSONWriter, obj4, Integer.valueOf(i12), BigDecimal.class, j11);
                }
            }
        }
        jSONWriter.mo10278h();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        Class cls;
        Type type2;
        long j12;
        int size;
        InterfaceC41010o2 interfaceC41010o2;
        Class<?> cls2;
        boolean z11;
        String strM10257Z0;
        Class<?> cls3;
        Class cls4;
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        int i11 = 0;
        Class<?> cls5 = null;
        if (type instanceof Class) {
            cls = (Class) type;
        } else {
            if (type != this.f148862c) {
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    type2 = actualTypeArguments.length == 1 ? actualTypeArguments[0] : null;
                    Type rawType = parameterizedType.getRawType();
                    cls = rawType instanceof Class ? (Class) rawType : null;
                } else {
                    cls = null;
                    type2 = null;
                }
                Class cls6 = !(type2 instanceof Class) ? (Class) type2 : null;
                Class<?> cls7 = obj.getClass();
                j12 = j11;
                if (jSONWriter.m10232G0(obj, cls, j12)) {
                    if (cls7 == f148857l || cls7 == ArrayList.class) {
                        jSONWriter.mo10328w2(f148859n, f148860o);
                    } else {
                        jSONWriter.mo10325v2(C4271s0.m11196l(cls7));
                    }
                }
                List list = (List) obj;
                size = list.size();
                if (size != 0) {
                    jSONWriter.mo10284i2((byte) -108);
                    return;
                }
                if (jSONWriter.m10307q0()) {
                    jSONWriter.mo10270e1(size);
                    InterfaceC41010o2 interfaceC41010o2M10290l0 = null;
                    while (i11 < size) {
                        Object obj3 = list.get(i11);
                        if (obj3 == null) {
                            jSONWriter.mo10277g2();
                            cls3 = cls5;
                            cls4 = cls6;
                        } else {
                            Class<?> cls8 = obj3.getClass();
                            if (cls8 == cls5) {
                                cls3 = cls5;
                            } else {
                                interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls8);
                                cls3 = cls8;
                            }
                            cls4 = cls6;
                            interfaceC41010o2M10290l0.mo9795z(jSONWriter, obj3, Integer.valueOf(i11), cls4, j12);
                        }
                        i11++;
                        j12 = j11;
                        cls6 = cls4;
                        cls5 = cls3;
                    }
                    jSONWriter.mo10278h();
                    return;
                }
                JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
                jSONWriter.mo10270e1(size);
                InterfaceC41010o2 interfaceC41010o2M10361m = null;
                for (int i12 = 0; i12 < size; i12++) {
                    Object obj4 = list.get(i12);
                    if (obj4 == null) {
                        jSONWriter.mo10277g2();
                    } else {
                        Class<?> cls9 = obj4.getClass();
                        if (cls9 == String.class) {
                            jSONWriter.mo10305p2((String) obj4);
                        } else {
                            boolean zM10332y0 = cls9 == this.f148863d ? this.f148866g && jSONWriter.m10329x0() : jSONWriter.m10332y0(obj4);
                            if (cls9 == this.f148863d && this.f148867h != null) {
                                interfaceC41010o2 = interfaceC41010o2M10361m;
                                interfaceC41010o2M10361m = this.f148867h;
                            } else if (cls9 == cls5) {
                                interfaceC41010o2 = interfaceC41010o2M10361m;
                            } else {
                                zM10332y0 = jSONWriter.m10329x0();
                                interfaceC41010o2M10361m = cls9 == JSONObject.class ? C40989l5.f149034r : cls9 == C4271s0.f8932a ? C40989l5.f149035s : cls9 == JSONArray.class ? f148855j : cls9 == C4271s0.f8934c ? f148856k : c3839aM10265c0.m10361m(cls9);
                                if (cls9 == this.f148863d) {
                                    this.f148867h = interfaceC41010o2M10361m;
                                }
                                interfaceC41010o2 = interfaceC41010o2M10361m;
                                cls2 = cls9;
                                z11 = zM10332y0;
                                if (z11 || (strM10257Z0 = jSONWriter.m10257Z0(i12, obj4)) == null) {
                                    interfaceC41010o2M10361m.mo9791m(jSONWriter, obj4, Integer.valueOf(i12), this.f148864e, this.f148865f);
                                    if (z11) {
                                        jSONWriter.m10253X0(obj4);
                                    }
                                } else {
                                    jSONWriter.mo10298n2(strM10257Z0);
                                    jSONWriter.m10253X0(obj4);
                                }
                                interfaceC41010o2M10361m = interfaceC41010o2;
                                cls5 = cls2;
                            }
                            cls2 = cls5;
                            z11 = zM10332y0;
                            if (z11) {
                                interfaceC41010o2M10361m.mo9791m(jSONWriter, obj4, Integer.valueOf(i12), this.f148864e, this.f148865f);
                                if (z11) {
                                }
                                interfaceC41010o2M10361m = interfaceC41010o2;
                                cls5 = cls2;
                            }
                        }
                    }
                }
                jSONWriter.mo10278h();
                return;
            }
            cls = this.f148863d;
        }
        type2 = null;
        if (!(type2 instanceof Class)) {
        }
        Class<?> cls72 = obj.getClass();
        j12 = j11;
        if (jSONWriter.m10232G0(obj, cls, j12)) {
        }
        List list2 = (List) obj;
        size = list2.size();
        if (size != 0) {
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: z */
    public void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        JSONWriter jSONWriter2;
        if (obj == null) {
            jSONWriter.mo10294m1();
            return;
        }
        List list = (List) obj;
        jSONWriter.mo10270e1(list.size());
        Class<?> cls = null;
        InterfaceC41010o2 interfaceC41010o2M10290l0 = null;
        int i11 = 0;
        while (i11 < list.size()) {
            Object obj3 = list.get(i11);
            if (obj3 == null) {
                jSONWriter.mo10277g2();
                jSONWriter2 = jSONWriter;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls2);
                    cls = cls2;
                }
                InterfaceC41010o2 interfaceC41010o2 = interfaceC41010o2M10290l0;
                jSONWriter2 = jSONWriter;
                interfaceC41010o2.mo9795z(jSONWriter2, obj3, Integer.valueOf(i11), this.f148864e, this.f148865f | j11);
                interfaceC41010o2M10290l0 = interfaceC41010o2;
            }
            i11++;
            jSONWriter = jSONWriter2;
        }
    }

    public C40915c5(Class cls, Type type, Class cls2, Type type2, long j11) {
        boolean z11;
        this.f148861b = cls;
        this.f148862c = type;
        this.f148863d = cls2;
        this.f148864e = type2;
        this.f148865f = j11;
        if (cls2 != null && !C40917c7.m166019l(cls2)) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f148866g = z11;
    }
}
