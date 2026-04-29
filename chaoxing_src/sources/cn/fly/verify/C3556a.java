package cn.fly.verify;

import cn.fly.verify.util.C3623l;
import java.io.Serializable;

/* renamed from: cn.fly.verify.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3556a implements Serializable {

    /* renamed from: a */
    private boolean f6170a;

    /* renamed from: b */
    private String f6171b;

    /* renamed from: c */
    private String f6172c;

    /* renamed from: d */
    private long f6173d;

    /* renamed from: e */
    private String f6174e;

    /* renamed from: f */
    private String f6175f;

    /* renamed from: g */
    private String f6176g;

    /* renamed from: h */
    private String f6177h;

    /* renamed from: i */
    private int f6178i;

    public C3556a() {
    }

    /* renamed from: a */
    public int m8361a() {
        return this.f6178i;
    }

    /* renamed from: b */
    public String m8366b() {
        return this.f6176g;
    }

    /* renamed from: c */
    public void m8368c(String str) {
        this.f6172c = str;
    }

    /* renamed from: d */
    public String m8370d() {
        return this.f6171b;
    }

    /* renamed from: e */
    public String m8372e() {
        return this.f6172c;
    }

    /* renamed from: f */
    public long m8374f() {
        return this.f6173d;
    }

    public C3556a(String str) {
        this();
        this.f6171b = str;
    }

    /* renamed from: a */
    public void m8362a(int i11) {
        this.f6178i = i11;
    }

    /* renamed from: b */
    public void m8367b(String str) {
        this.f6171b = str;
    }

    /* renamed from: c */
    public boolean m8369c() {
        return this.f6170a;
    }

    /* renamed from: d */
    public void m8371d(String str) {
        this.f6174e = str;
    }

    /* renamed from: e */
    public void m8373e(String str) {
        this.f6177h = str;
    }

    /* renamed from: f */
    public boolean m8375f(String str) {
        return m8374f() > System.currentTimeMillis() && str.equals(m8366b()) && C3623l.m9096g() == m8361a();
    }

    /* renamed from: g */
    public String m8376g() {
        return this.f6174e;
    }

    /* renamed from: h */
    public String m8377h() {
        return this.f6177h;
    }

    public String toString() {
        return "AccessCode{success=" + this.f6170a + ", resp='" + this.f6171b + "', accessCode='" + this.f6172c + "', expireAt=" + this.f6173d + ", securityPhone='" + this.f6174e + "', gwAuth='" + this.f6175f + "', appId='" + this.f6176g + "', carrier='" + this.f6177h + "'}";
    }

    /* renamed from: a */
    public void m8363a(long j11) {
        this.f6173d = j11;
    }

    /* renamed from: a */
    public void m8364a(String str) {
        this.f6176g = str;
    }

    /* renamed from: a */
    public void m8365a(boolean z11) {
        this.f6170a = z11;
    }
}
