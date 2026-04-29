package com.networkbench.agent.impl.plugin.p421f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29600j {

    /* renamed from: a */
    private static final int f111768a = 60000;

    /* renamed from: b */
    private long f111769b;

    /* renamed from: a */
    public boolean m119070a(long j11) {
        long j12 = this.f111769b;
        if (j12 <= 0) {
            return true;
        }
        return j11 > j12 && j11 - j12 > 60000;
    }

    /* renamed from: a */
    public long m119069a() {
        return this.f111769b;
    }

    /* renamed from: b */
    public void m119071b(long j11) {
        this.f111769b = j11;
    }
}
