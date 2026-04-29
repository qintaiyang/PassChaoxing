package com.bun.miitmdid;

import androidx.annotation.Nullable;

/* renamed from: com.bun.miitmdid.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5594h {

    /* renamed from: a */
    public Class<?> f16609a;

    /* renamed from: b */
    @Nullable
    public Object f16610b;

    /* renamed from: c */
    public String f16611c;

    /* renamed from: d */
    public Class<?>[] f16612d;

    /* renamed from: e */
    public Object[] f16613e;

    /* renamed from: f */
    @Nullable
    public Class<?> f16614f;

    /* renamed from: g */
    public boolean f16615g = false;

    public C5594h(Class<?> cls, @Nullable Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        this.f16609a = cls;
        this.f16610b = obj;
        this.f16611c = str;
        this.f16612d = clsArr;
        this.f16613e = objArr;
    }

    /* renamed from: a */
    public native Object m18426a();

    /* renamed from: c */
    public native boolean m18428c();

    public C5594h(Class<?> cls, @Nullable Object obj, String str, Class<?>[] clsArr, Object[] objArr, Class<?> cls2) {
        this.f16609a = cls;
        this.f16610b = obj;
        this.f16611c = str;
        this.f16612d = clsArr;
        this.f16613e = objArr;
        this.f16614f = cls2;
    }

    @Nullable
    /* renamed from: b */
    public Class<?> m18427b() {
        return this.f16614f;
    }
}
