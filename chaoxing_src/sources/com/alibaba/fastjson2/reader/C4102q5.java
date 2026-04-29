package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import p1035w1.C41018p2;
import p501d1.C32358g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4102q5<T> extends C4155v3<T> {

    /* renamed from: B */
    public static final long f8477B = C4279x.m11246a(C41018p2.f149107x);

    /* renamed from: C */
    public static final long f8478C = C4279x.m11246a("message");

    /* renamed from: D */
    public static final long f8479D = C4279x.m11246a("detailMessage");

    /* renamed from: E */
    public static final long f8480E = C4279x.m11246a("localizedMessage");

    /* renamed from: F */
    public static final long f8481F = C4279x.m11246a("cause");

    /* renamed from: G */
    public static final long f8482G = C4279x.m11246a("stackTrace");

    /* renamed from: H */
    public static final long f8483H = C4279x.m11246a("suppressedExceptions");

    /* renamed from: A */
    public final List<String[]> f8484A;

    /* renamed from: u */
    public AbstractC4030k f8485u;

    /* renamed from: v */
    public final List<Constructor> f8486v;

    /* renamed from: w */
    public final Constructor f8487w;

    /* renamed from: x */
    public final Constructor f8488x;

    /* renamed from: y */
    public final Constructor f8489y;

    /* renamed from: z */
    public final Constructor f8490z;

    public C4102q5(Class<T> cls) {
        this(cls, Arrays.asList(BeanUtils.m11101x(cls)), C3972ea.m10786d("stackTrace", StackTraceElement[].class, new BiConsumer() { // from class: com.alibaba.fastjson2.reader.o5
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((Throwable) obj).setStackTrace((StackTraceElement[]) obj2);
            }
        }));
    }

    /* renamed from: C */
    public final Throwable m10963C(String str, Throwable th2) {
        try {
            Constructor constructor = this.f8489y;
            if (constructor != null && th2 != null && str != null) {
                return (Throwable) constructor.newInstance(str, th2);
            }
            Constructor constructor2 = this.f8488x;
            if (constructor2 != null && str != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            Constructor constructor3 = this.f8490z;
            if (constructor3 != null && th2 != null) {
                return (Throwable) constructor3.newInstance(th2);
            }
            if (constructor != null && (th2 != null || str != null)) {
                return (Throwable) constructor.newInstance(str, th2);
            }
            Constructor constructor4 = this.f8487w;
            if (constructor4 != null) {
                return (Throwable) constructor4.newInstance(null);
            }
            if (constructor != null) {
                return (Throwable) constructor.newInstance(str, th2);
            }
            if (constructor2 != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            if (constructor3 != null) {
                return (Throwable) constructor3.newInstance(th2);
            }
            return null;
        } catch (Throwable th3) {
            throw new JSONException("create Exception error, class " + this.f8053b.getName() + ", " + th3.getMessage(), th3);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        String strMo10101e3 = null;
        if (!jSONReader.mo10146r1() && jSONReader.mo10110h1()) {
            return null;
        }
        Throwable th2 = null;
        HashMap map = null;
        HashMap map2 = null;
        StackTraceElement[] stackTraceElementArr = null;
        String strMo10098d3 = null;
        int i11 = 0;
        while (!jSONReader.mo10143q1()) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (i11 == 0 && jMo10136o2 == f8477B && jSONReader.m10086a1(j11)) {
                long jMo10108g3 = jSONReader.mo10108g3();
                JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                InterfaceC4144u3 interfaceC4144u3Mo9770w = mo9770w(c3837bM10153t0, jMo10108g3);
                if (interfaceC4144u3Mo9770w == null) {
                    String strMo10033D0 = jSONReader.mo10033D0();
                    InterfaceC4144u3 interfaceC4144u3M10189o = c3837bM10153t0.m10189o(strMo10033D0, this.f8053b, j11);
                    if (interfaceC4144u3M10189o == null) {
                        throw new JSONException(jSONReader.mo10047K0("No suitable ObjectReader found for" + strMo10033D0));
                    }
                    interfaceC4144u3Mo9770w = interfaceC4144u3M10189o;
                }
                if (interfaceC4144u3Mo9770w != this) {
                    return (T) interfaceC4144u3Mo9770w.mo9753O(jSONReader);
                }
            } else if (jMo10136o2 == f8478C || jMo10136o2 == f8479D) {
                strMo10101e3 = jSONReader.mo10101e3();
            } else if (jMo10136o2 == f8480E) {
                jSONReader.mo10101e3();
            } else if (jMo10136o2 == f8481F) {
                if (jSONReader.mo10079Y0()) {
                    jSONReader.mo10098d3();
                } else {
                    th2 = (Throwable) jSONReader.mo10065T1(Throwable.class);
                }
            } else if (jMo10136o2 == f8482G) {
                if (jSONReader.mo10079Y0()) {
                    strMo10098d3 = jSONReader.mo10098d3();
                } else {
                    stackTraceElementArr = (StackTraceElement[]) jSONReader.mo10065T1(StackTraceElement[].class);
                }
            } else if (jMo10136o2 != f8483H) {
                AbstractC4030k abstractC4030kMo9762k = mo9762k(jMo10136o2);
                if (map == null) {
                    map = new HashMap();
                }
                String strMo10156u0 = abstractC4030kMo9762k != null ? abstractC4030kMo9762k.f8270b : jSONReader.mo10156u0();
                if (jSONReader.mo10079Y0()) {
                    String strMo10098d32 = jSONReader.mo10098d3();
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(strMo10156u0, strMo10098d32);
                } else {
                    map.put(strMo10156u0, abstractC4030kMo9762k != null ? abstractC4030kMo9762k.mo10687H(jSONReader) : jSONReader.mo10083Z1());
                }
            } else if (jSONReader.mo10079Y0()) {
                jSONReader.mo10098d3();
            } else if (jSONReader.mo10037F0() == -110) {
            } else {
                jSONReader.mo10091b2(Throwable.class);
            }
            i11++;
        }
        Object obj2 = (T) m10963C(strMo10101e3, th2);
        if (obj2 == null) {
            int i12 = 0;
            while (true) {
                if (i12 >= this.f8486v.size()) {
                    break;
                }
                String[] strArr = this.f8484A.get(i12);
                if (strArr != null && strArr.length != 0) {
                    boolean z11 = true;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= strArr.length) {
                            break;
                        }
                        String str = strArr[i13];
                        if (str == null) {
                            z11 = false;
                            break;
                        }
                        if (!str.equals("cause") && !str.equals("message") && !map.containsKey(str)) {
                            z11 = false;
                        }
                        i13++;
                    }
                    if (z11) {
                        Object[] objArr = new Object[strArr.length];
                        for (int i14 = 0; i14 < strArr.length; i14++) {
                            String str2 = strArr[i14];
                            str2.getClass();
                            objArr[i14] = !str2.equals("cause") ? !str2.equals("message") ? map.get(str2) : strMo10101e3 : th2;
                        }
                        Constructor constructor = this.f8486v.get(i12);
                        try {
                            obj2 = (T) ((Throwable) constructor.newInstance(objArr));
                        } catch (Throwable th3) {
                            throw new JSONException("create error, objectClass " + constructor + ", " + th3.getMessage(), th3);
                        }
                    }
                }
                i12++;
            }
        }
        if (obj2 == null) {
            throw new JSONException(jSONReader.mo10047K0(jSONReader.mo10047K0("not support : " + this.f8053b.getName())));
        }
        if (stackTraceElementArr != null) {
            ((Throwable) obj2).setStackTrace(stackTraceElementArr);
        }
        if (strMo10098d3 != null) {
            jSONReader.m10085a(this.f8485u, obj2, JSONPath.m9923B(strMo10098d3));
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                AbstractC4030k abstractC4030kMo9768u = mo9768u((String) entry.getKey());
                if (abstractC4030kMo9768u != null) {
                    abstractC4030kMo9768u.mo10691i(obj2, entry.getValue());
                }
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                AbstractC4030k abstractC4030kMo9768u2 = mo9768u((String) entry2.getKey());
                if (abstractC4030kMo9768u2 != null) {
                    abstractC4030kMo9768u2.m10888o(jSONReader, obj2, (String) entry2.getValue());
                }
            }
        }
        return (T) obj2;
    }

    /* renamed from: B */
    public static /* synthetic */ int m10962B(Constructor constructor, Constructor constructor2) {
        int parameterCount = constructor.getParameterCount();
        int parameterCount2 = constructor2.getParameterCount();
        if (parameterCount < parameterCount2) {
            return 1;
        }
        if (parameterCount > parameterCount2) {
            return -1;
        }
        return 0;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        InterfaceC4144u3 interfaceC4144u3;
        if (jSONReader.mo10037F0() == -110 && jSONReader.m10086a1(j11)) {
            jSONReader.mo10106g1();
            long jMo10108g3 = jSONReader.mo10108g3();
            JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
            InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
            if (interfaceC4144u3M10187m == null) {
                String strMo10033D0 = jSONReader.mo10033D0();
                InterfaceC4144u3 interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, null);
                if (interfaceC4144u3M10188n != null) {
                    interfaceC4144u3 = interfaceC4144u3M10188n;
                } else {
                    throw new JSONException("auoType not support : " + strMo10033D0 + ", offset " + jSONReader.m10030C0());
                }
            } else {
                interfaceC4144u3 = interfaceC4144u3M10187m;
            }
            return (T) interfaceC4144u3.mo9751K(jSONReader, type, obj, 0L);
        }
        return mo9758e(jSONReader, type, obj, j11);
    }

    public C4102q5(Class<T> cls, List<Constructor> list, AbstractC4030k... abstractC4030kArr) {
        int i11;
        super(cls, null, cls.getName(), 0L, null, null, null, abstractC4030kArr);
        this.f8486v = list;
        Iterator<Constructor> it = list.iterator();
        Constructor constructor = null;
        Constructor constructor2 = null;
        Constructor constructor3 = null;
        Constructor constructor4 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Constructor next = it.next();
            if (next != null && constructor3 == null) {
                int parameterCount = next.getParameterCount();
                if (parameterCount == 0) {
                    constructor = next;
                } else {
                    Class<?>[] parameterTypes = next.getParameterTypes();
                    Class<?> cls2 = parameterTypes[0];
                    if (parameterCount == 1) {
                        if (cls2 == String.class) {
                            constructor2 = next;
                        } else if (Throwable.class.isAssignableFrom(cls2)) {
                            constructor4 = next;
                        }
                    }
                    if (parameterCount == 2 && cls2 == String.class && Throwable.class.isAssignableFrom(parameterTypes[1])) {
                        constructor3 = next;
                    }
                }
            }
        }
        this.f8487w = constructor;
        this.f8488x = constructor2;
        this.f8489y = constructor3;
        this.f8490z = constructor4;
        list.sort(new Comparator() { // from class: com.alibaba.fastjson2.reader.p5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4102q5.m10962B((Constructor) obj, (Constructor) obj2);
            }
        });
        this.f8484A = new ArrayList(list.size());
        for (Constructor constructor5 : list) {
            this.f8484A.add(constructor5.getParameterCount() > 0 ? C32358g.m131840b(constructor5) : null);
        }
        AbstractC4030k abstractC4030k = null;
        for (AbstractC4030k abstractC4030k2 : abstractC4030kArr) {
            if ("stackTrace".equals(abstractC4030k2.f8270b) && abstractC4030k2.f8271c == StackTraceElement[].class) {
                abstractC4030k = abstractC4030k2;
            }
        }
        this.f8485u = abstractC4030k;
    }
}
