package com.networkbench.agent.impl.p412j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.j.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29467a {

    /* renamed from: a */
    private byte f111252a;

    /* renamed from: b */
    private byte f111253b;

    /* renamed from: a */
    public byte m118618a() {
        return (byte) ((this.f111253b << 6) | (this.f111252a & 255));
    }

    /* renamed from: a */
    public static C29467a m118617a(byte b11) {
        return new C29467a((byte) (b11 & 7), (byte) ((b11 & 192) >>> 6));
    }

    /* renamed from: b */
    public byte m118619b() {
        return this.f111252a;
    }

    /* renamed from: c */
    public byte m118620c() {
        return this.f111253b;
    }

    public C29467a(byte b11, byte b12) {
        this.f111252a = b11;
        this.f111253b = b12;
    }
}
