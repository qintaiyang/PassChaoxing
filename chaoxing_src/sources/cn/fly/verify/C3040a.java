package cn.fly.verify;

import cn.fly.verify.util.C3107l;
import java.io.Serializable;

/* renamed from: cn.fly.verify.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3040a implements Serializable {

    /* renamed from: a */
    private boolean f4463a;

    /* renamed from: b */
    private String f4464b;

    /* renamed from: c */
    private String f4465c;

    /* renamed from: d */
    private long f4466d;

    /* renamed from: e */
    private String f4467e;

    /* renamed from: f */
    private String f4468f;

    /* renamed from: g */
    private String f4469g;

    /* renamed from: h */
    private String f4470h;

    /* renamed from: i */
    private int f4471i;

    public C3040a() {
    }

    /* renamed from: a */
    public int m5070a() {
        return this.f4471i;
    }

    /* renamed from: b */
    public String m5075b() {
        return this.f4469g;
    }

    /* renamed from: c */
    public void m5077c(String str) {
        this.f4465c = str;
    }

    /* renamed from: d */
    public String m5079d() {
        return this.f4464b;
    }

    /* renamed from: e */
    public String m5081e() {
        return this.f4465c;
    }

    /* renamed from: f */
    public long m5083f() {
        return this.f4466d;
    }

    public C3040a(String str) {
        this();
        this.f4464b = str;
    }

    /* renamed from: a */
    public void m5071a(int i9) {
        this.f4471i = i9;
    }

    /* renamed from: b */
    public void m5076b(String str) {
        this.f4464b = str;
    }

    /* renamed from: c */
    public boolean m5078c() {
        return this.f4463a;
    }

    /* renamed from: d */
    public void m5080d(String str) {
        this.f4467e = str;
    }

    /* renamed from: e */
    public void m5082e(String str) {
        this.f4470h = str;
    }

    /* renamed from: f */
    public boolean m5084f(String str) {
        return m5083f() > System.currentTimeMillis() && str.equals(m5075b()) && C3107l.m5805g() == m5070a();
    }

    /* renamed from: g */
    public String m5085g() {
        return this.f4467e;
    }

    /* renamed from: h */
    public String m5086h() {
        return this.f4470h;
    }

    public String toString() {
        return "AccessCode{success=" + this.f4463a + ", resp='" + this.f4464b + "', accessCode='" + this.f4465c + "', expireAt=" + this.f4466d + ", securityPhone='" + this.f4467e + "', gwAuth='" + this.f4468f + "', appId='" + this.f4469g + "', carrier='" + this.f4470h + "'}";
    }

    /* renamed from: a */
    public void m5072a(long j9) {
        this.f4466d = j9;
    }

    /* renamed from: a */
    public void m5073a(String str) {
        this.f4469g = str;
    }

    /* renamed from: a */
    public void m5074a(boolean z9) {
        this.f4463a = z9;
    }
}
