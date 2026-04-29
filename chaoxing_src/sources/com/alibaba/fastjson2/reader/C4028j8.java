package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4280y;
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
public final class C4028j8 implements InterfaceC4144u3 {

    /* renamed from: m */
    public static final Class f8247m;

    /* renamed from: n */
    public static final Class f8248n;

    /* renamed from: o */
    public static final Class f8249o;

    /* renamed from: p */
    public static final Class f8250p;

    /* renamed from: q */
    public static final Class f8251q;

    /* renamed from: r */
    public static final Class f8252r;

    /* renamed from: s */
    public static final Class f8253s;

    /* renamed from: t */
    public static final Class f8254t;

    /* renamed from: u */
    public static final Class f8255u;

    /* renamed from: v */
    public static final Class f8256v;

    /* renamed from: w */
    public static C4028j8 f8257w;

    /* renamed from: b */
    public final Type f8258b;

    /* renamed from: c */
    public final Class f8259c;

    /* renamed from: d */
    public final Class f8260d;

    /* renamed from: e */
    public final long f8261e;

    /* renamed from: f */
    public final Type f8262f;

    /* renamed from: g */
    public final Class f8263g;

    /* renamed from: h */
    public final String f8264h;

    /* renamed from: i */
    public final long f8265i;

    /* renamed from: j */
    public final Function f8266j;

    /* renamed from: k */
    public InterfaceC4144u3 f8267k;

