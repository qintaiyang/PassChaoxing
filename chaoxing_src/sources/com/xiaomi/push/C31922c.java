package com.xiaomi.push;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
import p501d1.C32366o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31922c {

    /* renamed from: a */
    private final int f122115a;

    /* renamed from: a */
    private final OutputStream f122116a;

    /* renamed from: a */
    private final byte[] f122117a;

    /* renamed from: b */
    private int f122118b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.c$a */
    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private C31922c(byte[] bArr, int i11, int i12) {
        this.f122116a = null;
        this.f122117a = bArr;
        this.f122118b = i11;
        this.f122115a = i11 + i12;
    }

    /* renamed from: a */
    public static int m128870a(boolean z11) {
        return 1;
    }

    /* renamed from: c */
    public static int m128879c(long j11) {
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (((-16384) & j11) == 0) {
            return 2;
        }
        if ((CoroutineScheduler.f137437x & j11) == 0) {
            return 3;
        }
        if (((-268435456) & j11) == 0) {
            return 4;
        }
        if (((-34359738368L) & j11) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j11) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j11) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j11) == 0) {
            return 8;
        }
        return (j11 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* renamed from: d */
    public static int m128881d(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & C32366o.f125094o) == 0 ? 4 : 5;
    }

    /* renamed from: b */
    public void m128902b(int i11, long j11) throws IOException {
        m128905c(i11, 0);
        m128903b(j11);
    }

    /* renamed from: a */
    public static C31922c m128871a(OutputStream outputStream) {
        return m128872a(outputStream, 4096);
    }

    /* renamed from: c */
    private void m128880c() throws IOException {
        OutputStream outputStream = this.f122116a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f122117a, 0, this.f122118b);
        this.f122118b = 0;
    }

    /* renamed from: d */
    public void m128907d(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            m128904c((i11 & 127) | 128);
            i11 >>>= 7;
        }
        m128904c(i11);
    }

    /* renamed from: a */
    public static C31922c m128872a(OutputStream outputStream, int i11) {
        return new C31922c(outputStream, new byte[i11]);
    }

    /* renamed from: b */
    public void m128901b(int i11, int i12) throws IOException {
        m128905c(i11, 0);
        m128900b(i12);
    }

    /* renamed from: a */
    public static C31922c m128873a(byte[] bArr, int i11, int i12) {
        return new C31922c(bArr, i11, i12);
    }

    /* renamed from: a */
    public void m128887a(int i11, long j11) throws IOException {
        m128905c(i11, 0);
        m128892a(j11);
    }

    /* renamed from: b */
    public void m128903b(long j11) throws IOException {
        m128906c(j11);
    }

    private C31922c(OutputStream outputStream, byte[] bArr) {
        this.f122116a = outputStream;
        this.f122117a = bArr;
        this.f122118b = 0;
        this.f122115a = bArr.length;
    }

    /* renamed from: b */
    public void m128900b(int i11) throws IOException {
        m128907d(i11);
    }

    /* renamed from: c */
    public void m128904c(int i11) throws IOException {
        m128884a((byte) i11);
    }

    /* renamed from: b */
    public static int m128876b(int i11, long j11) {
        return m128878c(i11) + m128877b(j11);
    }

    /* renamed from: a */
    public void m128886a(int i11, int i12) throws IOException {
        m128905c(i11, 0);
        m128885a(i12);
    }

    /* renamed from: c */
    public void m128905c(int i11, int i12) throws IOException {
        m128907d(C32003f.m129636a(i11, i12));
    }

    /* renamed from: b */
    public static int m128875b(int i11, int i12) {
        return m128878c(i11) + m128874b(i12);
    }

    /* renamed from: c */
    public static int m128878c(int i11) {
        return m128881d(C32003f.m129636a(i11, 0));
    }

    /* renamed from: b */
    public static int m128877b(long j11) {
        return m128879c(j11);
    }

    /* renamed from: a */
    public void m128891a(int i11, boolean z11) throws IOException {
        m128905c(i11, 0);
        m128896a(z11);
    }

    /* renamed from: c */
    public void m128906c(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            m128904c((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        m128904c((int) j11);
    }

    /* renamed from: b */
    public static int m128874b(int i11) {
        return m128881d(i11);
    }

    /* renamed from: a */
    public void m128890a(int i11, String str) throws IOException {
        m128905c(i11, 2);
        m128895a(str);
    }

    /* renamed from: b */
    public void m128899b() {
        if (m128882a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: a */
    public void m128889a(int i11, AbstractC31976e abstractC31976e) throws IOException {
        m128905c(i11, 2);
        m128894a(abstractC31976e);
    }

    /* renamed from: a */
    public void m128888a(int i11, C31867a c31867a) throws IOException {
        m128905c(i11, 2);
        m128893a(c31867a);
    }

    /* renamed from: a */
    public void m128892a(long j11) throws IOException {
        m128906c(j11);
    }

    /* renamed from: a */
    public void m128885a(int i11) throws IOException {
        if (i11 >= 0) {
            m128907d(i11);
        } else {
            m128906c(i11);
        }
    }

    /* renamed from: a */
    public void m128896a(boolean z11) throws IOException {
        m128904c(z11 ? 1 : 0);
    }

    /* renamed from: a */
    public void m128895a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m128907d(bytes.length);
        m128897a(bytes);
    }

    /* renamed from: a */
    public void m128894a(AbstractC31976e abstractC31976e) throws IOException {
        m128907d(abstractC31976e.mo129195a());
        abstractC31976e.mo129201a(this);
    }

    /* renamed from: a */
    public void m128893a(C31867a c31867a) throws IOException {
        byte[] bArrM128570a = c31867a.m128570a();
        m128907d(bArrM128570a.length);
        m128897a(bArrM128570a);
    }

    /* renamed from: a */
    public static int m128861a(int i11, long j11) {
        return m128878c(i11) + m128866a(j11);
    }

    /* renamed from: a */
    public static int m128860a(int i11, int i12) {
        return m128878c(i11) + m128859a(i12);
    }

    /* renamed from: a */
    public static int m128865a(int i11, boolean z11) {
        return m128878c(i11) + m128870a(z11);
    }

    /* renamed from: a */
    public static int m128864a(int i11, String str) {
        return m128878c(i11) + m128869a(str);
    }

    /* renamed from: a */
    public static int m128863a(int i11, AbstractC31976e abstractC31976e) {
        return m128878c(i11) + m128868a(abstractC31976e);
    }

    /* renamed from: a */
    public static int m128862a(int i11, C31867a c31867a) {
        return m128878c(i11) + m128867a(c31867a);
    }

    /* renamed from: a */
    public static int m128866a(long j11) {
        return m128879c(j11);
    }

    /* renamed from: a */
    public static int m128859a(int i11) {
        if (i11 >= 0) {
            return m128881d(i11);
        }
        return 10;
    }

    /* renamed from: a */
    public static int m128869a(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m128881d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    /* renamed from: a */
    public static int m128868a(AbstractC31976e abstractC31976e) {
        int iMo129203b = abstractC31976e.mo129203b();
        return m128881d(iMo129203b) + iMo129203b;
    }

    /* renamed from: a */
    public static int m128867a(C31867a c31867a) {
        return m128881d(c31867a.m128569a()) + c31867a.m128569a();
    }

    /* renamed from: a */
    public void m128883a() throws IOException {
        if (this.f122116a != null) {
            m128880c();
        }
    }

    /* renamed from: a */
    public int m128882a() {
        if (this.f122116a == null) {
            return this.f122115a - this.f122118b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* renamed from: a */
    public void m128884a(byte b11) throws IOException {
        if (this.f122118b == this.f122115a) {
            m128880c();
        }
        byte[] bArr = this.f122117a;
        int i11 = this.f122118b;
        this.f122118b = i11 + 1;
        bArr[i11] = b11;
    }

    /* renamed from: a */
    public void m128897a(byte[] bArr) throws IOException {
        m128898a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m128898a(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f122115a;
        int i14 = this.f122118b;
        if (i13 - i14 >= i12) {
            System.arraycopy(bArr, i11, this.f122117a, i14, i12);
            this.f122118b += i12;
            return;
        }
        int i15 = i13 - i14;
        System.arraycopy(bArr, i11, this.f122117a, i14, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f122118b = this.f122115a;
        m128880c();
        if (i17 <= this.f122115a) {
            System.arraycopy(bArr, i16, this.f122117a, 0, i17);
            this.f122118b = i17;
        } else {
            this.f122116a.write(bArr, i16, i17);
        }
    }
}
