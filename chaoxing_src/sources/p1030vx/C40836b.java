package p1030vx;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40836b {

    /* renamed from: a */
    public final byte[] f148594a;

    /* renamed from: b */
    public int f148595b = 0;

    /* renamed from: a */
    public void m165778a(boolean z11, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = this.f148595b;
            this.f148595b = i13 + 1;
            m165781d(i13, z11);
        }
    }

    /* renamed from: b */
    public byte[] m165779b(int i11) {
        int length = this.f148594a.length * i11;
        byte[] bArr = new byte[length];
        for (int i12 = 0; i12 < length; i12++) {
            bArr[i12] = this.f148594a[i12 / i11];
        }
        return bArr;
    }

    /* renamed from: c */
    public void m165780c(int i11, byte b11) {
        this.f148594a[i11] = b11;
    }

    /* renamed from: d */
    public final void m165781d(int i11, boolean z11) {
        this.f148594a[i11] = z11 ? (byte) 1 : (byte) 0;
    }

    public C40836b(int i11) {
        this.f148594a = new byte[i11];
    }
}
