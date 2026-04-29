package com.baidu.p121b.p122a;

import java.io.ObjectStreamField;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.baidu.b.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4574b implements Serializable, Cloneable {

    /* renamed from: a */
    static final /* synthetic */ boolean f9979a = true;

    /* renamed from: b */
    private static final ObjectStreamField[] f9980b = {new ObjectStreamField("bits", long[].class)};

    /* renamed from: c */
    private long[] f9981c;

    /* renamed from: d */
    private transient int f9982d;

    /* renamed from: e */
    private transient boolean f9983e;

    public C4574b() {
        this.f9982d = 0;
        this.f9983e = false;
        m12354g(64);
        this.f9983e = false;
    }

    /* renamed from: a */
    public static C4574b m12348a(long[] jArr) {
        int length = jArr.length;
        while (length > 0 && jArr[length - 1] == 0) {
            length--;
        }
        return new C4574b(Arrays.copyOf(jArr, length));
    }

    /* renamed from: f */
    private static int m12352f(int i11) {
        return i11 >> 6;
    }

    /* renamed from: b */
    public int m12363b() {
        int i11 = this.f9982d;
        if (i11 == 0) {
            return 0;
        }
        int i12 = i11 - 1;
        return (i12 * 64) + (64 - Long.numberOfLeadingZeros(this.f9981c[i12]));
    }

    /* renamed from: c */
    public int m12367c() {
        int iBitCount = 0;
        for (int i11 = 0; i11 < this.f9982d; i11++) {
            iBitCount += Long.bitCount(this.f9981c[i11]);
        }
        return iBitCount;
    }

    /* renamed from: d */
    public int m12371d(int i11) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + i11);
        }
        m12349d();
        int iM12352f = m12352f(i11);
        if (iM12352f >= this.f9982d) {
            return -1;
        }
        long j11 = this.f9981c[iM12352f] & ((-1) << i11);
        while (j11 == 0) {
            iM12352f++;
            if (iM12352f == this.f9982d) {
                return -1;
            }
            j11 = this.f9981c[iM12352f];
        }
        return (iM12352f * 64) + Long.numberOfTrailingZeros(j11);
    }

    /* renamed from: e */
    public int m12373e(int i11) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + i11);
        }
        m12349d();
        int iM12352f = m12352f(i11);
        if (iM12352f >= this.f9982d) {
            return i11;
        }
        long j11 = (~this.f9981c[iM12352f]) & ((-1) << i11);
        while (j11 == 0) {
            iM12352f++;
            int i12 = this.f9982d;
            if (iM12352f == i12) {
                return i12 * 64;
            }
            j11 = ~this.f9981c[iM12352f];
        }
        return (iM12352f * 64) + Long.numberOfTrailingZeros(j11);
    }

    public C4574b(int i11) {
        this.f9982d = 0;
        this.f9983e = false;
        if (i11 >= 0) {
            m12354g(i11);
            this.f9983e = true;
        } else {
            throw new NegativeArraySizeException("nbits < 0: " + i11);
        }
    }

    /* renamed from: d */
    private void m12349d() {
        int i11;
        int i12;
        boolean z11 = f9979a;
        if (!z11 && (i12 = this.f9982d) != 0 && this.f9981c[i12 - 1] == 0) {
            throw new AssertionError();
        }
        if (!z11 && ((i11 = this.f9982d) < 0 || i11 > this.f9981c.length)) {
            throw new AssertionError();
        }
        if (z11) {
            return;
        }
        int i13 = this.f9982d;
        long[] jArr = this.f9981c;
        if (i13 != jArr.length && jArr[i13] != 0) {
            throw new AssertionError();
        }
    }

    /* renamed from: e */
    private void m12351e() {
        int i11 = this.f9982d - 1;
        while (i11 >= 0 && this.f9981c[i11] == 0) {
            i11--;
        }
        this.f9982d = i11 + 1;
    }

    /* renamed from: f */
    private void m12353f() {
        int i11 = this.f9982d;
        long[] jArr = this.f9981c;
        if (i11 != jArr.length) {
            this.f9981c = Arrays.copyOf(jArr, i11);
            m12349d();
        }
    }

    /* renamed from: g */
    private void m12354g(int i11) {
        this.f9981c = new long[m12352f(i11 - 1) + 1];
    }

    /* renamed from: h */
    private void m12355h(int i11) {
        long[] jArr = this.f9981c;
        if (jArr.length < i11) {
            this.f9981c = Arrays.copyOf(this.f9981c, Math.max(jArr.length * 2, i11));
            this.f9983e = false;
        }
    }

    /* renamed from: i */
    private void m12356i(int i11) {
        int i12 = i11 + 1;
        if (this.f9982d < i12) {
            m12355h(i12);
            this.f9982d = i12;
        }
    }

    /* renamed from: a */
    public void m12357a(int i11) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + i11);
        }
        int iM12352f = m12352f(i11);
        m12356i(iM12352f);
        long[] jArr = this.f9981c;
        jArr[iM12352f] = jArr[iM12352f] | (1 << i11);
        m12349d();
    }

    /* renamed from: b */
    public void m12364b(int i11) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + i11);
        }
        int iM12352f = m12352f(i11);
        if (iM12352f >= this.f9982d) {
            return;
        }
        long[] jArr = this.f9981c;
        jArr[iM12352f] = jArr[iM12352f] & (~(1 << i11));
        m12351e();
        m12349d();
    }

    /* renamed from: c */
    public C4574b m12368c(int i11, int i12) {
        long j11;
        int i13 = i12;
        m12350d(i11, i12);
        m12349d();
        int iM12363b = m12363b();
        int i14 = 0;
        if (iM12363b <= i11 || i11 == i13) {
            return new C4574b(0);
        }
        if (i13 > iM12363b) {
            i13 = iM12363b;
        }
        int i15 = i13 - i11;
        C4574b c4574b = new C4574b(i15);
        int iM12352f = m12352f(i15 - 1);
        int i16 = iM12352f + 1;
        int iM12352f2 = m12352f(i11);
        int i17 = i11 & 63;
        boolean z11 = i17 == 0;
        while (i14 < iM12352f) {
            long[] jArr = c4574b.f9981c;
            long[] jArr2 = this.f9981c;
            jArr[i14] = z11 ? jArr2[iM12352f2] : (jArr2[iM12352f2] >>> i11) | (jArr2[iM12352f2 + 1] << (-i11));
            i14++;
            iM12352f2++;
        }
        long j12 = (-1) >>> (-i13);
        long[] jArr3 = c4574b.f9981c;
        if (((i13 - 1) & 63) < i17) {
            long[] jArr4 = this.f9981c;
            j11 = ((jArr4[iM12352f2 + 1] & j12) << (-i11)) | (jArr4[iM12352f2] >>> i11);
        } else {
            j11 = (this.f9981c[iM12352f2] & j12) >>> i11;
        }
        jArr3[iM12352f] = j11;
        c4574b.f9982d = i16;
        c4574b.m12351e();
        c4574b.m12349d();
        return c4574b;
    }

    public Object clone() {
        if (!this.f9983e) {
            m12353f();
        }
        try {
            C4574b c4574b = (C4574b) super.clone();
            c4574b.f9981c = (long[]) this.f9981c.clone();
            c4574b.m12349d();
            return c4574b;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4574b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4574b c4574b = (C4574b) obj;
        m12349d();
        c4574b.m12349d();
        if (this.f9982d != c4574b.f9982d) {
            return false;
        }
        for (int i11 = 0; i11 < this.f9982d; i11++) {
            if (this.f9981c[i11] != c4574b.f9981c[i11]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i11 = this.f9982d;
        long j11 = 1234;
        while (true) {
            int i12 = i11 - 1;
            if (i12 < 0) {
                return (int) (j11 ^ (j11 >> 32));
            }
            j11 ^= this.f9981c[i12] * i11;
            i11 = i12;
        }
    }

    private C4574b(long[] jArr) {
        this.f9982d = 0;
        this.f9983e = false;
        this.f9981c = jArr;
        this.f9982d = jArr.length;
        m12349d();
    }

    /* renamed from: d */
    private static void m12350d(int i11, int i12) {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + i11);
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException("toIndex < 0: " + i12);
        }
        if (i11 <= i12) {
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i11 + " > toIndex: " + i12);
    }

    /* renamed from: a */
    public void m12358a(int i11, int i12) {
        m12350d(i11, i12);
        if (i11 == i12) {
            return;
        }
        int iM12352f = m12352f(i11);
        int iM12352f2 = m12352f(i12 - 1);
        m12356i(iM12352f2);
        long j11 = (-1) << i11;
        long j12 = (-1) >>> (-i12);
        if (iM12352f == iM12352f2) {
            long[] jArr = this.f9981c;
            jArr[iM12352f] = (j12 & j11) | jArr[iM12352f];
        } else {
            long[] jArr2 = this.f9981c;
            jArr2[iM12352f] = j11 | jArr2[iM12352f];
            while (true) {
                iM12352f++;
                if (iM12352f >= iM12352f2) {
                    break;
                } else {
                    this.f9981c[iM12352f] = -1;
                }
            }
            long[] jArr3 = this.f9981c;
            jArr3[iM12352f2] = j12 | jArr3[iM12352f2];
        }
        m12349d();
    }

    /* renamed from: b */
    public void m12365b(int i11, int i12) {
        int iM12352f;
        m12350d(i11, i12);
        if (i11 != i12 && (iM12352f = m12352f(i11)) < this.f9982d) {
            int iM12352f2 = m12352f(i12 - 1);
            if (iM12352f2 >= this.f9982d) {
                i12 = m12363b();
                iM12352f2 = this.f9982d - 1;
            }
            long j11 = (-1) << i11;
            long j12 = (-1) >>> (-i12);
            if (iM12352f == iM12352f2) {
                long[] jArr = this.f9981c;
                jArr[iM12352f] = (~(j12 & j11)) & jArr[iM12352f];
            } else {
                long[] jArr2 = this.f9981c;
                jArr2[iM12352f] = (~j11) & jArr2[iM12352f];
                while (true) {
                    iM12352f++;
                    if (iM12352f >= iM12352f2) {
                        break;
                    } else {
                        this.f9981c[iM12352f] = 0;
                    }
                }
                long[] jArr3 = this.f9981c;
                jArr3[iM12352f2] = (~j12) & jArr3[iM12352f2];
            }
            m12351e();
            m12349d();
        }
    }

    /* renamed from: c */
    public void m12369c(C4574b c4574b) {
        int iMin = Math.min(this.f9982d, c4574b.f9982d);
        int i11 = this.f9982d;
        int i12 = c4574b.f9982d;
        if (i11 < i12) {
            m12355h(i12);
            this.f9982d = c4574b.f9982d;
        }
        for (int i13 = 0; i13 < iMin; i13++) {
            long[] jArr = this.f9981c;
            jArr[i13] = jArr[i13] ^ c4574b.f9981c[i13];
        }
        int i14 = c4574b.f9982d;
        if (iMin < i14) {
            System.arraycopy(c4574b.f9981c, iMin, this.f9981c, iMin, i14 - iMin);
        }
        m12351e();
        m12349d();
    }

    public String toString() {
        int iM12367c;
        m12349d();
        int i11 = this.f9982d;
        if (i11 > 128) {
            iM12367c = m12367c();
        } else {
            iM12367c = i11 * 64;
        }
        StringBuilder sb2 = new StringBuilder((iM12367c * 6) + 2);
        sb2.append('{');
        int iM12371d = m12371d(0);
        if (iM12371d != -1) {
            sb2.append(iM12371d);
            int i12 = iM12371d + 1;
            while (true) {
                int iM12371d2 = m12371d(i12);
                if (iM12371d2 < 0) {
                    break;
                }
                int iM12373e = m12373e(iM12371d2);
                while (true) {
                    sb2.append(", ");
                    sb2.append(iM12371d2);
                    int i13 = iM12371d2 + 1;
                    if (i13 >= iM12373e) {
                        break;
                    }
                    iM12371d2 = i13;
                }
                i12 = iM12371d2 + 2;
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* renamed from: a */
    public void m12359a(int i11, int i12, boolean z11) {
        if (z11) {
            m12358a(i11, i12);
        } else {
            m12365b(i11, i12);
        }
    }

    /* renamed from: b */
    public void m12366b(C4574b c4574b) {
        if (this == c4574b) {
            return;
        }
        int iMin = Math.min(this.f9982d, c4574b.f9982d);
        int i11 = this.f9982d;
        int i12 = c4574b.f9982d;
        if (i11 < i12) {
            m12355h(i12);
            this.f9982d = c4574b.f9982d;
        }
        for (int i13 = 0; i13 < iMin; i13++) {
            long[] jArr = this.f9981c;
            jArr[i13] = jArr[i13] | c4574b.f9981c[i13];
        }
        if (iMin < c4574b.f9982d) {
            System.arraycopy(c4574b.f9981c, iMin, this.f9981c, iMin, this.f9982d - iMin);
        }
        m12349d();
    }

    /* renamed from: c */
    public boolean m12370c(int i11) {
        if (i11 >= 0) {
            m12349d();
            int iM12352f = m12352f(i11);
            return iM12352f < this.f9982d && (this.f9981c[iM12352f] & (1 << i11)) != 0;
        }
        throw new IndexOutOfBoundsException("bitIndex < 0: " + i11);
    }

    /* renamed from: d */
    public void m12372d(C4574b c4574b) {
        for (int iMin = Math.min(this.f9982d, c4574b.f9982d) - 1; iMin >= 0; iMin--) {
            long[] jArr = this.f9981c;
            jArr[iMin] = jArr[iMin] & (~c4574b.f9981c[iMin]);
        }
        m12351e();
        m12349d();
    }

    /* renamed from: a */
    public void m12360a(int i11, boolean z11) {
        if (z11) {
            m12357a(i11);
        } else {
            m12364b(i11);
        }
    }

    /* renamed from: a */
    public void m12361a(C4574b c4574b) {
        if (this == c4574b) {
            return;
        }
        while (true) {
            int i11 = this.f9982d;
            if (i11 <= c4574b.f9982d) {
                break;
            }
            long[] jArr = this.f9981c;
            int i12 = i11 - 1;
            this.f9982d = i12;
            jArr[i12] = 0;
        }
        for (int i13 = 0; i13 < this.f9982d; i13++) {
            long[] jArr2 = this.f9981c;
            jArr2[i13] = jArr2[i13] & c4574b.f9981c[i13];
        }
        m12351e();
        m12349d();
    }

    /* renamed from: a */
    public byte[] m12362a() {
        int i11 = this.f9982d;
        if (i11 == 0) {
            return new byte[0];
        }
        int i12 = i11 - 1;
        int i13 = i12 * 8;
        for (long j11 = this.f9981c[i12]; j11 != 0; j11 >>>= 8) {
            i13++;
        }
        byte[] bArr = new byte[i13];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        for (int i14 = 0; i14 < i12; i14++) {
            byteBufferOrder.putLong(this.f9981c[i14]);
        }
        for (long j12 = this.f9981c[i12]; j12 != 0; j12 >>>= 8) {
            byteBufferOrder.put((byte) (255 & j12));
        }
        return bArr;
    }
}
