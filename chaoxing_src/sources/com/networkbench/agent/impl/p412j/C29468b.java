package com.networkbench.agent.impl.p412j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.j.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29468b {

    /* renamed from: a */
    private byte f111254a;

    /* renamed from: b */
    private byte f111255b;

    /* renamed from: c */
    private byte f111256c;

    /* renamed from: d */
    private int f111257d;

    /* renamed from: e */
    private int f111258e;

    /* renamed from: f */
    private int f111259f;

    /* renamed from: b */
    public static long m118624b(byte[] bArr) {
        return ((bArr[0] & 255) << 56) | ((bArr[1] & 255) << 48) | ((bArr[2] & 255) << 40) | ((bArr[3] & 255) << 32) | ((bArr[4] & 255) << 24) | ((bArr[5] & 255) << 16) | ((bArr[6] & 255) << 8) | (255 & bArr[7]);
    }

    /* renamed from: a */
    public byte[] m118625a() {
        return m118623a((this.f111255b << 62) | (this.f111254a << 59) | (this.f111256c << 56) | (this.f111259f << 38) | (this.f111258e << 27) | this.f111257d);
    }

    public C29468b(byte b11, byte b12, byte b13, int i11, int i12, int i13) {
        this.f111254a = b11;
        this.f111255b = b12;
        this.f111256c = b13;
        this.f111257d = i11;
        this.f111258e = i12;
        this.f111259f = i13;
    }

    /* renamed from: a */
    public static C29468b m118621a(byte[] bArr) {
        long jM118624b = m118624b(bArr);
        return new C29468b((byte) ((4035225266123964416L & jM118624b) >>> 59), (byte) (((-4611686018427387904L) & jM118624b) >>> 62), (byte) ((504403158265495552L & jM118624b) >>> 56), (int) (jM118624b & 134217727), (int) ((274743689216L & jM118624b) >>> 27), (int) ((17317308137472L & jM118624b) >>> 38));
    }

    /* renamed from: a */
    public static byte[] m118623a(long j11) {
        return new byte[]{(byte) (((-72057594037927936L) & j11) >> 56), (byte) ((71776119061217280L & j11) >> 48), (byte) ((280375465082880L & j11) >> 40), (byte) ((1095216660480L & j11) >> 32), (byte) ((4278190080L & j11) >> 24), (byte) ((16711680 & j11) >> 16), (byte) ((65280 & j11) >> 8), (byte) (j11 & 255)};
    }

    /* renamed from: a */
    public static byte[] m118622a(int i11) {
        return new byte[]{(byte) (((-16777216) & i11) >> 24), (byte) ((16711680 & i11) >> 16), (byte) ((65280 & i11) >> 8), (byte) (i11 & 255)};
    }
}
