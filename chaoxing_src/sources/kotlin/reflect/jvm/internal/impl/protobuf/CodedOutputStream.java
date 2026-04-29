package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
import p501d1.C32366o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CodedOutputStream {

    /* renamed from: a */
    public final byte[] f135407a;

    /* renamed from: b */
    public final int f135408b;

    /* renamed from: e */
    public final OutputStream f135411e;

    /* renamed from: d */
    public int f135410d = 0;

    /* renamed from: c */
    public int f135409c = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    /* renamed from: D */
    public static int m147383D(int i11) {
        return m147410v(WireFormat.m147481c(i11, 0));
    }

    /* renamed from: H */
    public static long m147387H(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    /* renamed from: b */
    public static int m147390b(boolean z11) {
        return 1;
    }

    /* renamed from: c */
    public static int m147391c(byte[] bArr) {
        return m147410v(bArr.length) + bArr.length;
    }

    /* renamed from: j */
    public static int m147398j(int i11) {
        return 4;
    }

    /* renamed from: m */
    public static int m147401m(float f11) {
        return 4;
    }

    /* renamed from: x */
    public static int m147412x(int i11) {
        return 4;
    }

    /* renamed from: L */
    public void m147417L(int i11, boolean z11) throws IOException {
        m147454w0(i11, 0);
        m147418M(z11);
    }

    /* renamed from: N */
    public void m147419N(byte[] bArr) throws IOException {
        m147446o0(bArr.length);
        m147442k0(bArr);
    }

    /* renamed from: O */
    public void m147420O(int i11, AbstractC36226d abstractC36226d) throws IOException {
        m147454w0(i11, 2);
        m147421P(abstractC36226d);
    }

    /* renamed from: Q */
    public void m147422Q(int i11, double d11) throws IOException {
        m147454w0(i11, 1);
        m147423R(d11);
    }

    /* renamed from: S */
    public void m147424S(int i11, int i12) throws IOException {
        m147454w0(i11, 0);
        m147425T(i12);
    }

    /* renamed from: W */
    public void m147428W(int i11, float f11) throws IOException {
        m147454w0(i11, 5);
        m147429X(f11);
    }

    /* renamed from: Y */
    public void m147430Y(int i11, InterfaceC36236n interfaceC36236n) throws IOException {
        m147454w0(i11, 3);
        m147431Z(interfaceC36236n);
        m147454w0(i11, 4);
    }

    /* renamed from: a0 */
    public void m147432a0(int i11, int i12) throws IOException {
        m147454w0(i11, 0);
        m147433b0(i12);
    }

    /* renamed from: d0 */
    public void m147435d0(int i11, InterfaceC36236n interfaceC36236n) throws IOException {
        m147454w0(i11, 2);
        m147436e0(interfaceC36236n);
    }

    /* renamed from: f0 */
    public void m147437f0(int i11, InterfaceC36236n interfaceC36236n) throws IOException {
        m147454w0(1, 3);
        m147455x0(2, i11);
        m147435d0(3, interfaceC36236n);
        m147454w0(1, 4);
    }

    /* renamed from: h0 */
    public void m147439h0(int i11) throws IOException {
        m147438g0((byte) i11);
    }

    /* renamed from: i0 */
    public void m147440i0(AbstractC36226d abstractC36226d) throws IOException {
        m147441j0(abstractC36226d, 0, abstractC36226d.size());
    }

    /* renamed from: k0 */
    public void m147442k0(byte[] bArr) throws IOException {
        m147443l0(bArr, 0, bArr.length);
    }

    /* renamed from: n0 */
    public void m147445n0(long j11) throws IOException {
        m147439h0(((int) j11) & 255);
        m147439h0(((int) (j11 >> 8)) & 255);
        m147439h0(((int) (j11 >> 16)) & 255);
        m147439h0(((int) (j11 >> 24)) & 255);
        m147439h0(((int) (j11 >> 32)) & 255);
        m147439h0(((int) (j11 >> 40)) & 255);
        m147439h0(((int) (j11 >> 48)) & 255);
        m147439h0(((int) (j11 >> 56)) & 255);
    }

    /* renamed from: t0 */
    public void m147451t0(int i11, long j11) throws IOException {
        m147454w0(i11, 0);
        m147452u0(j11);
    }

    /* renamed from: x0 */
    public void m147455x0(int i11, int i12) throws IOException {
        m147454w0(i11, 0);
        m147456y0(i12);
    }

    /* renamed from: C */
    public static int m147382C(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m147410v(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("UTF-8 not supported.", e11);
        }
    }

    /* renamed from: G */
    public static int m147386G(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    /* renamed from: J */
    public static CodedOutputStream m147388J(OutputStream outputStream, int i11) {
        return new CodedOutputStream(outputStream, new byte[i11]);
    }

    /* renamed from: g */
    public static int m147395g(double d11) {
        return 8;
    }

    /* renamed from: k */
    public static int m147399k(long j11) {
        return 8;
    }

    /* renamed from: p */
    public static int m147404p(int i11) {
        if (i11 >= 0) {
            return m147410v(i11);
        }
        return 10;
    }

    /* renamed from: u */
    public static int m147409u(int i11) {
        if (i11 > 4096) {
            return 4096;
        }
        return i11;
    }

    /* renamed from: v */
    public static int m147410v(int i11) {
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

    /* renamed from: w */
    public static int m147411w(long j11) {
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

    /* renamed from: y */
    public static int m147413y(long j11) {
        return 8;
    }

    /* renamed from: I */
    public void m147415I() throws IOException {
        if (this.f135411e != null) {
            m147416K();
        }
    }

    /* renamed from: K */
    public final void m147416K() throws IOException {
        OutputStream outputStream = this.f135411e;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.f135407a, 0, this.f135409c);
        this.f135409c = 0;
    }

    /* renamed from: b0 */
    public void m147433b0(int i11) throws IOException {
        if (i11 >= 0) {
            m147446o0(i11);
        } else {
            m147447p0(i11);
        }
    }

    /* renamed from: g0 */
    public void m147438g0(byte b11) throws IOException {
        if (this.f135409c == this.f135408b) {
            m147416K();
        }
        byte[] bArr = this.f135407a;
        int i11 = this.f135409c;
        this.f135409c = i11 + 1;
        bArr[i11] = b11;
        this.f135410d++;
    }

    /* renamed from: j0 */
    public void m147441j0(AbstractC36226d abstractC36226d, int i11, int i12) throws IOException {
        int i13 = this.f135408b;
        int i14 = this.f135409c;
        if (i13 - i14 >= i12) {
            abstractC36226d.m147509i(this.f135407a, i11, i14, i12);
            this.f135409c += i12;
            this.f135410d += i12;
            return;
        }
        int i15 = i13 - i14;
        abstractC36226d.m147509i(this.f135407a, i11, i14, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f135409c = this.f135408b;
        this.f135410d += i15;
        m147416K();
        if (i17 <= this.f135408b) {
            abstractC36226d.m147509i(this.f135407a, i16, 0, i17);
            this.f135409c = i17;
        } else {
            abstractC36226d.m147506A(this.f135411e, i16, i17);
        }
        this.f135410d += i17;
    }

    /* renamed from: l0 */
    public void m147443l0(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f135408b;
        int i14 = this.f135409c;
        if (i13 - i14 >= i12) {
            System.arraycopy(bArr, i11, this.f135407a, i14, i12);
            this.f135409c += i12;
            this.f135410d += i12;
            return;
        }
        int i15 = i13 - i14;
        System.arraycopy(bArr, i11, this.f135407a, i14, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f135409c = this.f135408b;
        this.f135410d += i15;
        m147416K();
        if (i17 <= this.f135408b) {
            System.arraycopy(bArr, i16, this.f135407a, 0, i17);
            this.f135409c = i17;
        } else {
            this.f135411e.write(bArr, i16, i17);
        }
        this.f135410d += i17;
    }

    /* renamed from: m0 */
    public void m147444m0(int i11) throws IOException {
        m147439h0(i11 & 255);
        m147439h0((i11 >> 8) & 255);
        m147439h0((i11 >> 16) & 255);
        m147439h0((i11 >> 24) & 255);
    }

    /* renamed from: o0 */
    public void m147446o0(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            m147439h0((i11 & 127) | 128);
            i11 >>>= 7;
        }
        m147439h0(i11);
    }

    /* renamed from: p0 */
    public void m147447p0(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            m147439h0((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        m147439h0((int) j11);
    }

    /* renamed from: v0 */
    public void m147453v0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m147446o0(bytes.length);
        m147442k0(bytes);
    }

    public CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f135411e = outputStream;
        this.f135407a = bArr;
        this.f135408b = bArr.length;
    }

    /* renamed from: A */
    public static int m147380A(int i11, long j11) {
        return m147383D(i11) + m147381B(j11);
    }

    /* renamed from: B */
    public static int m147381B(long j11) {
        return m147411w(m147387H(j11));
    }

    /* renamed from: E */
    public static int m147384E(int i11) {
        return m147410v(i11);
    }

    /* renamed from: F */
    public static int m147385F(long j11) {
        return m147411w(j11);
    }

    /* renamed from: a */
    public static int m147389a(int i11, boolean z11) {
        return m147383D(i11) + m147390b(z11);
    }

    /* renamed from: d */
    public static int m147392d(int i11, AbstractC36226d abstractC36226d) {
        return m147383D(i11) + m147393e(abstractC36226d);
    }

    /* renamed from: e */
    public static int m147393e(AbstractC36226d abstractC36226d) {
        return m147410v(abstractC36226d.size()) + abstractC36226d.size();
    }

    /* renamed from: f */
    public static int m147394f(int i11, double d11) {
        return m147383D(i11) + m147395g(d11);
    }

    /* renamed from: h */
    public static int m147396h(int i11, int i12) {
        return m147383D(i11) + m147397i(i12);
    }

    /* renamed from: i */
    public static int m147397i(int i11) {
        return m147404p(i11);
    }

    /* renamed from: l */
    public static int m147400l(int i11, float f11) {
        return m147383D(i11) + m147401m(f11);
    }

    /* renamed from: n */
    public static int m147402n(InterfaceC36236n interfaceC36236n) {
        return interfaceC36236n.getSerializedSize();
    }

    /* renamed from: o */
    public static int m147403o(int i11, int i12) {
        return m147383D(i11) + m147404p(i12);
    }

    /* renamed from: q */
    public static int m147405q(long j11) {
        return m147411w(j11);
    }

    /* renamed from: r */
    public static int m147406r(C36232j c36232j) {
        int iM147607b = c36232j.m147607b();
        return m147410v(iM147607b) + iM147607b;
    }

    /* renamed from: s */
    public static int m147407s(int i11, InterfaceC36236n interfaceC36236n) {
        return m147383D(i11) + m147408t(interfaceC36236n);
    }

    /* renamed from: t */
    public static int m147408t(InterfaceC36236n interfaceC36236n) {
        int serializedSize = interfaceC36236n.getSerializedSize();
        return m147410v(serializedSize) + serializedSize;
    }

    /* renamed from: z */
    public static int m147414z(int i11) {
        return m147410v(m147386G(i11));
    }

    /* renamed from: M */
    public void m147418M(boolean z11) throws IOException {
        m147439h0(z11 ? 1 : 0);
    }

    /* renamed from: P */
    public void m147421P(AbstractC36226d abstractC36226d) throws IOException {
        m147446o0(abstractC36226d.size());
        m147440i0(abstractC36226d);
    }

    /* renamed from: R */
    public void m147423R(double d11) throws IOException {
        m147445n0(Double.doubleToRawLongBits(d11));
    }

    /* renamed from: T */
    public void m147425T(int i11) throws IOException {
        m147433b0(i11);
    }

    /* renamed from: U */
    public void m147426U(int i11) throws IOException {
        m147444m0(i11);
    }

    /* renamed from: V */
    public void m147427V(long j11) throws IOException {
        m147445n0(j11);
    }

    /* renamed from: X */
    public void m147429X(float f11) throws IOException {
        m147444m0(Float.floatToRawIntBits(f11));
    }

    /* renamed from: Z */
    public void m147431Z(InterfaceC36236n interfaceC36236n) throws IOException {
        interfaceC36236n.writeTo(this);
    }

    /* renamed from: c0 */
    public void m147434c0(long j11) throws IOException {
        m147447p0(j11);
    }

    /* renamed from: e0 */
    public void m147436e0(InterfaceC36236n interfaceC36236n) throws IOException {
        m147446o0(interfaceC36236n.getSerializedSize());
        interfaceC36236n.writeTo(this);
    }

    /* renamed from: q0 */
    public void m147448q0(int i11) throws IOException {
        m147444m0(i11);
    }

    /* renamed from: r0 */
    public void m147449r0(long j11) throws IOException {
        m147445n0(j11);
    }

    /* renamed from: s0 */
    public void m147450s0(int i11) throws IOException {
        m147446o0(m147386G(i11));
    }

    /* renamed from: u0 */
    public void m147452u0(long j11) throws IOException {
        m147447p0(m147387H(j11));
    }

    /* renamed from: w0 */
    public void m147454w0(int i11, int i12) throws IOException {
        m147446o0(WireFormat.m147481c(i11, i12));
    }

    /* renamed from: y0 */
    public void m147456y0(int i11) throws IOException {
        m147446o0(i11);
    }

    /* renamed from: z0 */
    public void m147457z0(long j11) throws IOException {
        m147447p0(j11);
    }
}
