package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC36236n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36227e {

    /* renamed from: a */
    public final byte[] f135450a;

    /* renamed from: b */
    public final boolean f135451b;

    /* renamed from: c */
    public int f135452c;

    /* renamed from: d */
    public int f135453d;

    /* renamed from: e */
    public int f135454e;

    /* renamed from: f */
    public final InputStream f135455f;

    /* renamed from: g */
    public int f135456g;

    /* renamed from: h */
    public boolean f135457h;

    /* renamed from: i */
    public int f135458i;

    /* renamed from: j */
    public int f135459j;

    /* renamed from: k */
    public int f135460k;

    /* renamed from: l */
    public int f135461l;

    /* renamed from: m */
    public int f135462m;

    /* renamed from: n */
    public a f135463n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.e$a */
    public interface a {
        /* renamed from: a */
        void m147571a();
    }

    public C36227e(InputStream inputStream) {
        this.f135457h = false;
        this.f135459j = Integer.MAX_VALUE;
        this.f135461l = 64;
        this.f135462m = 67108864;
        this.f135463n = null;
        this.f135450a = new byte[4096];
        this.f135452c = 0;
        this.f135454e = 0;
        this.f135458i = 0;
        this.f135455f = inputStream;
        this.f135451b = false;
    }

    /* renamed from: c */
    public static long m147527c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* renamed from: B */
    public static int m147525B(int i11, InputStream inputStream) throws IOException {
        if ((i11 & 128) == 0) {
            return i11;
        }
        int i12 = i11 & 127;
        int i13 = 7;
        while (i13 < 32) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i12 |= (i14 & 127) << i13;
            if ((i14 & 128) == 0) {
                return i12;
            }
            i13 += 7;
        }
        while (i13 < 64) {
            int i15 = inputStream.read();
            if (i15 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i15 & 128) == 0) {
                return i12;
            }
            i13 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    /* renamed from: b */
    public static int m147526b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* renamed from: g */
    public static C36227e m147528g(InputStream inputStream) {
        return new C36227e(inputStream);
    }

    /* renamed from: h */
    public static C36227e m147529h(C36235m c36235m) {
        C36227e c36227e = new C36227e(c36235m);
        try {
            c36227e.m147554j(c36235m.size());
            return c36227e;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: A */
    public int m147530A() throws IOException {
        int i11;
        int i12 = this.f135454e;
        int i13 = this.f135452c;
        if (i13 != i12) {
            byte[] bArr = this.f135450a;
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 >= 0) {
                this.f135454e = i14;
                return b11;
            }
            if (i13 - i14 >= 9) {
                int i15 = i12 + 2;
                int i16 = (bArr[i14] << 7) ^ b11;
                long j11 = i16;
                if (j11 < 0) {
                    i11 = (int) ((-128) ^ j11);
                } else {
                    int i17 = i12 + 3;
                    int i18 = (bArr[i15] << 14) ^ i16;
                    long j12 = i18;
                    if (j12 >= 0) {
                        i11 = (int) (16256 ^ j12);
                    } else {
                        int i19 = i12 + 4;
                        long j13 = i18 ^ (bArr[i17] << 21);
                        if (j13 < 0) {
                            i11 = (int) ((-2080896) ^ j13);
                        } else {
                            i17 = i12 + 5;
                            int i21 = (int) ((r1 ^ (r3 << 28)) ^ 266354560);
                            if (bArr[i19] < 0) {
                                i19 = i12 + 6;
                                if (bArr[i17] < 0) {
                                    i17 = i12 + 7;
                                    if (bArr[i19] < 0) {
                                        i19 = i12 + 8;
                                        if (bArr[i17] < 0) {
                                            i17 = i12 + 9;
                                            if (bArr[i19] < 0) {
                                                int i22 = i12 + 10;
                                                if (bArr[i17] >= 0) {
                                                    i15 = i22;
                                                    i11 = i21;
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = i21;
                            }
                            i11 = i21;
                        }
                        i15 = i19;
                    }
                    i15 = i17;
                }
                this.f135454e = i15;
                return i11;
            }
        }
        return (int) m147532D();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        if (r2[r7] < 0) goto L40;
     */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long m147531C() throws IOException {
        long j11;
        long j12;
        long j13;
        int i11 = this.f135454e;
        int i12 = this.f135452c;
        if (i12 != i11) {
            byte[] bArr = this.f135450a;
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 >= 0) {
                this.f135454e = i13;
                return b11;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                long j14 = (bArr[i13] << 7) ^ b11;
                if (j14 >= 0) {
                    int i15 = i11 + 3;
                    long j15 = j14 ^ (bArr[i14] << 14);
                    if (j15 >= 0) {
                        j13 = 16256;
                    } else {
                        i14 = i11 + 4;
                        j14 = j15 ^ (bArr[i15] << 21);
                        if (j14 < 0) {
                            j12 = -2080896;
                        } else {
                            i15 = i11 + 5;
                            j15 = j14 ^ (bArr[i14] << 28);
                            if (j15 >= 0) {
                                j13 = 266354560;
                            } else {
                                i14 = i11 + 6;
                                j14 = j15 ^ (bArr[i15] << 35);
                                if (j14 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    i15 = i11 + 7;
                                    j15 = j14 ^ (bArr[i14] << 42);
                                    if (j15 >= 0) {
                                        j13 = 4363953127296L;
                                    } else {
                                        i14 = i11 + 8;
                                        j14 = j15 ^ (bArr[i15] << 49);
                                        if (j14 >= 0) {
                                            i15 = i11 + 9;
                                            j11 = (j14 ^ (bArr[i14] << 56)) ^ 71499008037633920L;
                                            i14 = j11 < 0 ? i11 + 10 : i15;
                                            this.f135454e = i14;
                                            return j11;
                                        }
                                        j12 = -558586000294016L;
                                    }
                                }
                            }
                        }
                    }
                    j11 = j15 ^ j13;
                    this.f135454e = i14;
                    return j11;
                }
                j12 = -128;
                j11 = j14 ^ j12;
                this.f135454e = i14;
                return j11;
            }
        }
        return m147532D();
    }

    /* renamed from: D */
    public long m147532D() throws IOException {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            j11 |= (r3 & Byte.MAX_VALUE) << i11;
            if ((m147567w() & 128) == 0) {
                return j11;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    /* renamed from: N */
    public final void m147542N() {
        int i11 = this.f135452c + this.f135453d;
        this.f135452c = i11;
        int i12 = this.f135458i + i11;
        int i13 = this.f135459j;
        if (i12 <= i13) {
            this.f135453d = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f135453d = i14;
        this.f135452c = i11 - i14;
    }

    /* renamed from: R */
    public void m147546R(int i11) throws IOException {
        int i12 = this.f135452c;
        int i13 = this.f135454e;
        if (i11 > i12 - i13 || i11 < 0) {
            m147547S(i11);
        } else {
            this.f135454e = i13 + i11;
        }
    }

    /* renamed from: S */
    public final void m147547S(int i11) throws IOException {
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i12 = this.f135458i;
        int i13 = this.f135454e;
        int i14 = i12 + i13 + i11;
        int i15 = this.f135459j;
        if (i14 > i15) {
            m147546R((i15 - i12) - i13);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i16 = this.f135452c;
        int i17 = i16 - i13;
        this.f135454e = i16;
        m147543O(1);
        while (true) {
            int i18 = i11 - i17;
            int i19 = this.f135452c;
            if (i18 <= i19) {
                this.f135454e = i18;
                return;
            } else {
                i17 += i19;
                this.f135454e = i19;
                m147543O(1);
            }
        }
    }

    /* renamed from: T */
    public final boolean m147548T(int i11) throws IOException {
        int i12 = this.f135454e;
        if (i12 + i11 <= this.f135452c) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i11);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f135458i + i12 + i11 > this.f135459j) {
            return false;
        }
        a aVar = this.f135463n;
        if (aVar != null) {
            aVar.m147571a();
        }
        if (this.f135455f != null) {
            int i13 = this.f135454e;
            if (i13 > 0) {
                int i14 = this.f135452c;
                if (i14 > i13) {
                    byte[] bArr = this.f135450a;
                    System.arraycopy(bArr, i13, bArr, 0, i14 - i13);
                }
                this.f135458i += i13;
                this.f135452c -= i13;
                this.f135454e = 0;
            }
            InputStream inputStream = this.f135455f;
            byte[] bArr2 = this.f135450a;
            int i15 = this.f135452c;
            int i16 = inputStream.read(bArr2, i15, bArr2.length - i15);
            if (i16 == 0 || i16 < -1 || i16 > this.f135450a.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i16);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i16 > 0) {
                this.f135452c += i16;
                if ((this.f135458i + i11) - this.f135462m > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                m147542N();
                if (this.f135452c >= i11) {
                    return true;
                }
                return m147548T(i11);
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m147549a(int i11) throws InvalidProtocolBufferException {
        if (this.f135456g != i11) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    /* renamed from: d */
    public final void m147550d(int i11) throws IOException {
        if (this.f135452c - this.f135454e < i11) {
            m147543O(i11);
        }
    }

    /* renamed from: e */
    public int m147551e() {
        int i11 = this.f135459j;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - (this.f135458i + this.f135454e);
    }

    /* renamed from: f */
    public boolean m147552f() throws IOException {
        return this.f135454e == this.f135452c && !m147548T(1);
    }

    /* renamed from: i */
    public void m147553i(int i11) {
        this.f135459j = i11;
        m147542N();
    }

    /* renamed from: j */
    public int m147554j(int i11) throws InvalidProtocolBufferException {
        if (i11 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i12 = i11 + this.f135458i + this.f135454e;
        int i13 = this.f135459j;
        if (i12 > i13) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f135459j = i12;
        m147542N();
        return i13;
    }

    /* renamed from: r */
    public void m147562r(int i11, InterfaceC36236n.a aVar, C36228f c36228f) throws IOException {
        int i12 = this.f135460k;
        if (i12 >= this.f135461l) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        this.f135460k = i12 + 1;
        aVar.mo146713h(this, c36228f);
        m147549a(WireFormat.m147481c(i11, 4));
        this.f135460k--;
    }

    /* renamed from: w */
    public byte m147567w() throws IOException {
        if (this.f135454e == this.f135452c) {
            m147543O(1);
        }
        byte[] bArr = this.f135450a;
        int i11 = this.f135454e;
        this.f135454e = i11 + 1;
        return bArr[i11];
    }

    /* renamed from: x */
    public final byte[] m147568x(int i11) throws IOException {
        if (i11 <= 0) {
            if (i11 == 0) {
                return C36230h.f135475a;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i12 = this.f135458i;
        int i13 = this.f135454e;
        int i14 = i12 + i13 + i11;
        int i15 = this.f135459j;
        if (i14 > i15) {
            m147546R((i15 - i12) - i13);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i11 < 4096) {
            byte[] bArr = new byte[i11];
            int i16 = this.f135452c - i13;
            System.arraycopy(this.f135450a, i13, bArr, 0, i16);
            this.f135454e = this.f135452c;
            int i17 = i11 - i16;
            m147550d(i17);
            System.arraycopy(this.f135450a, 0, bArr, i16, i17);
            this.f135454e = i17;
            return bArr;
        }
        int i18 = this.f135452c;
        this.f135458i = i12 + i18;
        this.f135454e = 0;
        this.f135452c = 0;
        int length = i18 - i13;
        int i19 = i11 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i19 > 0) {
            int iMin = Math.min(i19, 4096);
            byte[] bArr2 = new byte[iMin];
            int i21 = 0;
            while (i21 < iMin) {
                InputStream inputStream = this.f135455f;
                int i22 = inputStream == null ? -1 : inputStream.read(bArr2, i21, iMin - i21);
                if (i22 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f135458i += i22;
                i21 += i22;
            }
            i19 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i11];
        System.arraycopy(this.f135450a, i13, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* renamed from: y */
    public int m147569y() throws IOException {
        int i11 = this.f135454e;
        if (this.f135452c - i11 < 4) {
            m147543O(4);
            i11 = this.f135454e;
        }
        byte[] bArr = this.f135450a;
        this.f135454e = i11 + 4;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* renamed from: z */
    public long m147570z() throws IOException {
        int i11 = this.f135454e;
        if (this.f135452c - i11 < 8) {
            m147543O(8);
            i11 = this.f135454e;
        }
        byte[] bArr = this.f135450a;
        this.f135454e = i11 + 8;
        return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
    }

    /* renamed from: E */
    public int m147533E() throws IOException {
        return m147569y();
    }

    /* renamed from: F */
    public long m147534F() throws IOException {
        return m147570z();
    }

    /* renamed from: G */
    public int m147535G() throws IOException {
        return m147526b(m147530A());
    }

    /* renamed from: H */
    public long m147536H() throws IOException {
        return m147527c(m147531C());
    }

    /* renamed from: I */
    public String m147537I() throws IOException {
        int iM147530A = m147530A();
        int i11 = this.f135452c;
        int i12 = this.f135454e;
        if (iM147530A <= i11 - i12 && iM147530A > 0) {
            String str = new String(this.f135450a, i12, iM147530A, "UTF-8");
            this.f135454e += iM147530A;
            return str;
        }
        if (iM147530A == 0) {
            return "";
        }
        return new String(m147568x(iM147530A), "UTF-8");
    }

    /* renamed from: J */
    public String m147538J() throws IOException {
        byte[] bArrM147568x;
        int iM147530A = m147530A();
        int i11 = this.f135454e;
        if (iM147530A <= this.f135452c - i11 && iM147530A > 0) {
            bArrM147568x = this.f135450a;
            this.f135454e = i11 + iM147530A;
        } else {
            if (iM147530A == 0) {
                return "";
            }
            bArrM147568x = m147568x(iM147530A);
            i11 = 0;
        }
        if (C36243u.m147677f(bArrM147568x, i11, i11 + iM147530A)) {
            return new String(bArrM147568x, i11, iM147530A, "UTF-8");
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    /* renamed from: K */
    public int m147539K() throws IOException {
        if (m147552f()) {
            this.f135456g = 0;
            return 0;
        }
        int iM147530A = m147530A();
        this.f135456g = iM147530A;
        if (WireFormat.m147479a(iM147530A) != 0) {
            return this.f135456g;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    /* renamed from: L */
    public int m147540L() throws IOException {
        return m147530A();
    }

    /* renamed from: M */
    public long m147541M() throws IOException {
        return m147531C();
    }

    /* renamed from: O */
    public final void m147543O(int i11) throws IOException {
        if (m147548T(i11)) {
        } else {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    /* renamed from: P */
    public boolean m147544P(int i11, CodedOutputStream codedOutputStream) throws IOException {
        int iM147480b = WireFormat.m147480b(i11);
        if (iM147480b != 0) {
            if (iM147480b != 1) {
                if (iM147480b != 2) {
                    if (iM147480b != 3) {
                        if (iM147480b != 4) {
                            if (iM147480b == 5) {
                                int iM147569y = m147569y();
                                codedOutputStream.m147446o0(i11);
                                codedOutputStream.m147426U(iM147569y);
                                return true;
                            }
                            throw InvalidProtocolBufferException.invalidWireType();
                        }
                        return false;
                    }
                    codedOutputStream.m147446o0(i11);
                    m147545Q(codedOutputStream);
                    int iM147481c = WireFormat.m147481c(WireFormat.m147479a(i11), 4);
                    m147549a(iM147481c);
                    codedOutputStream.m147446o0(iM147481c);
                    return true;
                }
                AbstractC36226d abstractC36226dM147556l = m147556l();
                codedOutputStream.m147446o0(i11);
                codedOutputStream.m147421P(abstractC36226dM147556l);
                return true;
            }
            long jM147570z = m147570z();
            codedOutputStream.m147446o0(i11);
            codedOutputStream.m147427V(jM147570z);
            return true;
        }
        long jM147564t = m147564t();
        codedOutputStream.m147446o0(i11);
        codedOutputStream.m147457z0(jM147564t);
        return true;
    }

    /* renamed from: Q */
    public void m147545Q(CodedOutputStream codedOutputStream) throws IOException {
        int iM147539K;
        do {
            iM147539K = m147539K();
            if (iM147539K == 0) {
                return;
            }
        } while (m147544P(iM147539K, codedOutputStream));
    }

    /* renamed from: k */
    public boolean m147555k() throws IOException {
        if (m147531C() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public AbstractC36226d m147556l() throws IOException {
        AbstractC36226d abstractC36226dM147503f;
        int iM147530A = m147530A();
        int i11 = this.f135452c;
        int i12 = this.f135454e;
        if (iM147530A <= i11 - i12 && iM147530A > 0) {
            if (this.f135451b && this.f135457h) {
                abstractC36226dM147503f = new C36225c(this.f135450a, this.f135454e, iM147530A);
            } else {
                abstractC36226dM147503f = AbstractC36226d.m147503f(this.f135450a, i12, iM147530A);
            }
            this.f135454e += iM147530A;
            return abstractC36226dM147503f;
        }
        if (iM147530A == 0) {
            return AbstractC36226d.f135442a;
        }
        return new C36235m(m147568x(iM147530A));
    }

    /* renamed from: m */
    public double m147557m() throws IOException {
        return Double.longBitsToDouble(m147570z());
    }

    /* renamed from: n */
    public int m147558n() throws IOException {
        return m147530A();
    }

    /* renamed from: o */
    public int m147559o() throws IOException {
        return m147569y();
    }

    /* renamed from: p */
    public long m147560p() throws IOException {
        return m147570z();
    }

    /* renamed from: q */
    public float m147561q() throws IOException {
        return Float.intBitsToFloat(m147569y());
    }

    /* renamed from: s */
    public int m147563s() throws IOException {
        return m147530A();
    }

    /* renamed from: t */
    public long m147564t() throws IOException {
        return m147531C();
    }

    /* renamed from: u */
    public <T extends InterfaceC36236n> T m147565u(InterfaceC36238p<T> interfaceC36238p, C36228f c36228f) throws IOException {
        int iM147530A = m147530A();
        if (this.f135460k < this.f135461l) {
            int iM147554j = m147554j(iM147530A);
            this.f135460k++;
            T tMo146696d = interfaceC36238p.mo146696d(this, c36228f);
            m147549a(0);
            this.f135460k--;
            m147553i(iM147554j);
            return tMo146696d;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    /* renamed from: v */
    public void m147566v(InterfaceC36236n.a aVar, C36228f c36228f) throws IOException {
        int iM147530A = m147530A();
        if (this.f135460k < this.f135461l) {
            int iM147554j = m147554j(iM147530A);
            this.f135460k++;
            aVar.mo146713h(this, c36228f);
            m147549a(0);
            this.f135460k--;
            m147553i(iM147554j);
            return;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    public C36227e(C36235m c36235m) {
        this.f135457h = false;
        this.f135459j = Integer.MAX_VALUE;
        this.f135461l = 64;
        this.f135462m = 67108864;
        this.f135463n = null;
        this.f135450a = c36235m.f135486c;
        int iMo147495F = c36235m.mo147495F();
        this.f135454e = iMo147495F;
        this.f135452c = iMo147495F + c36235m.size();
        this.f135458i = -this.f135454e;
        this.f135455f = null;
        this.f135451b = true;
    }
}
