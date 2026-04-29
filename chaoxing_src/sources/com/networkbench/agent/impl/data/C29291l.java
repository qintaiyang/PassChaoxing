package com.networkbench.agent.impl.data;

import com.networkbench.agent.impl.socket.AbstractC29647p;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29291l extends AbstractC29647p {

    /* renamed from: m */
    private int f110630m;

    /* renamed from: n */
    private boolean f110631n;

    /* renamed from: j */
    private String f110627j = "";

    /* renamed from: i */
    private String f110626i = "";

    /* renamed from: k */
    private int f110628k = 0;

    /* renamed from: l */
    private int f110629l = 0;

    /* renamed from: a */
    public boolean m117860a() {
        return this.f110631n;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    /* renamed from: b */
    public void mo117863b(boolean z11) {
        this.f112012f = z11;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    /* renamed from: c */
    public void mo117866c(boolean z11) {
        this.f112013g = z11;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    /* renamed from: h */
    public void mo117695h() {
        this.f112007a = 2;
        this.f112008b = this.f110627j + Constants.COLON_SEPARATOR + this.f110628k;
        if (!this.f110626i.isEmpty()) {
            this.f112008b = this.f110626i + "/" + this.f112008b;
        }
        this.f112009c = this.f110629l;
        this.f112010d = this.f110630m;
        this.f112011e = "";
    }

    /* renamed from: a */
    public void m117859a(boolean z11) {
        this.f110631n = z11;
    }

    /* renamed from: b */
    public boolean m117864b() {
        return this.f112012f;
    }

    /* renamed from: c */
    public boolean m117867c() {
        return this.f112013g;
    }

    /* renamed from: d */
    public String m117868d() {
        return this.f110626i;
    }

    /* renamed from: e */
    public String m117869e() {
        return this.f110627j;
    }

    /* renamed from: f */
    public int m117870f() {
        return this.f110628k;
    }

    /* renamed from: g */
    public int m117871g() {
        return this.f110629l;
    }

    @Override // com.networkbench.agent.impl.socket.AbstractC29647p
    public String toString() {
        return "hostname :" + this.f110626i + "  hostAddress:" + this.f110627j + "   port:" + this.f110628k + "   connectPeriod: " + this.f110629l;
    }

    public C29291l() {
        this.f112012f = false;
        this.f110631n = false;
        this.f112013g = false;
    }

    /* renamed from: a */
    public void m117857a(int i11) {
        this.f110630m = i11;
    }

    /* renamed from: b */
    public void m117862b(String str) {
        this.f110627j = str;
    }

    /* renamed from: c */
    public void m117865c(int i11) {
        this.f110629l = i11;
    }

    /* renamed from: a */
    public void m117858a(String str) {
        this.f110626i = str;
    }

    /* renamed from: b */
    public void m117861b(int i11) {
        this.f110628k = i11;
    }
}
