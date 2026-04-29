package y70;

import e80.C32760j0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y70.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41604c {

    /* renamed from: a */
    public C41606e f151036a;

    /* renamed from: b */
    public InterfaceC41607f f151037b;

    public C41604c(C41606e c41606e) {
        this(c41606e, null);
    }

    /* renamed from: b */
    public final byte[] m168452b(InterfaceC41607f interfaceC41607f, byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] bArr2 = bArr;
        int iMo168445a = interfaceC41607f.mo168445a();
        int iM168455e = m168455e(i12, iMo168445a);
        int i13 = i12 - ((iM168455e - 1) * iMo168445a);
        byte[] bArr3 = new byte[iM168455e * iMo168445a];
        int i14 = 0;
        for (int i15 = 1; i15 <= iM168455e; i15++) {
            m168453c(bArr3, i14, interfaceC41607f, bArr2, i11, i15);
            i14 += iMo168445a;
        }
        if (i13 >= iMo168445a) {
            return bArr3;
        }
        byte[] bArr4 = new byte[i12];
        System.arraycopy(bArr3, 0, bArr4, 0, i12);
        return bArr4;
    }

    /* renamed from: j */
    public final void m168460j(byte[] bArr, byte[] bArr2) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
        }
    }

    public C41604c(C41606e c41606e, InterfaceC41607f interfaceC41607f) {
        this.f151036a = c41606e;
        this.f151037b = interfaceC41607f;
    }

    /* renamed from: a */
    public void m168451a(byte[] bArr, int i11, int i12) {
        bArr[i11] = (byte) (i12 / 16777216);
        bArr[i11 + 1] = (byte) (i12 / 65536);
        bArr[i11 + 2] = (byte) (i12 / 256);
        bArr[i11 + 3] = (byte) i12;
    }

    /* renamed from: d */
    public final void m168454d(byte[] bArr) {
        if (this.f151037b == null) {
            this.f151037b = new C41603b(this.f151036a.m168464b());
        }
        this.f151037b.mo168446b(bArr);
    }

    /* renamed from: e */
    public final int m168455e(int i11, int i12) {
        return (i11 / i12) + (i11 % i12 > 0 ? 1 : 0);
    }

    /* renamed from: g */
    public C41606e m168457g() {
        return this.f151036a;
    }

    /* renamed from: h */
    public void m168458h(C41606e c41606e) {
        this.f151036a = c41606e;
    }

    /* renamed from: i */
    public void m168459i(InterfaceC41607f interfaceC41607f) {
        this.f151037b = interfaceC41607f;
    }

    /* renamed from: c */
    public final void m168453c(byte[] bArr, int i11, InterfaceC41607f interfaceC41607f, byte[] bArr2, int i12, int i13) {
        int iMo168445a = interfaceC41607f.mo168445a();
        byte[] bArr3 = new byte[iMo168445a];
        byte[] bArrMo168447c = new byte[bArr2.length + 4];
        System.arraycopy(bArr2, 0, bArrMo168447c, 0, bArr2.length);
        m168451a(bArrMo168447c, bArr2.length, i13);
        for (int i14 = 0; i14 < i12; i14++) {
            bArrMo168447c = interfaceC41607f.mo168447c(bArrMo168447c);
            m168460j(bArr3, bArrMo168447c);
        }
        System.arraycopy(bArr3, 0, bArr, i11, iMo168445a);
    }

    /* renamed from: f */
    public byte[] m168456f(char[] cArr, int i11, boolean z11) {
        cArr.getClass();
        m168454d(C32760j0.m133211a(cArr, z11));
        if (i11 == 0) {
            i11 = this.f151037b.mo168445a();
        }
        return m168452b(this.f151037b, this.f151036a.m168467e(), this.f151036a.m168466d(), i11);
    }
}