    /* renamed from: l */
    public volatile boolean f8268l;

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        return null;
    }

    static {
        Set set = Collections.EMPTY_SET;
        f8247m = set.getClass();
        List list = Collections.EMPTY_LIST;
        f8248n = list.getClass();
        f8249o = Collections.singleton(0).getClass();
        f8250p = Collections.singletonList(0).getClass();
        f8251q = Arrays.asList(0).getClass();
        f8252r = Collections.unmodifiableCollection(list).getClass();
        f8253s = Collections.unmodifiableList(list).getClass();
        f8254t = Collections.unmodifiableSet(set).getClass();
        f8255u = Collections.unmodifiableSortedSet(Collections.emptySortedSet()).getClass();
        f8256v = Collections.unmodifiableNavigableSet(Collections.emptyNavigableSet()).getClass();
        f8257w = new C4028j8(ArrayList.class, ArrayList.class, ArrayList.class, Object.class, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC4144u3 m10871G(Type type, Class cls, long j11) {
        Type rawType;
        Class cls2;
        Function function;
        Class cls3;
        char c11 = 0;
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
            cls = C4271s0.m11190f(rawType);
        }
        Class cls4 = cls;
        Class cls5 = ArrayList.class;
        Function functionM11251c = null;
        if (cls4 == Iterable.class || cls4 == Collection.class || cls4 == List.class || cls4 == AbstractCollection.class || cls4 == AbstractList.class) {
            cls2 = cls5;
            function = functionM11251c;
        } else if (cls4 == Queue.class || cls4 == Deque.class || cls4 == AbstractSequentialList.class) {
            function = null;
            cls2 = LinkedList.class;
        } else {
            Class cls6 = HashSet.class;
            if (cls4 == Set.class || cls4 == AbstractSet.class) {
                function = functionM11251c;
                cls2 = cls6;
            } else {
                if (cls4 == EnumSet.class) {
                    functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.d8
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return EnumSet.copyOf((Collection) obj);
                        }
                    };
                } else {
                    cls6 = TreeSet.class;
                    if (cls4 != NavigableSet.class && cls4 != SortedSet.class) {
                        if (cls4 != f8249o) {
                            if (cls4 != f8250p) {
                                if (cls4 != f8251q) {
                                    if (cls4 != f8252r) {
                                        if (cls4 != f8253s) {
                                            if (cls4 != f8254t) {
                                                if (cls4 != f8255u) {
                                                    if (cls4 != f8256v) {
                                                        String typeName = cls4.getTypeName();
                                                        typeName.getClass();
                                                        switch (typeName.hashCode()) {
                                                            case -1986714303:
                                                                if (!typeName.equals("com.google.common.collect.ImmutableList")) {
                                                                    c11 = 65535;
                                                                    break;
                                                                }
                                                                break;
                                                            case 905750367:
                                                                if (typeName.equals("com.google.common.collect.ImmutableSet")) {
                                                                    c11 = 1;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1355827145:
                                                                if (typeName.equals("com.google.common.collect.Lists$TransformingRandomAccessList")) {
                                                                    c11 = 2;
                                                                    break;
                                                                }
                                                                break;
                                                            case 1405566283:
                                                                if (typeName.equals("com.google.common.collect.Lists.TransformingSequentialList")) {
                                                                    c11 = 3;
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                        switch (c11) {
                                                            case 0:
                                                                functionM11251c = C4280y.m11251c();
                                                                break;
                                                            case 1:
                                                                functionM11251c = C4280y.m11253e();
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
                                                        functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.t7
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj) {
                                                                return Collections.unmodifiableNavigableSet((NavigableSet) obj);
                                                            }
                                                        };
                                                    }
                                                } else {
                                                    functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.s7
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj) {
                                                            return Collections.unmodifiableSortedSet((SortedSet) obj);
                                                        }
                                                    };
                                                }
                                            } else {
                                                functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.r7
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj) {
                                                        return Collections.unmodifiableSet((Set) obj);
                                                    }
                                                };
                                                cls5 = LinkedHashSet.class;
                                            }
                                        } else {
                                            functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.i8
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj) {
                                                    return Collections.unmodifiableList((List) obj);
                                                }
                                            };
                                        }
                                    } else {
                                        functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.h8
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                return Collections.unmodifiableCollection((Collection) obj);
                                            }
                                        };
                                    }
                                } else {
                                    functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.g8
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj) {
                                            return Arrays.asList(((List) obj).toArray());
                                        }
                                    };
                                }
                            } else {
                                functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.f8
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        return Collections.singletonList(((List) obj).get(0));
                                    }
                                };
                            }
                        } else {
                            functionM11251c = new Function() { // from class: com.alibaba.fastjson2.reader.e8
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return Collections.singleton(((List) obj).get(0));
                                }
                            };
                        }
                        cls2 = cls5;
                        function = functionM11251c;
                    }
                }
                function = functionM11251c;
                cls2 = cls6;
            }
        }
        if (type != f8247m && type != (cls3 = f8248n) && type != cls3) {
            return (type3 == String.class && function == null) ? new C4083o8(cls4, cls2) : (type3 == Long.class && function == null) ? new C4039k8(cls4, cls2) : new C4028j8(type, cls4, cls2, type3, function);
        }
        Class cls7 = (Class) type;
        return new C4028j8(type, cls7, cls7, Object.class, null);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        JSONException jSONException;
        Class cls = this.f8260d;
        if (cls == ArrayList.class) {
            return C4237b0.f8807a == 8 ? new ArrayList(10) : new ArrayList();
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
        if (cls == f8248n) {
            return Collections.EMPTY_LIST;
        }
        if (cls == f8247m) {
            return Collections.EMPTY_SET;
        }
        if (cls != null) {
            if (this.f8268l) {
                jSONException = null;
            } else {
                try {
                    return this.f8260d.newInstance();
                } catch (IllegalAccessException | InstantiationException unused) {
                    this.f8268l = true;
                    jSONException = new JSONException("create list error, type " + this.f8260d);
                }
            }
            if (this.f8268l && List.class.isAssignableFrom(this.f8260d.getSuperclass())) {
                try {
                    return this.f8260d.getSuperclass().newInstance();
                } catch (IllegalAccessException | InstantiationException unused2) {
                    this.f8268l = true;
                    jSONException = new JSONException("create list error, type " + this.f8260d);
                }
            }
            if (jSONException != null) {
                throw jSONException;
            }
        }
        return new ArrayList();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Collection treeSet;
        JSONArray jSONArray;
        Object objMo9751K;
        ArrayList arrayList;
        Object objMo9751K2;
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8259c, 0L, j11);
        long j12 = j11;
        Function c4181x7 = this.f8266j;
        Class clsMo9759f = this.f8260d;
        if (interfaceC4144u3Mo10122l0 != null) {
            clsMo9759f = interfaceC4144u3Mo10122l0.mo9759f();
            if (clsMo9759f == f8252r) {
                c4181x7 = new C4148u7();
            } else if (clsMo9759f == f8253s) {
                c4181x7 = new C4159v7();
            } else if (clsMo9759f == f8254t) {
                c4181x7 = new C4170w7();
                clsMo9759f = LinkedHashSet.class;
            } else {
                if (clsMo9759f == f8255u) {
                    c4181x7 = new C4181x7();
                } else if (clsMo9759f == f8256v) {
                    c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.y7
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Collections.unmodifiableNavigableSet((NavigableSet) obj2);
                        }
                    };
                } else if (clsMo9759f == f8249o) {
                    c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.z7
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Collections.singleton(((Collection) obj2).iterator().next());
                        }
                    };
                } else if (clsMo9759f == f8250p) {
                    c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.a8
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Collections.singletonList(((List) obj2).get(0));
                        }
                    };
                }
                clsMo9759f = TreeSet.class;
            }
            clsMo9759f = ArrayList.class;
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 > 0 && this.f8267k == null) {
            this.f8267k = jSONReader.m10153t0().m10186l(this.f8262f);
        }
        if (clsMo9759f == f8251q) {
            Object[] objArr = new Object[iMo10141p3];
            List listAsList = Arrays.asList(objArr);
            for (int i11 = 0; i11 < iMo10141p3; i11++) {
                if (jSONReader.mo10079Y0()) {
                    String strMo10098d3 = jSONReader.mo10098d3();
                    if ("..".equals(strMo10098d3)) {
                        objMo9751K2 = listAsList;
                    } else {
                        jSONReader.m10089b(listAsList, i11, JSONPath.m9923B(strMo10098d3));
                        objMo9751K2 = null;
                    }
                } else {
                    objMo9751K2 = this.f8267k.mo9751K(jSONReader, this.f8262f, Integer.valueOf(i11), j12);
                }
                objArr[i11] = objMo9751K2;
            }
            return listAsList;
        }
        if (clsMo9759f == ArrayList.class) {
            if (iMo10141p3 > 0) {
                treeSet = arrayList;
                arrayList = new ArrayList(iMo10141p3);
            } else {
                treeSet = arrayList;
                arrayList = new ArrayList();
            }
        } else if (clsMo9759f == JSONArray.class) {
            if (iMo10141p3 > 0) {
                treeSet = jSONArray;
                jSONArray = new JSONArray(iMo10141p3);
            } else {
                treeSet = jSONArray;
                jSONArray = new JSONArray();
            }
        } else if (clsMo9759f == HashSet.class) {
            treeSet = new HashSet();
        } else if (clsMo9759f == LinkedHashSet.class) {
            treeSet = new LinkedHashSet();
        } else if (clsMo9759f == TreeSet.class) {
            treeSet = new TreeSet();
        } else if (clsMo9759f == f8247m) {
            treeSet = Collections.EMPTY_SET;
        } else if (clsMo9759f == f8248n) {
            treeSet = Collections.EMPTY_LIST;
        } else if (clsMo9759f == f8250p) {
            ArrayList arrayList2 = new ArrayList();
            c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.b8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.singletonList(((Collection) obj2).iterator().next());
                }
            };
            treeSet = arrayList2;
        } else if (clsMo9759f == f8253s) {
            ArrayList arrayList3 = new ArrayList();
            c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.c8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.unmodifiableList((List) obj2);
                }
            };
            treeSet = arrayList3;
        } else if (clsMo9759f == null || clsMo9759f == this.f8258b) {
            treeSet = (Collection) mo9750I(jSONReader.m10153t0().m10184j() | j12);
        } else {
            try {
                treeSet = (Collection) clsMo9759f.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException(jSONReader.mo10047K0("create instance error " + clsMo9759f), e11);
            }
        }
        for (int i12 = 0; i12 < iMo10141p3; i12++) {
            if (jSONReader.mo10079Y0()) {
                String strMo10098d32 = jSONReader.mo10098d3();
                if ("..".equals(strMo10098d32)) {
                    objMo9751K = treeSet;
                } else {
                    jSONReader.m10089b(treeSet, i12, JSONPath.m9923B(strMo10098d32));
                    if (treeSet instanceof List) {
                        objMo9751K = null;
                    }
                }
            } else {
                long j13 = j12;
                InterfaceC4144u3 interfaceC4144u3Mo10122l02 = jSONReader.mo10122l0(this.f8263g, this.f8265i, j13);
                j12 = j13;
                objMo9751K = interfaceC4144u3Mo10122l02 != null ? interfaceC4144u3Mo10122l02.mo9751K(jSONReader, this.f8262f, Integer.valueOf(i12), j12) : this.f8267k.mo9751K(jSONReader, this.f8262f, Integer.valueOf(i12), j12);
            }
            treeSet.add(objMo9751K);
        }
        return c4181x7 != null ? c4181x7.apply(treeSet) : treeSet;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return this.f8259c;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public Function mo9761i() {
        return this.f8266j;
    }

    public C4028j8(Type type, Class cls, Class cls2, Type type2, Function function) {
        String strM11196l;
        long jM11246a;
        this.f8258b = type;
        this.f8259c = cls;
        this.f8260d = cls2;
        this.f8261e = C4279x.m11246a(C4271s0.m11196l(cls2));
        this.f8262f = type2;
        Class<?> clsM11190f = C4271s0.m11190f(type2);
        this.f8263g = clsM11190f;
        this.f8266j = function;
        if (clsM11190f != null) {
            strM11196l = C4271s0.m11196l(clsM11190f);
        } else {
            strM11196l = null;
        }
        this.f8264h = strM11196l;
        if (strM11196l != null) {
            jM11246a = C4279x.m11246a(strM11196l);
        } else {
            jM11246a = 0;
        }
        this.f8265i = jM11246a;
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
        Collection hashSet;
        Object objMo9758e;
        InterfaceC4144u3 interfaceC4144u3;
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        if (this.f8267k == null) {
            this.f8267k = c3837bM10153t0.m10186l(this.f8262f);
        }
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10150s1()) {
            hashSet = new HashSet();
        } else {
            hashSet = (Collection) mo9750I(j11 | c3837bM10153t0.m10184j());
        }
        if (jSONReader.m10126m0() == '\"') {
            String strMo10101e3 = jSONReader.mo10101e3();
            if (this.f8263g == String.class) {
                jSONReader.mo10119k1(',');
                hashSet.add(strMo10101e3);
                return hashSet;
            }
            if (strMo10101e3.isEmpty()) {
                jSONReader.mo10119k1(',');
                return null;
            }
            Function functionM10678s = c3837bM10153t0.m10191q().m10678s(String.class, this.f8262f);
            if (functionM10678s != null) {
                Object objApply = functionM10678s.apply(strMo10101e3);
                jSONReader.mo10119k1(',');
                hashSet.add(objApply);
                return hashSet;
            }
            throw new JSONException(jSONReader.m10045J0());
        }
        int i11 = 0;
        if (!jSONReader.mo10119k1('[')) {
            if (this.f8263g != Object.class && (interfaceC4144u3 = this.f8267k) != null) {
                hashSet.add(interfaceC4144u3.mo9758e(jSONReader, this.f8262f, 0, 0L));
                Function function = this.f8266j;
                if (function != null) {
                    return (Collection) function.apply(hashSet);
                }
                return hashSet;
            }
            throw new JSONException(jSONReader.m10045J0());
        }
        while (!jSONReader.mo10119k1(']')) {
            if (this.f8262f == String.class) {
                objMo9758e = jSONReader.mo10101e3();
            } else if (this.f8267k != null) {
                if (jSONReader.mo10079Y0()) {
                    String strMo10098d3 = jSONReader.mo10098d3();
                    if ("..".equals(strMo10098d3)) {
                        objMo9758e = this;
                    } else {
                        jSONReader.m10089b(hashSet, i11, JSONPath.m9923B(strMo10098d3));
                        i11++;
                    }
                } else {
                    objMo9758e = this.f8267k.mo9758e(jSONReader, this.f8262f, Integer.valueOf(i11), 0L);
                }
            } else {
                throw new JSONException(jSONReader.mo10047K0("TODO : " + this.f8262f));
            }
            hashSet.add(objMo9758e);
            jSONReader.mo10119k1(',');
            i11++;
        }
        jSONReader.mo10119k1(',');
        Function function2 = this.f8266j;
        if (function2 != null) {
            return function2.apply(hashSet);
        }
        return hashSet;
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
    public Object mo9764p(Collection collection) {
        if (collection.size() == 0) {
            List list = Collections.EMPTY_LIST;
            Function function = this.f8266j;
            if (function != null) {
                return function.apply(list);
            }
            return list;
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        Collection collection2 = (Collection) mo9750I(0L);
        for (Object objMo9764p : collection) {
            Class<?> cls = objMo9764p.getClass();
            Type type = this.f8262f;
            if (cls != type) {
                Function functionM10678s = objectReaderProviderM10613q.m10678s(cls, type);
                if (functionM10678s != null) {
                    objMo9764p = functionM10678s.apply(objMo9764p);
                } else if (objMo9764p instanceof Map) {
                    Map map = (Map) objMo9764p;
                    if (this.f8267k == null) {
                        this.f8267k = objectReaderProviderM10613q.m10675p(this.f8262f);
                    }
                    objMo9764p = this.f8267k.mo9767s(map, 0L);
                } else if (objMo9764p instanceof Collection) {
                    if (this.f8267k == null) {
                        this.f8267k = objectReaderProviderM10613q.m10675p(this.f8262f);
                    }
                    objMo9764p = this.f8267k.mo9764p((Collection) objMo9764p);
                } else if (!this.f8263g.isInstance(objMo9764p)) {
                    throw new JSONException("can not convert from " + cls + " to " + this.f8262f);
                }
            }
            collection2.add(objMo9764p);
        }
        Function function2 = this.f8266j;
        if (function2 != null) {
            return function2.apply(collection2);
        }
        return collection2;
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
    /* renamed from: s */
    public /* synthetic */ Object mo9767s(Map map, long j11) {
        return C4001h3.m10837f(this, map, j11);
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
