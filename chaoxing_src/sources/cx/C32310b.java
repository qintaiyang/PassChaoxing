package cx;

import com.google.protobuf.micro.InvalidProtocolBufferMicroException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C32310b {

    /* renamed from: l */
    public static final int f124850l = 64;

    /* renamed from: m */
    public static final int f124851m = 67108864;

    /* renamed from: n */
    public static final int f124852n = 4096;

    /* renamed from: a */
    public final byte[] f124853a;

    /* renamed from: b */
    public int f124854b;

    /* renamed from: c */
    public int f124855c;

    /* renamed from: d */
    public int f124856d;

    /* renamed from: e */
    public final InputStream f124857e;

    /* renamed from: f */
    public int f124858f;

    /* renamed from: g */
    public int f124859g;

    /* renamed from: h */
    public int f124860h;

    /* renamed from: i */
    public int f124861i;

    /* renamed from: j */
    public int f124862j;

    /* renamed from: k */
    public int f124863k;

    public C32310b(byte[] bArr, int i11, int i12) {
        this.f124860h = Integer.MAX_VALUE;
        this.f124862j = 64;
        this.f124863k = 67108864;
        this.f124853a = bArr;
        this.f124854b = i12 + i11;
        this.f124856d = i11;
        this.f124857e = null;
    }

    /* renamed from: A */
    public static int m131686A(InputStream inputStream) throws IOException {
        int i11 = 0;
        int i12 = 0;
        while (i11 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            i12 |= (i13 & 127) << i11;
            if ((i13 & 128) == 0) {
                return i12;
            }
            i11 += 7;
        }
        while (i11 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            if ((i14 & 128) == 0) {
                return i12;
            }
            i11 += 7;
        }
        throw InvalidProtocolBufferMicroException.malformedVarint();
    }

    /* renamed from: c */
    public static long m131688c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* renamed from: g */
    public static C32310b m131690g(byte[] bArr) {
        return m131691h(bArr, 0, bArr.length);
    }

    /* renamed from: B */
    public long m131692B() throws IOException {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            j11 |= (r3 & Byte.MAX_VALUE) << i11;
            if ((m131725v() & 128) == 0) {
                return j11;
            }
        }
        throw InvalidProtocolBufferMicroException.malformedVarint();
    }

    /* renamed from: M */
    public void m131703M() {
        this.f124859g = 0;
    }

    /* renamed from: b */
    public static int m131687b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* renamed from: f */
    public static C32310b m131689f(InputStream inputStream) {
        return new C32310b(inputStream);
    }

    /* renamed from: h */
    public static C32310b m131691h(byte[] bArr, int i11, int i12) {
        return new C32310b(bArr, i11, i12);
    }

    /* renamed from: K */
    public final void m131701K() {
        int i11 = this.f124854b + this.f124855c;
        this.f124854b = i11;
        int i12 = this.f124859g + i11;
        int i13 = this.f124860h;
        if (i12 <= i13) {
            this.f124855c = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f124855c = i14;
        this.f124854b = i11 - i14;
    }

    /* renamed from: L */
    public final boolean m131702L(boolean z11) throws IOException {
        int i11 = this.f124856d;
        int i12 = this.f124854b;
        if (i11 < i12) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i13 = this.f124859g;
        if (i13 + i12 == this.f124860h) {
            if (z11) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            return false;
        }
        this.f124859g = i13 + i12;
        this.f124856d = 0;
        InputStream inputStream = this.f124857e;
        int i14 = inputStream == null ? -1 : inputStream.read(this.f124853a);
        this.f124854b = i14;
        if (i14 == 0 || i14 < -1) {
            throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f124854b + "\nThe InputStream implementation is buggy.");
        }
        if (i14 == -1) {
            this.f124854b = 0;
            if (z11) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            return false;
        }
        m131701K();
        int i15 = this.f124859g + this.f124854b + this.f124855c;
        if (i15 > this.f124863k || i15 < 0) {
            throw InvalidProtocolBufferMicroException.sizeLimitExceeded();
        }
        return true;
    }

    /* renamed from: N */
    public int m131704N(int i11) {
        if (i11 >= 0) {
            int i12 = this.f124862j;
            this.f124862j = i11;
            return i12;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i11);
    }

    /* renamed from: O */
    public int m131705O(int i11) {
        if (i11 >= 0) {
            int i12 = this.f124863k;
            this.f124863k = i11;
            return i12;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i11);
    }

    /* renamed from: R */
    public void m131708R(int i11) throws IOException {
        if (i11 < 0) {
            throw InvalidProtocolBufferMicroException.negativeSize();
        }
        int i12 = this.f124859g;
        int i13 = this.f124856d;
        int i14 = i12 + i13 + i11;
        int i15 = this.f124860h;
        if (i14 > i15) {
            m131708R((i15 - i12) - i13);
            throw InvalidProtocolBufferMicroException.truncatedMessage();
        }
        int i16 = this.f124854b;
        if (i11 <= i16 - i13) {
            this.f124856d = i13 + i11;
            return;
        }
        int i17 = i16 - i13;
        this.f124859g = i12 + i16;
        this.f124856d = 0;
        this.f124854b = 0;
        while (i17 < i11) {
            InputStream inputStream = this.f124857e;
            int iSkip = inputStream == null ? -1 : (int) inputStream.skip(i11 - i17);
            if (iSkip <= 0) {
                throw InvalidProtocolBufferMicroException.truncatedMessage();
            }
            i17 += iSkip;
            this.f124859g += iSkip;
        }
    }

    /* renamed from: a */
    public void m131709a(int i11) throws InvalidProtocolBufferMicroException {
        if (this.f124858f != i11) {
            throw InvalidProtocolBufferMicroException.invalidEndTag();
        }
    }

    /* renamed from: d */
    public int m131710d() {
        int i11 = this.f124860h;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - (this.f124859g + this.f124856d);
    }

    /* renamed from: e */
    public boolean m131711e() throws IOException {
        return this.f124856d == this.f124854b && !m131702L(false);
    }

    /* renamed from: i */
    public void m131712i(int i11) {
        this.f124860h = i11;
        m131701K();
    }

    /* renamed from: j */
    public int m131713j(int i11) throws InvalidProtocolBufferMicroException {
        if (i11 < 0) {
            throw InvalidProtocolBufferMicroException.negativeSize();
        }
        int i12 = i11 + this.f124859g + this.f124856d;
        int i13 = this.f124860h;
        if (i12 > i13) {
            throw InvalidProtocolBufferMicroException.truncatedMessage();
        }
        this.f124860h = i12;
        m131701K();
        return i13;
    }

    /* renamed from: r */
    public void m131721r(AbstractC32311c abstractC32311c, int i11) throws IOException {
        int i12 = this.f124861i;
        if (i12 >= this.f124862j) {
            throw InvalidProtocolBufferMicroException.recursionLimitExceeded();
        }
        this.f124861i = i12 + 1;
        abstractC32311c.mergeFrom(this);
        m131709a(C32312d.m131732c(i11, 4));
        this.f124861i--;
    }

    /* renamed from: v */
    public byte m131725v() throws IOException {
        if (this.f124856d == this.f124854b) {
            m131702L(true);
        }
        byte[] bArr = this.f124853a;
        int i11 = this.f124856d;
        this.f124856d = i11 + 1;
        return bArr[i11];
    }

    /* renamed from: w */
    public byte[] m131726w(int i11) throws IOException {
        if (i11 < 0) {
            throw InvalidProtocolBufferMicroException.negativeSize();
        }
        int i12 = this.f124859g;
        int i13 = this.f124856d;
        int i14 = i12 + i13 + i11;
        int i15 = this.f124860h;
        if (i14 > i15) {
            m131708R((i15 - i12) - i13);
            throw InvalidProtocolBufferMicroException.truncatedMessage();
        }
        int i16 = this.f124854b;
        if (i11 <= i16 - i13) {
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f124853a, i13, bArr, 0, i11);
            this.f124856d += i11;
            return bArr;
        }
        if (i11 >= 4096) {
            this.f124859g = i12 + i16;
            this.f124856d = 0;
            this.f124854b = 0;
            int length = i16 - i13;
            int i17 = i11 - length;
            Vector vector = new Vector();
            while (i17 > 0) {
                int iMin = Math.min(i17, 4096);
                byte[] bArr2 = new byte[iMin];
                int i18 = 0;
                while (i18 < iMin) {
                    InputStream inputStream = this.f124857e;
                    int i19 = inputStream == null ? -1 : inputStream.read(bArr2, i18, iMin - i18);
                    if (i19 == -1) {
                        throw InvalidProtocolBufferMicroException.truncatedMessage();
                    }
                    this.f124859g += i19;
                    i18 += i19;
                }
                i17 -= iMin;
                vector.addElement(bArr2);
            }
            byte[] bArr3 = new byte[i11];
            System.arraycopy(this.f124853a, i13, bArr3, 0, length);
            for (int i21 = 0; i21 < vector.size(); i21++) {
                byte[] bArr4 = (byte[]) vector.elementAt(i21);
                System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
                length += bArr4.length;
            }
            return bArr3;
        }
        byte[] bArr5 = new byte[i11];
        int i22 = i16 - i13;
        System.arraycopy(this.f124853a, i13, bArr5, 0, i22);
        this.f124856d = this.f124854b;
        m131702L(true);
        while (true) {
            int i23 = i11 - i22;
            int i24 = this.f124854b;
            if (i23 <= i24) {
                System.arraycopy(this.f124853a, 0, bArr5, i22, i23);
                this.f124856d = i23;
                return bArr5;
            }
            System.arraycopy(this.f124853a, 0, bArr5, i22, i24);
            int i25 = this.f124854b;
            i22 += i25;
            this.f124856d = i25;
            m131702L(true);
        }
    }

    /* renamed from: C */
    public int m131693C() throws IOException {
        return m131727x();
    }

    /* renamed from: D */
    public long m131694D() throws IOException {
        return m131728y();
    }

    /* renamed from: E */
    public int m131695E() throws IOException {
        return m131687b(m131729z());
    }

    /* renamed from: F */
    public long m131696F() throws IOException {
        return m131688c(m131692B());
    }

    /* renamed from: G */
    public String m131697G() throws IOException {
        int iM131729z = m131729z();
        int i11 = this.f124854b;
        int i12 = this.f124856d;
        if (iM131729z <= i11 - i12 && iM131729z > 0) {
            String str = new String(this.f124853a, i12, iM131729z, "UTF-8");
            this.f124856d += iM131729z;
            return str;
        }
        return new String(m131726w(iM131729z), "UTF-8");
    }

    /* renamed from: H */
    public int m131698H() throws IOException {
        if (m131711e()) {
            this.f124858f = 0;
            return 0;
        }
        int iM131729z = m131729z();
        this.f124858f = iM131729z;
        if (iM131729z != 0) {
            return iM131729z;
        }
        throw InvalidProtocolBufferMicroException.invalidTag();
    }

    /* renamed from: I */
    public int m131699I() throws IOException {
        return m131729z();
    }

    /* renamed from: J */
    public long m131700J() throws IOException {
        return m131692B();
    }

    /* renamed from: P */
    public boolean m131706P(int i11) throws IOException {
        int iM131731b = C32312d.m131731b(i11);
        if (iM131731b != 0) {
            if (iM131731b != 1) {
                if (iM131731b != 2) {
                    if (iM131731b != 3) {
                        if (iM131731b != 4) {
                            if (iM131731b == 5) {
                                m131727x();
                                return true;
                            }
                            throw InvalidProtocolBufferMicroException.invalidWireType();
                        }
                        return false;
                    }
                    m131707Q();
                    m131709a(C32312d.m131732c(C32312d.m131730a(i11), 4));
                    return true;
                }
                m131708R(m131729z());
                return true;
            }
            m131728y();
            return true;
        }
        m131722s();
        return true;
    }

    /* renamed from: Q */
    public void m131707Q() throws IOException {
        int iM131698H;
        do {
            iM131698H = m131698H();
            if (iM131698H == 0) {
                return;
            }
        } while (m131706P(iM131698H));
    }

    /* renamed from: k */
    public boolean m131714k() throws IOException {
        if (m131729z() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public C32309a m131715l() throws IOException {
        int iM131729z = m131729z();
        int i11 = this.f124854b;
        int i12 = this.f124856d;
        if (iM131729z <= i11 - i12 && iM131729z > 0) {
            C32309a c32309aM131676d = C32309a.m131676d(this.f124853a, i12, iM131729z);
            this.f124856d += iM131729z;
            return c32309aM131676d;
        }
        return C32309a.m131675c(m131726w(iM131729z));
    }

    /* renamed from: m */
    public double m131716m() throws IOException {
        return Double.longBitsToDouble(m131728y());
    }

    /* renamed from: n */
    public int m131717n() throws IOException {
        return m131729z();
    }

    /* renamed from: o */
    public int m131718o() throws IOException {
        return m131727x();
    }

    /* renamed from: p */
    public long m131719p() throws IOException {
        return m131728y();
    }

    /* renamed from: q */
    public float m131720q() throws IOException {
        return Float.intBitsToFloat(m131727x());
    }

    /* renamed from: s */
    public int m131722s() throws IOException {
        return m131729z();
    }

    /* renamed from: t */
    public long m131723t() throws IOException {
        return m131692B();
    }

    /* renamed from: u */
    public void m131724u(AbstractC32311c abstractC32311c) throws IOException {
        int iM131729z = m131729z();
        if (this.f124861i < this.f124862j) {
            int iM131713j = m131713j(iM131729z);
            this.f124861i++;
            abstractC32311c.mergeFrom(this);
            m131709a(0);
            this.f124861i--;
            m131712i(iM131713j);
            return;
        }
        throw InvalidProtocolBufferMicroException.recursionLimitExceeded();
    }

    /* renamed from: x */
    public int m131727x() throws IOException {
        return (m131725v() & 255) | ((m131725v() & 255) << 8) | ((m131725v() & 255) << 16) | ((m131725v() & 255) << 24);
    }

    /* renamed from: y */
    public long m131728y() throws IOException {
        return ((m131725v() & 255) << 8) | (m131725v() & 255) | ((m131725v() & 255) << 16) | ((m131725v() & 255) << 24) | ((m131725v() & 255) << 32) | ((m131725v() & 255) << 40) | ((m131725v() & 255) << 48) | ((m131725v() & 255) << 56);
    }

    /* renamed from: z */
    public int m131729z() throws IOException {
        int i11;
        byte bM131725v = m131725v();
        if (bM131725v >= 0) {
            return bM131725v;
        }
        int i12 = bM131725v & Byte.MAX_VALUE;
        byte bM131725v2 = m131725v();
        if (bM131725v2 >= 0) {
            i11 = bM131725v2 << 7;
        } else {
            i12 |= (bM131725v2 & Byte.MAX_VALUE) << 7;
            byte bM131725v3 = m131725v();
            if (bM131725v3 >= 0) {
                i11 = bM131725v3 << 14;
            } else {
                i12 |= (bM131725v3 & Byte.MAX_VALUE) << 14;
                byte bM131725v4 = m131725v();
                if (bM131725v4 >= 0) {
                    i11 = bM131725v4 << 21;
                } else {
                    int i13 = i12 | ((bM131725v4 & Byte.MAX_VALUE) << 21);
                    byte bM131725v5 = m131725v();
                    int i14 = i13 | (bM131725v5 << 28);
                    if (bM131725v5 < 0) {
                        for (int i15 = 0; i15 < 5; i15++) {
                            if (m131725v() < 0) {
                            }
                        }
                        throw InvalidProtocolBufferMicroException.malformedVarint();
                    }
                    return i14;
                }
            }
        }
        return i12 | i11;
    }

    public C32310b(InputStream inputStream) {
        this.f124860h = Integer.MAX_VALUE;
        this.f124862j = 64;
        this.f124863k = 67108864;
        this.f124853a = new byte[4096];
        this.f124854b = 0;
        this.f124856d = 0;
        this.f124857e = inputStream;
    }
}
