package com.baidu.p088b.p089a;

import java.io.ObjectStreamField;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.baidu.b.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4048b implements Serializable, Cloneable {

    /* renamed from: a */
    static final /* synthetic */ boolean f8252a = true;

    /* renamed from: b */
    private static final ObjectStreamField[] f8253b = {new ObjectStreamField("bits", long[].class)};

    /* renamed from: c */
    private long[] f8254c;

    /* renamed from: d */
    private transient int f8255d;

    /* renamed from: e */
    private transient boolean f8256e;

    public C4048b() {
        this.f8255d = 0;
        this.f8256e = false;
        m9073g(64);
        this.f8256e = false;
    }

    /* renamed from: a */
    public static C4048b m9067a(long[] jArr) {
        int length = jArr.length;
        while (length > 0 && jArr[length - 1] == 0) {
            length--;
        }
        return new C4048b(Arrays.copyOf(jArr, length));
    }

    /* renamed from: f */
    private static int m9071f(int i9) {
        return i9 >> 6;
    }

    /* renamed from: b */
    public int m9082b() {
        int i9 = this.f8255d;
        if (i9 == 0) {
            return 0;
        }
        int i10 = i9 - 1;
        return (i10 * 64) + (64 - Long.numberOfLeadingZeros(this.f8254c[i10]));
    }

    /* renamed from: c */
    public int m9086c() {
        int iBitCount = 0;
        for (int i9 = 0; i9 < this.f8255d; i9++) {
            iBitCount += Long.bitCount(this.f8254c[i9]);
        }
        return iBitCount;
    }

    /* renamed from: d */
    public int m9090d(int i9) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + i9);
        }
        m9068d();
        int iM9071f = m9071f(i9);
        if (iM9071f >= this.f8255d) {
            return -1;
        }
        long j9 = this.f8254c[iM9071f] & ((-1) << i9);
        while (j9 == 0) {
            iM9071f++;
            if (iM9071f == this.f8255d) {
                return -1;
            }
            j9 = this.f8254c[iM9071f];
        }
        return (iM9071f * 64) + Long.numberOfTrailingZeros(j9);
    }

    /* renamed from: e */
    public int m9092e(int i9) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + i9);
        }
        m9068d();
        int iM9071f = m9071f(i9);
        if (iM9071f >= this.f8255d) {
            return i9;
        }
        long j9 = (~this.f8254c[iM9071f]) & ((-1) << i9);
        while (j9 == 0) {
            iM9071f++;
            int i10 = this.f8255d;
            if (iM9071f == i10) {
                return i10 * 64;
            }
            j9 = ~this.f8254c[iM9071f];
        }
        return (iM9071f * 64) + Long.numberOfTrailingZeros(j9);
    }

    public C4048b(int i9) {
        this.f8255d = 0;
        this.f8256e = false;
        if (i9 >= 0) {
            m9073g(i9);
            this.f8256e = true;
        } else {
            throw new NegativeArraySizeException("nbits < 0: " + i9);
        }
    }

    /* renamed from: d */
    private void m9068d() {
        int i9;
        int i10;
        boolean z9 = f8252a;
        if (!z9 && (i10 = this.f8255d) != 0 && this.f8254c[i10 - 1] == 0) {
            throw new AssertionError();
        }
        if (!z9 && ((i9 = this.f8255d) < 0 || i9 > this.f8254c.length)) {
            throw new AssertionError();
        }
        if (z9) {
            return;
        }
        int i11 = this.f8255d;
        long[] jArr = this.f8254c;
        if (i11 != jArr.length && jArr[i11] != 0) {
            throw new AssertionError();
        }
    }

    /* renamed from: e */
    private void m9070e() {
        int i9 = this.f8255d - 1;
        while (i9 >= 0 && this.f8254c[i9] == 0) {
            i9--;
        }
        this.f8255d = i9 + 1;
    }

    /* renamed from: f */
    private void m9072f() {
        int i9 = this.f8255d;
        long[] jArr = this.f8254c;
        if (i9 != jArr.length) {
            this.f8254c = Arrays.copyOf(jArr, i9);
            m9068d();
        }
    }

    /* renamed from: g */
    private void m9073g(int i9) {
        this.f8254c = new long[m9071f(i9 - 1) + 1];
    }

    /* renamed from: h */
    private void m9074h(int i9) {
        long[] jArr = this.f8254c;
        if (jArr.length < i9) {
            this.f8254c = Arrays.copyOf(this.f8254c, Math.max(jArr.length * 2, i9));
            this.f8256e = false;
        }
    }

    /* renamed from: i */
    private void m9075i(int i9) {
        int i10 = i9 + 1;
        if (this.f8255d < i10) {
            m9074h(i10);
            this.f8255d = i10;
        }
    }

    /* renamed from: a */
    public void m9076a(int i9) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + i9);
        }
        int iM9071f = m9071f(i9);
        m9075i(iM9071f);
        long[] jArr = this.f8254c;
        jArr[iM9071f] = jArr[iM9071f] | (1 << i9);
        m9068d();
    }

    /* renamed from: b */
    public void m9083b(int i9) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + i9);
        }
        int iM9071f = m9071f(i9);
        if (iM9071f >= this.f8255d) {
            return;
        }
        long[] jArr = this.f8254c;
        jArr[iM9071f] = jArr[iM9071f] & (~(1 << i9));
        m9070e();
        m9068d();
    }

    /* renamed from: c */
    public C4048b m9087c(int i9, int i10) {
        long j9;
        int i11 = i10;
        m9069d(i9, i10);
        m9068d();
        int iM9082b = m9082b();
        int i12 = 0;
        if (iM9082b <= i9 || i9 == i11) {
            return new C4048b(0);
        }
        if (i11 > iM9082b) {
            i11 = iM9082b;
        }
        int i13 = i11 - i9;
        C4048b c4048b = new C4048b(i13);
        int iM9071f = m9071f(i13 - 1);
        int i14 = iM9071f + 1;
        int iM9071f2 = m9071f(i9);
        int i15 = i9 & 63;
        boolean z9 = i15 == 0;
        while (i12 < iM9071f) {
            long[] jArr = c4048b.f8254c;
            long[] jArr2 = this.f8254c;
            jArr[i12] = z9 ? jArr2[iM9071f2] : (jArr2[iM9071f2] >>> i9) | (jArr2[iM9071f2 + 1] << (-i9));
            i12++;
            iM9071f2++;
        }
        long j10 = (-1) >>> (-i11);
        long[] jArr3 = c4048b.f8254c;
        if (((i11 - 1) & 63) < i15) {
            long[] jArr4 = this.f8254c;
            j9 = ((jArr4[iM9071f2 + 1] & j10) << (-i9)) | (jArr4[iM9071f2] >>> i9);
        } else {
            j9 = (this.f8254c[iM9071f2] & j10) >>> i9;
        }
        jArr3[iM9071f] = j9;
        c4048b.f8255d = i14;
        c4048b.m9070e();
        c4048b.m9068d();
        return c4048b;
    }

    public Object clone() {
        if (!this.f8256e) {
            m9072f();
        }
        try {
            C4048b c4048b = (C4048b) super.clone();
            c4048b.f8254c = (long[]) this.f8254c.clone();
            c4048b.m9068d();
            return c4048b;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4048b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4048b c4048b = (C4048b) obj;
        m9068d();
        c4048b.m9068d();
        if (this.f8255d != c4048b.f8255d) {
            return false;
        }
        for (int i9 = 0; i9 < this.f8255d; i9++) {
            if (this.f8254c[i9] != c4048b.f8254c[i9]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i9 = this.f8255d;
        long j9 = 1234;
        while (true) {
            int i10 = i9 - 1;
            if (i10 < 0) {
                return (int) (j9 ^ (j9 >> 32));
            }
            j9 ^= this.f8254c[i10] * i9;
            i9 = i10;
        }
    }

    private C4048b(long[] jArr) {
        this.f8255d = 0;
        this.f8256e = false;
        this.f8254c = jArr;
        this.f8255d = jArr.length;
        m9068d();
    }

    /* renamed from: d */
    private static void m9069d(int i9, int i10) {
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + i9);
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("toIndex < 0: " + i10);
        }
        if (i9 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i9 + " > toIndex: " + i10);
    }

    /* renamed from: a */
    public void m9077a(int i9, int i10) {
        m9069d(i9, i10);
        if (i9 == i10) {
            return;
        }
        int iM9071f = m9071f(i9);
        int iM9071f2 = m9071f(i10 - 1);
        m9075i(iM9071f2);
        long j9 = (-1) << i9;
        long j10 = (-1) >>> (-i10);
        if (iM9071f == iM9071f2) {
            long[] jArr = this.f8254c;
            jArr[iM9071f] = (j10 & j9) | jArr[iM9071f];
        } else {
            long[] jArr2 = this.f8254c;
            jArr2[iM9071f] = j9 | jArr2[iM9071f];
            while (true) {
                iM9071f++;
                if (iM9071f >= iM9071f2) {
                    break;
                } else {
                    this.f8254c[iM9071f] = -1;
                }
            }
            long[] jArr3 = this.f8254c;
            jArr3[iM9071f2] = j10 | jArr3[iM9071f2];
        }
        m9068d();
    }

    /* renamed from: b */
    public void m9084b(int i9, int i10) {
        int iM9071f;
        m9069d(i9, i10);
        if (i9 != i10 && (iM9071f = m9071f(i9)) < this.f8255d) {
            int iM9071f2 = m9071f(i10 - 1);
            if (iM9071f2 >= this.f8255d) {
                i10 = m9082b();
                iM9071f2 = this.f8255d - 1;
            }
            long j9 = (-1) << i9;
            long j10 = (-1) >>> (-i10);
            if (iM9071f == iM9071f2) {
                long[] jArr = this.f8254c;
                jArr[iM9071f] = (~(j10 & j9)) & jArr[iM9071f];
            } else {
                long[] jArr2 = this.f8254c;
                jArr2[iM9071f] = (~j9) & jArr2[iM9071f];
                while (true) {
                    iM9071f++;
                    if (iM9071f >= iM9071f2) {
                        break;
                    } else {
                        this.f8254c[iM9071f] = 0;
                    }
                }
                long[] jArr3 = this.f8254c;
                jArr3[iM9071f2] = (~j10) & jArr3[iM9071f2];
            }
            m9070e();
            m9068d();
        }
    }

    /* renamed from: c */
    public void m9088c(C4048b c4048b) {
        int iMin = Math.min(this.f8255d, c4048b.f8255d);
        int i9 = this.f8255d;
        int i10 = c4048b.f8255d;
        if (i9 < i10) {
            m9074h(i10);
            this.f8255d = c4048b.f8255d;
        }
        for (int i11 = 0; i11 < iMin; i11++) {
            long[] jArr = this.f8254c;
            jArr[i11] = jArr[i11] ^ c4048b.f8254c[i11];
        }
        int i12 = c4048b.f8255d;
        if (iMin < i12) {
            System.arraycopy(c4048b.f8254c, iMin, this.f8254c, iMin, i12 - iMin);
        }
        m9070e();
        m9068d();
    }

    public String toString() {
        int iM9086c;
        m9068d();
        int i9 = this.f8255d;
        if (i9 > 128) {
            iM9086c = m9086c();
        } else {
            iM9086c = i9 * 64;
        }
        StringBuilder sb = new StringBuilder((iM9086c * 6) + 2);
        sb.append('{');
        int iM9090d = m9090d(0);
        if (iM9090d != -1) {
            sb.append(iM9090d);
            int i10 = iM9090d + 1;
            while (true) {
                int iM9090d2 = m9090d(i10);
                if (iM9090d2 < 0) {
                    break;
                }
                int iM9092e = m9092e(iM9090d2);
                while (true) {
                    sb.append(", ");
                    sb.append(iM9090d2);
                    int i11 = iM9090d2 + 1;
                    if (i11 >= iM9092e) {
                        break;
                    }
                    iM9090d2 = i11;
                }
                i10 = iM9090d2 + 2;
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public void m9078a(int i9, int i10, boolean z9) {
        if (z9) {
            m9077a(i9, i10);
        } else {
            m9084b(i9, i10);
        }
    }

    /* renamed from: b */
    public void m9085b(C4048b c4048b) {
        if (this == c4048b) {
            return;
        }
        int iMin = Math.min(this.f8255d, c4048b.f8255d);
        int i9 = this.f8255d;
        int i10 = c4048b.f8255d;
        if (i9 < i10) {
            m9074h(i10);
            this.f8255d = c4048b.f8255d;
        }
        for (int i11 = 0; i11 < iMin; i11++) {
            long[] jArr = this.f8254c;
            jArr[i11] = jArr[i11] | c4048b.f8254c[i11];
        }
        if (iMin < c4048b.f8255d) {
            System.arraycopy(c4048b.f8254c, iMin, this.f8254c, iMin, this.f8255d - iMin);
        }
        m9068d();
    }

    /* renamed from: c */
    public boolean m9089c(int i9) {
        if (i9 >= 0) {
            m9068d();
            int iM9071f = m9071f(i9);
            return iM9071f < this.f8255d && (this.f8254c[iM9071f] & (1 << i9)) != 0;
        }
        throw new IndexOutOfBoundsException("bitIndex < 0: " + i9);
    }

    /* renamed from: d */
    public void m9091d(C4048b c4048b) {
        for (int iMin = Math.min(this.f8255d, c4048b.f8255d) - 1; iMin >= 0; iMin--) {
            long[] jArr = this.f8254c;
            jArr[iMin] = jArr[iMin] & (~c4048b.f8254c[iMin]);
        }
        m9070e();
        m9068d();
    }

    /* renamed from: a */
    public void m9079a(int i9, boolean z9) {
        if (z9) {
            m9076a(i9);
        } else {
            m9083b(i9);
        }
    }

    /* renamed from: a */
    public void m9080a(C4048b c4048b) {
        if (this == c4048b) {
            return;
        }
        while (true) {
            int i9 = this.f8255d;
            if (i9 <= c4048b.f8255d) {
                break;
            }
            long[] jArr = this.f8254c;
            int i10 = i9 - 1;
            this.f8255d = i10;
            jArr[i10] = 0;
        }
        for (int i11 = 0; i11 < this.f8255d; i11++) {
            long[] jArr2 = this.f8254c;
            jArr2[i11] = jArr2[i11] & c4048b.f8254c[i11];
        }
        m9070e();
        m9068d();
    }

    /* renamed from: a */
    public byte[] m9081a() {
        int i9 = this.f8255d;
        if (i9 == 0) {
            return new byte[0];
        }
        int i10 = i9 - 1;
        int i11 = i10 * 8;
        for (long j9 = this.f8254c[i10]; j9 != 0; j9 >>>= 8) {
            i11++;
        }
        byte[] bArr = new byte[i11];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        for (int i12 = 0; i12 < i10; i12++) {
            byteBufferOrder.putLong(this.f8254c[i12]);
        }
        for (long j10 = this.f8254c[i10]; j10 != 0; j10 >>>= 8) {
            byteBufferOrder.put((byte) (255 & j10));
        }
        return bArr;
    }
}
