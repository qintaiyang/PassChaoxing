package com.alibaba.sdk.android.httpdns.p060b;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3785a {

    /* renamed from: a */
    private int f7314a;

    /* renamed from: a */
    private String f7316a;

    /* renamed from: a */
    private String[] f7318a;

    /* renamed from: b */
    private int f7319b;

    /* renamed from: b */
    private long f7320b;

    /* renamed from: b */
    private String f7321b;

    /* renamed from: c */
    private String f7322c;

    /* renamed from: d */
    private String f7323d;

    /* renamed from: e */
    private String f7324e;

    /* renamed from: a */
    private long f7315a = -1;

    /* renamed from: a */
    private boolean f7317a = false;

    /* renamed from: a */
    public int m8047a() {
        return this.f7319b;
    }

    /* renamed from: b */
    public int m8057b() {
        return this.f7314a;
    }

    /* renamed from: c */
    public String m8064c() {
        return this.f7321b;
    }

    /* renamed from: d */
    public String m8066d() {
        return this.f7316a;
    }

    /* renamed from: e */
    public String m8068e() {
        return this.f7324e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3785a c3785a = (C3785a) obj;
            if (this.f7315a == c3785a.f7315a && this.f7314a == c3785a.f7314a && this.f7319b == c3785a.f7319b && this.f7320b == c3785a.f7320b && this.f7316a.equals(c3785a.f7316a) && this.f7321b.equals(c3785a.f7321b) && Arrays.equals(this.f7318a, c3785a.f7318a) && CommonUtil.equals(this.f7322c, c3785a.f7322c) && CommonUtil.equals(this.f7323d, c3785a.f7323d)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public long m8048a() {
        return this.f7315a;
    }

    /* renamed from: b */
    public long m8058b() {
        return this.f7320b;
    }

    /* renamed from: c */
    public void m8065c(String str) {
        this.f7321b = str;
    }

    /* renamed from: d */
    public void m8067d(String str) {
        this.f7316a = str;
    }

    /* renamed from: e */
    public void m8069e(String str) {
        this.f7324e = str;
    }

    public int hashCode() {
        return (Arrays.hashCode(new Object[]{Long.valueOf(this.f7315a), this.f7316a, this.f7321b, Integer.valueOf(this.f7314a), Integer.valueOf(this.f7319b), Long.valueOf(this.f7320b), this.f7322c, this.f7323d}) * 31) + Arrays.hashCode(this.f7318a);
    }

    public String toString() {
        return "HostRecord{id=" + this.f7315a + ", region='" + this.f7316a + "', host='" + this.f7321b + "', ips=" + Arrays.toString(this.f7318a) + ", type=" + this.f7314a + ", ttl=" + this.f7319b + ", queryTime=" + this.f7320b + ", extra='" + this.f7322c + "', cacheKey='" + this.f7323d + "', fromDB=" + this.f7317a + '}';
    }

    /* renamed from: a */
    public static C3785a m8046a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i9, String str5) {
        C3785a c3785a = new C3785a();
        c3785a.f7316a = str;
        c3785a.f7321b = str2;
        c3785a.f7314a = requestIpType.ordinal();
        c3785a.f7318a = strArr;
        c3785a.f7319b = i9;
        c3785a.f7320b = System.currentTimeMillis();
        c3785a.f7322c = str3;
        c3785a.f7323d = str4;
        c3785a.f7324e = str5;
        return c3785a;
    }

    /* renamed from: b */
    public String m8059b() {
        return this.f7322c;
    }

    /* renamed from: a */
    public String m8049a() {
        return this.f7323d;
    }

    /* renamed from: b */
    public void m8060b(int i9) {
        this.f7314a = i9;
    }

    /* renamed from: a */
    public void m8050a(int i9) {
        this.f7319b = i9;
    }

    /* renamed from: b */
    public void m8061b(long j9) {
        this.f7320b = j9;
    }

    /* renamed from: a */
    public void m8051a(long j9) {
        this.f7315a = j9;
    }

    /* renamed from: b */
    public void m8062b(String str) {
        this.f7322c = str;
    }

    /* renamed from: a */
    public void m8052a(String str) {
        this.f7323d = str;
    }

    /* renamed from: b */
    public boolean m8063b() {
        return this.f7317a;
    }

    /* renamed from: a */
    public void m8053a(boolean z9) {
        this.f7317a = z9;
    }

    /* renamed from: a */
    public void m8054a(String[] strArr) {
        this.f7318a = strArr;
    }

    /* renamed from: a */
    public boolean m8055a() {
        return System.currentTimeMillis() > this.f7320b + (((long) this.f7319b) * 1000);
    }

    /* renamed from: a */
    public String[] m8056a() {
        return this.f7318a;
    }
}
