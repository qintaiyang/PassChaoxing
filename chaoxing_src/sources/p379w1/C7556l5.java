package p379w1;

import a1.a;
import a1.c;
import a1.g0;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.InterfaceC3707u2;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3749u0;
import com.alibaba.fastjson2.util.C3753x;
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
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7556l5 extends C7506f3.a {

    /* renamed from: p */
    public static final byte[] f23375p = C3347i.m7268H("JO10");

    /* renamed from: q */
    public static final long f23376q = C3753x.m7964a("JO10");

    /* renamed from: r */
    public static final C7556l5 f23377r = new C7556l5(String.class, Object.class, JSONObject.class, JSONObject.class, 0);

    /* renamed from: s */
    public static final C7556l5 f23378s;

    /* renamed from: b */
    public final Type f23379b;

    /* renamed from: c */
    public final Class f23380c;

    /* renamed from: d */
    public final Type f23381d;

    /* renamed from: e */
    public final Type f23382e;

    /* renamed from: f */
    public final boolean f23383f;

    /* renamed from: g */
    public volatile InterfaceC7577o2 f23384g;

    /* renamed from: h */
    public final byte[] f23385h;

    /* renamed from: i */
    public final long f23386i;

    /* renamed from: j */
    public final long f23387j;

    /* renamed from: k */
    public final boolean f23388k;

    /* renamed from: l */
    public final Field f23389l;

    /* renamed from: m */
    public long f23390m;

    /* renamed from: n */
    public final char[] f23391n;

    /* renamed from: o */
    public final byte[] f23392o;

    public C7556l5(Class cls, long j9) {
        this(null, null, cls, cls, j9);
    }

    static {
        Class cls = C3745s0.f7205a;
        if (cls == null) {
            f23378s = null;
        } else {
            f23378s = new C7556l5(String.class, Object.class, cls, cls, 0L);
        }
    }

    public C7556l5(Type type, Type type2, Class cls, Type type3, long j9) throws SecurityException {
        this.f23390m = -1L;
        this.f23381d = type;
        this.f23382e = type2;
        this.f23380c = cls;
        this.f23379b = type3;
        this.f23387j = j9;
        if (type2 == null) {
            this.f23383f = true;
        } else {
            this.f23383f = !C7484c7.m24963l(C3745s0.m7908f(type2));
        }
        String strM7914l = C3745s0.m7914l(cls);
        String str = "\"@type\":\"" + cls.getName() + "\"";
        this.f23391n = str.toCharArray();
        this.f23392o = str.getBytes(StandardCharsets.UTF_8);
        boolean zEquals = "JO1".equals(strM7914l);
        this.f23388k = zEquals;
        this.f23385h = C3347i.m7268H(strM7914l);
        this.f23386i = C3753x.m7964a(strM7914l);
        if (!zEquals) {
            this.f23389l = null;
            return;
        }
        Field fieldM7820y = BeanUtils.m7820y(cls, "map");
        this.f23389l = fieldM7820y;
        if (fieldM7820y != null) {
            fieldM7820y.setAccessible(true);
            if (C3711b0.f7087h) {
                this.f23390m = C3749u0.m7959a(fieldM7820y);
            }
        }
    }

    /* renamed from: a */
    public static C7556l5 m25064a(Class cls) {
        return cls == JSONObject.class ? f23377r : cls == C3745s0.f7205a ? f23378s : new C7556l5(null, null, cls, cls, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7556l5 m25066e(Type type, Class cls) {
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
        return new C7556l5(type2, type3, cls, type, 0L);
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: C */
    public void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            return;
        }
        jSONWriter.mo6994g1();
        Map map = (Map) obj;
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        c cVarM7071e = c3313aM6983c0.m7071e();
        if (cVarM7071e != null) {
            cVarM7071e.k(jSONWriter, obj);
        }
        y yVarM7082p = c3313aM6983c0.m7082p();
        v vVarM7078l = c3313aM6983c0.m7078l();
        g0 g0VarM7084r = c3313aM6983c0.m7084r();
        x xVarM7081o = c3313aM6983c0.m7081o();
        a aVarM7070d = c3313aM6983c0.m7070d();
        boolean zM7091y = c3313aM6983c0.m7091y(JSONWriter.Feature.WriteNulls.mask);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null || zM7091y) {
                String string = entry.getKey().toString();
                if (yVarM7082p == null || yVarM7082p.j(jSONWriter, obj, string)) {
                    if (vVarM7078l != null) {
                        string = vVarM7078l.f(obj, string, value);
                    }
                    if (xVarM7081o == null || xVarM7081o.a(obj, string, value)) {
                        if (g0VarM7084r != null) {
                            value = g0VarM7084r.a(obj, string, value);
                        }
                        if (value != null) {
                            jSONWriter.mo6976Z1(string);
                            jSONWriter.mo7042v1();
                            jSONWriter.m7008l0(value.getClass()).mo6499c(jSONWriter, value, obj2, type, this.f23387j);
                        }
                    }
                }
            }
        }
        if (aVarM7070d != null) {
            aVarM7070d.k(jSONWriter, obj);
        }
        jSONWriter.mo6999i();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0157  */
    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        String string;
        Class<?> cls;
        InterfaceC7577o2 interfaceC7577o2M7008l0;
        boolean zM24964m;
        if (jSONWriter.mo7044w0()) {
            mo6503m(jSONWriter, obj, obj2, type, j9);
            return;
        }
        if (mo6491F(jSONWriter)) {
            mo6489C(jSONWriter, obj, obj2, type, j9);
            return;
        }
        boolean zM7047x0 = jSONWriter.m7047x0();
        jSONWriter.mo6994g1();
        if ((type == this.f23379b && jSONWriter.m6941C0(obj, this.f23380c, j9)) || jSONWriter.m6954I0(obj, type, j9)) {
            mo6492G(jSONWriter);
        }
        Map treeMap = (Map) obj;
        long jM6990f0 = j9 | jSONWriter.m6990f0();
        if ((JSONWriter.Feature.MapSortField.mask & jM6990f0) != 0 && !(treeMap instanceof SortedMap) && treeMap.getClass() != LinkedHashMap.class) {
            treeMap = new TreeMap(treeMap);
        }
        C7484c7 c7484c7M7083q = jSONWriter.m6983c0().m7083q();
        for (Map.Entry entry : treeMap.entrySet()) {
            long j10 = jM6990f0;
            Object value = entry.getValue();
            Object key = entry.getKey();
            if (value == null) {
                if ((JSONWriter.Feature.WriteNulls.mask & j10) != 0) {
                    if (key == null) {
                        jSONWriter.mo6976Z1("null");
                    } else if (key instanceof String) {
                        jSONWriter.mo6976Z1((String) key);
                    } else if ((JSONWriter.Feature.WriteNonStringKeyAsString.mask & j10) != 0) {
                        jSONWriter.mo6976Z1(key.toString());
                    } else if (key instanceof Integer) {
                        jSONWriter.m6972X1(((Integer) key).intValue());
                    } else if (key instanceof Long) {
                        jSONWriter.m6974Y1(((Long) key).longValue());
                    } else {
                        jSONWriter.mo6979a2(key);
                    }
                    jSONWriter.mo7042v1();
                    jSONWriter.mo6995g2();
                }
            } else if ((JSONWriter.Feature.NotWriteEmptyArray.mask & j10) == 0 || ((!(value instanceof Collection) || !((Collection) value).isEmpty()) && (!value.getClass().isArray() || Array.getLength(value) != 0))) {
                if (key == null) {
                    jSONWriter.mo6976Z1("null");
                } else {
                    if (key instanceof String) {
                        string = (String) key;
                        jSONWriter.mo6976Z1(string);
                    } else if ((JSONWriter.Feature.WriteNonStringKeyAsString.mask & j10) != 0) {
                        string = key.toString();
                        jSONWriter.mo6976Z1(string);
                    } else if (key instanceof Integer) {
                        jSONWriter.m6972X1(((Integer) key).intValue());
                    } else if (key instanceof Long) {
                        jSONWriter.m6974Y1(((Long) key).longValue());
                    } else {
                        jSONWriter.mo6979a2(key);
                    }
                    jSONWriter.mo7042v1();
                    cls = value.getClass();
                    if (cls != String.class) {
                        jSONWriter.mo7023p2((String) value);
                    } else if (cls == Integer.class) {
                        jSONWriter.mo6962O1(((Integer) value).intValue());
                    } else if (cls != Long.class) {
                        if (cls == Boolean.class) {
                            jSONWriter.mo7029r1(((Boolean) value).booleanValue());
                        } else if (cls != BigDecimal.class) {
                            if (cls == this.f23382e) {
                                if (this.f23384g != null) {
                                    interfaceC7577o2M7008l0 = this.f23384g;
                                } else {
                                    interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls);
                                    this.f23384g = interfaceC7577o2M7008l0;
                                }
                                zM24964m = C7484c7.m24964m(value.getClass());
                            } else {
                                if (cls == JSONObject.class) {
                                    interfaceC7577o2M7008l0 = f23377r;
                                } else if (cls == C3745s0.f7205a) {
                                    interfaceC7577o2M7008l0 = f23378s;
                                } else if (cls == JSONArray.class || cls == C3745s0.f7207c) {
                                    interfaceC7577o2M7008l0 = C7482c5.f23197i;
                                } else {
                                    interfaceC7577o2M7008l0 = jSONWriter.m7008l0(cls);
                                    zM24964m = C7484c7.m24964m(value.getClass());
                                }
                                zM24964m = false;
                            }
                            boolean z9 = (!zM7047x0 || string == null || zM24964m) ? false : true;
                            if (!z9) {
                                interfaceC7577o2M7008l0.mo6499c(jSONWriter, value, key, this.f23382e, this.f23387j);
                                if (z9) {
                                    jSONWriter.m6971X0(value);
                                }
                            } else if (value == obj) {
                                jSONWriter.mo7016n2("..");
                            } else {
                                String strM6978a1 = jSONWriter.m6978a1(string, value);
                                if (strM6978a1 != null) {
                                    jSONWriter.mo7016n2(strM6978a1);
                                    jSONWriter.m6971X0(value);
                                }
                            }
                        } else if ((c7484c7M7083q.f23224f & 8) == 0) {
                            jSONWriter.mo6942C1((BigDecimal) value);
                        } else {
                            jSONWriter.m7008l0(cls).mo6499c(jSONWriter, value, key, this.f23382e, this.f23387j);
                        }
                        jM6990f0 = j10;
                    } else if ((c7484c7M7083q.f23224f & 4) == 0) {
                        jSONWriter.mo6964Q1(((Long) value).longValue());
                    } else {
                        jSONWriter.m7008l0(cls).mo6499c(jSONWriter, value, string, Long.class, j10);
                    }
                }
                string = null;
                jSONWriter.mo7042v1();
                cls = value.getClass();
                if (cls != String.class) {
                }
            }
            jM6990f0 = j10;
        }
        jSONWriter.mo6999i();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        boolean z9;
        int i9;
        Class<?> cls;
        boolean z10;
        Type type2;
        C7484c7 c7484c7;
        int i10;
        boolean z11;
        InterfaceC7577o2 interfaceC7577o2M24972i;
        int i11;
        Type type3;
        String strM6975Z0;
        String strM6978a1;
        String strM6978a12;
        Object obj3;
        boolean z12;
        Object obj4;
        C7484c7 c7484c72;
        boolean z13;
        if ((type == this.f23379b && jSONWriter.m6941C0(obj, this.f23380c, j9)) || jSONWriter.m6954I0(obj, type, j9)) {
            Field field = this.f23389l;
            if (field != null) {
                long j10 = this.f23390m;
                if (j10 != -1) {
                    z13 = C3749u0.f7221a.getObject(obj, j10) instanceof LinkedHashMap;
                } else {
                    try {
                        z13 = field.get(obj) instanceof LinkedHashMap;
                    } catch (IllegalAccessException unused) {
                    }
                }
                if (z13) {
                    jSONWriter.mo7046w2(this.f23385h, this.f23386i);
                } else {
                    jSONWriter.mo7046w2(f23375p, f23376q);
                }
            } else {
                z13 = false;
                if (z13) {
                }
            }
        }
        Map map = (Map) obj;
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        jSONWriter.mo6994g1();
        Type type4 = this.f23382e;
        if (type != this.f23379b && (type instanceof ParameterizedType)) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                type4 = actualTypeArguments[1];
            }
        }
        Type type5 = type4;
        long jM7076j = c3313aM6983c0.m7076j();
        long j11 = 0;
        boolean z14 = ((JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask) & jM7076j) != 0;
        boolean z15 = (JSONWriter.Feature.FieldBased.mask & jM7076j) != 0;
        C7484c7 c7484c7M7083q = c3313aM6983c0.m7083q();
        InterfaceC3707u2 interfaceC3707u2Mo7014n0 = jSONWriter.mo7014n0();
        boolean z16 = (JSONWriter.Feature.ReferenceDetection.mask & jM7076j) != 0;
        Class<?> cls2 = null;
        InterfaceC7577o2 interfaceC7577o2 = null;
        int i12 = 0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            long j12 = j11;
            Object value = entry.getValue();
            if (value != null) {
                z9 = z15;
                C7484c7 c7484c73 = c7484c7M7083q;
                i9 = i12;
                cls = cls2;
                boolean z17 = key instanceof String;
                if (z17 || (JSONWriter.Feature.WriteClassName.mask & jM7076j) == j12) {
                    z10 = z17;
                    type2 = type5;
                    c7484c7 = c7484c73;
                    String string = z10 ? (String) key : key.toString();
                    if (interfaceC3707u2Mo7014n0 != null) {
                        jSONWriter.mo7036t2(string);
                        if (value instanceof String) {
                            jSONWriter.mo7036t2((String) value);
                        }
                        i10 = i9;
                        type3 = type2;
                        i11 = i10;
                    } else {
                        jSONWriter.mo7023p2(string);
                    }
                } else if (key == null) {
                    jSONWriter.mo6995g2();
                    z10 = z17;
                    type2 = type5;
                    c7484c7 = c7484c73;
                } else {
                    if (z16) {
                        jSONWriter.m6977a(JSONWriter.Feature.ReferenceDetection, false);
                    }
                    Class<?> cls3 = key.getClass();
                    z10 = z17;
                    type2 = type5;
                    c7484c7 = c7484c73;
                    c7484c73.m24972i(cls3, cls3, z9).mo6503m(jSONWriter, key, null, null, 0L);
                    if (z16) {
                        jSONWriter.m6977a(JSONWriter.Feature.ReferenceDetection, true);
                    }
                }
                Class<?> cls4 = value.getClass();
                if (cls4 == String.class) {
                    jSONWriter.mo7023p2((String) value);
                } else if (cls4 == Integer.class) {
                    jSONWriter.mo6962O1(((Integer) value).intValue());
                } else if (cls4 == Long.class) {
                    jSONWriter.mo6964Q1(((Long) value).longValue());
                } else {
                    boolean z18 = cls4 != this.f23382e ? !(!z16 || C7484c7.m24963l(cls4)) : z16 && this.f23383f;
                    if (!z18) {
                        i10 = i9;
                        z11 = false;
                    } else if (value == obj) {
                        jSONWriter.mo7016n2("..");
                    } else {
                        if (z10) {
                            strM6978a1 = jSONWriter.m6978a1((String) key, value);
                        } else if (C7484c7.m24964m(key.getClass())) {
                            strM6978a1 = jSONWriter.m6978a1(key.toString(), value);
                        } else if (map.size() == 1 || (map instanceof SortedMap) || (map instanceof LinkedHashMap)) {
                            i10 = i9;
                            strM6975Z0 = jSONWriter.m6975Z0(i10, value);
                            z11 = false;
                            if (strM6975Z0 != null) {
                                jSONWriter.mo7016n2(strM6975Z0);
                                jSONWriter.m6971X0(value);
                                type3 = type2;
                                i11 = i10;
                            }
                        } else {
                            jSONWriter.m6977a(JSONWriter.Feature.ReferenceDetection, false);
                            strM6975Z0 = null;
                            i10 = i9;
                            z18 = false;
                            z11 = true;
                            if (strM6975Z0 != null) {
                            }
                        }
                        strM6975Z0 = strM6978a1;
                        i10 = i9;
                        z11 = false;
                        if (strM6975Z0 != null) {
                        }
                    }
                    boolean z19 = z18;
                    if (cls4 == this.f23382e && this.f23384g != null) {
                        interfaceC7577o2M24972i = this.f23384g;
                    } else if (cls == cls4) {
                        i11 = i10;
                        interfaceC7577o2M24972i = interfaceC7577o2;
                        type3 = type2;
                        interfaceC7577o2M24972i.mo6503m(jSONWriter, value, key, type3, this.f23387j);
                        if (!z11) {
                            jSONWriter.m6977a(JSONWriter.Feature.ReferenceDetection, true);
                        } else if (z19) {
                            jSONWriter.m6971X0(value);
                        }
                    } else {
                        interfaceC7577o2M24972i = cls4 == JSONObject.class ? f23377r : cls4 == C3745s0.f7205a ? f23378s : (cls4 == JSONArray.class || cls4 == C3745s0.f7207c) ? C7482c5.f23197i : c7484c7.m24972i(cls4, cls4, z9);
                        if (interfaceC7577o2 == null) {
                            interfaceC7577o2 = interfaceC7577o2M24972i;
                            cls = cls4;
                        }
                        if (cls4 == this.f23382e) {
                            this.f23384g = interfaceC7577o2M24972i;
                        }
                    }
                    i11 = i10;
                    type3 = type2;
                    interfaceC7577o2M24972i.mo6503m(jSONWriter, value, key, type3, this.f23387j);
                    if (!z11) {
                    }
                }
                i10 = i9;
                type3 = type2;
                i11 = i10;
            } else if (z14) {
                if (key instanceof String) {
                    jSONWriter.mo7023p2((String) key);
                    z12 = z15;
                    c7484c72 = c7484c7M7083q;
                    i9 = i12;
                    cls = cls2;
                } else {
                    Class<?> cls5 = key.getClass();
                    boolean z20 = z16 && !C7484c7.m24963l(cls5);
                    if (z20) {
                        jSONWriter.m6975Z0(i12, entry);
                        strM6978a12 = jSONWriter.m6978a1("key", key);
                    } else {
                        strM6978a12 = null;
                    }
                    if (strM6978a12 != null) {
                        jSONWriter.mo7016n2(strM6978a12);
                        z12 = z15;
                        c7484c72 = c7484c7M7083q;
                        i9 = i12;
                        cls = cls2;
                        obj4 = entry;
                        obj3 = key;
                    } else {
                        InterfaceC7577o2 interfaceC7577o2M24972i2 = c7484c7M7083q.m24972i(cls5, cls5, z15);
                        C7484c7 c7484c74 = c7484c7M7083q;
                        obj3 = key;
                        z12 = z15;
                        cls = cls2;
                        obj4 = entry;
                        c7484c72 = c7484c74;
                        i9 = i12;
                        interfaceC7577o2M24972i2.mo6503m(jSONWriter, obj3, null, null, 0L);
                    }
                    if (z20) {
                        jSONWriter.m6971X0(obj4);
                        jSONWriter.m6971X0(obj3);
                    }
                }
                jSONWriter.mo6995g2();
                type2 = type5;
                z9 = z12;
                c7484c7 = c7484c72;
                i10 = i9;
                type3 = type2;
                i11 = i10;
            } else {
                cls = cls2;
                z9 = z15;
                i10 = i12;
                type2 = type5;
                c7484c7 = c7484c7M7083q;
                type3 = type2;
                i11 = i10;
            }
            j11 = j12;
            i12 = i11 + 1;
            z15 = z9;
            c7484c7M7083q = c7484c7;
            type5 = type3;
            cls2 = cls;
        }
        jSONWriter.mo6999i();
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: z */
    public void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        JSONWriter jSONWriter2;
        jSONWriter.mo6994g1();
        boolean zM6944D0 = jSONWriter.m6944D0();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jSONWriter.mo7023p2(str);
                Class<?> cls = value.getClass();
                if (cls == String.class) {
                    jSONWriter.mo7023p2((String) value);
                    jSONWriter2 = jSONWriter;
                } else {
                    jSONWriter2 = jSONWriter;
                    jSONWriter.m7008l0(cls).mo6503m(jSONWriter2, value, str, this.f23382e, this.f23387j);
                }
                jSONWriter = jSONWriter2;
            } else if (zM6944D0) {
                jSONWriter.mo7023p2(str);
                jSONWriter.mo6995g2();
            }
        }
        jSONWriter.mo6999i();
    }

    /* renamed from: d */
    public static C7556l5 m25065d(Type type) {
        return new C7556l5(C3745s0.m7908f(type), 0L);
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: G */
    public boolean mo6492G(JSONWriter jSONWriter) {
        if (jSONWriter.mo6937A0()) {
            jSONWriter.mo6982b2(this.f23392o);
            return true;
        }
        jSONWriter.mo6989e2(this.f23391n);
        return true;
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: H */
    public /* bridge */ /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        super.mo6493H(jSONWriter, obj, obj2, type, j9);
    }
}
