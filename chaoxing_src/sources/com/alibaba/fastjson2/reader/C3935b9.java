package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4253j0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4275u0;
import com.alibaba.fastjson2.util.C4280y;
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
public final class C3935b9 implements InterfaceC4144u3 {

    /* renamed from: h */
    public static Function f7997h;

    /* renamed from: i */
    public static final Class f7998i = Collections.singletonMap(1, 1).getClass();

    /* renamed from: j */
    public static final Class f7999j;

    /* renamed from: k */
    public static final Class f8000k;

    /* renamed from: l */
    public static final Class f8001l;

    /* renamed from: m */
    public static final Class f8002m;

    /* renamed from: n */
    public static final Class f8003n;

    /* renamed from: o */
    public static final Class f8004o;

    /* renamed from: p */
    public static C3935b9 f8005p;

    /* renamed from: q */
    public static C3935b9 f8006q;

    /* renamed from: b */
    public final Type f8007b;

    /* renamed from: c */
    public final Class f8008c;

    /* renamed from: d */
    public final Class f8009d;

    /* renamed from: e */
    public final long f8010e;

    /* renamed from: f */
    public final Function f8011f;

    /* renamed from: g */
    public volatile boolean f8012g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.reader.b9$a */
    public static class a implements Function {

        /* renamed from: a */
        public final Class f8013a;

        /* renamed from: b */
        public final Field f8014b;

        /* renamed from: c */
        public final long f8015c;

        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (obj == null) {
                obj = new HashMap();
            }
            try {
                Unsafe unsafe = C4275u0.f8948a;
                Object objAllocateInstance = unsafe.allocateInstance(this.f8013a);
                unsafe.putObject(objAllocateInstance, this.f8015c, (Map) obj);
                return objAllocateInstance;
            } catch (InstantiationException e11) {
                throw new JSONException("create " + this.f8013a.getName() + " error", e11);
            }
        }

