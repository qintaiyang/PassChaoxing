package com.networkbench.agent.impl.p413k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.k.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29472a {

    /* renamed from: a */
    private long f111280a;

    /* renamed from: b */
    private long f111281b;

    /* renamed from: c */
    private a f111282c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.k.a$a */
    public enum a {
        STOPPED,
        STARTED
    }

    /* renamed from: a */
    public void m118651a() {
        this.f111282c = a.STARTED;
        this.f111280a = System.currentTimeMillis();
    }

    /* renamed from: b */
    public long m118652b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f111281b = jCurrentTimeMillis;
        if (this.f111282c == a.STARTED) {
            this.f111282c = a.STOPPED;
            return jCurrentTimeMillis - this.f111280a;
        }
        return -1L;
    }
}
