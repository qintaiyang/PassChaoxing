package com.meizu.p371x;

import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okhttp3.internal.connection.RealConnection;
import org.easydarwin.util.C38398C;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29039b implements InterfaceC29041d, InterfaceC29040c, Cloneable {

    /* renamed from: c */
    private static final byte[] f109363c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102};

    /* renamed from: a */
    C29047j f109364a;

    /* renamed from: b */
    long f109365b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.x.b$a */
    public class a extends InputStream {
        @Override // java.io.InputStream
        public int read() {
            C29039b c29039b = C29039b.this;
            if (c29039b.f109365b > 0) {
                return c29039b.m116449i() & 255;
            }
            return -1;
        }

        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C29039b.this.f109365b, 2147483647L);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) {
            return C29039b.this.read(bArr, i11, i12);
        }

        public String toString() {
            return C29039b.this + ".inputStream()";
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public long mo116422a(InterfaceC29050m interfaceC29050m) throws IOException {
        if (interfaceC29050m == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j11 = 0;
        while (true) {
            long jMo116432b = interfaceC29050m.mo116432b(this, 2048L);
            if (jMo116432b == -1) {
                return j11;
            }
            j11 += jMo116432b;
        }
    }

    @Override // com.meizu.p371x.InterfaceC29050m
    /* renamed from: b */
    public long mo116432b(C29039b c29039b, long j11) {
        if (c29039b == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j11);
        }
        long j12 = this.f109365b;
        if (j12 == 0) {
            return -1L;
        }
        if (j11 > j12) {
            j11 = j12;
        }
        c29039b.mo116416a(this, j11);
        return j11;
    }

    /* renamed from: c */
    public C29039b m116439c(int i11) {
        int i12;
        int i13;
        if (i11 < 128) {
            m116433b(i11);
            return this;
        }
        if (i11 < 2048) {
            i13 = (i11 >> 6) | 192;
        } else {
            if (i11 < 65536) {
                if (i11 >= 55296 && i11 <= 57343) {
                    throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i11));
                }
                i12 = (i11 >> 12) | 224;
            } else {
                if (i11 > 1114111) {
                    throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i11));
                }
                m116433b((i11 >> 18) | 240);
                i12 = ((i11 >> 12) & 63) | 128;
            }
            m116433b(i12);
            i13 = ((i11 >> 6) & 63) | 128;
        }
        m116433b(i13);
        m116433b((i11 & 63) | 128);
        return this;
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C29039b mo116426a(long j11) {
        boolean z11;
        if (j11 == 0) {
            return m116433b(48);
        }
        int i11 = 1;
        if (j11 < 0) {
            j11 = -j11;
            if (j11 < 0) {
                return mo116428a("-9223372036854775808");
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (j11 >= 100000000) {
            i11 = j11 < 1000000000000L ? j11 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j11 < C38398C.NANOS_PER_SECOND ? 9 : 10 : j11 < 100000000000L ? 11 : 12 : j11 < 1000000000000000L ? j11 < 10000000000000L ? 13 : j11 < 100000000000000L ? 14 : 15 : j11 < 100000000000000000L ? j11 < 10000000000000000L ? 16 : 17 : j11 < 1000000000000000000L ? 18 : 19;
        } else if (j11 >= 10000) {
            i11 = j11 < 1000000 ? j11 < 100000 ? 5 : 6 : j11 < 10000000 ? 7 : 8;
        } else if (j11 >= 100) {
            i11 = j11 < 1000 ? 3 : 4;
        } else if (j11 >= 10) {
            i11 = 2;
        }
        if (z11) {
            i11++;
        }
        C29047j c29047jM116429a = m116429a(i11);
        byte[] bArr = c29047jM116429a.f109385a;
        int i12 = c29047jM116429a.f109387c + i11;
        while (j11 != 0) {
            i12--;
            bArr[i12] = f109363c[(int) (j11 % 10)];
            j11 /= 10;
        }
        if (z11) {
            bArr[i12 - 1] = 45;
        }
        c29047jM116429a.f109387c += i11;
        this.f109365b += i11;
        return this;
    }

    /* renamed from: e */
    public C29039b m116444e(long j11) {
        if (j11 == 0) {
            return m116433b(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j11)) / 4) + 1;
        C29047j c29047jM116429a = m116429a(iNumberOfTrailingZeros);
        byte[] bArr = c29047jM116429a.f109385a;
        int i11 = c29047jM116429a.f109387c;
        for (int i12 = (i11 + iNumberOfTrailingZeros) - 1; i12 >= i11; i12--) {
            bArr[i12] = f109363c[(int) (15 & j11)];
            j11 >>>= 4;
        }
        c29047jM116429a.f109387c += iNumberOfTrailingZeros;
        this.f109365b += iNumberOfTrailingZeros;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C29039b)) {
            return false;
        }
        C29039b c29039b = (C29039b) obj;
        long j11 = this.f109365b;
        if (j11 != c29039b.f109365b) {
            return false;
        }
        long j12 = 0;
        if (j11 == 0) {
            return true;
        }
        C29047j c29047j = this.f109364a;
        C29047j c29047j2 = c29039b.f109364a;
        int i11 = c29047j.f109386b;
        int i12 = c29047j2.f109386b;
        while (j12 < this.f109365b) {
            long jMin = Math.min(c29047j.f109387c - i11, c29047j2.f109387c - i12);
            int i13 = 0;
            while (i13 < jMin) {
                int i14 = i11 + 1;
                int i15 = i12 + 1;
                if (c29047j.f109385a[i11] != c29047j2.f109385a[i12]) {
                    return false;
                }
                i13++;
                i11 = i14;
                i12 = i15;
            }
            if (i11 == c29047j.f109387c) {
                c29047j = c29047j.f109390f;
                i11 = c29047j.f109386b;
            }
            if (i12 == c29047j2.f109387c) {
                c29047j2 = c29047j2.f109390f;
                i12 = c29047j2.f109386b;
            }
            j12 += jMin;
        }
        return true;
    }

    public int read(byte[] bArr, int i11, int i12) {
        C29052o.m116482a(bArr.length, i11, i12);
        C29047j c29047j = this.f109364a;
        if (c29047j == null) {
            return -1;
        }
        int iMin = Math.min(i12, c29047j.f109387c - c29047j.f109386b);
        System.arraycopy(c29047j.f109385a, c29047j.f109386b, bArr, i11, iMin);
        int i13 = c29047j.f109386b + iMin;
        c29047j.f109386b = i13;
        this.f109365b -= iMin;
        if (i13 == c29047j.f109387c) {
            this.f109364a = c29047j.m116478b();
            C29048k.m116480a(c29047j);
        }
        return iMin;
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public C29039b mo116423a() {
        return this;
    }

    /* renamed from: b */
    public C29039b m116433b(int i11) {
        C29047j c29047jM116429a = m116429a(1);
        byte[] bArr = c29047jM116429a.f109385a;
        int i12 = c29047jM116429a.f109387c;
        c29047jM116429a.f109387c = i12 + 1;
        bArr[i12] = (byte) i11;
        this.f109365b++;
        return this;
    }

    @Override // com.meizu.p371x.InterfaceC29041d
    /* renamed from: c */
    public InputStream mo116440c() {
        return new a();
    }

    @Override // com.meizu.p371x.InterfaceC29041d
    /* renamed from: d */
    public String mo116443d() {
        try {
            return m116430a(this.f109365b, C29052o.f109397a);
        } catch (EOFException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: e */
    public void m116445e() {
        try {
            m116441c(this.f109365b);
        } catch (EOFException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C29039b clone() {
        C29039b c29039b = new C29039b();
        if (this.f109365b == 0) {
            return c29039b;
        }
        C29047j c29047j = new C29047j(this.f109364a);
        c29039b.f109364a = c29047j;
        c29047j.f109391g = c29047j;
        c29047j.f109390f = c29047j;
        C29047j c29047j2 = this.f109364a;
        while (true) {
            c29047j2 = c29047j2.f109390f;
            if (c29047j2 == this.f109364a) {
                c29039b.f109365b = this.f109365b;
                return c29039b;
            }
            c29039b.f109364a.f109391g.m116475a(new C29047j(c29047j2));
        }
    }

    /* renamed from: g */
    public long m116447g() {
        long j11 = this.f109365b;
        if (j11 == 0) {
            return 0L;
        }
        C29047j c29047j = this.f109364a.f109391g;
        return (c29047j.f109387c >= 2048 || !c29047j.f109389e) ? j11 : j11 - (r3 - c29047j.f109386b);
    }

    /* renamed from: h */
    public boolean m116448h() {
        return this.f109365b == 0;
    }

    public int hashCode() {
        C29047j c29047j = this.f109364a;
        if (c29047j == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = c29047j.f109387c;
            for (int i13 = c29047j.f109386b; i13 < i12; i13++) {
                i11 = (i11 * 31) + c29047j.f109385a[i13];
            }
            c29047j = c29047j.f109390f;
        } while (c29047j != this.f109364a);
        return i11;
    }

    /* renamed from: i */
    public byte m116449i() {
        long j11 = this.f109365b;
        if (j11 == 0) {
            throw new IllegalStateException("size == 0");
        }
        C29047j c29047j = this.f109364a;
        int i11 = c29047j.f109386b;
        int i12 = c29047j.f109387c;
        int i13 = i11 + 1;
        byte b11 = c29047j.f109385a[i11];
        this.f109365b = j11 - 1;
        if (i13 != i12) {
            c29047j.f109386b = i13;
            return b11;
        }
        this.f109364a = c29047j.m116478b();
        C29048k.m116480a(c29047j);
        return b11;
    }

    /* renamed from: j */
    public C29042e m116450j() {
        return new C29042e(mo116437b());
    }

    public long size() {
        return this.f109365b;
    }

    public String toString() throws NoSuchAlgorithmException {
        long j11 = this.f109365b;
        if (j11 == 0) {
            return "Buffer[size=0]";
        }
        if (j11 <= 16) {
            return String.format("Buffer[size=%s data=%s]", Long.valueOf(this.f109365b), clone().m116450j().m116457a());
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            C29047j c29047j = this.f109364a;
            byte[] bArr = c29047j.f109385a;
            int i11 = c29047j.f109386b;
            messageDigest.update(bArr, i11, c29047j.f109387c - i11);
            C29047j c29047j2 = this.f109364a;
            while (true) {
                c29047j2 = c29047j2.f109390f;
                if (c29047j2 == this.f109364a) {
                    return String.format("Buffer[size=%s md5=%s]", Long.valueOf(this.f109365b), C29042e.m116453a(messageDigest.digest()).m116457a());
                }
                byte[] bArr2 = c29047j2.f109385a;
                int i12 = c29047j2.f109386b;
                messageDigest.update(bArr2, i12, c29047j2.f109387c - i12);
            }
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public C29039b m116424a(String str, int i11, int i12) {
        char cCharAt;
        int i13;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i11 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i11);
        }
        if (i12 < i11) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i12 + " < " + i11);
        }
        if (i12 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i12 + " > " + str.length());
        }
        while (i11 < i12) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 128) {
                C29047j c29047jM116429a = m116429a(1);
                byte[] bArr = c29047jM116429a.f109385a;
                int i14 = c29047jM116429a.f109387c - i11;
                int iMin = Math.min(i12, 2048 - i14);
                int i15 = i11 + 1;
                bArr[i11 + i14] = (byte) cCharAt2;
                while (true) {
                    i11 = i15;
                    if (i11 >= iMin || (cCharAt = str.charAt(i11)) >= 128) {
                        break;
                    }
                    i15 = i11 + 1;
                    bArr[i11 + i14] = (byte) cCharAt;
                }
                int i16 = c29047jM116429a.f109387c;
                int i17 = (i14 + i11) - i16;
                c29047jM116429a.f109387c = i16 + i17;
                this.f109365b += i17;
            } else {
                if (cCharAt2 < 2048) {
                    i13 = (cCharAt2 >> 6) | 192;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    m116433b((cCharAt2 >> '\f') | 224);
                    i13 = ((cCharAt2 >> 6) & 63) | 128;
                } else {
                    int i18 = i11 + 1;
                    char cCharAt3 = i18 < i12 ? str.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        m116433b(63);
                        i11 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        m116433b((i19 >> 18) | 240);
                        m116433b(((i19 >> 12) & 63) | 128);
                        m116433b(((i19 >> 6) & 63) | 128);
                        m116433b((i19 & 63) | 128);
                        i11 += 2;
                    }
                }
                m116433b(i13);
                m116433b((cCharAt2 & '?') | 128);
                i11++;
            }
        }
        return this;
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C29039b mo116427a(C29042e c29042e) {
        if (c29042e == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        c29042e.m116458a(this);
        return this;
    }

    /* renamed from: c */
    public void m116441c(long j11) throws EOFException {
        while (j11 > 0) {
            if (this.f109364a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j11, r0.f109387c - r0.f109386b);
            long j12 = iMin;
            this.f109365b -= j12;
            j11 -= j12;
            C29047j c29047j = this.f109364a;
            int i11 = c29047j.f109386b + iMin;
            c29047j.f109386b = i11;
            if (i11 == c29047j.f109387c) {
                this.f109364a = c29047j.m116478b();
                C29048k.m116480a(c29047j);
            }
        }
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C29039b write(byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j11 = i12;
        C29052o.m116482a(bArr.length, i11, j11);
        int i13 = i12 + i11;
        while (i11 < i13) {
            C29047j c29047jM116429a = m116429a(1);
            int iMin = Math.min(i13 - i11, 2048 - c29047jM116429a.f109387c);
            System.arraycopy(bArr, i11, c29047jM116429a.f109385a, c29047jM116429a.f109387c, iMin);
            i11 += iMin;
            c29047jM116429a.f109387c += iMin;
        }
        this.f109365b += j11;
        return this;
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C29039b mo116428a(String str) {
        return m116424a(str, 0, str.length());
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C29039b write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.meizu.p371x.InterfaceC29041d
    /* renamed from: b */
    public byte[] mo116437b() {
        try {
            return m116438b(this.f109365b);
        } catch (EOFException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: b */
    public byte[] m116438b(long j11) throws EOFException {
        C29052o.m116482a(this.f109365b, 0L, j11);
        if (j11 <= 2147483647L) {
            byte[] bArr = new byte[(int) j11];
            m116431a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j11);
    }

    /* renamed from: a */
    public C29047j m116429a(int i11) {
        if (i11 < 1 || i11 > 2048) {
            throw new IllegalArgumentException();
        }
        C29047j c29047j = this.f109364a;
        if (c29047j != null) {
            C29047j c29047j2 = c29047j.f109391g;
            return (c29047j2.f109387c + i11 > 2048 || !c29047j2.f109389e) ? c29047j2.m116475a(C29048k.m116479a()) : c29047j2;
        }
        C29047j c29047jM116479a = C29048k.m116479a();
        this.f109364a = c29047jM116479a;
        c29047jM116479a.f109391g = c29047jM116479a;
        c29047jM116479a.f109390f = c29047jM116479a;
        return c29047jM116479a;
    }

    /* renamed from: a */
    public String m116430a(long j11, Charset charset) throws EOFException {
        C29052o.m116482a(this.f109365b, 0L, j11);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j11 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j11);
        }
        if (j11 == 0) {
            return "";
        }
        C29047j c29047j = this.f109364a;
        int i11 = c29047j.f109386b;
        if (i11 + j11 > c29047j.f109387c) {
            return new String(m116438b(j11), charset);
        }
        String str = new String(c29047j.f109385a, i11, (int) j11, charset);
        int i12 = (int) (c29047j.f109386b + j11);
        c29047j.f109386b = i12;
        this.f109365b -= j11;
        if (i12 == c29047j.f109387c) {
            this.f109364a = c29047j.m116478b();
            C29048k.m116480a(c29047j);
        }
        return str;
    }

    @Override // com.meizu.p371x.InterfaceC29049l
    /* renamed from: a */
    public void mo116416a(C29039b c29039b, long j11) {
        if (c29039b == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (c29039b == this) {
            throw new IllegalArgumentException("source == this");
        }
        C29052o.m116482a(c29039b.f109365b, 0L, j11);
        while (j11 > 0) {
            C29047j c29047j = c29039b.f109364a;
            if (j11 < c29047j.f109387c - c29047j.f109386b) {
                C29047j c29047j2 = this.f109364a;
                C29047j c29047j3 = c29047j2 != null ? c29047j2.f109391g : null;
                if (c29047j3 != null && c29047j3.f109389e) {
                    if ((c29047j3.f109387c + j11) - (c29047j3.f109388d ? 0 : c29047j3.f109386b) <= 2048) {
                        c29047j.m116477a(c29047j3, (int) j11);
                        c29039b.f109365b -= j11;
                        this.f109365b += j11;
                        return;
                    }
                }
                c29039b.f109364a = c29047j.m116474a((int) j11);
            }
            C29047j c29047j4 = c29039b.f109364a;
            long j12 = c29047j4.f109387c - c29047j4.f109386b;
            c29039b.f109364a = c29047j4.m116478b();
            C29047j c29047j5 = this.f109364a;
            if (c29047j5 == null) {
                this.f109364a = c29047j4;
                c29047j4.f109391g = c29047j4;
                c29047j4.f109390f = c29047j4;
            } else {
                c29047j5.f109391g.m116475a(c29047j4).m116476a();
            }
            c29039b.f109365b -= j12;
            this.f109365b += j12;
            j11 -= j12;
        }
    }

    /* renamed from: a */
    public void m116431a(byte[] bArr) throws EOFException {
        int i11 = 0;
        while (i11 < bArr.length) {
            int i12 = read(bArr, i11, bArr.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
    }

    @Override // com.meizu.p371x.InterfaceC29050m, java.io.Closeable, java.lang.AutoCloseable, com.meizu.p371x.InterfaceC29049l
    public void close() {
    }

    @Override // com.meizu.p371x.InterfaceC29049l, java.io.Flushable
    public void flush() {
    }
}
