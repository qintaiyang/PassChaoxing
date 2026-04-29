package com.google.protobuf.micro;

import cx.AbstractC32311c;
import cx.C32309a;
import cx.C32312d;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
import p501d1.C32366o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class CodedOutputStreamMicro {

    /* renamed from: e */
    public static final int f101491e = 4096;

    /* renamed from: f */
    public static final int f101492f = 4;

    /* renamed from: g */
    public static final int f101493g = 8;

    /* renamed from: a */
    public final byte[] f101494a;

    /* renamed from: b */
    public final int f101495b;

    /* renamed from: c */
    public int f101496c;

    /* renamed from: d */
    public final OutputStream f101497d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStreamMicro(byte[] bArr, int i11, int i12) {
        this.f101497d = null;
        this.f101494a = bArr;
        this.f101496c = i11;
        this.f101495b = i11 + i12;
    }

    /* renamed from: C */
    public static int m108286C(int i11) {
        return 4;
    }

    /* renamed from: L */
    public static int m108295L(int i11) {
        return m108330z(C32312d.m131732c(i11, 0));
    }

    /* renamed from: R */
    public static long m108301R(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    /* renamed from: V */
    public static CodedOutputStreamMicro m108304V(byte[] bArr) {
        return m108305W(bArr, 0, bArr.length);
    }

    /* renamed from: c */
    public static int m108307c(boolean z11) {
        return 1;
    }

    /* renamed from: e */
    public static int m108309e(byte[] bArr) {
        return m108330z(bArr.length) + bArr.length;
    }

    /* renamed from: m */
    public static int m108317m(int i11) {
        return 4;
    }

    /* renamed from: q */
    public static int m108321q(float f11) {
        return 4;
    }

    /* renamed from: C0 */
    public void m108333C0(long j11) throws IOException {
        m108380y0(((int) j11) & 255);
        m108380y0(((int) (j11 >> 8)) & 255);
        m108380y0(((int) (j11 >> 16)) & 255);
        m108380y0(((int) (j11 >> 24)) & 255);
        m108380y0(((int) (j11 >> 32)) & 255);
        m108380y0(((int) (j11 >> 40)) & 255);
        m108380y0(((int) (j11 >> 48)) & 255);
        m108380y0(((int) (j11 >> 56)) & 255);
    }

    /* renamed from: F0 */
    public void m108336F0(int i11, int i12) throws IOException {
        m108346P0(i11, 5);
        m108337G0(i12);
    }

    /* renamed from: H0 */
    public void m108338H0(int i11, long j11) throws IOException {
        m108346P0(i11, 1);
        m108339I0(j11);
    }

    /* renamed from: J0 */
    public void m108340J0(int i11, int i12) throws IOException {
        m108346P0(i11, 0);
        m108341K0(i12);
    }

    /* renamed from: L0 */
    public void m108342L0(int i11, long j11) throws IOException {
        m108346P0(i11, 0);
        m108343M0(j11);
    }

    /* renamed from: N0 */
    public void m108344N0(int i11, String str) throws IOException {
        m108346P0(i11, 2);
        m108345O0(str);
    }

    /* renamed from: Q0 */
    public void m108347Q0(int i11, int i12) throws IOException {
        m108346P0(i11, 0);
        m108348R0(i12);
    }

    /* renamed from: S0 */
    public void m108350S0(int i11, long j11) throws IOException {
        m108346P0(i11, 0);
        m108351T0(j11);
    }

    /* renamed from: Z */
    public void m108354Z(int i11, boolean z11) throws IOException {
        m108346P0(i11, 0);
        m108356a0(z11);
    }

    /* renamed from: b0 */
    public void m108357b0(int i11, byte[] bArr) throws IOException {
        m108346P0(i11, 2);
        m108358c0(bArr);
    }

    /* renamed from: c0 */
    public void m108358c0(byte[] bArr) throws IOException {
        m108334D0(bArr.length);
        m108381z0(bArr);
    }

    /* renamed from: d0 */
    public void m108359d0(int i11, C32309a c32309a) throws IOException {
        m108346P0(i11, 2);
        m108360e0(c32309a);
    }

    /* renamed from: f0 */
    public void m108361f0(int i11, double d11) throws IOException {
        m108346P0(i11, 1);
        m108362g0(d11);
    }

    /* renamed from: h0 */
    public void m108363h0(int i11, int i12) throws IOException {
        m108346P0(i11, 0);
        m108364i0(i12);
    }

    /* renamed from: j0 */
    public void m108365j0(int i11, int i12) throws IOException {
        m108346P0(i11, 5);
        m108366k0(i12);
    }

    /* renamed from: l0 */
    public void m108367l0(int i11, long j11) throws IOException {
        m108346P0(i11, 1);
        m108368m0(j11);
    }

    /* renamed from: n0 */
    public void m108369n0(int i11, float f11) throws IOException {
        m108346P0(i11, 5);
        m108370o0(f11);
    }

    /* renamed from: p0 */
    public void m108371p0(int i11, AbstractC32311c abstractC32311c) throws IOException {
        m108346P0(i11, 3);
        m108372q0(abstractC32311c);
        m108346P0(i11, 4);
    }

    /* renamed from: r0 */
    public void m108373r0(int i11, int i12) throws IOException {
        m108346P0(i11, 0);
        m108374s0(i12);
    }

    /* renamed from: t0 */
    public void m108375t0(int i11, long j11) throws IOException {
        m108346P0(i11, 0);
        m108376u0(j11);
    }

    /* renamed from: v0 */
    public void m108377v0(int i11, AbstractC32311c abstractC32311c) throws IOException {
        m108346P0(i11, 2);
        m108378w0(abstractC32311c);
    }

    /* renamed from: y0 */
    public void m108380y0(int i11) throws IOException {
        m108379x0((byte) i11);
    }

    /* renamed from: z0 */
    public void m108381z0(byte[] bArr) throws IOException {
        m108331A0(bArr, 0, bArr.length);
    }

    /* renamed from: A */
    public static int m108284A(long j11) {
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

    /* renamed from: E */
    public static int m108288E(long j11) {
        return 8;
    }

    /* renamed from: K */
    public static int m108294K(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m108330z(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    /* renamed from: Q */
    public static int m108300Q(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    /* renamed from: T */
    public static CodedOutputStreamMicro m108302T(OutputStream outputStream) {
        return m108303U(outputStream, 4096);
    }

    /* renamed from: U */
    public static CodedOutputStreamMicro m108303U(OutputStream outputStream, int i11) {
        return new CodedOutputStreamMicro(outputStream, new byte[i11]);
    }

    /* renamed from: W */
    public static CodedOutputStreamMicro m108305W(byte[] bArr, int i11, int i12) {
        return new CodedOutputStreamMicro(bArr, i11, i12);
    }

    /* renamed from: i */
    public static int m108313i(double d11) {
        return 8;
    }

    /* renamed from: o */
    public static int m108319o(long j11) {
        return 8;
    }

    /* renamed from: u */
    public static int m108325u(int i11) {
        if (i11 >= 0) {
            return m108330z(i11);
        }
        return 10;
    }

    /* renamed from: z */
    public static int m108330z(int i11) {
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

    /* renamed from: A0 */
    public void m108331A0(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f101495b;
        int i14 = this.f101496c;
        if (i13 - i14 >= i12) {
            System.arraycopy(bArr, i11, this.f101494a, i14, i12);
            this.f101496c += i12;
            return;
        }
        int i15 = i13 - i14;
        System.arraycopy(bArr, i11, this.f101494a, i14, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f101496c = this.f101495b;
        m108352X();
        if (i17 > this.f101495b) {
            this.f101497d.write(bArr, i16, i17);
        } else {
            System.arraycopy(bArr, i16, this.f101494a, 0, i17);
            this.f101496c = i17;
        }
    }

    /* renamed from: B0 */
    public void m108332B0(int i11) throws IOException {
        m108380y0(i11 & 255);
        m108380y0((i11 >> 8) & 255);
        m108380y0((i11 >> 16) & 255);
        m108380y0((i11 >> 24) & 255);
    }

    /* renamed from: D0 */
    public void m108334D0(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            m108380y0((i11 & 127) | 128);
            i11 >>>= 7;
        }
        m108380y0(i11);
    }

    /* renamed from: E0 */
    public void m108335E0(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            m108380y0((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        m108380y0((int) j11);
    }

    /* renamed from: O0 */
    public void m108345O0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m108334D0(bytes.length);
        m108381z0(bytes);
    }

    /* renamed from: S */
    public void m108349S() throws IOException {
        if (this.f101497d != null) {
            m108352X();
        }
    }

    /* renamed from: X */
    public final void m108352X() throws IOException {
        OutputStream outputStream = this.f101497d;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.f101494a, 0, this.f101496c);
        this.f101496c = 0;
    }

    /* renamed from: Y */
    public int m108353Y() {
        if (this.f101497d == null) {
            return this.f101495b - this.f101496c;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* renamed from: s0 */
    public void m108374s0(int i11) throws IOException {
        if (i11 >= 0) {
            m108334D0(i11);
        } else {
            m108335E0(i11);
        }
    }

    /* renamed from: x0 */
    public void m108379x0(byte b11) throws IOException {
        if (this.f101496c == this.f101495b) {
            m108352X();
        }
        byte[] bArr = this.f101494a;
        int i11 = this.f101496c;
        this.f101496c = i11 + 1;
        bArr[i11] = b11;
    }

    /* renamed from: B */
    public static int m108285B(int i11, int i12) {
        return m108295L(i11) + m108286C(i12);
    }

    /* renamed from: D */
    public static int m108287D(int i11, long j11) {
        return m108295L(i11) + m108288E(j11);
    }

    /* renamed from: F */
    public static int m108289F(int i11, int i12) {
        return m108295L(i11) + m108290G(i12);
    }

    /* renamed from: G */
    public static int m108290G(int i11) {
        return m108330z(m108300Q(i11));
    }

    /* renamed from: H */
    public static int m108291H(int i11, long j11) {
        return m108295L(i11) + m108292I(j11);
    }

    /* renamed from: I */
    public static int m108292I(long j11) {
        return m108284A(m108301R(j11));
    }

    /* renamed from: J */
    public static int m108293J(int i11, String str) {
        return m108295L(i11) + m108294K(str);
    }

    /* renamed from: M */
    public static int m108296M(int i11, int i12) {
        return m108295L(i11) + m108297N(i12);
    }

    /* renamed from: N */
    public static int m108297N(int i11) {
        return m108330z(i11);
    }

    /* renamed from: O */
    public static int m108298O(int i11, long j11) {
        return m108295L(i11) + m108299P(j11);
    }

    /* renamed from: P */
    public static int m108299P(long j11) {
        return m108284A(j11);
    }

    /* renamed from: b */
    public static int m108306b(int i11, boolean z11) {
        return m108295L(i11) + m108307c(z11);
    }

    /* renamed from: d */
    public static int m108308d(int i11, byte[] bArr) {
        return m108295L(i11) + m108309e(bArr);
    }

    /* renamed from: f */
    public static int m108310f(int i11, C32309a c32309a) {
        return m108295L(i11) + m108311g(c32309a);
    }

    /* renamed from: g */
    public static int m108311g(C32309a c32309a) {
        return m108330z(c32309a.m131682i()) + c32309a.m131682i();
    }

    /* renamed from: h */
    public static int m108312h(int i11, double d11) {
        return m108295L(i11) + m108313i(d11);
    }

    /* renamed from: j */
    public static int m108314j(int i11, int i12) {
        return m108295L(i11) + m108315k(i12);
    }

    /* renamed from: k */
    public static int m108315k(int i11) {
        return m108330z(i11);
    }

    /* renamed from: l */
    public static int m108316l(int i11, int i12) {
        return m108295L(i11) + m108317m(i12);
    }

    /* renamed from: n */
    public static int m108318n(int i11, long j11) {
        return m108295L(i11) + m108319o(j11);
    }

    /* renamed from: p */
    public static int m108320p(int i11, float f11) {
        return m108295L(i11) + m108321q(f11);
    }

    /* renamed from: r */
    public static int m108322r(int i11, AbstractC32311c abstractC32311c) {
        return (m108295L(i11) * 2) + m108323s(abstractC32311c);
    }

    /* renamed from: s */
    public static int m108323s(AbstractC32311c abstractC32311c) {
        return abstractC32311c.getSerializedSize();
    }

    /* renamed from: t */
    public static int m108324t(int i11, int i12) {
        return m108295L(i11) + m108325u(i12);
    }

    /* renamed from: v */
    public static int m108326v(int i11, long j11) {
        return m108295L(i11) + m108327w(j11);
    }

    /* renamed from: w */
    public static int m108327w(long j11) {
        return m108284A(j11);
    }

    /* renamed from: x */
    public static int m108328x(int i11, AbstractC32311c abstractC32311c) {
        return m108295L(i11) + m108329y(abstractC32311c);
    }

    /* renamed from: y */
    public static int m108329y(AbstractC32311c abstractC32311c) {
        int serializedSize = abstractC32311c.getSerializedSize();
        return m108330z(serializedSize) + serializedSize;
    }

    /* renamed from: G0 */
    public void m108337G0(int i11) throws IOException {
        m108332B0(i11);
    }

    /* renamed from: I0 */
    public void m108339I0(long j11) throws IOException {
        m108333C0(j11);
    }

    /* renamed from: K0 */
    public void m108341K0(int i11) throws IOException {
        m108334D0(m108300Q(i11));
    }

    /* renamed from: M0 */
    public void m108343M0(long j11) throws IOException {
        m108335E0(m108301R(j11));
    }

    /* renamed from: P0 */
    public void m108346P0(int i11, int i12) throws IOException {
        m108334D0(C32312d.m131732c(i11, i12));
    }

    /* renamed from: R0 */
    public void m108348R0(int i11) throws IOException {
        m108334D0(i11);
    }

    /* renamed from: T0 */
    public void m108351T0(long j11) throws IOException {
        m108335E0(j11);
    }

    /* renamed from: a */
    public void m108355a() {
        if (m108353Y() == 0) {
        } else {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: a0 */
    public void m108356a0(boolean z11) throws IOException {
        m108380y0(z11 ? 1 : 0);
    }

    /* renamed from: e0 */
    public void m108360e0(C32309a c32309a) throws IOException {
        byte[] bArrM131683j = c32309a.m131683j();
        m108334D0(bArrM131683j.length);
        m108381z0(bArrM131683j);
    }

    /* renamed from: g0 */
    public void m108362g0(double d11) throws IOException {
        m108333C0(Double.doubleToLongBits(d11));
    }

    /* renamed from: i0 */
    public void m108364i0(int i11) throws IOException {
        m108334D0(i11);
    }

    /* renamed from: k0 */
    public void m108366k0(int i11) throws IOException {
        m108332B0(i11);
    }

    /* renamed from: m0 */
    public void m108368m0(long j11) throws IOException {
        m108333C0(j11);
    }

    /* renamed from: o0 */
    public void m108370o0(float f11) throws IOException {
        m108332B0(Float.floatToIntBits(f11));
    }

    /* renamed from: q0 */
    public void m108372q0(AbstractC32311c abstractC32311c) throws IOException {
        abstractC32311c.writeTo(this);
    }

    /* renamed from: u0 */
    public void m108376u0(long j11) throws IOException {
        m108335E0(j11);
    }

    /* renamed from: w0 */
    public void m108378w0(AbstractC32311c abstractC32311c) throws IOException {
        m108334D0(abstractC32311c.getCachedSize());
        abstractC32311c.writeTo(this);
    }

    public CodedOutputStreamMicro(OutputStream outputStream, byte[] bArr) {
        this.f101497d = outputStream;
        this.f101494a = bArr;
        this.f101496c = 0;
        this.f101495b = bArr.length;
    }
}
