package com.cmic.gen.sdk;

import com.cmic.gen.sdk.p271a.C25199a;
import com.cmic.gen.sdk.p278d.C25239b;
import com.cmic.gen.sdk.p279e.C25244c;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25198a {

    /* renamed from: a */
    private ConcurrentHashMap<String, Object> f95664a;

    /* renamed from: a */
    public void m102902a(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return;
        }
        this.f95664a.put(str, bArr);
    }

    /* renamed from: b */
    public String m102907b(String str) {
        return m102908b(str, "");
    }

    /* renamed from: c */
    public int m102910c(String str) {
        return m102904b(str, 0);
    }

    /* renamed from: a */
    public byte[] m102903a(String str) {
        if (str != null) {
            return (byte[]) this.f95664a.get(str);
        }
        return null;
    }

    /* renamed from: b */
    public String m102908b(String str, String str2) {
        return (str == null || !this.f95664a.containsKey(str)) ? str2 : (String) this.f95664a.get(str);
    }

    public C25198a(int i11) {
        this.f95664a = new ConcurrentHashMap<>(i11);
    }

    /* renamed from: a */
    public void m102900a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f95664a.put(str, str2);
    }

    /* renamed from: a */
    public void m102901a(String str, boolean z11) {
        if (str != null) {
            this.f95664a.put(str, Boolean.valueOf(z11));
        }
    }

    /* renamed from: b */
    public boolean m102909b(String str, boolean z11) {
        return (str == null || !this.f95664a.containsKey(str)) ? z11 : ((Boolean) this.f95664a.get(str)).booleanValue();
    }

    /* renamed from: a */
    public void m102898a(String str, int i11) {
        if (str != null) {
            this.f95664a.put(str, Integer.valueOf(i11));
        }
    }

    /* renamed from: a */
    public void m102899a(String str, long j11) {
        if (str != null) {
            this.f95664a.put(str, Long.valueOf(j11));
        }
    }

    /* renamed from: b */
    public int m102904b(String str, int i11) {
        return (str == null || !this.f95664a.containsKey(str)) ? i11 : ((Integer) this.f95664a.get(str)).intValue();
    }

    /* renamed from: a */
    public void m102897a(C25239b c25239b) {
        if (c25239b != null) {
            this.f95664a.put("logBean", c25239b);
        }
    }

    /* renamed from: a */
    public C25239b m102895a() {
        C25239b c25239b = (C25239b) this.f95664a.get("logBean");
        return c25239b != null ? c25239b : new C25239b();
    }

    /* renamed from: b */
    public long m102905b(String str, long j11) {
        return (str == null || !this.f95664a.containsKey(str)) ? j11 : ((Long) this.f95664a.get(str)).longValue();
    }

    /* renamed from: a */
    public void m102896a(C25199a c25199a) {
        if (c25199a != null) {
            this.f95664a.put("current_config", c25199a);
        }
    }

    /* renamed from: b */
    public C25199a m102906b() {
        C25199a c25199a = (C25199a) this.f95664a.get("current_config");
        if (c25199a != null) {
            return c25199a;
        }
        C25244c.m103186a("UmcConfigBean为空", "请核查");
        return new C25199a.a().m102939a();
    }
}
