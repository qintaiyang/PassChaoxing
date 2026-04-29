package com.huawei.agconnect.config.impl;

import android.text.TextUtils;

/* renamed from: com.huawei.agconnect.config.impl.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27207d {

    /* renamed from: a */
    private final String f102410a;

    /* renamed from: b */
    private final String f102411b;

    /* renamed from: c */
    private final String f102412c;

    /* renamed from: d */
    private final String f102413d;

    /* renamed from: e */
    private final String f102414e;

    /* renamed from: f */
    private final int f102415f;

    /* renamed from: g */
    private int f102416g;

    /* renamed from: a */
    public boolean m109326a() {
        return (TextUtils.isEmpty(this.f102410a) || TextUtils.isEmpty(this.f102411b) || TextUtils.isEmpty(this.f102412c) || TextUtils.isEmpty(this.f102413d) || this.f102410a.length() != this.f102411b.length() || this.f102411b.length() != this.f102412c.length() || this.f102412c.length() != this.f102416g * 2 || this.f102415f < 0 || TextUtils.isEmpty(this.f102414e)) ? false : true;
    }

    /* renamed from: b */
    public String m109327b() {
        return this.f102410a;
    }

    /* renamed from: c */
    public String m109328c() {
        return this.f102411b;
    }

    /* renamed from: d */
    public String m109329d() {
        return this.f102412c;
    }

    /* renamed from: e */
    public String m109330e() {
        return this.f102413d;
    }

    /* renamed from: f */
    public String m109331f() {
        return this.f102414e;
    }

    /* renamed from: g */
    public int m109332g() {
        return this.f102415f;
    }

    /* renamed from: h */
    public int m109333h() {
        return this.f102416g;
    }

    public C27207d(String str, String str2, String str3, String str4, String str5, int i11) {
        this.f102416g = 0;
        this.f102410a = str;
        this.f102411b = str2;
        this.f102412c = str3;
        this.f102413d = str4;
        this.f102414e = str5;
        this.f102415f = i11;
        if (str != null) {
            this.f102416g = str.length() / 2;
        }
    }
}
