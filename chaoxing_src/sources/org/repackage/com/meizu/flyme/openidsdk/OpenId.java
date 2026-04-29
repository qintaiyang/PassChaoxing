package org.repackage.com.meizu.flyme.openidsdk;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class OpenId {

    /* renamed from: a */
    long f141366a;

    /* renamed from: b */
    String f141367b;

    /* renamed from: c */
    String f141368c;

    /* renamed from: d */
    int f141369d;

    /* renamed from: a */
    public void m158186a(int i11) {
        this.f141369d = i11;
    }

    /* renamed from: a */
    public void m158187a(long j11) {
        this.f141366a = j11;
    }

    /* renamed from: b */
    public void m158190b() {
        this.f141366a = 0L;
    }

    public OpenId(String str) {
        this.f141368c = str;
    }

    /* renamed from: a */
    public void m158188a(String str) {
        this.f141367b = str;
    }

    /* renamed from: a */
    public boolean m158189a() {
        return this.f141366a > System.currentTimeMillis();
    }
}
