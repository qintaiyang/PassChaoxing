package p1030vx;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40835a {

    /* renamed from: a */
    public final C40836b[] f148590a;

    /* renamed from: b */
    public int f148591b;

    /* renamed from: c */
    public final int f148592c;

    /* renamed from: d */
    public final int f148593d;

    /* renamed from: b */
    public byte[][] m165774b() {
        return m165775c(1, 1);
    }

    /* renamed from: a */
    public C40836b m165773a() {
        return this.f148590a[this.f148591b];
    }

    /* renamed from: c */
    public byte[][] m165775c(int i11, int i12) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f148592c * i12, this.f148593d * i11);
        int i13 = this.f148592c * i12;
        for (int i14 = 0; i14 < i13; i14++) {
            bArr[(i13 - i14) - 1] = this.f148590a[i14 / i12].m165779b(i11);
        }
        return bArr;
    }

    /* renamed from: d */
    public void m165776d(int i11, int i12, byte b11) {
        this.f148590a[i12].m165780c(i11, b11);
    }

    /* renamed from: e */
    public void m165777e() {
        this.f148591b++;
    }

    public C40835a(int i11, int i12) {
        C40836b[] c40836bArr = new C40836b[i11];
        this.f148590a = c40836bArr;
        int length = c40836bArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            this.f148590a[i13] = new C40836b(((i12 + 4) * 17) + 1);
        }
        this.f148593d = i12 * 17;
        this.f148592c = i11;
        this.f148591b = -1;
    }
}
