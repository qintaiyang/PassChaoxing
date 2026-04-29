package com.google.zxing.qrcode.encoder;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.encoder.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27072b {

    /* renamed from: a */
    public final byte[][] f101945a;

    /* renamed from: b */
    public final int f101946b;

    /* renamed from: c */
    public final int f101947c;

    /* renamed from: a */
    public void m108990a(byte b11) {
        for (byte[] bArr : this.f101945a) {
            Arrays.fill(bArr, b11);
        }
    }

    /* renamed from: b */
    public byte m108991b(int i11, int i12) {
        return this.f101945a[i12][i11];
    }

    /* renamed from: c */
    public byte[][] m108992c() {
        return this.f101945a;
    }

    /* renamed from: d */
    public int m108993d() {
        return this.f101947c;
    }

    /* renamed from: e */
    public int m108994e() {
        return this.f101946b;
    }

    /* renamed from: f */
    public void m108995f(int i11, int i12, byte b11) {
        this.f101945a[i12][i11] = b11;
    }

    /* renamed from: g */
    public void m108996g(int i11, int i12, int i13) {
        this.f101945a[i12][i11] = (byte) i13;
    }

    /* renamed from: h */
    public void m108997h(int i11, int i12, boolean z11) {
        this.f101945a[i12][i11] = z11 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f101946b * 2 * this.f101947c) + 2);
        for (int i11 = 0; i11 < this.f101947c; i11++) {
            byte[] bArr = this.f101945a[i11];
            for (int i12 = 0; i12 < this.f101946b; i12++) {
                byte b11 = bArr[i12];
                if (b11 == 0) {
                    sb2.append(" 0");
                } else if (b11 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public C27072b(int i11, int i12) {
        this.f101945a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i12, i11);
        this.f101946b = i11;
        this.f101947c = i12;
    }
}
