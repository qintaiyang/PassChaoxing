package com.bun.miitmdid;

import androidx.annotation.Nullable;

/* renamed from: com.bun.miitmdid.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5068h {

    /* renamed from: a */
    public Class<?> f14882a;

    /* renamed from: b */
    @Nullable
    public Object f14883b;

    /* renamed from: c */
    public String f14884c;

    /* renamed from: d */
    public Class<?>[] f14885d;

    /* renamed from: e */
    public Object[] f14886e;

    /* renamed from: f */
    @Nullable
    public Class<?> f14887f;

    /* renamed from: g */
    public boolean f14888g = false;

    public C5068h(Class<?> cls, @Nullable Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        this.f14882a = cls;
        this.f14883b = obj;
        this.f14884c = str;
        this.f14885d = clsArr;
        this.f14886e = objArr;
    }

    /* renamed from: a */
    public native Object m15156a();

    /* renamed from: c */
    public native boolean m15158c();

    public C5068h(Class<?> cls, @Nullable Object obj, String str, Class<?>[] clsArr, Object[] objArr, Class<?> cls2) {
        this.f14882a = cls;
        this.f14883b = obj;
        this.f14884c = str;
        this.f14885d = clsArr;
        this.f14886e = objArr;
        this.f14887f = cls2;
    }

    @Nullable
    /* renamed from: b */
    public Class<?> m15157b() {
        return this.f14887f;
    }
}
