package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3753x;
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
import p179d1.C5676g;
import p379w1.C7585p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3576q5<T> extends C3629v3<T> {

    /* renamed from: B */
    public static final long f6750B = C3753x.m7964a(C7585p2.f23450x);

    /* renamed from: C */
    public static final long f6751C = C3753x.m7964a("message");

    /* renamed from: D */
    public static final long f6752D = C3753x.m7964a("detailMessage");

    /* renamed from: E */
    public static final long f6753E = C3753x.m7964a("localizedMessage");

    /* renamed from: F */
    public static final long f6754F = C3753x.m7964a("cause");

    /* renamed from: G */
    public static final long f6755G = C3753x.m7964a("stackTrace");

    /* renamed from: H */
    public static final long f6756H = C3753x.m7964a("suppressedExceptions");

    /* renamed from: A */
    public final List<String[]> f6757A;

    /* renamed from: u */
    public AbstractC3504k f6758u;

    /* renamed from: v */
    public final List<Constructor> f6759v;

    /* renamed from: w */
    public final Constructor f6760w;

    /* renamed from: x */
    public final Constructor f6761x;

    /* renamed from: y */
    public final Constructor f6762y;

    /* renamed from: z */
    public final Constructor f6763z;

    public C3576q5(Class<T> cls) {
        this(cls, Arrays.asList(BeanUtils.m7819x(cls)), C3446ea.m7504d("stackTrace", StackTraceElement[].class, new BiConsumer() { // from class: com.alibaba.fastjson2.reader.o5
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((Throwable) obj).setStackTrace((StackTraceElement[]) obj2);
            }
        }));
    }

    /* renamed from: C */
    public final Throwable m7681C(String str, Throwable th) {
        try {
            Constructor constructor = this.f6762y;
            if (constructor != null && th != null && str != null) {
                return (Throwable) constructor.newInstance(str, th);
            }
            Constructor constructor2 = this.f6761x;
            if (constructor2 != null && str != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            Constructor constructor3 = this.f6763z;
            if (constructor3 != null && th != null) {
                return (Throwable) constructor3.newInstance(th);
            }
            if (constructor != null && (th != null || str != null)) {
                return (Throwable) constructor.newInstance(str, th);
            }
            Constructor constructor4 = this.f6760w;
            if (constructor4 != null) {
                return (Throwable) constructor4.newInstance(null);
            }
            if (constructor != null) {
                return (Throwable) constructor.newInstance(str, th);
            }
            if (constructor2 != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            if (constructor3 != null) {
                return (Throwable) constructor3.newInstance(th);
            }
            return null;
        } catch (Throwable th2) {
            throw new JSONException("create Exception error, class " + this.f6326b.getName() + ", " + th2.getMessage(), th2);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3 = null;
        if (!jSONReader.mo6864r1() && jSONReader.mo6828h1()) {
            return null;
        }
        Throwable th = null;
        HashMap map = null;
        HashMap map2 = null;
        StackTraceElement[] stackTraceElementArr = null;
        String strMo6816d3 = null;
        int i9 = 0;
        while (!jSONReader.mo6861q1()) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (i9 == 0 && jMo6854o2 == f6750B && jSONReader.m6804a1(j9)) {
                long jMo6826g3 = jSONReader.mo6826g3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3Mo6482w = mo6482w(c3311bM6871t0, jMo6826g3);
                if (interfaceC3618u3Mo6482w == null) {
                    String strMo6751D0 = jSONReader.mo6751D0();
                    InterfaceC3618u3 interfaceC3618u3M6907o = c3311bM6871t0.m6907o(strMo6751D0, this.f6326b, j9);
                    if (interfaceC3618u3M6907o == null) {
                        throw new JSONException(jSONReader.mo6765K0("No suitable ObjectReader found for" + strMo6751D0));
                    }
                    interfaceC3618u3Mo6482w = interfaceC3618u3M6907o;
                }
                if (interfaceC3618u3Mo6482w != this) {
                    return (T) interfaceC3618u3Mo6482w.mo6465O(jSONReader);
                }
            } else if (jMo6854o2 == f6751C || jMo6854o2 == f6752D) {
                strMo6819e3 = jSONReader.mo6819e3();
            } else if (jMo6854o2 == f6753E) {
                jSONReader.mo6819e3();
            } else if (jMo6854o2 == f6754F) {
                if (jSONReader.mo6797Y0()) {
                    jSONReader.mo6816d3();
                } else {
                    th = (Throwable) jSONReader.mo6783T1(Throwable.class);
                }
            } else if (jMo6854o2 == f6755G) {
                if (jSONReader.mo6797Y0()) {
                    strMo6816d3 = jSONReader.mo6816d3();
                } else {
                    stackTraceElementArr = (StackTraceElement[]) jSONReader.mo6783T1(StackTraceElement[].class);
                }
            } else if (jMo6854o2 != f6756H) {
                AbstractC3504k abstractC3504kMo6474k = mo6474k(jMo6854o2);
                if (map == null) {
                    map = new HashMap();
                }
                String strMo6874u0 = abstractC3504kMo6474k != null ? abstractC3504kMo6474k.f6543b : jSONReader.mo6874u0();
                if (jSONReader.mo6797Y0()) {
                    String strMo6816d32 = jSONReader.mo6816d3();
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(strMo6874u0, strMo6816d32);
                } else {
                    map.put(strMo6874u0, abstractC3504kMo6474k != null ? abstractC3504kMo6474k.mo7405H(jSONReader) : jSONReader.mo6801Z1());
                }
            } else if (jSONReader.mo6797Y0()) {
                jSONReader.mo6816d3();
            } else if (jSONReader.mo6755F0() == -110) {
            } else {
                jSONReader.mo6809b2(Throwable.class);
            }
            i9++;
        }
        Object obj2 = (T) m7681C(strMo6819e3, th);
        if (obj2 == null) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.f6759v.size()) {
                    break;
                }
                String[] strArr = this.f6757A.get(i10);
                if (strArr != null && strArr.length != 0) {
                    boolean z9 = true;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= strArr.length) {
                            break;
                        }
                        String str = strArr[i11];
                        if (str == null) {
                            z9 = false;
                            break;
                        }
                        if (!str.equals("cause") && !str.equals("message") && !map.containsKey(str)) {
                            z9 = false;
                        }
                        i11++;
                    }
                    if (z9) {
                        Object[] objArr = new Object[strArr.length];
                        for (int i12 = 0; i12 < strArr.length; i12++) {
                            String str2 = strArr[i12];
                            str2.getClass();
                            objArr[i12] = !str2.equals("cause") ? !str2.equals("message") ? map.get(str2) : strMo6819e3 : th;
                        }
                        Constructor constructor = this.f6759v.get(i10);
                        try {
                            obj2 = (T) ((Throwable) constructor.newInstance(objArr));
                        } catch (Throwable th2) {
                            throw new JSONException("create error, objectClass " + constructor + ", " + th2.getMessage(), th2);
                        }
                    }
                }
                i10++;
            }
        }
        if (obj2 == null) {
            throw new JSONException(jSONReader.mo6765K0(jSONReader.mo6765K0("not support : " + this.f6326b.getName())));
        }
        if (stackTraceElementArr != null) {
            ((Throwable) obj2).setStackTrace(stackTraceElementArr);
        }
        if (strMo6816d3 != null) {
            jSONReader.m6803a(this.f6758u, obj2, JSONPath.m6641B(strMo6816d3));
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                AbstractC3504k abstractC3504kMo6480u = mo6480u((String) entry.getKey());
                if (abstractC3504kMo6480u != null) {
                    abstractC3504kMo6480u.mo7409i(obj2, entry.getValue());
                }
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                AbstractC3504k abstractC3504kMo6480u2 = mo6480u((String) entry2.getKey());
                if (abstractC3504kMo6480u2 != null) {
                    abstractC3504kMo6480u2.m7606o(jSONReader, obj2, (String) entry2.getValue());
                }
            }
        }
        return (T) obj2;
    }

    /* renamed from: B */
    public static /* synthetic */ int m7680B(Constructor constructor, Constructor constructor2) {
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

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        InterfaceC3618u3 interfaceC3618u3;
        if (jSONReader.mo6755F0() == -110 && jSONReader.m6804a1(j9)) {
            jSONReader.mo6824g1();
            long jMo6826g3 = jSONReader.mo6826g3();
            JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
            InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
            if (interfaceC3618u3M6905m == null) {
                String strMo6751D0 = jSONReader.mo6751D0();
                InterfaceC3618u3 interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, null);
                if (interfaceC3618u3M6906n != null) {
                    interfaceC3618u3 = interfaceC3618u3M6906n;
                } else {
                    throw new JSONException("auoType not support : " + strMo6751D0 + ", offset " + jSONReader.m6748C0());
                }
            } else {
                interfaceC3618u3 = interfaceC3618u3M6905m;
            }
            return (T) interfaceC3618u3.mo6463K(jSONReader, type, obj, 0L);
        }
        return mo6470e(jSONReader, type, obj, j9);
    }

    public C3576q5(Class<T> cls, List<Constructor> list, AbstractC3504k... abstractC3504kArr) {
        int i9;
        super(cls, null, cls.getName(), 0L, null, null, null, abstractC3504kArr);
        this.f6759v = list;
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
        this.f6760w = constructor;
        this.f6761x = constructor2;
        this.f6762y = constructor3;
        this.f6763z = constructor4;
        list.sort(new Comparator() { // from class: com.alibaba.fastjson2.reader.p5
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C3576q5.m7680B((Constructor) obj, (Constructor) obj2);
            }
        });
        this.f6757A = new ArrayList(list.size());
        for (Constructor constructor5 : list) {
            this.f6757A.add(constructor5.getParameterCount() > 0 ? C5676g.m19085b(constructor5) : null);
        }
        AbstractC3504k abstractC3504k = null;
        for (AbstractC3504k abstractC3504k2 : abstractC3504kArr) {
            if ("stackTrace".equals(abstractC3504k2.f6543b) && abstractC3504k2.f6544c == StackTraceElement[].class) {
                abstractC3504k = abstractC3504k2;
            }
        }
        this.f6758u = abstractC3504k;
    }
}
