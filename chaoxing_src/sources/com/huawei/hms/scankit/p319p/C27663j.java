package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27663j {

    /* renamed from: a */
    private final C27683l[] f104307a;

    /* renamed from: b */
    private int f104308b;

    /* renamed from: c */
    private final int f104309c;

    /* renamed from: d */
    private final int f104310d;

    /* renamed from: a */
    public C27683l m111505a() {
        int i11 = this.f104308b;
        if (i11 >= 0) {
            C27683l[] c27683lArr = this.f104307a;
            if (i11 < c27683lArr.length) {
                return c27683lArr[i11];
            }
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: b */
    public void m111507b() {
        this.f104308b++;
    }

    public C27663j(int i11, int i12) {
        this.f104307a = new C27683l[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            this.f104307a[i13] = new C27683l(((i12 + 4) * 17) + 1);
        }
        this.f104310d = i12 * 17;
        this.f104309c = i11;
        this.f104308b = -1;
    }

    /* renamed from: a */
    public byte[][] m111506a(int i11, int i12) {
        int i13 = this.f104309c * i12;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i13, this.f104310d * i11);
        for (int i14 = 0; i14 < i13; i14++) {
            bArr[(i13 - i14) - 1] = this.f104307a[i14 / i12].m111614a(i11);
        }
        return bArr;
    }
}
