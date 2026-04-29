package cx;

import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C32309a {

    /* renamed from: c */
    public static final C32309a f124847c = new C32309a(new byte[0]);

    /* renamed from: a */
    public final byte[] f124848a;

    /* renamed from: b */
    public volatile int f124849b = 0;

    /* renamed from: c */
    public static C32309a m131675c(byte[] bArr) {
        return m131676d(bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C32309a)) {
            return false;
        }
        byte[] bArr = this.f124848a;
        int length = bArr.length;
        byte[] bArr2 = ((C32309a) obj).f124848a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static C32309a m131674b(String str, String str2) throws UnsupportedEncodingException {
        return new C32309a(str.getBytes(str2));
    }

    /* renamed from: d */
    public static C32309a m131676d(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return new C32309a(bArr2);
    }

    /* renamed from: e */
    public static C32309a m131677e(String str) {
        try {
            return new C32309a(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported?");
        }
    }

    /* renamed from: a */
    public byte m131678a(int i11) {
        return this.f124848a[i11];
    }

    /* renamed from: f */
    public void m131679f(byte[] bArr, int i11) {
        byte[] bArr2 = this.f124848a;
        System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
    }

    /* renamed from: g */
    public void m131680g(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f124848a, i11, bArr, i12, i13);
    }

    /* renamed from: h */
    public boolean m131681h() {
        return this.f124848a.length == 0;
    }

    public int hashCode() {
        int i11 = this.f124849b;
        if (i11 != 0) {
            return i11;
        }
        byte[] bArr = this.f124848a;
        int length = bArr.length;
        for (byte b11 : bArr) {
            length = (length * 31) + b11;
        }
        if (length == 0) {
            length = 1;
        }
        this.f124849b = length;
        return length;
    }

    /* renamed from: i */
    public int m131682i() {
        return this.f124848a.length;
    }

    /* renamed from: j */
    public byte[] m131683j() {
        byte[] bArr = this.f124848a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    /* renamed from: k */
    public String m131684k(String str) throws UnsupportedEncodingException {
        return new String(this.f124848a, str);
    }

    /* renamed from: l */
    public String m131685l() {
        try {
            return new String(this.f124848a, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported?");
        }
    }

    public C32309a(byte[] bArr) {
        this.f124848a = bArr;
    }
}
