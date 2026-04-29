package com.networkbench.agent.impl.util.p427a.p428a;

import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29661d implements InterfaceC29657a {

    /* renamed from: a */
    private static final int f112063a = 65;

    /* renamed from: b */
    private static final int f112064b = 159;

    /* renamed from: c */
    private static int[] f112065c = {255, 1, 3, 7, 15, 31, 63, 127};

    /* renamed from: d */
    private static int[] f112066d = {128, 1, 2, 4, 8, 16, 32, 64};

    /* renamed from: e */
    private final SecureRandom f112067e;

    /* renamed from: f */
    private final int f112068f;

    public C29661d() {
        this(65);
    }

    public C29661d(int i11) {
        if (i11 < 65 || i11 > 159) {
            throw new IllegalArgumentException(String.format("%s may not be out of the range [%d, %d]: %d", "bitLen", 65, 159, Integer.valueOf(i11)));
        }
        this.f112067e = new SecureRandom();
        this.f112068f = i11;
    }

    @Override // com.networkbench.agent.impl.util.p427a.p428a.InterfaceC29657a
    /* renamed from: a */
    public BigInteger mo119315a() {
        int i11 = this.f112068f;
        byte[] bArr = new byte[(i11 + 7) / 8];
        int i12 = i11 % 8;
        this.f112067e.nextBytes(bArr);
        if (i12 != 0) {
            bArr[0] = (byte) (bArr[0] & f112065c[i12]);
        }
        bArr[0] = (byte) (f112066d[i12] | bArr[0]);
        return new BigInteger(1, bArr);
    }
}
