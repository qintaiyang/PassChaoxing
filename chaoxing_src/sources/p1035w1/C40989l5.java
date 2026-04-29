package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.InterfaceC4233u2;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4275u0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import p002a1.AbstractC0019a;
import p002a1.AbstractC0023c;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40989l5 extends C40939f3.a {

    /* renamed from: p */
    public static final byte[] f149032p = C3873i.m10550H("JO10");

    /* renamed from: q */
    public static final long f149033q = C4279x.m11246a("JO10");

    /* renamed from: r */
    public static final C40989l5 f149034r = new C40989l5(String.class, Object.class, JSONObject.class, JSONObject.class, 0);

    /* renamed from: s */
    public static final C40989l5 f149035s;

    /* renamed from: b */
    public final Type f149036b;

    /* renamed from: c */
    public final Class f149037c;

    /* renamed from: d */
    public final Type f149038d;

    /* renamed from: e */
    public final Type f149039e;

    /* renamed from: f */
    public final boolean f149040f;

    /* renamed from: g */
    public volatile InterfaceC41010o2 f149041g;

    /* renamed from: h */
    public final byte[] f149042h;

    /* renamed from: i */
    public final long f149043i;

    /* renamed from: j */
    public final long f149044j;

    /* renamed from: k */
    public final boolean f149045k;

    /* renamed from: l */
    public final Field f149046l;

    /* renamed from: m */
    public long f149047m;

    /* renamed from: n */
    public final char[] f149048n;

    /* renamed from: o */
    public final byte[] f149049o;

    public C40989l5(Class cls, long j11) {
        this(null, null, cls, cls, j11);
    }

    static {
        Class cls = C4271s0.f8932a;
        if (cls == null) {
            f149035s = null;
        } else {
            f149035s = new C40989l5(String.class, Object.class, cls, cls, 0L);
        }
    }

    public C40989l5(Type type, Type type2, Class cls, Type type3, long j11) throws SecurityException {
        this.f149047m = -1L;
        this.f149038d = type;
        this.f149039e = type2;
        this.f149037c = cls;
        this.f149036b = type3;
        this.f149044j = j11;
        if (type2 == null) {
            this.f149040f = true;
        } else {
            this.f149040f = !C40917c7.m166019l(C4271s0.m11190f(type2));
        }
        String strM11196l = C4271s0.m11196l(cls);
        String str = "\"@type\":\"" + cls.getName() + "\"";
        this.f149048n = str.toCharArray();
        this.f149049o = str.getBytes(StandardCharsets.UTF_8);
        boolean zEquals = "JO1".equals(strM11196l);
        this.f149045k = zEquals;
        this.f149042h = C3873i.m10550H(strM11196l);
        this.f149043i = C4279x.m11246a(strM11196l);
        if (!zEquals) {
            this.f149046l = null;
            return;
        }
        Field fieldM11102y = BeanUtils.m11102y(cls, "map");
        this.f149046l = fieldM11102y;
        if (fieldM11102y != null) {
            fieldM11102y.setAccessible(true);
            if (C4237b0.f8814h) {
                this.f149047m = C4275u0.m11241a(fieldM11102y);
            }
        }
    }

    /* renamed from: a */
    public static C40989l5 m166120a(Class cls) {
        return cls == JSONObject.class ? f149034r : cls == C4271s0.f8932a ? f149035s : new C40989l5(null, null, cls, cls, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C40989l5 m166122e(Type type, Class cls) {
        Type type2;
        Type type3;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                Type type4 = actualTypeArguments[0];
                type3 = actualTypeArguments[1];
                type2 = type4;
            } else {
                type2 = null;
                type3 = null;
            }
        }
        return new C40989l5(type2, type3, cls, type, 0L);
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: C */
    public void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            return;
        }
        jSONWriter.mo10276g1();
        Map map = (Map) obj;
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        AbstractC0023c abstractC0023cM10353e = c3839aM10265c0.m10353e();
        if (abstractC0023cM10353e != null) {
            abstractC0023cM10353e.m103k(jSONWriter, obj);
        }
        InterfaceC0050y interfaceC0050yM10364p = c3839aM10265c0.m10364p();
        InterfaceC0047v interfaceC0047vM10360l = c3839aM10265c0.m10360l();
        InterfaceC0032g0 interfaceC0032g0M10366r = c3839aM10265c0.m10366r();
        InterfaceC0049x interfaceC0049xM10363o = c3839aM10265c0.m10363o();
        AbstractC0019a abstractC0019aM10352d = c3839aM10265c0.m10352d();
        boolean zM10373y = c3839aM10265c0.m10373y(JSONWriter.Feature.WriteNulls.mask);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null || zM10373y) {
                String string = entry.getKey().toString();
                if (interfaceC0050yM10364p == null || interfaceC0050yM10364p.mo139j(jSONWriter, obj, string)) {
                    if (interfaceC0047vM10360l != null) {
                        string = interfaceC0047vM10360l.mo131f(obj, string, value);
                    }
                    if (interfaceC0049xM10363o == null || interfaceC0049xM10363o.m138a(obj, string, value)) {
                        if (interfaceC0032g0M10366r != null) {
                            value = interfaceC0032g0M10366r.mo102a(obj, string, value);
                        }
                        if (value != null) {
                            jSONWriter.mo10258Z1(string);
                            jSONWriter.mo10324v1();
                            jSONWriter.m10290l0(value.getClass()).mo9787c(jSONWriter, value, obj2, type, this.f149044j);
                        }
                    }
                }
            }
        }
        if (abstractC0019aM10352d != null) {
            abstractC0019aM10352d.m87k(jSONWriter, obj);
        }
        jSONWriter.mo10281i();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0157  */
    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        String string;
        Class<?> cls;
        InterfaceC41010o2 interfaceC41010o2M10290l0;
        boolean zM166020m;
        if (jSONWriter.mo10326w0()) {
            mo9791m(jSONWriter, obj, obj2, type, j11);
            return;
        }
        if (mo9779F(jSONWriter)) {
            mo9777C(jSONWriter, obj, obj2, type, j11);
            return;
        }
        boolean zM10329x0 = jSONWriter.m10329x0();
        jSONWriter.mo10276g1();
        if ((type == this.f149036b && jSONWriter.m10223C0(obj, this.f149037c, j11)) || jSONWriter.m10236I0(obj, type, j11)) {
            mo9780G(jSONWriter);
        }
        Map treeMap = (Map) obj;
        long jM10272f0 = j11 | jSONWriter.m10272f0();
        if ((JSONWriter.Feature.MapSortField.mask & jM10272f0) != 0 && !(treeMap instanceof SortedMap) && treeMap.getClass() != LinkedHashMap.class) {
            treeMap = new TreeMap(treeMap);
        }
        C40917c7 c40917c7M10365q = jSONWriter.m10265c0().m10365q();
        for (Map.Entry entry : treeMap.entrySet()) {
            long j12 = jM10272f0;
            Object value = entry.getValue();
            Object key = entry.getKey();
            if (value == null) {
                if ((JSONWriter.Feature.WriteNulls.mask & j12) != 0) {
                    if (key == null) {
                        jSONWriter.mo10258Z1("null");
                    } else if (key instanceof String) {
                        jSONWriter.mo10258Z1((String) key);
                    } else if ((JSONWriter.Feature.WriteNonStringKeyAsString.mask & j12) != 0) {
                        jSONWriter.mo10258Z1(key.toString());
                    } else if (key instanceof Integer) {
                        jSONWriter.m10254X1(((Integer) key).intValue());
                    } else if (key instanceof Long) {
                        jSONWriter.m10256Y1(((Long) key).longValue());
                    } else {
                        jSONWriter.mo10261a2(key);
                    }
                    jSONWriter.mo10324v1();
                    jSONWriter.mo10277g2();
                }
            } else if ((JSONWriter.Feature.NotWriteEmptyArray.mask & j12) == 0 || ((!(value instanceof Collection) || !((Collection) value).isEmpty()) && (!value.getClass().isArray() || Array.getLength(value) != 0))) {
                if (key == null) {
                    jSONWriter.mo10258Z1("null");
                } else {
                    if (key instanceof String) {
                        string = (String) key;
                        jSONWriter.mo10258Z1(string);
                    } else if ((JSONWriter.Feature.WriteNonStringKeyAsString.mask & j12) != 0) {
                        string = key.toString();
                        jSONWriter.mo10258Z1(string);
                    } else if (key instanceof Integer) {
                        jSONWriter.m10254X1(((Integer) key).intValue());
                    } else if (key instanceof Long) {
                        jSONWriter.m10256Y1(((Long) key).longValue());
                    } else {
                        jSONWriter.mo10261a2(key);
                    }
                    jSONWriter.mo10324v1();
                    cls = value.getClass();
                    if (cls != String.class) {
                        jSONWriter.mo10305p2((String) value);
                    } else if (cls == Integer.class) {
                        jSONWriter.mo10244O1(((Integer) value).intValue());
                    } else if (cls != Long.class) {
                        if (cls == Boolean.class) {
                            jSONWriter.mo10311r1(((Boolean) value).booleanValue());
                        } else if (cls != BigDecimal.class) {
                            if (cls == this.f149039e) {
                                if (this.f149041g != null) {
                                    interfaceC41010o2M10290l0 = this.f149041g;
                                } else {
                                    interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls);
                                    this.f149041g = interfaceC41010o2M10290l0;
                                }
                                zM166020m = C40917c7.m166020m(value.getClass());
                            } else {
                                if (cls == JSONObject.class) {
                                    interfaceC41010o2M10290l0 = f149034r;
                                } else if (cls == C4271s0.f8932a) {
                                    interfaceC41010o2M10290l0 = f149035s;
                                } else if (cls == JSONArray.class || cls == C4271s0.f8934c) {
                                    interfaceC41010o2M10290l0 = C40915c5.f148854i;
                                } else {
                                    interfaceC41010o2M10290l0 = jSONWriter.m10290l0(cls);
                                    zM166020m = C40917c7.m166020m(value.getClass());
                                }
                                zM166020m = false;
                            }
                            boolean z11 = (!zM10329x0 || string == null || zM166020m) ? false : true;
                            if (!z11) {
                                interfaceC41010o2M10290l0.mo9787c(jSONWriter, value, key, this.f149039e, this.f149044j);
                                if (z11) {
                                    jSONWriter.m10253X0(value);
                                }
                            } else if (value == obj) {
                                jSONWriter.mo10298n2("..");
                            } else {
                                String strM10260a1 = jSONWriter.m10260a1(string, value);
                                if (strM10260a1 != null) {
                                    jSONWriter.mo10298n2(strM10260a1);
                                    jSONWriter.m10253X0(value);
                                }
                            }
                        } else if ((c40917c7M10365q.f148881f & 8) == 0) {
                            jSONWriter.mo10224C1((BigDecimal) value);
                        } else {
                            jSONWriter.m10290l0(cls).mo9787c(jSONWriter, value, key, this.f149039e, this.f149044j);
                        }
                        jM10272f0 = j12;
                    } else if ((c40917c7M10365q.f148881f & 4) == 0) {
                        jSONWriter.mo10246Q1(((Long) value).longValue());
                    } else {
                        jSONWriter.m10290l0(cls).mo9787c(jSONWriter, value, string, Long.class, j12);
                    }
                }
                string = null;
                jSONWriter.mo10324v1();
                cls = value.getClass();
                if (cls != String.class) {
                }
            }
            jM10272f0 = j12;
        }
        jSONWriter.mo10281i();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        boolean z11;
        int i11;
        Class<?> cls;
        boolean z12;
        Type type2;
        C40917c7 c40917c7;
        int i12;
        boolean z13;
        InterfaceC41010o2 interfaceC41010o2M166028i;
        int i13;
        Type type3;
        String strM10257Z0;
        String strM10260a1;
        String strM10260a12;
        Object obj3;
        boolean z14;
        Object obj4;
        C40917c7 c40917c72;
        boolean z15;
        if ((type == this.f149036b && jSONWriter.m10223C0(obj, this.f149037c, j11)) || jSONWriter.m10236I0(obj, type, j11)) {
            Field field = this.f149046l;
            if (field != null) {
                long j12 = this.f149047m;
                if (j12 != -1) {
                    z15 = C4275u0.f8948a.getObject(obj, j12) instanceof LinkedHashMap;
                } else {
                    try {
                        z15 = field.get(obj) instanceof LinkedHashMap;
                    } catch (IllegalAccessException unused) {
                    }
                }
                if (z15) {
                    jSONWriter.mo10328w2(this.f149042h, this.f149043i);
                } else {
                    jSONWriter.mo10328w2(f149032p, f149033q);
                }
            } else {
                z15 = false;
                if (z15) {
                }
            }
        }
        Map map = (Map) obj;
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        jSONWriter.mo10276g1();
        Type type4 = this.f149039e;
        if (type != this.f149036b && (type instanceof ParameterizedType)) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                type4 = actualTypeArguments[1];
            }
        }
        Type type5 = type4;
        long jM10358j = c3839aM10265c0.m10358j();
        long j13 = 0;
        boolean z16 = ((JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask) & jM10358j) != 0;
        boolean z17 = (JSONWriter.Feature.FieldBased.mask & jM10358j) != 0;
        C40917c7 c40917c7M10365q = c3839aM10265c0.m10365q();
        InterfaceC4233u2 interfaceC4233u2Mo10296n0 = jSONWriter.mo10296n0();
        boolean z18 = (JSONWriter.Feature.ReferenceDetection.mask & jM10358j) != 0;
        Class<?> cls2 = null;
        InterfaceC41010o2 interfaceC41010o2 = null;
        int i14 = 0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            long j14 = j13;
            Object value = entry.getValue();
            if (value != null) {
                z11 = z17;
                C40917c7 c40917c73 = c40917c7M10365q;
                i11 = i14;
                cls = cls2;
                boolean z19 = key instanceof String;
                if (z19 || (JSONWriter.Feature.WriteClassName.mask & jM10358j) == j14) {
                    z12 = z19;
                    type2 = type5;
                    c40917c7 = c40917c73;
                    String string = z12 ? (String) key : key.toString();
                    if (interfaceC4233u2Mo10296n0 != null) {
                        jSONWriter.mo10318t2(string);
                        if (value instanceof String) {
                            jSONWriter.mo10318t2((String) value);
                        }
                        i12 = i11;
                        type3 = type2;
                        i13 = i12;
                    } else {
                        jSONWriter.mo10305p2(string);
                    }
                } else if (key == null) {
                    jSONWriter.mo10277g2();
                    z12 = z19;
                    type2 = type5;
                    c40917c7 = c40917c73;
                } else {
                    if (z18) {
                        jSONWriter.m10259a(JSONWriter.Feature.ReferenceDetection, false);
                    }
                    Class<?> cls3 = key.getClass();
                    z12 = z19;
                    type2 = type5;
                    c40917c7 = c40917c73;
                    c40917c73.m166028i(cls3, cls3, z11).mo9791m(jSONWriter, key, null, null, 0L);
                    if (z18) {
                        jSONWriter.m10259a(JSONWriter.Feature.ReferenceDetection, true);
                    }
                }
                Class<?> cls4 = value.getClass();
                if (cls4 == String.class) {
                    jSONWriter.mo10305p2((String) value);
                } else if (cls4 == Integer.class) {
                    jSONWriter.mo10244O1(((Integer) value).intValue());
                } else if (cls4 == Long.class) {
                    jSONWriter.mo10246Q1(((Long) value).longValue());
                } else {
                    boolean z21 = cls4 != this.f149039e ? !(!z18 || C40917c7.m166019l(cls4)) : z18 && this.f149040f;
                    if (!z21) {
                        i12 = i11;
                        z13 = false;
                    } else if (value == obj) {
                        jSONWriter.mo10298n2("..");
                    } else {
                        if (z12) {
                            strM10260a1 = jSONWriter.m10260a1((String) key, value);
                        } else if (C40917c7.m166020m(key.getClass())) {
                            strM10260a1 = jSONWriter.m10260a1(key.toString(), value);
                        } else if (map.size() == 1 || (map instanceof SortedMap) || (map instanceof LinkedHashMap)) {
                            i12 = i11;
                            strM10257Z0 = jSONWriter.m10257Z0(i12, value);
                            z13 = false;
                            if (strM10257Z0 != null) {
                                jSONWriter.mo10298n2(strM10257Z0);
                                jSONWriter.m10253X0(value);
                                type3 = type2;
                                i13 = i12;
                            }
                        } else {
                            jSONWriter.m10259a(JSONWriter.Feature.ReferenceDetection, false);
                            strM10257Z0 = null;
                            i12 = i11;
                            z21 = false;
                            z13 = true;
                            if (strM10257Z0 != null) {
                            }
                        }
                        strM10257Z0 = strM10260a1;
                        i12 = i11;
                        z13 = false;
                        if (strM10257Z0 != null) {
                        }
                    }
                    boolean z22 = z21;
                    if (cls4 == this.f149039e && this.f149041g != null) {
                        interfaceC41010o2M166028i = this.f149041g;
                    } else if (cls == cls4) {
                        i13 = i12;
                        interfaceC41010o2M166028i = interfaceC41010o2;
                        type3 = type2;
                        interfaceC41010o2M166028i.mo9791m(jSONWriter, value, key, type3, this.f149044j);
                        if (!z13) {
                            jSONWriter.m10259a(JSONWriter.Feature.ReferenceDetection, true);
                        } else if (z22) {
                            jSONWriter.m10253X0(value);
                        }
                    } else {
                        interfaceC41010o2M166028i = cls4 == JSONObject.class ? f149034r : cls4 == C4271s0.f8932a ? f149035s : (cls4 == JSONArray.class || cls4 == C4271s0.f8934c) ? C40915c5.f148854i : c40917c7.m166028i(cls4, cls4, z11);
                        if (interfaceC41010o2 == null) {
                            interfaceC41010o2 = interfaceC41010o2M166028i;
                            cls = cls4;
                        }
                        if (cls4 == this.f149039e) {
                            this.f149041g = interfaceC41010o2M166028i;
                        }
                    }
                    i13 = i12;
                    type3 = type2;
                    interfaceC41010o2M166028i.mo9791m(jSONWriter, value, key, type3, this.f149044j);
                    if (!z13) {
                    }
                }
                i12 = i11;
                type3 = type2;
                i13 = i12;
            } else if (z16) {
                if (key instanceof String) {
                    jSONWriter.mo10305p2((String) key);
                    z14 = z17;
                    c40917c72 = c40917c7M10365q;
                    i11 = i14;
                    cls = cls2;
                } else {
                    Class<?> cls5 = key.getClass();
                    boolean z23 = z18 && !C40917c7.m166019l(cls5);
                    if (z23) {
                        jSONWriter.m10257Z0(i14, entry);
                        strM10260a12 = jSONWriter.m10260a1("key", key);
                    } else {
                        strM10260a12 = null;
                    }
                    if (strM10260a12 != null) {
                        jSONWriter.mo10298n2(strM10260a12);
                        z14 = z17;
                        c40917c72 = c40917c7M10365q;
                        i11 = i14;
                        cls = cls2;
                        obj4 = entry;
                        obj3 = key;
                    } else {
                        InterfaceC41010o2 interfaceC41010o2M166028i2 = c40917c7M10365q.m166028i(cls5, cls5, z17);
                        C40917c7 c40917c74 = c40917c7M10365q;
                        obj3 = key;
                        z14 = z17;
                        cls = cls2;
                        obj4 = entry;
                        c40917c72 = c40917c74;
                        i11 = i14;
                        interfaceC41010o2M166028i2.mo9791m(jSONWriter, obj3, null, null, 0L);
                    }
                    if (z23) {
                        jSONWriter.m10253X0(obj4);
                        jSONWriter.m10253X0(obj3);
                    }
                }
                jSONWriter.mo10277g2();
                type2 = type5;
                z11 = z14;
                c40917c7 = c40917c72;
                i12 = i11;
                type3 = type2;
                i13 = i12;
            } else {
                cls = cls2;
                z11 = z17;
                i12 = i14;
                type2 = type5;
                c40917c7 = c40917c7M10365q;
                type3 = type2;
                i13 = i12;
            }
            j13 = j14;
            i14 = i13 + 1;
            z17 = z11;
            c40917c7M10365q = c40917c7;
            type5 = type3;
            cls2 = cls;
        }
        jSONWriter.mo10281i();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: z */
    public void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        JSONWriter jSONWriter2;
        jSONWriter.mo10276g1();
        boolean zM10226D0 = jSONWriter.m10226D0();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jSONWriter.mo10305p2(str);
                Class<?> cls = value.getClass();
                if (cls == String.class) {
                    jSONWriter.mo10305p2((String) value);
                    jSONWriter2 = jSONWriter;
                } else {
                    jSONWriter2 = jSONWriter;
                    jSONWriter.m10290l0(cls).mo9791m(jSONWriter2, value, str, this.f149039e, this.f149044j);
                }
                jSONWriter = jSONWriter2;
            } else if (zM10226D0) {
                jSONWriter.mo10305p2(str);
                jSONWriter.mo10277g2();
            }
        }
        jSONWriter.mo10281i();
    }

    /* renamed from: d */
    public static C40989l5 m166121d(Type type) {
        return new C40989l5(C4271s0.m11190f(type), 0L);
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: G */
    public boolean mo9780G(JSONWriter jSONWriter) {
        if (jSONWriter.mo10219A0()) {
            jSONWriter.mo10264b2(this.f149049o);
            return true;
        }
        jSONWriter.mo10271e2(this.f149048n);
        return true;
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: H */
    public /* bridge */ /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        super.mo9781H(jSONWriter, obj, obj2, type, j11);
    }
}
