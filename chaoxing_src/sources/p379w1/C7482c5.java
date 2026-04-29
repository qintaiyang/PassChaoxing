package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7482c5 extends C7506f3.a {

    /* renamed from: i */
    public static final C7482c5 f23197i = new C7482c5(null, null, null, null, 0);

    /* renamed from: j */
    public static final C7482c5 f23198j = new C7482c5(JSONArray.class, null, null, null, 0);

    /* renamed from: k */
    public static final C7482c5 f23199k;

    /* renamed from: l */
    public static final Class f23200l;

    /* renamed from: m */
    public static final String f23201m;

    /* renamed from: n */
    public static final byte[] f23202n;

    /* renamed from: o */
    public static final long f23203o;

    /* renamed from: b */
    public final Class f23204b;

    /* renamed from: c */
    public final Type f23205c;

    /* renamed from: d */
    public final Class f23206d;

    /* renamed from: e */
    public final Type f23207e;

    /* renamed from: f */
    public final long f23208f;

    /* renamed from: g */
    public final boolean f23209g;

    /* renamed from: h */
    public volatile InterfaceC7577o2 f23210h;

    static {
        Class cls = C3745s0.f7207c;
        if (cls == null) {
            f23199k = null;
        } else {
            f23199k = new C7482c5(cls, null, null, null, 0L);
        }
        f23200l = new ArrayList().subList(0, 0).getClass();
        String strM7914l = C3745s0.m7914l(ArrayList.class);
        f23201m = strM7914l;
        f23202n = C3347i.m7268H(strM7914l);
        f23203o = C3753x.m7964a(strM7914l);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        InterfaceC7577o2 interfaceC7577o2M7079m;
        boolean zM7050y0;
        InterfaceC7577o2 interfaceC7577o2;
        boolean z9;
        String strM6975Z0;
        Class<?> cls;
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        List list = (List) obj;
        Class<?> cls2 = null;
        if (jSONWriter.mo7044w0()) {
            jSONWriter.mo6988e1(list.size());
            InterfaceC7577o2 interfaceC7577o2M7008l0 = null;
            for (int i9 = 0; i9 < list.size(); i9++) {
                Object obj3 = list.get(i9);
                if (obj3 == null) {
                    jSONWriter.mo6995g2();
                } else {
                    Class<?> cls3 = obj3.getClass();
                    if (cls3 == cls2) {
                        cls = cls2;
                    } else {
                        interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls3);
                        cls = cls3;
                    }
                    interfaceC7577o2M7008l0.mo6503m(jSONWriter, obj3, Integer.valueOf(i9), this.f23207e, j9);
                    cls2 = cls;
                }
            }
            return;
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        C7484c7 c7484c7M7083q = c3313aM6983c0.m7083q();
        jSONWriter.mo6986d1();
        Class<?> cls4 = null;
        InterfaceC7577o2 interfaceC7577o22 = null;
        boolean z10 = true;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 != 0) {
                jSONWriter.mo7045w1();
            }
            Object obj4 = list.get(i10);
            if (obj4 == null) {
                jSONWriter.mo6995g2();
            } else {
                Class<?> cls5 = obj4.getClass();
                if (cls5 == String.class) {
                    jSONWriter.mo7023p2((String) obj4);
                } else if (cls5 == Integer.class) {
                    if ((c7484c7M7083q.f23224f & 2) == 0) {
                        jSONWriter.mo6962O1(((Integer) obj4).intValue());
                    } else {
                        c7484c7M7083q.m24972i(cls5, cls5, false).mo6499c(jSONWriter, obj4, Integer.valueOf(i10), Integer.class, j9);
                    }
                } else if (cls5 == Long.class) {
                    if ((c7484c7M7083q.f23224f & 4) == 0) {
                        jSONWriter.mo6964Q1(((Long) obj4).longValue());
                    } else {
                        c7484c7M7083q.m24972i(cls5, cls5, false).mo6499c(jSONWriter, obj4, Integer.valueOf(i10), Long.class, j9);
                    }
                } else if (cls5 == Boolean.class) {
                    if ((c7484c7M7083q.f23224f & 2) == 0) {
                        jSONWriter.mo7029r1(((Boolean) obj4).booleanValue());
                    } else {
                        c7484c7M7083q.m24972i(cls5, cls5, false).mo6499c(jSONWriter, obj4, Integer.valueOf(i10), Boolean.class, j9);
                    }
                } else if (cls5 != BigDecimal.class) {
                    if (cls5 != this.f23206d || this.f23210h == null) {
                        if (cls5 != cls4) {
                            if (cls5 == JSONObject.class) {
                                interfaceC7577o2M7079m = C7556l5.f23377r;
                                zM7050y0 = jSONWriter.m7047x0();
                            } else if (cls5 == C3745s0.f7205a) {
                                interfaceC7577o2M7079m = C7556l5.f23378s;
                                zM7050y0 = jSONWriter.m7047x0();
                            } else if (cls5 == JSONArray.class) {
                                interfaceC7577o2M7079m = f23198j;
                                zM7050y0 = jSONWriter.m7047x0();
                            } else if (cls5 == C3745s0.f7207c) {
                                interfaceC7577o2M7079m = f23199k;
                                zM7050y0 = jSONWriter.m7047x0();
                            } else {
                                interfaceC7577o2M7079m = c3313aM6983c0.m7079m(cls5);
                                zM7050y0 = jSONWriter.m7050y0(obj4);
                            }
                            interfaceC7577o22 = interfaceC7577o2M7079m;
                            z10 = zM7050y0;
                            if (cls5 == this.f23206d) {
                                this.f23210h = interfaceC7577o22;
                            }
                            cls4 = cls5;
                        }
                        interfaceC7577o2 = interfaceC7577o22;
                        z9 = z10;
                    } else {
                        interfaceC7577o2 = this.f23210h;
                        z9 = z10;
                        z10 = this.f23209g && jSONWriter.m7047x0();
                    }
                    if (!z10 || (strM6975Z0 = jSONWriter.m6975Z0(i10, obj4)) == null) {
                        interfaceC7577o2.mo6499c(jSONWriter, obj4, Integer.valueOf(i10), this.f23207e, this.f23208f);
                        if (z10) {
                            jSONWriter.m6971X0(obj4);
                        }
                    } else {
                        jSONWriter.mo7016n2(strM6975Z0);
                        jSONWriter.m6971X0(obj4);
                    }
                    z10 = z9;
                } else if ((c7484c7M7083q.f23224f & 8) == 0) {
                    jSONWriter.mo6942C1((BigDecimal) obj4);
                } else {
                    c7484c7M7083q.m24972i(cls5, cls5, false).mo6499c(jSONWriter, obj4, Integer.valueOf(i10), BigDecimal.class, j9);
                }
            }
        }
        jSONWriter.mo6996h();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        Class cls;
        Type type2;
        long j10;
        int size;
        InterfaceC7577o2 interfaceC7577o2;
        Class<?> cls2;
        boolean z9;
        String strM6975Z0;
        Class<?> cls3;
        Class cls4;
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        int i9 = 0;
        Class<?> cls5 = null;
        if (type instanceof Class) {
            cls = (Class) type;
        } else {
            if (type != this.f23205c) {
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
                j10 = j9;
                if (jSONWriter.m6950G0(obj, cls, j10)) {
                    if (cls7 == f23200l || cls7 == ArrayList.class) {
                        jSONWriter.mo7046w2(f23202n, f23203o);
                    } else {
                        jSONWriter.mo7043v2(C3745s0.m7914l(cls7));
                    }
                }
                List list = (List) obj;
                size = list.size();
                if (size != 0) {
                    jSONWriter.mo7002i2((byte) -108);
                    return;
                }
                if (jSONWriter.m7025q0()) {
                    jSONWriter.mo6988e1(size);
                    InterfaceC7577o2 interfaceC7577o2M7008l0 = null;
                    while (i9 < size) {
                        Object obj3 = list.get(i9);
                        if (obj3 == null) {
                            jSONWriter.mo6995g2();
                            cls3 = cls5;
                            cls4 = cls6;
                        } else {
                            Class<?> cls8 = obj3.getClass();
                            if (cls8 == cls5) {
                                cls3 = cls5;
                            } else {
                                interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls8);
                                cls3 = cls8;
                            }
                            cls4 = cls6;
                            interfaceC7577o2M7008l0.mo6507z(jSONWriter, obj3, Integer.valueOf(i9), cls4, j10);
                        }
                        i9++;
                        j10 = j9;
                        cls6 = cls4;
                        cls5 = cls3;
                    }
                    jSONWriter.mo6996h();
                    return;
                }
                JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
                jSONWriter.mo6988e1(size);
                InterfaceC7577o2 interfaceC7577o2M7079m = null;
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj4 = list.get(i10);
                    if (obj4 == null) {
                        jSONWriter.mo6995g2();
                    } else {
                        Class<?> cls9 = obj4.getClass();
                        if (cls9 == String.class) {
                            jSONWriter.mo7023p2((String) obj4);
                        } else {
                            boolean zM7050y0 = cls9 == this.f23206d ? this.f23209g && jSONWriter.m7047x0() : jSONWriter.m7050y0(obj4);
                            if (cls9 == this.f23206d && this.f23210h != null) {
                                interfaceC7577o2 = interfaceC7577o2M7079m;
                                interfaceC7577o2M7079m = this.f23210h;
                            } else if (cls9 == cls5) {
                                interfaceC7577o2 = interfaceC7577o2M7079m;
                            } else {
                                zM7050y0 = jSONWriter.m7047x0();
                                interfaceC7577o2M7079m = cls9 == JSONObject.class ? C7556l5.f23377r : cls9 == C3745s0.f7205a ? C7556l5.f23378s : cls9 == JSONArray.class ? f23198j : cls9 == C3745s0.f7207c ? f23199k : c3313aM6983c0.m7079m(cls9);
                                if (cls9 == this.f23206d) {
                                    this.f23210h = interfaceC7577o2M7079m;
                                }
                                interfaceC7577o2 = interfaceC7577o2M7079m;
                                cls2 = cls9;
                                z9 = zM7050y0;
                                if (z9 || (strM6975Z0 = jSONWriter.m6975Z0(i10, obj4)) == null) {
                                    interfaceC7577o2M7079m.mo6503m(jSONWriter, obj4, Integer.valueOf(i10), this.f23207e, this.f23208f);
                                    if (z9) {
                                        jSONWriter.m6971X0(obj4);
                                    }
                                } else {
                                    jSONWriter.mo7016n2(strM6975Z0);
                                    jSONWriter.m6971X0(obj4);
                                }
                                interfaceC7577o2M7079m = interfaceC7577o2;
                                cls5 = cls2;
                            }
                            cls2 = cls5;
                            z9 = zM7050y0;
                            if (z9) {
                                interfaceC7577o2M7079m.mo6503m(jSONWriter, obj4, Integer.valueOf(i10), this.f23207e, this.f23208f);
                                if (z9) {
                                }
                                interfaceC7577o2M7079m = interfaceC7577o2;
                                cls5 = cls2;
                            }
                        }
                    }
                }
                jSONWriter.mo6996h();
                return;
            }
            cls = this.f23206d;
        }
        type2 = null;
        if (!(type2 instanceof Class)) {
        }
        Class<?> cls72 = obj.getClass();
        j10 = j9;
        if (jSONWriter.m6950G0(obj, cls, j10)) {
        }
        List list2 = (List) obj;
        size = list2.size();
        if (size != 0) {
        }
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: z */
    public void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        JSONWriter jSONWriter2;
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        List list = (List) obj;
        jSONWriter.mo6988e1(list.size());
        Class<?> cls = null;
        InterfaceC7577o2 interfaceC7577o2M7008l0 = null;
        int i9 = 0;
        while (i9 < list.size()) {
            Object obj3 = list.get(i9);
            if (obj3 == null) {
                jSONWriter.mo6995g2();
                jSONWriter2 = jSONWriter;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls2);
                    cls = cls2;
                }
                InterfaceC7577o2 interfaceC7577o2 = interfaceC7577o2M7008l0;
                jSONWriter2 = jSONWriter;
                interfaceC7577o2.mo6507z(jSONWriter2, obj3, Integer.valueOf(i9), this.f23207e, this.f23208f | j9);
                interfaceC7577o2M7008l0 = interfaceC7577o2;
            }
            i9++;
            jSONWriter = jSONWriter2;
        }
    }

    public C7482c5(Class cls, Type type, Class cls2, Type type2, long j9) {
        boolean z9;
        this.f23204b = cls;
        this.f23205c = type;
        this.f23206d = cls2;
        this.f23207e = type2;
        this.f23208f = j9;
        if (cls2 != null && !C7484c7.m24963l(cls2)) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f23209g = z9;
    }
}
