package com.networkbench.agent.impl.data;

import com.networkbench.agent.impl.socket.AbstractC29647p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29266b extends AbstractC29647p {

    /* renamed from: j */
    private int f110494j;

    /* renamed from: k */
    private double f110495k;

    /* renamed from: m */
    private int f110497m;

    /* renamed from: n */
    private int f110498n;

    /* renamed from: o */
    private int f110499o;

    /* renamed from: i */
    private String f110493i = "";

    /* renamed from: l */
    private String f110496l = "";

    /* renamed from: p */
    private String f110500p = "";

    /* renamed from: q */
    private String f110501q = "";

    /* renamed from: a */
    public void m117682a(String str) {
        this.f110501q = str;
    }

    /* renamed from: b */
    public void m117685b(String str) {
        this.f110493i = str;
    }

    /* renamed from: c */
    public String m117686c() {
        return this.f110496l;
    }

    /* renamed from: d */
    public int m117689d() {
        return this.f110497m;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    /* renamed from: h */
    public void mo117695h() {
        this.f112007a = 1;
        String str = this.f110493i;
        if (!this.f110501q.isEmpty()) {
            str = str + "/" + this.f110501q;
        }
        this.f112008b = str;
        this.f112009c = this.f110494j;
        this.f112010d = this.f110497m;
        this.f112011e = this.f110500p;
    }

    /* renamed from: a */
    public String m117679a() {
        return this.f110493i;
    }

    /* renamed from: b */
    public int m117683b() {
        return this.f110494j;
    }

    /* renamed from: c */
    public void m117688c(String str) {
        this.f110496l = str;
    }

    /* renamed from: d */
    public void m117690d(int i11) {
        this.f110499o = i11;
    }

    /* renamed from: e */
    public int m117692e() {
        return this.f110498n;
    }

    /* renamed from: f */
    public int m117693f() {
        return this.f110499o;
    }

    /* renamed from: g */
    public String m117694g() {
        return this.f110500p;
    }

    /* renamed from: i */
    public double m117696i() {
        return this.f110495k;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    public String toString() {
        return "DnsEvent{host='" + this.f110493i + "', dnsConsumeTime=" + this.f110494j + ", beginTimeStamp=" + this.f110495k + ", destIpList='" + this.f110496l + "', isHttp=" + this.f112012f + ", errorNumber=" + this.f110497m + ", retValue=" + this.f110498n + ", port=" + this.f110499o + ", desc='" + this.f110500p + "'}";
    }

    /* renamed from: a */
    public void m117681a(int i11) {
        this.f110494j = i11;
    }

    /* renamed from: b */
    public void m117684b(int i11) {
        this.f110497m = i11;
    }

    /* renamed from: c */
    public void m117687c(int i11) {
        this.f110498n = i11;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    /* renamed from: d */
    public void mo117691d(String str) {
        this.f110500p = str;
    }

    /* renamed from: a */
    public void m117680a(double d11) {
        this.f110495k = d11;
    }
}
