package com.meizu.p341f;

import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28923a {

    /* renamed from: d */
    private static final HashMap<String, Class<?>> f108824d = new HashMap<>();

    /* renamed from: a */
    private Class<?> f108825a;

    /* renamed from: b */
    private String f108826b;

    /* renamed from: c */
    private Object f108827c;

    private C28923a(Object obj) {
        this.f108827c = obj;
    }

    /* renamed from: a */
    public static C28923a m115618a(Object obj) {
        return new C28923a(obj);
    }

    private C28923a(String str) {
        this.f108826b = str;
    }

    /* renamed from: a */
    public static C28923a m115619a(String str) {
        return new C28923a(str);
    }

    /* renamed from: a */
    public C28924b m115620a(Class<?>... clsArr) {
        return new C28924b(this, clsArr);
    }

    /* renamed from: a */
    public C28925c m115621a(String str, Class<?>... clsArr) {
        return new C28925c(this, str, clsArr);
    }

    /* renamed from: a */
    public Class<?> m115622a() throws ClassNotFoundException {
        Class<?> cls = this.f108825a;
        if (cls != null) {
            return cls;
        }
        Object obj = this.f108827c;
        if (obj != null) {
            return obj.getClass();
        }
        HashMap<String, Class<?>> map = f108824d;
        Class<?> cls2 = map.get(this.f108826b);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(this.f108826b);
        map.put(this.f108826b, cls3);
        return cls3;
    }
}
