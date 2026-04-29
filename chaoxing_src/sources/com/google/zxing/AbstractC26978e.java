package com.google.zxing;

import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC26978e {

    /* renamed from: a */
    public final int f101602a;

    /* renamed from: b */
    public final int f101603b;

    /* renamed from: c */
    public abstract byte[] mo108413c();

    /* renamed from: d */
    public abstract byte[] mo108414d(int i11, byte[] bArr);

    /* renamed from: g */
    public boolean mo108416g() {
        return false;
    }

    /* renamed from: h */
    public boolean mo108417h() {
        return false;
    }

    /* renamed from: a */
    public AbstractC26978e mo108412a(int i11, int i12, int i13, int i14) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    /* renamed from: b */
    public final int m108594b() {
        return this.f101603b;
    }

    /* renamed from: e */
    public final int m108595e() {
        return this.f101602a;
    }

    /* renamed from: f */
    public AbstractC26978e mo108415f() {
        return new C26955d(this);
    }

    /* renamed from: i */
    public AbstractC26978e mo108418i() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    /* renamed from: j */
    public AbstractC26978e mo108419j() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i11 = this.f101602a;
        byte[] bArrMo108414d = new byte[i11];
        StringBuilder sb2 = new StringBuilder(this.f101603b * (i11 + 1));
        for (int i12 = 0; i12 < this.f101603b; i12++) {
            bArrMo108414d = mo108414d(i12, bArrMo108414d);
            for (int i13 = 0; i13 < this.f101602a; i13++) {
                int i14 = bArrMo108414d[i13] & 255;
                sb2.append(i14 < 64 ? '#' : i14 < 128 ? '+' : i14 < 192 ? '.' : C34207e.f129636e);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public AbstractC26978e(int i11, int i12) {
        this.f101602a = i11;
        this.f101603b = i12;
    }
}
