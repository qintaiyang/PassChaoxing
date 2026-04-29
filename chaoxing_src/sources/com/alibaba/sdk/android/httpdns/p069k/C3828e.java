package com.alibaba.sdk.android.httpdns.p069k;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3209b;
import com.alibaba.sdk.android.httpdns.RequestIpType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3828e {

    /* renamed from: a */
    private int f7507a;

    /* renamed from: a */
    private RequestIpType f7508a;

    /* renamed from: a */
    private String f7509a;

    /* renamed from: a */
    private boolean f7510a;

    /* renamed from: b */
    private int f7511b;

    /* renamed from: b */
    private RequestIpType f7512b;

    /* renamed from: b */
    private String f7513b;

    /* renamed from: b */
    private boolean f7514b;

    /* renamed from: c */
    private String f7515c;

    /* renamed from: d */
    private String f7516d;

    /* renamed from: e */
    private String f7517e;

    public C3828e(String str, String str2, int i9, String str3, int i10, RequestIpType requestIpType) {
        this.f7509a = "http://";
        this.f7511b = 2000;
        RequestIpType requestIpType2 = RequestIpType.v4;
        this.f7516d = "";
        this.f7510a = false;
        this.f7514b = false;
        this.f7509a = str;
        this.f7513b = str2;
        this.f7507a = i9;
        this.f7515c = str3;
        this.f7511b = i10;
        this.f7508a = requestIpType;
    }

    /* renamed from: a */
    public int m8271a() {
        return this.f7507a;
    }

    /* renamed from: b */
    public int m8279b() {
        return this.f7511b;
    }

    /* renamed from: c */
    public String m8284c() {
        return this.f7509a;
    }

    public C3828e(String str, String str2, int i9, String str3, int i10, RequestIpType requestIpType, boolean z9) {
        this.f7509a = "http://";
        this.f7511b = 2000;
        RequestIpType requestIpType2 = RequestIpType.v4;
        this.f7516d = "";
        this.f7510a = false;
        this.f7509a = str;
        this.f7513b = str2;
        this.f7507a = i9;
        this.f7515c = str3;
        this.f7511b = i10;
        this.f7508a = requestIpType;
        this.f7514b = z9;
    }

    /* renamed from: a */
    public RequestIpType m8272a() {
        return this.f7508a;
    }

    /* renamed from: b */
    public RequestIpType m8280b() {
        return this.f7512b;
    }

    /* renamed from: c */
    public void m8285c(String str) {
        this.f7516d = str;
    }

    /* renamed from: d */
    public String m8286d() {
        return this.f7516d;
    }

    /* renamed from: e */
    public String m8287e() {
        StringBuilder sb;
        if (this.f7508a != RequestIpType.v6) {
            sb = new StringBuilder();
        } else {
            if (TextUtils.isEmpty(this.f7513b) || !this.f7513b.contains(C3209b.f5673h)) {
                sb = new StringBuilder();
                sb.append(this.f7509a);
                sb.append("[");
                sb.append(this.f7513b);
                sb.append("]:");
                sb.append(this.f7507a);
                sb.append(this.f7515c);
                return sb.toString();
            }
            sb = new StringBuilder();
        }
        sb.append(this.f7509a);
        sb.append(this.f7513b);
        sb.append(":");
        sb.append(this.f7507a);
        sb.append(this.f7515c);
        return sb.toString();
    }

    /* renamed from: a */
    public String m8273a() {
        return this.f7513b;
    }

    /* renamed from: b */
    public String m8281b() {
        return this.f7517e;
    }

    /* renamed from: a */
    public void m8274a() {
        this.f7510a = true;
    }

    /* renamed from: b */
    public void m8282b(String str) {
        this.f7517e = str;
    }

    /* renamed from: a */
    public void m8275a(int i9) {
        this.f7507a = i9;
    }

    /* renamed from: b */
    public boolean m8283b() {
        return this.f7514b;
    }

    /* renamed from: a */
    public void m8276a(RequestIpType requestIpType) {
        this.f7512b = requestIpType;
    }

    /* renamed from: a */
    public void m8277a(String str) {
        this.f7513b = str;
    }

    /* renamed from: a */
    public boolean m8278a() {
        return this.f7510a;
    }
}
