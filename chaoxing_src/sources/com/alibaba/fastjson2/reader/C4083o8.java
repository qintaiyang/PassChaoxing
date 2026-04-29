package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3853d;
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
public final class C4083o8 implements InterfaceC4144u3 {

    /* renamed from: b */
    public final Class f8416b;

    /* renamed from: c */
    public final Class f8417c;

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        Class cls = this.f8417c;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create list error, type " + this.f8417c);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Collection collection;
        JSONArray jSONArray;
        ArrayList arrayList;
        Class clsMo9759f = this.f8417c;
        Function c4181x7 = null;
        if (jSONReader.mo10139p1()) {
            return null;
        }
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8416b, 0L, j11);
        if (interfaceC4144u3Mo10122l0 != null) {
            clsMo9759f = interfaceC4144u3Mo10122l0.mo9759f();
        }
        int i11 = 0;
        if (clsMo9759f == C4028j8.f8251q) {
            int iMo10141p3 = jSONReader.mo10141p3();
            String[] strArr = new String[iMo10141p3];
            while (i11 < iMo10141p3) {
                strArr[i11] = jSONReader.mo10101e3();
                i11++;
            }
            return Arrays.asList(strArr);
        }
        int iMo10141p32 = jSONReader.mo10141p3();
        if (clsMo9759f == ArrayList.class) {
            if (iMo10141p32 > 0) {
                collection = arrayList;
                arrayList = new ArrayList(iMo10141p32);
            } else {
                collection = arrayList;
                arrayList = new ArrayList();
            }
        } else if (clsMo9759f == JSONArray.class) {
            if (iMo10141p32 > 0) {
                collection = jSONArray;
                jSONArray = new JSONArray(iMo10141p32);
            } else {
                collection = jSONArray;
                jSONArray = new JSONArray();
            }
        } else if (clsMo9759f == C4028j8.f8252r) {
            ArrayList arrayList2 = new ArrayList();
            c4181x7 = new C4148u7();
            collection = arrayList2;
        } else if (clsMo9759f == C4028j8.f8253s) {
            ArrayList arrayList3 = new ArrayList();
            c4181x7 = new C4159v7();
            collection = arrayList3;
        } else if (clsMo9759f == C4028j8.f8254t) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            c4181x7 = new C4170w7();
            collection = linkedHashSet;
        } else if (clsMo9759f == C4028j8.f8255u) {
            TreeSet treeSet = new TreeSet();
            c4181x7 = new C4181x7();
            collection = treeSet;
        } else if (clsMo9759f == C4028j8.f8256v) {
            TreeSet treeSet2 = new TreeSet();
            c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.l8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.unmodifiableNavigableSet((NavigableSet) obj2);
                }
            };
            collection = treeSet2;
        } else if (clsMo9759f == C4028j8.f8249o) {
            ArrayList arrayList4 = new ArrayList();
            c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.m8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.singleton(((Collection) obj2).iterator().next());
                }
            };
            collection = arrayList4;
        } else if (clsMo9759f == C4028j8.f8250p) {
            ArrayList arrayList5 = new ArrayList();
            c4181x7 = new Function() { // from class: com.alibaba.fastjson2.reader.n8
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return Collections.singletonList(((Collection) obj2).iterator().next());
                }
            };
            collection = arrayList5;
        } else if (clsMo9759f == null || clsMo9759f == this.f8416b) {
            collection = (Collection) mo9750I(jSONReader.m10153t0().m10184j() | j11);
        } else {
            try {
                collection = (Collection) clsMo9759f.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException(jSONReader.mo10047K0("create instance error " + clsMo9759f), e11);
            }
        }
        while (i11 < iMo10141p32) {
            collection.add(jSONReader.mo10101e3());
            i11++;
        }
        return c4181x7 != null ? (Collection) c4181x7.apply(collection) : collection;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return this.f8416b;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        if (this.f8416b.isInstance(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                }
            }
            return collection;
        }
        Collection collection2 = (Collection) mo9750I(0L);
        for (Object obj : collection) {
            if (obj == null || (obj instanceof String)) {
                collection2.add(obj);
            } else {
                collection2.add(C3853d.m10462Z0(obj));
            }
        }
        return collection2;
    }

    public C4083o8(Class cls, Class cls2) {
        this.f8416b = cls;
        this.f8417c = cls2;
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
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10150s1()) {
            hashSet = new HashSet();
        } else {
            hashSet = (Collection) mo9750I(jSONReader.m10153t0().m10184j() | j11);
        }
        char cM10126m0 = jSONReader.m10126m0();
        if (cM10126m0 == '[') {
            jSONReader.mo10106g1();
            while (!jSONReader.mo10119k1(']')) {
                hashSet.add(jSONReader.mo10101e3());
            }
        } else {
            if (cM10126m0 != '\"' && cM10126m0 != '\'') {
                throw new JSONException(jSONReader.m10045J0());
            }
            hashSet.add(jSONReader.mo10101e3());
        }
        jSONReader.mo10119k1(',');
        return hashSet;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: g */
    public /* synthetic */ Object mo9760g(Map map, JSONReader.Feature... featureArr) {
        return C4001h3.m10838g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public /* synthetic */ Function mo9761i() {
        return C4001h3.m10840i(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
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
