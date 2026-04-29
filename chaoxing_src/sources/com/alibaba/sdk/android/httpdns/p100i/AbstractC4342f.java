package com.alibaba.sdk.android.httpdns.p100i;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p097f.C4329e;
import com.alibaba.sdk.android.httpdns.p107p.C4397b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4342f {

    /* renamed from: a */
    protected int f9202a;

    /* renamed from: a */
    protected String f9204a;

    /* renamed from: b */
    protected int f9205b;

    /* renamed from: b */
    protected String f9206b;

    /* renamed from: c */
    protected int f9207c;

    /* renamed from: c */
    private String f9208c;

    /* renamed from: d */
    protected int f9209d;

    /* renamed from: d */
    protected String f9210d;

    /* renamed from: e */
    protected int f9211e;

    /* renamed from: f */
    protected String f9213f;

    /* renamed from: g */
    protected String f9214g;

    /* renamed from: a */
    protected long f9203a = System.currentTimeMillis();

    /* renamed from: e */
    private String f9212e = String.valueOf(C4397b.m11715a(C4329e.f9143a));

    /* renamed from: a */
    public long mo11507a() {
        return this.f9203a;
    }

    /* renamed from: b */
    public int m11520b() {
        return this.f9207c;
    }

    /* renamed from: c */
    public int m11523c() {
        return this.f9211e;
    }

    /* renamed from: d */
    public int m11526d() {
        return this.f9202a;
    }

    /* renamed from: e */
    public int m11528e() {
        return this.f9205b;
    }

    /* renamed from: a */
    public String m11518a() {
        return this.f9204a;
    }

    /* renamed from: b */
    public String m11521b() {
        return this.f9213f;
    }

    /* renamed from: c */
    public String m11524c() {
        return this.f9214g;
    }

    /* renamed from: d */
    public String m11527d() {
        return this.f9206b;
    }

    /* renamed from: e */
    public void m11529e(String str) {
        this.f9206b = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9202a);
        sb2.append("|");
        sb2.append(this.f9205b);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9204a) ? "" : this.f9204a);
        sb2.append("|");
        sb2.append(this.f9203a);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9206b) ? "" : this.f9206b);
        sb2.append("|");
        sb2.append(this.f9207c);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9212e) ? "" : this.f9212e);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9208c) ? "" : this.f9208c);
        sb2.append("|");
        sb2.append(this.f9209d);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9210d) ? "" : this.f9210d);
        sb2.append("|");
        sb2.append(this.f9211e);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9213f) ? "" : this.f9213f);
        sb2.append("|");
        sb2.append(TextUtils.isEmpty(this.f9214g) ? "" : this.f9214g);
        return sb2.toString();
    }

    /* renamed from: a */
    public void m11519a(int i11) {
        this.f9207c = i11;
    }

    /* renamed from: b */
    public void mo11516b(int i11) {
        this.f9208c = String.valueOf(i11);
    }

    /* renamed from: c */
    public void m11525c(int i11) {
        this.f9209d = i11;
    }

    /* renamed from: d */
    public void mo11505d(String str) {
        this.f9214g = str;
    }

    /* renamed from: a */
    public void mo11503a(String[] strArr, String[] strArr2) {
        int i11 = (strArr == null || strArr.length <= 0) ? 0 : 1;
        if (strArr2 != null && strArr2.length > 0) {
            i11 |= 2;
        }
        mo11516b(i11);
        StringBuilder sb2 = new StringBuilder();
        if (strArr != null) {
            for (int i12 = 0; i12 != strArr.length; i12++) {
                sb2.append(strArr[i12]);
                if (i12 != strArr.length - 1) {
                    sb2.append(",");
                }
            }
        }
        if (strArr2 != null) {
            if (strArr2.length != 0 && sb2.length() > 0) {
                sb2.append(";");
            }
            for (int i13 = 0; i13 != strArr2.length; i13++) {
                sb2.append(strArr2[i13]);
                if (i13 != strArr2.length - 1) {
                    sb2.append(",");
                }
            }
        }
        this.f9213f = sb2.toString();
    }

    /* renamed from: b */
    public void mo11522b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.length() > 128) {
            this.f9210d = str.substring(0, 128);
        } else {
            this.f9210d = str;
        }
    }

    /* renamed from: c */
    public void mo11504c(String str) {
        this.f9204a = str;
    }
}
