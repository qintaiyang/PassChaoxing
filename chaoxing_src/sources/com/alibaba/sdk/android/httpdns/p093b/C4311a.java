package com.alibaba.sdk.android.httpdns.p093b;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4311a {

    /* renamed from: a */
    private int f9041a;

    /* renamed from: a */
    private String f9043a;

    /* renamed from: a */
    private String[] f9045a;

    /* renamed from: b */
    private int f9046b;

    /* renamed from: b */
    private long f9047b;

    /* renamed from: b */
    private String f9048b;

    /* renamed from: c */
    private String f9049c;

    /* renamed from: d */
    private String f9050d;

    /* renamed from: e */
    private String f9051e;

    /* renamed from: a */
    private long f9042a = -1;

    /* renamed from: a */
    private boolean f9044a = false;

    /* renamed from: a */
    public int m11329a() {
        return this.f9046b;
    }

    /* renamed from: b */
    public int m11339b() {
        return this.f9041a;
    }

    /* renamed from: c */
    public String m11346c() {
        return this.f9048b;
    }

    /* renamed from: d */
    public String m11348d() {
        return this.f9043a;
    }

    /* renamed from: e */
    public String m11350e() {
        return this.f9051e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4311a c4311a = (C4311a) obj;
            if (this.f9042a == c4311a.f9042a && this.f9041a == c4311a.f9041a && this.f9046b == c4311a.f9046b && this.f9047b == c4311a.f9047b && this.f9043a.equals(c4311a.f9043a) && this.f9048b.equals(c4311a.f9048b) && Arrays.equals(this.f9045a, c4311a.f9045a) && CommonUtil.equals(this.f9049c, c4311a.f9049c) && CommonUtil.equals(this.f9050d, c4311a.f9050d)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public long m11330a() {
        return this.f9042a;
    }

    /* renamed from: b */
    public long m11340b() {
        return this.f9047b;
    }

    /* renamed from: c */
    public void m11347c(String str) {
        this.f9048b = str;
    }

    /* renamed from: d */
    public void m11349d(String str) {
        this.f9043a = str;
    }

    /* renamed from: e */
    public void m11351e(String str) {
        this.f9051e = str;
    }

    public int hashCode() {
        return (Arrays.hashCode(new Object[]{Long.valueOf(this.f9042a), this.f9043a, this.f9048b, Integer.valueOf(this.f9041a), Integer.valueOf(this.f9046b), Long.valueOf(this.f9047b), this.f9049c, this.f9050d}) * 31) + Arrays.hashCode(this.f9045a);
    }

    public String toString() {
        return "HostRecord{id=" + this.f9042a + ", region='" + this.f9043a + "', host='" + this.f9048b + "', ips=" + Arrays.toString(this.f9045a) + ", type=" + this.f9041a + ", ttl=" + this.f9046b + ", queryTime=" + this.f9047b + ", extra='" + this.f9049c + "', cacheKey='" + this.f9050d + "', fromDB=" + this.f9044a + '}';
    }

    /* renamed from: a */
    public static C4311a m11328a(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i11, String str5) {
        C4311a c4311a = new C4311a();
        c4311a.f9043a = str;
        c4311a.f9048b = str2;
        c4311a.f9041a = requestIpType.ordinal();
        c4311a.f9045a = strArr;
        c4311a.f9046b = i11;
        c4311a.f9047b = System.currentTimeMillis();
        c4311a.f9049c = str3;
        c4311a.f9050d = str4;
        c4311a.f9051e = str5;
        return c4311a;
    }

    /* renamed from: b */
    public String m11341b() {
        return this.f9049c;
    }

    /* renamed from: a */
    public String m11331a() {
        return this.f9050d;
    }

    /* renamed from: b */
    public void m11342b(int i11) {
        this.f9041a = i11;
    }

    /* renamed from: a */
    public void m11332a(int i11) {
        this.f9046b = i11;
    }

    /* renamed from: b */
    public void m11343b(long j11) {
        this.f9047b = j11;
    }

    /* renamed from: a */
    public void m11333a(long j11) {
        this.f9042a = j11;
    }

    /* renamed from: b */
    public void m11344b(String str) {
        this.f9049c = str;
    }

    /* renamed from: a */
    public void m11334a(String str) {
        this.f9050d = str;
    }

    /* renamed from: b */
    public boolean m11345b() {
        return this.f9044a;
    }

    /* renamed from: a */
    public void m11335a(boolean z11) {
        this.f9044a = z11;
    }

    /* renamed from: a */
    public void m11336a(String[] strArr) {
        this.f9045a = strArr;
    }

    /* renamed from: a */
    public boolean m11337a() {
        return System.currentTimeMillis() > this.f9047b + (((long) this.f9046b) * 1000);
    }

    /* renamed from: a */
    public String[] m11338a() {
        return this.f9045a;
    }
}
