package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3727j0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3749u0;
import com.alibaba.fastjson2.util.C3754y;
import com.alibaba.fastjson2.util.JSONObject1O;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.Function;
import java.util.function.Supplier;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.b9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3409b9 implements InterfaceC3618u3 {

    /* renamed from: h */
    public static Function f6270h;

    /* renamed from: i */
    public static final Class f6271i = Collections.singletonMap(1, 1).getClass();

    /* renamed from: j */
    public static final Class f6272j;

    /* renamed from: k */
    public static final Class f6273k;

    /* renamed from: l */
    public static final Class f6274l;

    /* renamed from: m */
    public static final Class f6275m;

    /* renamed from: n */
    public static final Class f6276n;

    /* renamed from: o */
    public static final Class f6277o;

    /* renamed from: p */
    public static C3409b9 f6278p;

    /* renamed from: q */
    public static C3409b9 f6279q;

    /* renamed from: b */
    public final Type f6280b;

    /* renamed from: c */
    public final Class f6281c;

    /* renamed from: d */
    public final Class f6282d;

    /* renamed from: e */
    public final long f6283e;

    /* renamed from: f */
    public final Function f6284f;

    /* renamed from: g */
    public volatile boolean f6285g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.reader.b9$a */
    public static class a implements Function {

        /* renamed from: a */
        public final Class f6286a;

        /* renamed from: b */
        public final Field f6287b;

        /* renamed from: c */
        public final long f6288c;

        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (obj == null) {
                obj = new HashMap();
            }
            try {
                Unsafe unsafe = C3749u0.f7221a;
                Object objAllocateInstance = unsafe.allocateInstance(this.f6286a);
                unsafe.putObject(objAllocateInstance, this.f6288c, (Map) obj);
                return objAllocateInstance;
            } catch (InstantiationException e10) {
                throw new JSONException("create " + this.f6286a.getName() + " error", e10);
            }
        }

        public a(Class cls) throws NoSuchFieldException {
            this.f6286a = cls;
            try {
                Field declaredField = cls.getDeclaredField("map");
                this.f6287b = declaredField;
                this.f6288c = C3749u0.f7221a.objectFieldOffset(declaredField);
            } catch (NoSuchFieldException e10) {
                throw new JSONException("field map not found", e10);
            }
        }
    }

    static {
        Map map = Collections.EMPTY_MAP;
        f6272j = map.getClass();
        f6273k = Collections.emptySortedMap().getClass();
        f6274l = Collections.emptyNavigableMap().getClass();
        f6275m = Collections.unmodifiableMap(map).getClass();
        f6276n = Collections.unmodifiableSortedMap(Collections.emptySortedMap()).getClass();
        f6277o = a1.i.a(Collections.emptyNavigableMap()).getClass();
        f6278p = new C3409b9(null, HashMap.class, HashMap.class, 0L, null);
        f6279q = new C3409b9(null, JSONObject.class, JSONObject.class, 0L, null);
    }

    /* renamed from: j */
    public static /* synthetic */ Object m7418j(Constructor constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            throw new JSONException("create JSONObject1 error");
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        return null;
    }

    /* renamed from: l */
    public static Function m7419l(Class cls) throws NoSuchMethodException, SecurityException {
        if (!C3711b0.f7087h) {
            try {
                final Constructor constructor = cls.getConstructor(Map.class);
                return new Function() { // from class: com.alibaba.fastjson2.reader.a9
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return C3409b9.m7418j(constructor, obj);
                    }
                };
            } catch (NoSuchMethodException unused) {
                throw new JSONException("create JSONObject1 error");
            }
        }
        Function function = f6270h;
        if (function != null) {
            return function;
        }
        a aVar = new a(cls);
        f6270h = aVar;
        return aVar;
    }

    /* renamed from: o */
    public static InterfaceC3618u3 m7420o(Type type, Class cls, long j9) throws NoSuchMethodException, SecurityException {
        Class cls2;
        Function functionM7972f;
        Class cls3;
        Function function;
        Function functionM7972f2 = null;
        if (cls != Map.class && cls != AbstractMap.class && cls != f6271i) {
            if (cls != f6275m) {
                if (cls != SortedMap.class && cls != f6276n && cls != f6277o) {
                    if (cls != ConcurrentMap.class) {
                        if (cls != ConcurrentNavigableMap.class) {
                            String typeName = cls.getTypeName();
                            typeName.getClass();
                            switch (typeName) {
                                case "com.google.common.collect.SingletonImmutableBiMap":
                                    functionM7972f2 = C3754y.m7972f();
                                    cls2 = HashMap.class;
                                    break;
                                case "com.google.common.collect.ImmutableMap":
                                case "com.google.common.collect.RegularImmutableMap":
                                    functionM7972f2 = C3754y.m7970d();
                                    cls2 = HashMap.class;
                                    break;
                                default:
                                    cls2 = cls;
                                    break;
                            }
                        } else {
                            cls2 = ConcurrentSkipListMap.class;
                        }
                    } else {
                        cls2 = ConcurrentHashMap.class;
                    }
                } else {
                    cls2 = TreeMap.class;
                }
            } else {
                cls2 = LinkedHashMap.class;
            }
        } else {
            cls2 = HashMap.class;
        }
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 2 && !"org.springframework.util.LinkedMultiValueMap".equals(cls2.getName())) {
                Type type2 = actualTypeArguments[0];
                Type type3 = actualTypeArguments[1];
                return (type2 == String.class && type3 == String.class && functionM7972f2 == null) ? new C3433d9(cls, cls2, j9) : new C3445e9(cls, cls2, type2, type3, 0L, functionM7972f2);
            }
        }
        Class cls4 = cls2;
        Function function2 = functionM7972f2;
        if (type == null && j9 == 0) {
            if (cls == HashMap.class && cls4 == HashMap.class) {
                return f6278p;
            }
            if (cls == JSONObject.class && cls4 == JSONObject.class) {
                return f6279q;
            }
        }
        String name = cls4.getName();
        if (name.equals("com.google.common.collect.SingletonImmutableBiMap")) {
            functionM7972f = C3754y.m7972f();
        } else if (name.equals("com.alibaba.fastjson.JSONObject")) {
            functionM7972f = m7419l(cls4);
        } else if (name.equals("com.google.common.collect.ArrayListMultimap")) {
            functionM7972f = C3754y.m7968b(cls4);
        } else {
            if (!name.equals("com.google.common.collect.RegularImmutableMap")) {
                if (cls4 == JSONObject1O.class) {
                    functionM7972f = m7419l(C3745s0.m7916n("com.alibaba.fastjson.JSONObject"));
                    cls3 = LinkedHashMap.class;
                } else {
                    if (cls == f6275m) {
                        functionM7972f = new Function() { // from class: com.alibaba.fastjson2.reader.v8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Collections.unmodifiableMap((Map) obj);
                            }
                        };
                    } else if (cls == f6276n) {
                        functionM7972f = new Function() { // from class: com.alibaba.fastjson2.reader.w8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Collections.unmodifiableSortedMap((SortedMap) obj);
                            }
                        };
                    } else if (cls == f6277o) {
                        functionM7972f = new Function() { // from class: com.alibaba.fastjson2.reader.x8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return a1.i.a((NavigableMap) obj);
                            }
                        };
                    } else {
                        if (cls != f6271i) {
                            cls3 = cls4;
                            function = function2;
                            return new C3409b9(type, cls, cls3, j9, function);
                        }
                        functionM7972f = new Function() { // from class: com.alibaba.fastjson2.reader.y8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return C3409b9.m7417h((Map) obj);
                            }
                        };
                    }
                    cls3 = cls4;
                }
                function = functionM7972f;
                return new C3409b9(type, cls, cls3, j9, function);
            }
            functionM7972f = C3754y.m7970d();
        }
        cls3 = HashMap.class;
        function = functionM7972f;
        return new C3409b9(type, cls, cls3, j9, function);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        Class cls = this.f6282d;
        if (cls == HashMap.class) {
            return new HashMap();
        }
        if (cls == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (cls == JSONObject.class) {
            return new JSONObject();
        }
        if (cls == f6272j) {
            return Collections.EMPTY_MAP;
        }
        if (cls == f6273k) {
            return Collections.emptySortedMap();
        }
        if (cls == f6274l) {
            return Collections.emptyNavigableMap();
        }
        if (C3711b0.f7087h) {
            String name = cls.getName();
            if (name.equals("java.util.ImmutableCollections$Map1")) {
                return new HashMap();
            }
            if (name.equals("java.util.ImmutableCollections$MapN")) {
                return new LinkedHashMap();
            }
            if (name.equals("com.ali.com.google.common.collect.EmptyImmutableBiMap")) {
                return new Supplier() { // from class: com.alibaba.fastjson2.reader.z8
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.f6961a.m7421m();
                    }
                }.get();
            }
        }
        try {
            return this.f6282d.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create map error : " + this.f6282d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00dd A[EDGE_INSN: B:99:0x00dd->B:44:0x00dd BREAK  A[LOOP:0: B:42:0x00d5->B:93:0x01b0], SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        JSONException jSONException;
        Map map;
        Map map2;
        Map jSONObject;
        int i9;
        byte bMo6755F0;
        Object objMo6801Z1;
        Object obj2;
        Object obj3;
        Object objMo6802Z2;
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6281c, 0L, this.f6283e | j9);
        if (interfaceC3618u3Mo6840l0 != null && interfaceC3618u3Mo6840l0 != this) {
            return interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
        }
        jSONReader.mo6834j1(InterfaceC3351j.a.f6112k);
        Supplier<Map> supplierM6908p = jSONReader.m6871t0().m6908p();
        if (this.f6281c != null || supplierM6908p == null) {
            Class cls = this.f6282d;
            if (cls == HashMap.class) {
                jSONObject = new HashMap();
            } else if (cls == LinkedHashMap.class) {
                jSONObject = new LinkedHashMap();
            } else if (cls == JSONObject.class) {
                jSONObject = new JSONObject();
            } else {
                if (cls != f6272j) {
                    if (this.f6285g) {
                        jSONException = null;
                        map = null;
                    } else {
                        try {
                            map = (Map) this.f6282d.newInstance();
                            jSONException = null;
                        } catch (IllegalAccessException | InstantiationException unused) {
                            this.f6285g = true;
                            jSONException = new JSONException(jSONReader.mo6765K0("create map error " + this.f6282d));
                            map = null;
                        }
                    }
                    if (this.f6285g && Map.class.isAssignableFrom(this.f6282d.getSuperclass())) {
                        try {
                            map = (Map) this.f6282d.getSuperclass().newInstance();
                            jSONException = null;
                        } catch (IllegalAccessException | InstantiationException unused2) {
                            if (jSONException == null) {
                                jSONException = new JSONException(jSONReader.mo6765K0("create map error " + this.f6282d));
                            }
                        }
                    }
                    if (jSONException != null) {
                        throw jSONException;
                    }
                    map2 = map;
                    i9 = 0;
                    while (true) {
                        bMo6755F0 = jSONReader.mo6755F0();
                        if (bMo6755F0 != -91) {
                            break;
                        }
                        if (bMo6755F0 >= 73 && bMo6755F0 <= Byte.MAX_VALUE) {
                            objMo6801Z1 = jSONReader.mo6850n2();
                        } else if (jSONReader.mo6834j1(InterfaceC3351j.a.f6098d)) {
                            String strMo6819e3 = jSONReader.mo6819e3();
                            C3727j0 c3727j0 = new C3727j0(i9);
                            jSONReader.m6823g(map2, c3727j0, JSONPath.m6641B(strMo6819e3));
                            obj2 = c3727j0;
                            if (jSONReader.mo6797Y0()) {
                                byte bMo6755F02 = jSONReader.mo6755F0();
                                if (bMo6755F02 >= 73 && bMo6755F02 <= 125) {
                                    objMo6802Z2 = jSONReader.mo6819e3();
                                    obj3 = obj2;
                                } else if (bMo6755F02 == -110) {
                                    Object obj4 = obj2;
                                    obj3 = obj4;
                                    objMo6802Z2 = jSONReader.mo6840l0(Object.class, 0L, this.f6283e | j9).mo6463K(jSONReader, null, obj4, j9);
                                } else {
                                    obj3 = obj2;
                                    if (bMo6755F02 == -79) {
                                        objMo6802Z2 = Boolean.TRUE;
                                        jSONReader.mo6824g1();
                                    } else if (bMo6755F02 == -80) {
                                        objMo6802Z2 = Boolean.FALSE;
                                        jSONReader.mo6824g1();
                                    } else if (bMo6755F02 == -109) {
                                        String strMo6816d3 = jSONReader.mo6816d3();
                                        if ("..".equals(strMo6816d3)) {
                                            objMo6802Z2 = map2;
                                        } else {
                                            jSONReader.m6823g(map2, obj3, JSONPath.m6641B(strMo6816d3));
                                            objMo6802Z2 = null;
                                        }
                                    } else {
                                        objMo6802Z2 = bMo6755F02 == -90 ? jSONReader.mo6802Z2() : (bMo6755F02 < -108 || bMo6755F02 > -92) ? jSONReader.mo6801Z1() : jSONReader.mo6805a2();
                                    }
                                }
                                map2.put(obj3, objMo6802Z2);
                            } else {
                                String strMo6816d32 = jSONReader.mo6816d3();
                                if ("..".equals(strMo6816d32)) {
                                    map2.put(obj2, map2);
                                } else {
                                    jSONReader.m6823g(map2, obj2, JSONPath.m6641B(strMo6816d32));
                                    map2.put(obj2, null);
                                }
                            }
                            i9++;
                        } else {
                            objMo6801Z1 = jSONReader.mo6801Z1();
                        }
                        obj2 = objMo6801Z1;
                        if (jSONReader.mo6797Y0()) {
                        }
                        i9++;
                    }
                    jSONReader.mo6824g1();
                    Function function = this.f6284f;
                    return function == null ? function.apply(map2) : map2;
                }
                jSONObject = Collections.EMPTY_MAP;
            }
        } else {
            jSONObject = (Map) supplierM6908p.get();
        }
        map2 = jSONObject;
        i9 = 0;
        while (true) {
            bMo6755F0 = jSONReader.mo6755F0();
            if (bMo6755F0 != -91) {
            }
            i9++;
        }
        jSONReader.mo6824g1();
        Function function2 = this.f6284f;
        if (function2 == null) {
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return this.f6281c;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public Function mo6473i() {
        return this.f6284f;
    }

    /* renamed from: m */
    public final /* synthetic */ Object m7421m() {
        try {
            return C3749u0.f7221a.allocateInstance(this.f6282d);
        } catch (InstantiationException unused) {
            throw new JSONException("create map error : " + this.f6282d);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public Object mo6479s(Map map, long j9) {
        if (this.f6281c.isInstance(map)) {
            return map;
        }
        if (this.f6281c == JSONObject.class) {
            return new JSONObject(map);
        }
        Map map2 = (Map) mo6462I(j9);
        map2.putAll(map);
        Function function = this.f6284f;
        return function != null ? function.apply(map2) : map2;
    }

    public C3409b9(Type type, Class cls, Class cls2, long j9, Function function) {
        this.f6280b = type;
        this.f6281c = cls;
        this.f6282d = cls2;
        this.f6283e = j9;
        this.f6284f = function;
    }

    /* renamed from: h */
    public static /* synthetic */ Map m7417h(Map map) {
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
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
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Map map;
        Class cls;
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, j9);
        }
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        Supplier<Map> supplierM6908p = jSONReader.m6871t0().m6908p();
        if (supplierM6908p != null && ((cls = this.f6281c) == null || cls == JSONObject.class || "com.alibaba.fastjson.JSONObject".equals(cls.getName()))) {
            map = (Map) supplierM6908p.get();
        } else {
            map = (Map) mo6462I(c3311bM6871t0.m6902j() | j9);
        }
        jSONReader.m6795X1(map, j9);
        jSONReader.mo6837k1(',');
        Function function = this.f6284f;
        if (function != null) {
            return function.apply(map);
        }
        return map;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: g */
    public /* synthetic */ Object mo6472g(Map map, JSONReader.Feature... featureArr) {
        return C3475h3.m7556g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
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
}
