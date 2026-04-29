package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27594c0 {

    /* renamed from: a */
    private final byte[][] f103954a;

    /* renamed from: b */
    private final int f103955b;

    /* renamed from: c */
    private final int f103956c;

    /* renamed from: a */
    public byte m111140a(int i11, int i12) {
        if (C27795w7.m112307a(this.f103954a, i12) && C27795w7.m112303a(this.f103954a[i12], i11)) {
            return this.f103954a[i12][i11];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: b */
    public int m111145b() {
        return this.f103956c;
    }

    /* renamed from: c */
    public int m111146c() {
        return this.f103955b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f103955b * 2 * this.f103956c) + 2);
        for (int i11 = 0; i11 < this.f103956c; i11++) {
            byte[] bArr = this.f103954a[i11];
            for (int i12 = 0; i12 < this.f103955b; i12++) {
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

    public C27594c0(int i11, int i12) {
        this.f103954a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i12, i11);
        this.f103955b = i11;
        this.f103956c = i12;
    }

    /* renamed from: a */
    public byte[][] m111144a() {
        return this.f103954a;
    }

    /* renamed from: a */
    public void m111142a(int i11, int i12, int i13) {
        if (C27795w7.m112307a(this.f103954a, i12) && C27795w7.m112303a(this.f103954a[i12], i11)) {
            this.f103954a[i12][i11] = (byte) i13;
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: a */
    public void m111143a(int i11, int i12, boolean z11) {
        if (C27795w7.m112307a(this.f103954a, i12) && C27795w7.m112303a(this.f103954a[i12], i11)) {
            this.f103954a[i12][i11] = z11 ? (byte) 1 : (byte) 0;
            return;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: a */
    public void m111141a(byte b11) {
        for (byte[] bArr : this.f103954a) {
            Arrays.fill(bArr, b11);
        }
    }
}
