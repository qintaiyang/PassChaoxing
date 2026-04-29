package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3513k8 implements InterfaceC3618u3 {

    /* renamed from: b */
    public final Class f6622b;

    /* renamed from: c */
    public final Class f6623c;

    /* renamed from: d */
    public final long f6624d;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        Class cls = this.f6623c;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create list error, type " + this.f6623c);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        Collection collection2 = (Collection) mo6462I(0L);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            collection2.add(C3745s0.m7899C(it.next()));
        }
        return collection2;
    }

    public C3513k8(Class cls, Class cls2) {
        this.f6622b = cls;
        this.f6623c = cls2;
        this.f6624d = C3753x.m7964a(C3745s0.m7914l(cls2));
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
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Collection jSONArray;
        if (jSONReader.mo6857p1()) {
            return null;
        }
        Class clsMo6471f = this.f6622b;
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(clsMo6471f, this.f6624d, j9);
        if (interfaceC3618u3Mo6840l0 != null) {
            clsMo6471f = interfaceC3618u3Mo6840l0.mo6471f();
        }
        if (clsMo6471f == ArrayList.class) {
            jSONArray = new ArrayList();
        } else if (clsMo6471f == JSONArray.class) {
            jSONArray = new JSONArray();
        } else if (clsMo6471f != null && clsMo6471f != this.f6622b) {
            try {
                jSONArray = (Collection) clsMo6471f.newInstance();
            } catch (IllegalAccessException | InstantiationException e10) {
                throw new JSONException(jSONReader.mo6765K0("create instance error " + clsMo6471f), e10);
            }
        } else {
            jSONArray = (Collection) mo6462I(jSONReader.m6871t0().m6902j() | j9);
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            jSONArray.add(jSONReader.mo6888y2());
        }
        return jSONArray;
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
        Collection linkedHashSet;
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6800Z0()) {
            Collection collection = (Collection) mo6462I(j9 | jSONReader.m6871t0().m6902j());
            String strMo6819e3 = jSONReader.mo6819e3();
            if (strMo6819e3.indexOf(44) != -1) {
                for (String str : strMo6819e3.split(",")) {
                    collection.add(Long.valueOf(Long.parseLong(str)));
                }
            } else {
                collection.add(Long.valueOf(Long.parseLong(strMo6819e3)));
            }
            jSONReader.mo6837k1(',');
            return collection;
        }
        boolean zMo6868s1 = jSONReader.mo6868s1();
        if (jSONReader.m6844m0() == '[') {
            jSONReader.mo6824g1();
            if (zMo6868s1 && this.f6623c == Collection.class) {
                linkedHashSet = new LinkedHashSet();
            } else {
                linkedHashSet = (Collection) mo6462I(j9 | jSONReader.m6871t0().m6902j());
            }
            while (!jSONReader.mo6837k1(']')) {
                linkedHashSet.add(jSONReader.mo6888y2());
            }
            jSONReader.mo6837k1(',');
            return linkedHashSet;
        }
        throw new JSONException(jSONReader.mo6765K0("format error"));
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* synthetic */ Class mo6471f() {
        return C3475h3.m7563n(this);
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
