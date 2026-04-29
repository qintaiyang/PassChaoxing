package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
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
public final class C4039k8 implements InterfaceC4144u3 {

    /* renamed from: b */
    public final Class f8349b;

    /* renamed from: c */
    public final Class f8350c;

    /* renamed from: d */
    public final long f8351d;

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        Class cls = this.f8350c;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create list error, type " + this.f8350c);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        Collection collection2 = (Collection) mo9750I(0L);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            collection2.add(C4271s0.m11181C(it.next()));
        }
        return collection2;
    }

    public C4039k8(Class cls, Class cls2) {
        this.f8349b = cls;
        this.f8350c = cls2;
        this.f8351d = C4279x.m11246a(C4271s0.m11196l(cls2));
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
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Collection jSONArray;
        if (jSONReader.mo10139p1()) {
            return null;
        }
        Class clsMo9759f = this.f8349b;
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(clsMo9759f, this.f8351d, j11);
        if (interfaceC4144u3Mo10122l0 != null) {
            clsMo9759f = interfaceC4144u3Mo10122l0.mo9759f();
        }
        if (clsMo9759f == ArrayList.class) {
            jSONArray = new ArrayList();
        } else if (clsMo9759f == JSONArray.class) {
            jSONArray = new JSONArray();
        } else if (clsMo9759f != null && clsMo9759f != this.f8349b) {
            try {
                jSONArray = (Collection) clsMo9759f.newInstance();
            } catch (IllegalAccessException | InstantiationException e11) {
                throw new JSONException(jSONReader.mo10047K0("create instance error " + clsMo9759f), e11);
            }
        } else {
            jSONArray = (Collection) mo9750I(jSONReader.m10153t0().m10184j() | j11);
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            jSONArray.add(jSONReader.mo10170y2());
        }
        return jSONArray;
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
        Collection linkedHashSet;
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10082Z0()) {
            Collection collection = (Collection) mo9750I(j11 | jSONReader.m10153t0().m10184j());
            String strMo10101e3 = jSONReader.mo10101e3();
            if (strMo10101e3.indexOf(44) != -1) {
                for (String str : strMo10101e3.split(",")) {
                    collection.add(Long.valueOf(Long.parseLong(str)));
                }
            } else {
                collection.add(Long.valueOf(Long.parseLong(strMo10101e3)));
            }
            jSONReader.mo10119k1(',');
            return collection;
        }
        boolean zMo10150s1 = jSONReader.mo10150s1();
        if (jSONReader.m10126m0() == '[') {
            jSONReader.mo10106g1();
            if (zMo10150s1 && this.f8350c == Collection.class) {
                linkedHashSet = new LinkedHashSet();
            } else {
                linkedHashSet = (Collection) mo9750I(j11 | jSONReader.m10153t0().m10184j());
            }
            while (!jSONReader.mo10119k1(']')) {
                linkedHashSet.add(jSONReader.mo10170y2());
            }
            jSONReader.mo10119k1(',');
            return linkedHashSet;
        }
        throw new JSONException(jSONReader.mo10047K0("format error"));
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* synthetic */ Class mo9759f() {
        return C4001h3.m10845n(this);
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
