package com.alibaba.sdk.android.httpdns.p067i;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p064f.C3803e;
import com.alibaba.sdk.android.httpdns.p074p.C3871b;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3816f {

    /* renamed from: a */
    protected int f7475a;

    /* renamed from: a */
    protected String f7477a;

    /* renamed from: b */
    protected int f7478b;

    /* renamed from: b */
    protected String f7479b;

    /* renamed from: c */
    protected int f7480c;

    /* renamed from: c */
    private String f7481c;

    /* renamed from: d */
    protected int f7482d;

    /* renamed from: d */
    protected String f7483d;

    /* renamed from: e */
    protected int f7484e;

    /* renamed from: f */
    protected String f7486f;

    /* renamed from: g */
    protected String f7487g;

    /* renamed from: a */
    protected long f7476a = System.currentTimeMillis();

    /* renamed from: e */
    private String f7485e = String.valueOf(C3871b.m8433a(C3803e.f7416a));

    /* renamed from: a */
    public long mo8225a() {
        return this.f7476a;
    }

    /* renamed from: b */
    public int m8238b() {
        return this.f7480c;
    }

    /* renamed from: c */
    public int m8241c() {
        return this.f7484e;
    }

    /* renamed from: d */
    public int m8244d() {
        return this.f7475a;
    }

    /* renamed from: e */
    public int m8246e() {
        return this.f7478b;
    }

    /* renamed from: a */
    public String m8236a() {
        return this.f7477a;
    }

    /* renamed from: b */
    public String m8239b() {
        return this.f7486f;
    }

    /* renamed from: c */
    public String m8242c() {
        return this.f7487g;
    }

    /* renamed from: d */
    public String m8245d() {
        return this.f7479b;
    }

    /* renamed from: e */
    public void m8247e(String str) {
        this.f7479b = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7475a);
        sb.append("|");
        sb.append(this.f7478b);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7477a) ? "" : this.f7477a);
        sb.append("|");
        sb.append(this.f7476a);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7479b) ? "" : this.f7479b);
        sb.append("|");
        sb.append(this.f7480c);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7485e) ? "" : this.f7485e);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7481c) ? "" : this.f7481c);
        sb.append("|");
        sb.append(this.f7482d);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7483d) ? "" : this.f7483d);
        sb.append("|");
        sb.append(this.f7484e);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7486f) ? "" : this.f7486f);
        sb.append("|");
        sb.append(TextUtils.isEmpty(this.f7487g) ? "" : this.f7487g);
        return sb.toString();
    }

    /* renamed from: a */
    public void m8237a(int i9) {
        this.f7480c = i9;
    }

    /* renamed from: b */
    public void mo8234b(int i9) {
        this.f7481c = String.valueOf(i9);
    }

    /* renamed from: c */
    public void m8243c(int i9) {
        this.f7482d = i9;
    }

    /* renamed from: d */
    public void mo8223d(String str) {
        this.f7487g = str;
    }

    /* renamed from: a */
    public void mo8221a(String[] strArr, String[] strArr2) {
        int i9 = (strArr == null || strArr.length <= 0) ? 0 : 1;
        if (strArr2 != null && strArr2.length > 0) {
            i9 |= 2;
        }
        mo8234b(i9);
        StringBuilder sb = new StringBuilder();
        if (strArr != null) {
            for (int i10 = 0; i10 != strArr.length; i10++) {
                sb.append(strArr[i10]);
                if (i10 != strArr.length - 1) {
                    sb.append(",");
                }
            }
        }
        if (strArr2 != null) {
            if (strArr2.length != 0 && sb.length() > 0) {
                sb.append(C6273f.f19308b);
            }
            for (int i11 = 0; i11 != strArr2.length; i11++) {
                sb.append(strArr2[i11]);
                if (i11 != strArr2.length - 1) {
                    sb.append(",");
                }
            }
        }
        this.f7486f = sb.toString();
    }

    /* renamed from: b */
    public void mo8240b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.length() > 128) {
            this.f7483d = str.substring(0, 128);
        } else {
            this.f7483d = str;
        }
    }

    /* renamed from: c */
    public void mo8222c(String str) {
        this.f7477a = str;
    }
}
