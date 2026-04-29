package com.huawei.hms.scankit.p319p;

import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27728p4 {

    /* renamed from: a */
    private final int f104580a;

    /* renamed from: b */
    private final int f104581b;

    /* renamed from: a */
    public final int m111849a() {
        return this.f104581b;
    }

    /* renamed from: a */
    public abstract AbstractC27728p4 mo111303a(int i11, int i12, int i13, int i14);

    /* renamed from: a */
    public abstract byte[] mo111304a(int i11, byte[] bArr);

    /* renamed from: b */
    public abstract byte[] mo111305b();

    /* renamed from: c */
    public final int m111850c() {
        return this.f104580a;
    }

    public final String toString() {
        int i11 = this.f104580a;
        byte[] bArrMo111304a = new byte[i11];
        StringBuilder sb2 = new StringBuilder(this.f104581b * (i11 + 1));
        for (int i12 = 0; i12 < this.f104581b; i12++) {
            bArrMo111304a = mo111304a(i12, bArrMo111304a);
            for (int i13 = 0; i13 < this.f104580a; i13++) {
                int i14 = bArrMo111304a[i13] & 255;
                sb2.append(i14 < 64 ? '#' : i14 < 128 ? '+' : i14 < 192 ? '.' : C34207e.f129636e);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public AbstractC27728p4(int i11, int i12) {
        this.f104580a = i11;
        this.f104581b = i12;
    }
}
