package anet.channel.entity;

import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.entity.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2638a {

    /* renamed from: a */
    public final IConnStrategy f2105a;

    /* renamed from: b */
    public int f2106b = 0;

    /* renamed from: c */
    public int f2107c = 0;

    /* renamed from: d */
    private String f2108d;

    /* renamed from: e */
    private String f2109e;

    /* renamed from: a */
    public String m2447a() {
        IConnStrategy iConnStrategy = this.f2105a;
        if (iConnStrategy != null) {
            return iConnStrategy.getIp();
        }
        return null;
    }

    /* renamed from: b */
    public int m2448b() {
        IConnStrategy iConnStrategy = this.f2105a;
        if (iConnStrategy != null) {
            return iConnStrategy.getPort();
        }
        return 0;
    }

    /* renamed from: c */
    public ConnType m2449c() {
        IConnStrategy iConnStrategy = this.f2105a;
        return iConnStrategy != null ? ConnType.valueOf(iConnStrategy.getProtocol()) : ConnType.HTTP;
    }

    /* renamed from: d */
    public int m2450d() {
        IConnStrategy iConnStrategy = this.f2105a;
        if (iConnStrategy == null || iConnStrategy.getConnectionTimeout() == 0) {
            return 20000;
        }
        return this.f2105a.getConnectionTimeout();
    }

    /* renamed from: e */
    public int m2451e() {
        IConnStrategy iConnStrategy = this.f2105a;
        if (iConnStrategy == null || iConnStrategy.getReadTimeout() == 0) {
            return 20000;
        }
        return this.f2105a.getReadTimeout();
    }

    /* renamed from: f */
    public String m2452f() {
        return this.f2108d;
    }

    /* renamed from: g */
    public int m2453g() {
        IConnStrategy iConnStrategy = this.f2105a;
        if (iConnStrategy != null) {
            return iConnStrategy.getHeartbeat();
        }
        return 45000;
    }

    /* renamed from: h */
    public String m2454h() {
        return this.f2109e;
    }

    public String toString() {
        return "ConnInfo [ip=" + m2447a() + ",port=" + m2448b() + ",type=" + m2449c() + ",hb" + m2453g() + "]";
    }

    public C2638a(String str, String str2, IConnStrategy iConnStrategy) {
        this.f2105a = iConnStrategy;
        this.f2108d = str;
        this.f2109e = str2;
    }
}
