package com.efs.sdk.memleaksdk.monitor.internal;

import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25666l implements InterfaceC25667m, InterfaceC25668n, Cloneable, ByteChannel {

    /* renamed from: c */
    private static final byte[] f98163c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, ASN1.TAG_ApplTemplate, 98, ISO7816.SW1_63, 100, 101, 102};

    /* renamed from: a */
    C25672r f98164a;

    /* renamed from: b */
    long f98165b;

    /* renamed from: a */
    public long m104990a() {
        return this.f98165b;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: b */
    public boolean mo105000b() {
        return this.f98165b == 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: c */
    public byte mo105002c() {
        long j11 = this.f98165b;
        if (j11 == 0) {
            throw new IllegalStateException("size == 0");
        }
        C25672r c25672r = this.f98164a;
        int i11 = c25672r.f98178b;
        int i12 = c25672r.f98179c;
        int i13 = i11 + 1;
        byte b11 = c25672r.f98177a[i11];
        this.f98165b = j11 - 1;
        if (i13 != i12) {
            c25672r.f98178b = i13;
            return b11;
        }
        this.f98164a = c25672r.m105033b();
        C25673s.m105036a(c25672r);
        return b11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25666l)) {
            return false;
        }
        C25666l c25666l = (C25666l) obj;
        long j11 = this.f98165b;
        if (j11 != c25666l.f98165b) {
            return false;
        }
        long j12 = 0;
        if (j11 == 0) {
            return true;
        }
        C25672r c25672r = this.f98164a;
        C25672r c25672r2 = c25666l.f98164a;
        int i11 = c25672r.f98178b;
        int i12 = c25672r2.f98178b;
        while (j12 < this.f98165b) {
            long jMin = Math.min(c25672r.f98179c - i11, c25672r2.f98179c - i12);
            int i13 = 0;
            while (i13 < jMin) {
                int i14 = i11 + 1;
                int i15 = i12 + 1;
                if (c25672r.f98177a[i11] != c25672r2.f98177a[i12]) {
                    return false;
                }
                i13++;
                i11 = i14;
                i12 = i15;
            }
            if (i11 == c25672r.f98179c) {
                c25672r = c25672r.f98182f;
                i11 = c25672r.f98178b;
            }
            if (i12 == c25672r2.f98179c) {
                c25672r2 = c25672r2.f98182f;
                i12 = c25672r2.f98178b;
            }
            j12 += jMin;
        }
        return true;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: a */
    public String mo104994a(long j11) throws EOFException {
        return mo104995a(j11, C25678x.f98191a);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: b */
    public byte[] mo105001b(long j11) throws EOFException {
        C25678x.m105040a(this.f98165b, 0L, j11);
        if (j11 <= 2147483647L) {
            byte[] bArr = new byte[(int) j11];
            m104997a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j11);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: d */
    public short mo105004d() {
        long j11 = this.f98165b;
        if (j11 < 2) {
            throw new IllegalStateException("size < 2: " + this.f98165b);
        }
        C25672r c25672r = this.f98164a;
        int i11 = c25672r.f98178b;
        int i12 = c25672r.f98179c;
        if (i12 - i11 < 2) {
            return (short) (((mo105002c() & 255) << 8) | (mo105002c() & 255));
        }
        byte[] bArr = c25672r.f98177a;
        int i13 = i11 + 1;
        int i14 = (bArr[i11] & 255) << 8;
        int i15 = i11 + 2;
        int i16 = (bArr[i13] & 255) | i14;
        this.f98165b = j11 - 2;
        if (i15 == i12) {
            this.f98164a = c25672r.m105033b();
            C25673s.m105036a(c25672r);
        } else {
            c25672r.f98178b = i15;
        }
        return (short) i16;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: e */
    public int mo105005e() {
        long j11 = this.f98165b;
        if (j11 < 4) {
            throw new IllegalStateException("size < 4: " + this.f98165b);
        }
        C25672r c25672r = this.f98164a;
        int i11 = c25672r.f98178b;
        int i12 = c25672r.f98179c;
        if (i12 - i11 < 4) {
            return ((mo105002c() & 255) << 24) | ((mo105002c() & 255) << 16) | ((mo105002c() & 255) << 8) | (mo105002c() & 255);
        }
        byte[] bArr = c25672r.f98177a;
        int i13 = i11 + 3;
        int i14 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 2] & 255) << 8);
        int i15 = i11 + 4;
        int i16 = (bArr[i13] & 255) | i14;
        this.f98165b = j11 - 4;
        if (i15 != i12) {
            c25672r.f98178b = i15;
            return i16;
        }
        this.f98164a = c25672r.m105033b();
        C25673s.m105036a(c25672r);
        return i16;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: f */
    public long mo105006f() {
        long j11 = this.f98165b;
        if (j11 < 8) {
            throw new IllegalStateException("size < 8: " + this.f98165b);
        }
        C25672r c25672r = this.f98164a;
        int i11 = c25672r.f98178b;
        int i12 = c25672r.f98179c;
        if (i12 - i11 < 8) {
            return ((mo105005e() & 4294967295L) << 32) | (4294967295L & mo105005e());
        }
        byte[] bArr = c25672r.f98177a;
        int i13 = i11 + 7;
        long j12 = ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
        int i14 = i11 + 8;
        long j13 = j12 | (bArr[i13] & 255);
        this.f98165b = j11 - 8;
        if (i14 != i12) {
            c25672r.f98178b = i14;
            return j13;
        }
        this.f98164a = c25672r.m105033b();
        C25673s.m105036a(c25672r);
        return j13;
    }

    /* renamed from: g */
    public void m105007g() {
        try {
            mo105003c(this.f98165b);
        } catch (EOFException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C25666l clone() {
        C25666l c25666l = new C25666l();
        if (this.f98165b == 0) {
            return c25666l;
        }
        C25672r c25672rM105029a = this.f98164a.m105029a();
        c25666l.f98164a = c25672rM105029a;
        c25672rM105029a.f98183g = c25672rM105029a;
        c25672rM105029a.f98182f = c25672rM105029a;
        C25672r c25672r = this.f98164a;
        while (true) {
            c25672r = c25672r.f98182f;
            if (c25672r == this.f98164a) {
                c25666l.f98165b = this.f98165b;
                return c25666l;
            }
            c25666l.f98164a.f98183g.m105031a(c25672r.m105029a());
        }
    }

    public int hashCode() {
        C25672r c25672r = this.f98164a;
        if (c25672r == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = c25672r.f98179c;
            for (int i13 = c25672r.f98178b; i13 < i12; i13++) {
                i11 = (i11 * 31) + c25672r.f98177a[i13];
            }
            c25672r = c25672r.f98182f;
        } while (c25672r != this.f98164a);
        return i11;
    }

    /* renamed from: i */
    public C25669o m105009i() {
        long j11 = this.f98165b;
        if (j11 <= 2147483647L) {
            return m104999b((int) j11);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f98165b);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C25672r c25672r = this.f98164a;
        if (c25672r == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c25672r.f98179c - c25672r.f98178b);
        byteBuffer.put(c25672r.f98177a, c25672r.f98178b, iMin);
        int i11 = c25672r.f98178b + iMin;
        c25672r.f98178b = i11;
        this.f98165b -= iMin;
        if (i11 == c25672r.f98179c) {
            this.f98164a = c25672r.m105033b();
            C25673s.m105036a(c25672r);
        }
        return iMin;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i11 = iRemaining;
        while (i11 > 0) {
            C25672r c25672rM104993a = m104993a(1);
            int iMin = Math.min(i11, 8192 - c25672rM104993a.f98179c);
            byteBuffer.get(c25672rM104993a.f98177a, c25672rM104993a.f98179c, iMin);
            i11 -= iMin;
            c25672rM104993a.f98179c += iMin;
        }
        this.f98165b += iRemaining;
        return iRemaining;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: a */
    public String mo104995a(long j11, Charset charset) throws EOFException {
        C25678x.m105040a(this.f98165b, 0L, j11);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j11 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j11);
        }
        if (j11 == 0) {
            return "";
        }
        C25672r c25672r = this.f98164a;
        int i11 = c25672r.f98178b;
        if (i11 + j11 > c25672r.f98179c) {
            return new String(mo105001b(j11), charset);
        }
        String str = new String(c25672r.f98177a, i11, (int) j11, charset);
        int i12 = (int) (c25672r.f98178b + j11);
        c25672r.f98178b = i12;
        this.f98165b -= j11;
        if (i12 == c25672r.f98179c) {
            this.f98164a = c25672r.m105033b();
            C25673s.m105036a(c25672r);
        }
        return str;
    }

    public String toString() {
        return m105009i().toString();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25676v
    /* renamed from: b */
    public long mo104998b(C25666l c25666l, long j11) {
        if (c25666l == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j11 >= 0) {
            long j12 = this.f98165b;
            if (j12 == 0) {
                return -1L;
            }
            if (j11 > j12) {
                j11 = j12;
            }
            c25666l.m104996a(this, j11);
            return j11;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j11);
    }

    /* renamed from: b */
    public C25669o m104999b(int i11) {
        if (i11 == 0) {
            return C25669o.f98167b;
        }
        return new C25674t(this, i11);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: c */
    public void mo105003c(long j11) throws EOFException {
        while (j11 > 0) {
            if (this.f98164a != null) {
                int iMin = (int) Math.min(j11, r0.f98179c - r0.f98178b);
                long j12 = iMin;
                this.f98165b -= j12;
                j11 -= j12;
                C25672r c25672r = this.f98164a;
                int i11 = c25672r.f98178b + iMin;
                c25672r.f98178b = i11;
                if (i11 == c25672r.f98179c) {
                    this.f98164a = c25672r.m105033b();
                    C25673s.m105036a(c25672r);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: a */
    public void m104997a(byte[] bArr) throws EOFException {
        int i11 = 0;
        while (i11 < bArr.length) {
            int iM104989a = m104989a(bArr, i11, bArr.length - i11);
            if (iM104989a == -1) {
                throw new EOFException();
            }
            i11 += iM104989a;
        }
    }

    /* renamed from: a */
    public int m104989a(byte[] bArr, int i11, int i12) {
        C25678x.m105040a(bArr.length, i11, i12);
        C25672r c25672r = this.f98164a;
        if (c25672r == null) {
            return -1;
        }
        int iMin = Math.min(i12, c25672r.f98179c - c25672r.f98178b);
        System.arraycopy(c25672r.f98177a, c25672r.f98178b, bArr, i11, iMin);
        int i13 = c25672r.f98178b + iMin;
        c25672r.f98178b = i13;
        this.f98165b -= iMin;
        if (i13 == c25672r.f98179c) {
            this.f98164a = c25672r.m105033b();
            C25673s.m105036a(c25672r);
        }
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25676v
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    /* renamed from: a */
    public C25672r m104993a(int i11) {
        if (i11 >= 1 && i11 <= 8192) {
            C25672r c25672r = this.f98164a;
            if (c25672r == null) {
                C25672r c25672rM105035a = C25673s.m105035a();
                this.f98164a = c25672rM105035a;
                c25672rM105035a.f98183g = c25672rM105035a;
                c25672rM105035a.f98182f = c25672rM105035a;
                return c25672rM105035a;
            }
            C25672r c25672r2 = c25672r.f98183g;
            return (c25672r2.f98179c + i11 > 8192 || !c25672r2.f98181e) ? c25672r2.m105031a(C25673s.m105035a()) : c25672r2;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m104996a(C25666l c25666l, long j11) {
        if (c25666l == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (c25666l != this) {
            C25678x.m105040a(c25666l.f98165b, 0L, j11);
            while (j11 > 0) {
                C25672r c25672r = c25666l.f98164a;
                if (j11 < c25672r.f98179c - c25672r.f98178b) {
                    C25672r c25672r2 = this.f98164a;
                    C25672r c25672r3 = c25672r2 != null ? c25672r2.f98183g : null;
                    if (c25672r3 != null && c25672r3.f98181e) {
                        if ((c25672r3.f98179c + j11) - (c25672r3.f98180d ? 0 : c25672r3.f98178b) <= 8192) {
                            c25672r.m105032a(c25672r3, (int) j11);
                            c25666l.f98165b -= j11;
                            this.f98165b += j11;
                            return;
                        }
                    }
                    c25666l.f98164a = c25672r.m105030a((int) j11);
                }
                C25672r c25672r4 = c25666l.f98164a;
                long j12 = c25672r4.f98179c - c25672r4.f98178b;
                c25666l.f98164a = c25672r4.m105033b();
                C25672r c25672r5 = this.f98164a;
                if (c25672r5 == null) {
                    this.f98164a = c25672r4;
                    c25672r4.f98183g = c25672r4;
                    c25672r4.f98182f = c25672r4;
                } else {
                    c25672r5.f98183g.m105031a(c25672r4).m105034c();
                }
                c25666l.f98165b -= j12;
                this.f98165b += j12;
                j11 -= j12;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC25668n
    /* renamed from: a */
    public long mo104991a(byte b11) {
        return m104992a(b11, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m104992a(byte b11, long j11, long j12) {
        C25672r c25672r;
        long j13 = 0;
        if (j11 >= 0 && j12 >= j11) {
            long j14 = this.f98165b;
            long j15 = j12 > j14 ? j14 : j12;
            if (j11 == j15 || (c25672r = this.f98164a) == null) {
                return -1L;
            }
            if (j14 - j11 < j11) {
                while (j14 > j11) {
                    c25672r = c25672r.f98183g;
                    j14 -= c25672r.f98179c - c25672r.f98178b;
                }
            } else {
                while (true) {
                    long j16 = (c25672r.f98179c - c25672r.f98178b) + j13;
                    if (j16 >= j11) {
                        break;
                    }
                    c25672r = c25672r.f98182f;
                    j13 = j16;
                }
                j14 = j13;
            }
            long j17 = j11;
            while (j14 < j15) {
                byte[] bArr = c25672r.f98177a;
                int iMin = (int) Math.min(c25672r.f98179c, (c25672r.f98178b + j15) - j14);
                for (int i11 = (int) ((c25672r.f98178b + j17) - j14); i11 < iMin; i11++) {
                    if (bArr[i11] == b11) {
                        return (i11 - c25672r.f98178b) + j14;
                    }
                }
                j14 += c25672r.f98179c - c25672r.f98178b;
                c25672r = c25672r.f98182f;
                j17 = j14;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f98165b), Long.valueOf(j11), Long.valueOf(j12)));
    }
}
