package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3754y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.j8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3502j8 implements InterfaceC3618u3 {

    /* renamed from: m */
    public static final Class f6520m;

    /* renamed from: n */
    public static final Class f6521n;

    /* renamed from: o */
    public static final Class f6522o;

    /* renamed from: p */
    public static final Class f6523p;

    /* renamed from: q */
    public static final Class f6524q;

    /* renamed from: r */
    public static final Class f6525r;

    /* renamed from: s */
    public static final Class f6526s;

    /* renamed from: t */
    public static final Class f6527t;

    /* renamed from: u */
    public static final Class f6528u;

    /* renamed from: v */
    public static final Class f6529v;

    /* renamed from: w */
    public static C3502j8 f6530w;

    /* renamed from: b */
    public final Type f6531b;

    /* renamed from: c */
    public final Class f6532c;

    /* renamed from: d */
    public final Class f6533d;

    /* renamed from: e */
    public final long f6534e;

    /* renamed from: f */
    public final Type f6535f;

    /* renamed from: g */
    public final Class f6536g;

    /* renamed from: h */
    public final String f6537h;

    /* renamed from: i */
    public final long f6538i;

    /* renamed from: j */
    public final Function f6539j;

    /* renamed from: k */
    public InterfaceC3618u3 f6540k;

    /* renamed from: l */
    public volatile boolean f6541l;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        return null;
    }

    static {
        Set set = Collections.EMPTY_SET;
        f6520m = set.getClass();
        List list = Collections.EMPTY_LIST;
        f6521n = list.getClass();
        f6522o = Collections.singleton(0).getClass();
        f6523p = Collections.singletonList(0).getClass();
        f6524q = Arrays.asList(0).getClass();
        f6525r = Collections.unmodifiableCollection(list).getClass();
        f6526s = Collections.unmodifiableList(list).getClass();
        f6527t = Collections.unmodifiableSet(set).getClass();
        f6528u = Collections.unmodifiableSortedSet(Collections.emptySortedSet()).getClass();
        f6529v = Collections.unmodifiableNavigableSet(Collections.emptyNavigableSet()).getClass();
        f6530w = new C3502j8(ArrayList.class, ArrayList.class, ArrayList.class, Object.class, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC3618u3 m7589G(Type type, Class cls, long j9) {
        Type rawType;
        Class cls2;
        Function function;
        Class cls3;
        char c10 = 0;
        Type type2 = Object.class;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                type2 = actualTypeArguments[0];
            }
        } else {
            rawType = type;
        }
        Type type3 = type2;
        if (cls == null) {
            cls = C3745s0.m7908f(rawType);
        }
        Class cls4 = cls;
        Class cls5 = ArrayList.class;
        Function functionM7969c = null;
        if (cls4 == Iterable.class || cls4 == Collection.class || cls4 == List.class || cls4 == AbstractCollection.class || cls4 == AbstractList.class) {
            cls2 = cls5;
            function = functionM7969c;
        } else if (cls4 == Queue.class || cls4 == Deque.class || cls4 == AbstractSequentialList.class) {
            function = null;
            cls2 = LinkedList.class;
        } else {
            Class cls6 = HashSet.class;
            if (cls4 == Set.class || cls4 == AbstractSet.class) {
                function = functionM7969c;
                cls2 = cls6;
            } else {
                if (cls4 == EnumSet.class) {
                    functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.d8
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return EnumSet.copyOf((Collection) obj);
                        }
                    };
                } else {
                    cls6 = TreeSet.class;
                    if (cls4 != NavigableSet.class && cls4 != SortedSet.class) {
                        if (cls4 != f6522o) {
                            if (cls4 != f6523p) {
                                if (cls4 != f6524q) {
                                    if (cls4 != f6525r) {
                                        if (cls4 != f6526s) {
                                            if (cls4 != f6527t) {
                                                if (cls4 != f6528u) {
                                                    if (cls4 != f6529v) {
                                                        String typeName = cls4.getTypeName();
                                                        typeName.getClass();
                                                        switch (typeName.hashCode()) {
                                                            case -1986714303:
                                                                if (!typeName.equals("com.google.common.collect.ImmutableList")) {
                                                                    c10 = 65535;
                                                                    break;
                                                                }
                                                                break;
                                                            case 905750367:
                                                                if (typeName.equals("com.google.common.collect.ImmutableSet")) {
                                                                    c10 = 1;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1355827145:
                                                                if (typeName.equals("com.google.common.collect.Lists$TransformingRandomAccessList")) {
                                                                    c10 = 2;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1405566283:
                                                                if (typeName.equals("com.google.common.collect.Lists.TransformingSequentialList")) {
                                                                    c10 = 3;
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                        switch (c10) {
                                                            case 0:
                                                                functionM7969c = C3754y.m7969c();
                                                                break;
                                                            case 1:
                                                                functionM7969c = C3754y.m7971e();
                                                                break;
                                                            case 2:
                                                                break;
                                                            case 3:
                                                                break;
                                                            default:
                                                                function = null;
                                                                cls2 = cls4;
                                                                break;
                                                        }
                                                    } else {
                                                        functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.t7
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return Collections.unmodifiableNavigableSet((NavigableSet) obj);
                                                            }
                                                        };
                                                    }
                                                } else {
                                                    functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.s7
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj) {
                                                            return Collections.unmodifiableSortedSet((SortedSet) obj);
                                                        }
                                                    };
                                                }
                                            } else {
                                                functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.r7
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj) {
                                                        return Collections.unmodifiableSet((Set) obj);
                                                    }
                                                };
                                                cls5 = LinkedHashSet.class;
                                            }
                                        } else {
                                            functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.i8
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj) {
                                                    return Collections.unmodifiableList((List) obj);
                                                }
                                            };
                                        }
                                    } else {
                                        functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.h8
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                return Collections.unmodifiableCollection((Collection) obj);
                                            }
                                        };
                                    }
                                } else {
                                    functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.g8
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            return Arrays.asList(((List) obj).toArray());
                                        }
                                    };
                                }
                            } else {
                                functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.f8
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return Collections.singletonList(((List) obj).get(0));
                                    }
                                };
                            }
                        } else {
                            functionM7969c = new Function() { // from class: com.alibaba.fastjson2.reader.e8
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return Collections.singleton(((List) obj).get(0));
                                }
                            };
                        }
                        cls2 = cls5;
                        function = functionM7969c;
                    }
                }
                function = functionM7969c;
                cls2 = cls6;
            }
        }
        if (type != f6520m && type != (cls3 = f6521n) && type != cls3) {
            return (type3 == String.class && function == null) ? new C3557o8(cls4, cls2) : (type3 == Long.class && function == null) ? new C3513k8(cls4, cls2) : new C3502j8(type, cls4, cls2, type3, function);
        }
        Class cls7 = (Class) type;
        return new C3502j8(type, cls7, cls7, Object.class, null);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        JSONException jSONException;
        Class cls = this.f6533d;
        if (cls == ArrayList.class) {
            return C3711b0.f7080a == 8 ? new ArrayList(10) : new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        if (cls == HashSet.class) {
            return new HashSet();
        }
        if (cls == LinkedHashSet.class) {
            return new LinkedHashSet();
        }
        if (cls == TreeSet.class) {
            return new TreeSet();
        }
        if (cls == f6521n) {
            return Collections.EMPTY_LIST;
        }
        if (cls == f6520m) {
            return Collections.EMPTY_SET;
        }
        if (cls != null) {
            if (this.f6541l) {
                jSONException = null;
            } else {
                try {
                    return this.f6533d.newInstance();
                } catch (IllegalAccessException | InstantiationException unused) {
                    this.f6541l = true;
                    jSONException = new JSONException("create list error, type " + this.f6533d);
                }
            }
            if (this.f6541l && List.class.isAssignableFrom(this.f6533d.getSuperclass())) {
                try {
                    return this.f6533d.getSuperclass().newInstance();
                } catch (IllegalAccessException | InstantiationException unused2) {
                    this.f6541l = true;
                    jSONException = new JSONException("create list error, type " + this.f6533d);
                }
            }
            if (jSONException != null) {
                throw jSONException;
            }
        }
        return new ArrayList();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Collection treeSet;
        JSONArray jSONArray;
        Object objMo6463K;
        ArrayList arrayList;
        Object objMo6463K2;
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6532c, 0L, j9);
        long j10 = j9;
        Function c3655x7 = this.f6539j;
        Class clsMo6471f = this.f6533d;
        if (interfaceC3618u3Mo6840l0 != null) {
            clsMo6471f = interfaceC3618u3Mo6840l0.mo6471f();
            if (clsMo6471f == f6525r) {
                c3655x7 = new C3622u7();
            } else if (clsMo6471f == f6526s) {
                c3655x7 = new C3633v7();
            } else if (clsMo6471f == f6527t) {
                c3655x7 = new C3644w7();
                clsMo6471f = LinkedHashSet.class;
            } else {
                if (clsMo6471f == f6528u) {
                    c3655x7 = new C3655x7();
                } else if (clsMo6471f == f6529v) {
                    c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.y7
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Collections.unmodifiableNavigableSet((NavigableSet) obj2);
                        }
                    };
                } else if (clsMo6471f == f6522o) {
                    c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.z7
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Collections.singleton(((Collection) obj2).iterator().next());
                        }
                    };
                } else if (clsMo6471f == f6523p) {
                    c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.a8
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Collections.singletonList(((List) obj2).get(0));
                        }
                    };
                }
                clsMo6471f = TreeSet.class;
            }
            clsMo6471f = ArrayList.class;
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 > 0 && this.f6540k == null) {
            this.f6540k = jSONReader.m6871t0().m6904l(this.f6535f);
        }
        if (clsMo6471f == f6524q) {
            Object[] objArr = new Object[iMo6859p3];
            List listAsList = Arrays.asList(objArr);
            for (int i9 = 0; i9 < iMo6859p3; i9++) {
                if (jSONReader.mo6797Y0()) {
                    String strMo6816d3 = jSONReader.mo6816d3();
                    if ("..".equals(strMo6816d3)) {
                        objMo6463K2 = listAsList;
                    } else {
                        jSONReader.m6807b(listAsList, i9, JSONPath.m6641B(strMo6816d3));
                        objMo6463K2 = null;
                    }
                } else {
                    objMo6463K2 = this.f6540k.mo6463K(jSONReader, this.f6535f, Integer.valueOf(i9), j10);
                }
                objArr[i9] = objMo6463K2;
            }
            return listAsList;
        }
        if (clsMo6471f == ArrayList.class) {
            if (iMo6859p3 > 0) {
                treeSet = arrayList;
                arrayList = new ArrayList(iMo6859p3);
            } else {
                treeSet = arrayList;
                arrayList = new ArrayList();
            }
        } else if (clsMo6471f == JSONArray.class) {
            if (iMo6859p3 > 0) {
                treeSet = jSONArray;
                jSONArray = new JSONArray(iMo6859p3);
            } else {
                treeSet = jSONArray;
                jSONArray = new JSONArray();
            }
        } else if (clsMo6471f == HashSet.class) {
            treeSet = new HashSet();
        } else if (clsMo6471f == LinkedHashSet.class) {
            treeSet = new LinkedHashSet();
        } else if (clsMo6471f == TreeSet.class) {
            treeSet = new TreeSet();
        } else if (clsMo6471f == f6520m) {
            treeSet = Collections.EMPTY_SET;
        } else if (clsMo6471f == f6521n) {
            treeSet = Collections.EMPTY_LIST;
        } else if (clsMo6471f == f6523p) {
            ArrayList arrayList2 = new ArrayList();
            c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.b8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.singletonList(((Collection) obj2).iterator().next());
                }
            };
            treeSet = arrayList2;
        } else if (clsMo6471f == f6526s) {
            ArrayList arrayList3 = new ArrayList();
            c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.c8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.unmodifiableList((List) obj2);
                }
            };
            treeSet = arrayList3;
        } else if (clsMo6471f == null || clsMo6471f == this.f6531b) {
            treeSet = (Collection) mo6462I(jSONReader.m6871t0().m6902j() | j10);
        } else {
            try {
                treeSet = (Collection) clsMo6471f.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException(jSONReader.mo6765K0("create instance error " + clsMo6471f), e10);
            }
        }
        for (int i10 = 0; i10 < iMo6859p3; i10++) {
            if (jSONReader.mo6797Y0()) {
                String strMo6816d32 = jSONReader.mo6816d3();
                if ("..".equals(strMo6816d32)) {
                    objMo6463K = treeSet;
                } else {
                    jSONReader.m6807b(treeSet, i10, JSONPath.m6641B(strMo6816d32));
                    if (treeSet instanceof List) {
                        objMo6463K = null;
                    }
                }
            } else {
                long j11 = j10;
                InterfaceC3618u3 interfaceC3618u3Mo6840l02 = jSONReader.mo6840l0(this.f6536g, this.f6538i, j11);
                j10 = j11;
                objMo6463K = interfaceC3618u3Mo6840l02 != null ? interfaceC3618u3Mo6840l02.mo6463K(jSONReader, this.f6535f, Integer.valueOf(i10), j10) : this.f6540k.mo6463K(jSONReader, this.f6535f, Integer.valueOf(i10), j10);
            }
            treeSet.add(objMo6463K);
        }
        return c3655x7 != null ? c3655x7.apply(treeSet) : treeSet;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return this.f6532c;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public Function mo6473i() {
        return this.f6539j;
    }

    public C3502j8(Type type, Class cls, Class cls2, Type type2, Function function) {
        String strM7914l;
        long jM7964a;
        this.f6531b = type;
        this.f6532c = cls;
        this.f6533d = cls2;
        this.f6534e = C3753x.m7964a(C3745s0.m7914l(cls2));
        this.f6535f = type2;
        Class<?> clsM7908f = C3745s0.m7908f(type2);
        this.f6536g = clsM7908f;
        this.f6539j = function;
        if (clsM7908f != null) {
            strM7914l = C3745s0.m7914l(clsM7908f);
        } else {
            strM7914l = null;
        }
        this.f6537h = strM7914l;
        if (strM7914l != null) {
            jM7964a = C3753x.m7964a(strM7914l);
        } else {
            jM7964a = 0;
        }
        this.f6538i = jM7964a;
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
        Collection hashSet;
        Object objMo6470e;
        InterfaceC3618u3 interfaceC3618u3;
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        if (this.f6540k == null) {
            this.f6540k = c3311bM6871t0.m6904l(this.f6535f);
        }
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6868s1()) {
            hashSet = new HashSet();
        } else {
            hashSet = (Collection) mo6462I(j9 | c3311bM6871t0.m6902j());
        }
        if (jSONReader.m6844m0() == '\"') {
            String strMo6819e3 = jSONReader.mo6819e3();
            if (this.f6536g == String.class) {
                jSONReader.mo6837k1(',');
                hashSet.add(strMo6819e3);
                return hashSet;
            }
            if (strMo6819e3.isEmpty()) {
                jSONReader.mo6837k1(',');
                return null;
            }
            Function functionM7396s = c3311bM6871t0.m6909q().m7396s(String.class, this.f6535f);
            if (functionM7396s != null) {
                Object objApply = functionM7396s.apply(strMo6819e3);
                jSONReader.mo6837k1(',');
                hashSet.add(objApply);
                return hashSet;
            }
            throw new JSONException(jSONReader.m6763J0());
        }
        int i9 = 0;
        if (!jSONReader.mo6837k1('[')) {
            if (this.f6536g != Object.class && (interfaceC3618u3 = this.f6540k) != null) {
                hashSet.add(interfaceC3618u3.mo6470e(jSONReader, this.f6535f, 0, 0L));
                Function function = this.f6539j;
                if (function != null) {
                    return (Collection) function.apply(hashSet);
                }
                return hashSet;
            }
            throw new JSONException(jSONReader.m6763J0());
        }
        while (!jSONReader.mo6837k1(']')) {
            if (this.f6535f == String.class) {
                objMo6470e = jSONReader.mo6819e3();
            } else if (this.f6540k != null) {
                if (jSONReader.mo6797Y0()) {
                    String strMo6816d3 = jSONReader.mo6816d3();
                    if ("..".equals(strMo6816d3)) {
                        objMo6470e = this;
                    } else {
                        jSONReader.m6807b(hashSet, i9, JSONPath.m6641B(strMo6816d3));
                        i9++;
                    }
                } else {
                    objMo6470e = this.f6540k.mo6470e(jSONReader, this.f6535f, Integer.valueOf(i9), 0L);
                }
            } else {
                throw new JSONException(jSONReader.mo6765K0("TODO : " + this.f6535f));
            }
            hashSet.add(objMo6470e);
            jSONReader.mo6837k1(',');
            i9++;
        }
        jSONReader.mo6837k1(',');
        Function function2 = this.f6539j;
        if (function2 != null) {
            return function2.apply(hashSet);
        }
        return hashSet;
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
    public Object mo6476p(Collection collection) {
        if (collection.size() == 0) {
            List list = Collections.EMPTY_LIST;
            Function function = this.f6539j;
            if (function != null) {
                return function.apply(list);
            }
            return list;
        }
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        Collection collection2 = (Collection) mo6462I(0L);
        for (Object objMo6476p : collection) {
            Class<?> cls = objMo6476p.getClass();
            Type type = this.f6535f;
            if (cls != type) {
                Function functionM7396s = objectReaderProviderM7331q.m7396s(cls, type);
                if (functionM7396s != null) {
                    objMo6476p = functionM7396s.apply(objMo6476p);
                } else if (objMo6476p instanceof Map) {
                    Map map = (Map) objMo6476p;
                    if (this.f6540k == null) {
                        this.f6540k = objectReaderProviderM7331q.m7393p(this.f6535f);
                    }
                    objMo6476p = this.f6540k.mo6479s(map, 0L);
                } else if (objMo6476p instanceof Collection) {
                    if (this.f6540k == null) {
                        this.f6540k = objectReaderProviderM7331q.m7393p(this.f6535f);
                    }
                    objMo6476p = this.f6540k.mo6476p((Collection) objMo6476p);
                } else if (!this.f6536g.isInstance(objMo6476p)) {
                    throw new JSONException("can not convert from " + cls + " to " + this.f6535f);
                }
            }
            collection2.add(objMo6476p);
        }
        Function function2 = this.f6539j;
        if (function2 != null) {
            return function2.apply(collection2);
        }
        return collection2;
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
    /* renamed from: s */
    public /* synthetic */ Object mo6479s(Map map, long j9) {
        return C3475h3.m7555f(this, map, j9);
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
