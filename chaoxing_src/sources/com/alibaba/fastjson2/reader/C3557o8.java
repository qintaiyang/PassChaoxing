package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.o8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3557o8 implements InterfaceC3618u3 {

    /* renamed from: b */
    public final Class f6689b;

    /* renamed from: c */
    public final Class f6690c;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        Class cls = this.f6690c;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create list error, type " + this.f6690c);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Collection collection;
        JSONArray jSONArray;
        ArrayList arrayList;
        Class clsMo6471f = this.f6690c;
        Function c3655x7 = null;
        if (jSONReader.mo6857p1()) {
            return null;
        }
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6689b, 0L, j9);
        if (interfaceC3618u3Mo6840l0 != null) {
            clsMo6471f = interfaceC3618u3Mo6840l0.mo6471f();
        }
        int i9 = 0;
        if (clsMo6471f == C3502j8.f6524q) {
            int iMo6859p3 = jSONReader.mo6859p3();
            String[] strArr = new String[iMo6859p3];
            while (i9 < iMo6859p3) {
                strArr[i9] = jSONReader.mo6819e3();
                i9++;
            }
            return Arrays.asList(strArr);
        }
        int iMo6859p32 = jSONReader.mo6859p3();
        if (clsMo6471f == ArrayList.class) {
            if (iMo6859p32 > 0) {
                collection = arrayList;
                arrayList = new ArrayList(iMo6859p32);
            } else {
                collection = arrayList;
                arrayList = new ArrayList();
            }
        } else if (clsMo6471f == JSONArray.class) {
            if (iMo6859p32 > 0) {
                collection = jSONArray;
                jSONArray = new JSONArray(iMo6859p32);
            } else {
                collection = jSONArray;
                jSONArray = new JSONArray();
            }
        } else if (clsMo6471f == C3502j8.f6525r) {
            ArrayList arrayList2 = new ArrayList();
            c3655x7 = new C3622u7();
            collection = arrayList2;
        } else if (clsMo6471f == C3502j8.f6526s) {
            ArrayList arrayList3 = new ArrayList();
            c3655x7 = new C3633v7();
            collection = arrayList3;
        } else if (clsMo6471f == C3502j8.f6527t) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            c3655x7 = new C3644w7();
            collection = linkedHashSet;
        } else if (clsMo6471f == C3502j8.f6528u) {
            TreeSet treeSet = new TreeSet();
            c3655x7 = new C3655x7();
            collection = treeSet;
        } else if (clsMo6471f == C3502j8.f6529v) {
            TreeSet treeSet2 = new TreeSet();
            c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.l8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.unmodifiableNavigableSet((NavigableSet) obj2);
                }
            };
            collection = treeSet2;
        } else if (clsMo6471f == C3502j8.f6522o) {
            ArrayList arrayList4 = new ArrayList();
            c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.m8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.singleton(((Collection) obj2).iterator().next());
                }
            };
            collection = arrayList4;
        } else if (clsMo6471f == C3502j8.f6523p) {
            ArrayList arrayList5 = new ArrayList();
            c3655x7 = new Function() { // from class: com.alibaba.fastjson2.reader.n8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.singletonList(((Collection) obj2).iterator().next());
                }
            };
            collection = arrayList5;
        } else if (clsMo6471f == null || clsMo6471f == this.f6689b) {
            collection = (Collection) mo6462I(jSONReader.m6871t0().m6902j() | j9);
        } else {
            try {
                collection = (Collection) clsMo6471f.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException(jSONReader.mo6765K0("create instance error " + clsMo6471f), e10);
            }
        }
        while (i9 < iMo6859p32) {
            collection.add(jSONReader.mo6819e3());
            i9++;
        }
        return c3655x7 != null ? (Collection) c3655x7.apply(collection) : collection;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return this.f6689b;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        if (this.f6689b.isInstance(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                }
            }
            return collection;
        }
        Collection collection2 = (Collection) mo6462I(0L);
        for (Object obj : collection) {
            if (obj == null || (obj instanceof String)) {
                collection2.add(obj);
            } else {
                collection2.add(C3327d.m7180Z0(obj));
            }
        }
        return collection2;
    }

    public C3557o8(Class cls, Class cls2) {
        this.f6689b = cls;
        this.f6690c = cls2;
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
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6868s1()) {
            hashSet = new HashSet();
        } else {
            hashSet = (Collection) mo6462I(jSONReader.m6871t0().m6902j() | j9);
        }
        char cM6844m0 = jSONReader.m6844m0();
        if (cM6844m0 == '[') {
            jSONReader.mo6824g1();
            while (!jSONReader.mo6837k1(']')) {
                hashSet.add(jSONReader.mo6819e3());
            }
        } else {
            if (cM6844m0 != '\"' && cM6844m0 != '\'') {
                throw new JSONException(jSONReader.m6763J0());
            }
            hashSet.add(jSONReader.mo6819e3());
        }
        jSONReader.mo6837k1(',');
        return hashSet;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: g */
    public /* synthetic */ Object mo6472g(Map map, JSONReader.Feature... featureArr) {
        return C3475h3.m7556g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public /* synthetic */ Function mo6473i() {
        return C3475h3.m7558i(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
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