        public a(Class cls) throws NoSuchFieldException {
            this.f8013a = cls;
            try {
                Field declaredField = cls.getDeclaredField("map");
                this.f8014b = declaredField;
                this.f8015c = C4275u0.f8948a.objectFieldOffset(declaredField);
            } catch (NoSuchFieldException e11) {
                throw new JSONException("field map not found", e11);
            }
        }
    }

    static {
        Map map = Collections.EMPTY_MAP;
        f7999j = map.getClass();
        f8000k = Collections.emptySortedMap().getClass();
        f8001l = Collections.emptyNavigableMap().getClass();
        f8002m = Collections.unmodifiableMap(map).getClass();
        f8003n = Collections.unmodifiableSortedMap(Collections.emptySortedMap()).getClass();
        f8004o = Collections.unmodifiableNavigableMap(Collections.emptyNavigableMap()).getClass();
        f8005p = new C3935b9(null, HashMap.class, HashMap.class, 0L, null);
        f8006q = new C3935b9(null, JSONObject.class, JSONObject.class, 0L, null);
    }

    /* renamed from: j */
    public static /* synthetic */ Object m10700j(Constructor constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            throw new JSONException("create JSONObject1 error");
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        return null;
    }

    /* renamed from: l */
    public static Function m10701l(Class cls) throws NoSuchMethodException, SecurityException {
        if (!C4237b0.f8814h) {
            try {
                final Constructor constructor = cls.getConstructor(Map.class);
                return new Function() { // from class: com.alibaba.fastjson2.reader.a9
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return C3935b9.m10700j(constructor, obj);
                    }
                };
            } catch (NoSuchMethodException unused) {
                throw new JSONException("create JSONObject1 error");
            }
        }
        Function function = f7997h;
        if (function != null) {
            return function;
        }
        a aVar = new a(cls);
        f7997h = aVar;
        return aVar;
    }

    /* renamed from: o */
    public static InterfaceC4144u3 m10702o(Type type, Class cls, long j11) throws NoSuchMethodException, SecurityException {
        Class cls2;
        Function functionM11254f;
        Class cls3;
        Function function;
        Function functionM11254f2 = null;
        if (cls != Map.class && cls != AbstractMap.class && cls != f7998i) {
            if (cls != f8002m) {
                if (cls != SortedMap.class && cls != f8003n && cls != f8004o) {
                    if (cls != ConcurrentMap.class) {
                        if (cls != ConcurrentNavigableMap.class) {
                            String typeName = cls.getTypeName();
                            typeName.getClass();
                            switch (typeName) {
                                case "com.google.common.collect.SingletonImmutableBiMap":
                                    functionM11254f2 = C4280y.m11254f();
                                    cls2 = HashMap.class;
                                    break;
                                case "com.google.common.collect.ImmutableMap":
                                case "com.google.common.collect.RegularImmutableMap":
                                    functionM11254f2 = C4280y.m11252d();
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
                return (type2 == String.class && type3 == String.class && functionM11254f2 == null) ? new C3959d9(cls, cls2, j11) : new C3971e9(cls, cls2, type2, type3, 0L, functionM11254f2);
            }
        }
        Class cls4 = cls2;
        Function function2 = functionM11254f2;
        if (type == null && j11 == 0) {
            if (cls == HashMap.class && cls4 == HashMap.class) {
                return f8005p;
            }
            if (cls == JSONObject.class && cls4 == JSONObject.class) {
                return f8006q;
            }
        }
        String name = cls4.getName();
        if (name.equals("com.google.common.collect.SingletonImmutableBiMap")) {
            functionM11254f = C4280y.m11254f();
        } else if (name.equals("com.alibaba.fastjson.JSONObject")) {
            functionM11254f = m10701l(cls4);
        } else if (name.equals("com.google.common.collect.ArrayListMultimap")) {
            functionM11254f = C4280y.m11250b(cls4);
        } else {
            if (!name.equals("com.google.common.collect.RegularImmutableMap")) {
                if (cls4 == JSONObject1O.class) {
                    functionM11254f = m10701l(C4271s0.m11198n("com.alibaba.fastjson.JSONObject"));
                    cls3 = LinkedHashMap.class;
                } else {
                    if (cls == f8002m) {
                        functionM11254f = new Function() { // from class: com.alibaba.fastjson2.reader.v8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Collections.unmodifiableMap((Map) obj);
                            }
                        };
                    } else if (cls == f8003n) {
                        functionM11254f = new Function() { // from class: com.alibaba.fastjson2.reader.w8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Collections.unmodifiableSortedMap((SortedMap) obj);
                            }
                        };
                    } else if (cls == f8004o) {
                        functionM11254f = new Function() { // from class: com.alibaba.fastjson2.reader.x8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Collections.unmodifiableNavigableMap((NavigableMap) obj);
                            }
                        };
                    } else {
                        if (cls != f7998i) {
                            cls3 = cls4;
                            function = function2;
                            return new C3935b9(type, cls, cls3, j11, function);
                        }
                        functionM11254f = new Function() { // from class: com.alibaba.fastjson2.reader.y8
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return C3935b9.m10699h((Map) obj);
                            }
                        };
                    }
                    cls3 = cls4;
                }
                function = functionM11254f;
                return new C3935b9(type, cls, cls3, j11, function);
            }
            functionM11254f = C4280y.m11252d();
        }
        cls3 = HashMap.class;
        function = functionM11254f;
        return new C3935b9(type, cls, cls3, j11, function);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        Class cls = this.f8009d;
        if (cls == HashMap.class) {
            return new HashMap();
        }
        if (cls == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (cls == JSONObject.class) {
            return new JSONObject();
        }
        if (cls == f7999j) {
            return Collections.EMPTY_MAP;
        }
        if (cls == f8000k) {
            return Collections.emptySortedMap();
        }
        if (cls == f8001l) {
            return Collections.emptyNavigableMap();
        }
        if (C4237b0.f8814h) {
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
                        return this.f8688a.m10703m();
                    }
                }.get();
            }
        }
        try {
            return this.f8009d.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create map error : " + this.f8009d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00dd A[EDGE_INSN: B:99:0x00dd->B:44:0x00dd BREAK  A[LOOP:0: B:42:0x00d5->B:93:0x01b0], SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        JSONException jSONException;
        Map map;
        Map map2;
        Map jSONObject;
        int i11;
        byte bMo10037F0;
        Object objMo10083Z1;
        Object obj2;
        Object obj3;
        Object objMo10084Z2;
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8008c, 0L, this.f8010e | j11);
        if (interfaceC4144u3Mo10122l0 != null && interfaceC4144u3Mo10122l0 != this) {
            return interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
        }
        jSONReader.mo10116j1(InterfaceC3877j.a.f7839k);
        Supplier<Map> supplierM10190p = jSONReader.m10153t0().m10190p();
        if (this.f8008c != null || supplierM10190p == null) {
            Class cls = this.f8009d;
            if (cls == HashMap.class) {
                jSONObject = new HashMap();
            } else if (cls == LinkedHashMap.class) {
                jSONObject = new LinkedHashMap();
            } else if (cls == JSONObject.class) {
                jSONObject = new JSONObject();
            } else {
                if (cls != f7999j) {
                    if (this.f8012g) {
                        jSONException = null;
                        map = null;
                    } else {
                        try {
                            map = (Map) this.f8009d.newInstance();
                            jSONException = null;
                        } catch (IllegalAccessException | InstantiationException unused) {
                            this.f8012g = true;
                            jSONException = new JSONException(jSONReader.mo10047K0("create map error " + this.f8009d));
                            map = null;
                        }
                    }
                    if (this.f8012g && Map.class.isAssignableFrom(this.f8009d.getSuperclass())) {
                        try {
                            map = (Map) this.f8009d.getSuperclass().newInstance();
                            jSONException = null;
                        } catch (IllegalAccessException | InstantiationException unused2) {
                            if (jSONException == null) {
                                jSONException = new JSONException(jSONReader.mo10047K0("create map error " + this.f8009d));
                            }
                        }
                    }
                    if (jSONException != null) {
                        throw jSONException;
                    }
                    map2 = map;
                    i11 = 0;
                    while (true) {
                        bMo10037F0 = jSONReader.mo10037F0();
                        if (bMo10037F0 != -91) {
                            break;
                        }
                        if (bMo10037F0 >= 73 && bMo10037F0 <= Byte.MAX_VALUE) {
                            objMo10083Z1 = jSONReader.mo10132n2();
                        } else if (jSONReader.mo10116j1(InterfaceC3877j.a.f7825d)) {
                            String strMo10101e3 = jSONReader.mo10101e3();
                            C4253j0 c4253j0 = new C4253j0(i11);
                            jSONReader.m10105g(map2, c4253j0, JSONPath.m9923B(strMo10101e3));
                            obj2 = c4253j0;
                            if (jSONReader.mo10079Y0()) {
                                byte bMo10037F02 = jSONReader.mo10037F0();
                                if (bMo10037F02 >= 73 && bMo10037F02 <= 125) {
                                    objMo10084Z2 = jSONReader.mo10101e3();
                                    obj3 = obj2;
                                } else if (bMo10037F02 == -110) {
                                    Object obj4 = obj2;
                                    obj3 = obj4;
                                    objMo10084Z2 = jSONReader.mo10122l0(Object.class, 0L, this.f8010e | j11).mo9751K(jSONReader, null, obj4, j11);
                                } else {
                                    obj3 = obj2;
                                    if (bMo10037F02 == -79) {
                                        objMo10084Z2 = Boolean.TRUE;
                                        jSONReader.mo10106g1();
                                    } else if (bMo10037F02 == -80) {
                                        objMo10084Z2 = Boolean.FALSE;
                                        jSONReader.mo10106g1();
                                    } else if (bMo10037F02 == -109) {
                                        String strMo10098d3 = jSONReader.mo10098d3();
                                        if ("..".equals(strMo10098d3)) {
                                            objMo10084Z2 = map2;
                                        } else {
                                            jSONReader.m10105g(map2, obj3, JSONPath.m9923B(strMo10098d3));
                                            objMo10084Z2 = null;
                                        }
                                    } else {
                                        objMo10084Z2 = bMo10037F02 == -90 ? jSONReader.mo10084Z2() : (bMo10037F02 < -108 || bMo10037F02 > -92) ? jSONReader.mo10083Z1() : jSONReader.mo10087a2();
                                    }
                                }
                                map2.put(obj3, objMo10084Z2);
                            } else {
                                String strMo10098d32 = jSONReader.mo10098d3();
                                if ("..".equals(strMo10098d32)) {
                                    map2.put(obj2, map2);
                                } else {
                                    jSONReader.m10105g(map2, obj2, JSONPath.m9923B(strMo10098d32));
                                    map2.put(obj2, null);
                                }
                            }
                            i11++;
                        } else {
                            objMo10083Z1 = jSONReader.mo10083Z1();
                        }
                        obj2 = objMo10083Z1;
                        if (jSONReader.mo10079Y0()) {
                        }
                        i11++;
                    }
                    jSONReader.mo10106g1();
                    Function function = this.f8011f;
                    return function == null ? function.apply(map2) : map2;
                }
                jSONObject = Collections.EMPTY_MAP;
            }
        } else {
            jSONObject = (Map) supplierM10190p.get();
        }
        map2 = jSONObject;
        i11 = 0;
        while (true) {
            bMo10037F0 = jSONReader.mo10037F0();
            if (bMo10037F0 != -91) {
            }
            i11++;
        }
        jSONReader.mo10106g1();
        Function function2 = this.f8011f;
        if (function2 == null) {
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return this.f8008c;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public Function mo9761i() {
        return this.f8011f;
    }

    /* renamed from: m */
    public final /* synthetic */ Object m10703m() {
        try {
            return C4275u0.f8948a.allocateInstance(this.f8009d);
        } catch (InstantiationException unused) {
            throw new JSONException("create map error : " + this.f8009d);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public Object mo9767s(Map map, long j11) {
        if (this.f8008c.isInstance(map)) {
            return map;
        }
        if (this.f8008c == JSONObject.class) {
            return new JSONObject(map);
        }
        Map map2 = (Map) mo9750I(j11);
        map2.putAll(map);
        Function function = this.f8011f;
        return function != null ? function.apply(map2) : map2;
    }

    public C3935b9(Type type, Class cls, Class cls2, long j11, Function function) {
        this.f8007b = type;
        this.f8008c = cls;
        this.f8009d = cls2;
        this.f8010e = j11;
        this.f8011f = function;
    }

    /* renamed from: h */
    public static /* synthetic */ Map m10699h(Map map) {
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: A */
    public /* synthetic */ long mo9748A() {
        return C4001h3.m10847p(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: D */
    public /* synthetic */ Object mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10849r(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: L */
    public /* synthetic */ Object mo9752L() {
        return C4001h3.m10834c(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: O */
    public /* synthetic */ Object mo9753O(JSONReader jSONReader) {
        return C4001h3.m10851t(this, jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: P */
    public /* synthetic */ Object mo9754P(JSONReader jSONReader, long j11) {
        return C4001h3.m10852u(this, jSONReader, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: Q */
    public /* synthetic */ String mo9755Q() {
        return C4001h3.m10846o(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: S */
    public /* synthetic */ Object mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10848q(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: b */
    public /* synthetic */ long mo9757b() {
        return C4001h3.m10841j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Map map;
        Class cls;
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, j11);
        }
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        Supplier<Map> supplierM10190p = jSONReader.m10153t0().m10190p();
        if (supplierM10190p != null && ((cls = this.f8008c) == null || cls == JSONObject.class || "com.alibaba.fastjson.JSONObject".equals(cls.getName()))) {
            map = (Map) supplierM10190p.get();
        } else {
            map = (Map) mo9750I(c3837bM10153t0.m10184j() | j11);
        }
        jSONReader.m10077X1(map, j11);
        jSONReader.mo10119k1(',');
        Function function = this.f8011f;
        if (function != null) {
            return function.apply(map);
        }
        return map;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: g */
    public /* synthetic */ Object mo9760g(Map map, JSONReader.Feature... featureArr) {
        return C4001h3.m10838g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public /* synthetic */ Object mo9764p(Collection collection) {
        return C4001h3.m10836e(this, collection);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: q */
    public /* synthetic */ Object mo9765q(Map map) {
        return C4001h3.m10839h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11) {
        return C4001h3.m10833b(this, objectReaderProvider, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: u */
    public /* synthetic */ AbstractC4030k mo9768u(String str) {
        return C4001h3.m10843l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: v */
    public /* synthetic */ boolean mo9769v(Object obj, String str, long j11, long j12) {
        return C4001h3.m10854w(this, obj, str, j11, j12);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC4144u3 mo9770w(JSONReader.C3837b c3837b, long j11) {
        return C4001h3.m10832a(this, c3837b, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: x */
    public /* synthetic */ boolean mo9771x(Object obj, String str, long j11, int i11) {
        return C4001h3.m10853v(this, obj, str, j11, i11);
    }
}
