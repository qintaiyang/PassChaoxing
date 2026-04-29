package com.squareup.moshi;

import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import javax.annotation.Nullable;
import okio.C38204i1;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38226m;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30159m extends AbstractC30163q {

    /* renamed from: n */
    public static final String[] f114704n = new String[128];

    /* renamed from: k */
    public final InterfaceC38226m f114705k;

    /* renamed from: l */
    public String f114706l = Constants.COLON_SEPARATOR;

    /* renamed from: m */
    public String f114707m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.m$a */
    public class a implements InterfaceC38192e1 {
        public a() {
        }

        @Override // okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (C30159m.this.m122105o0() != 9) {
                throw new AssertionError();
            }
            C30159m c30159m = C30159m.this;
            int i11 = c30159m.f114731a;
            c30159m.f114731a = i11 - 1;
            int[] iArr = c30159m.f114734d;
            int i12 = i11 - 2;
            iArr[i12] = iArr[i12] + 1;
        }

        @Override // okio.InterfaceC38192e1, java.io.Flushable
        public void flush() throws IOException {
            C30159m.this.f114705k.flush();
        }

        @Override // okio.InterfaceC38192e1
        public C38204i1 timeout() {
            return C38204i1.NONE;
        }

        @Override // okio.InterfaceC38192e1
        public void write(C38223l c38223l, long j11) throws IOException {
            C30159m.this.f114705k.write(c38223l, j11);
        }
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: p */
    public AbstractC30163q mo122081p() throws IOException {
        return m122073I0(1, 2, ']');
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: v */
    public AbstractC30163q mo122083v() throws IOException {
        this.f114738h = false;
        return m122073I0(3, 5, '}');
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f114704n[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f114704n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m122066L0(InterfaceC38226m interfaceC38226m, String str) throws IOException {
        String str2;
        String[] strArr = f114704n;
        interfaceC38226m.writeByte(34);
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i11 < i12) {
                        interfaceC38226m.mo157244o(str, i11, i12);
                    }
                    interfaceC38226m.mo157238V(str2);
                    i11 = i12 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i12) {
                }
                interfaceC38226m.mo157238V(str2);
                i11 = i12 + 1;
            }
        }
        if (i11 < length) {
            interfaceC38226m.mo157244o(str, i11, length);
        }
        interfaceC38226m.writeByte(34);
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: A0 */
    public AbstractC30163q mo122067A0(@Nullable Number number) throws IOException {
        if (number == null) {
            return mo122080m0();
        }
        String string = number.toString();
        if (!this.f114736f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(string);
        }
        m122076M0();
        m122072H0();
        this.f114705k.mo157238V(string);
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: B0 */
    public AbstractC30163q mo122068B0(String str) throws IOException {
        if (str == null) {
            return mo122080m0();
        }
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(str);
        }
        m122076M0();
        m122072H0();
        m122066L0(this.f114705k, str);
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: D0 */
    public AbstractC30163q mo122069D0(boolean z11) throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + getPath());
        }
        m122076M0();
        m122072H0();
        this.f114705k.mo157238V(z11 ? C40111a.f146200j : "false");
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: E0 */
    public InterfaceC38226m mo122070E0() throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("BufferedSink cannot be used as a map key in JSON at path " + getPath());
        }
        m122076M0();
        m122072H0();
        m122108q0(9);
        return C38239s0.m157769d(new a());
    }

    /* renamed from: J0 */
    public final void m122074J0() throws IOException {
        if (this.f114735e == null) {
            return;
        }
        this.f114705k.writeByte(10);
        int i11 = this.f114731a;
        for (int i12 = 1; i12 < i11; i12++) {
            this.f114705k.mo157238V(this.f114735e);
        }
    }

    /* renamed from: K0 */
    public final AbstractC30163q m122075K0(int i11, int i12, char c11) throws IOException {
        int i13 = this.f114731a;
        int i14 = this.f114739i;
        if (i13 == i14) {
            int[] iArr = this.f114732b;
            if (iArr[i13 - 1] == i11 || iArr[i13 - 1] == i12) {
                this.f114739i = ~i14;
                return this;
            }
        }
        m122072H0();
        m122104j();
        m122108q0(i11);
        this.f114734d[this.f114731a - 1] = 0;
        this.f114705k.writeByte(c11);
        return this;
    }

    /* renamed from: M0 */
    public final void m122076M0() throws IOException {
        if (this.f114707m != null) {
            m122071G0();
            m122066L0(this.f114705k, this.f114707m);
            this.f114707m = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f114705k.close();
        int i11 = this.f114731a;
        if (i11 > 1 || (i11 == 1 && this.f114732b[i11 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f114731a = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f114731a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f114705k.flush();
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: g */
    public AbstractC30163q mo122077g() throws IOException {
        if (!this.f114738h) {
            m122076M0();
            return m122075K0(1, 2, '[');
        }
        throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: i */
    public AbstractC30163q mo122078i() throws IOException {
        if (!this.f114738h) {
            m122076M0();
            return m122075K0(3, 5, '{');
        }
        throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: l0 */
    public AbstractC30163q mo122079l0(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f114731a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iM122105o0 = m122105o0();
        if ((iM122105o0 != 3 && iM122105o0 != 5) || this.f114707m != null || this.f114738h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f114707m = str;
        this.f114733c[this.f114731a - 1] = str;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: m0 */
    public AbstractC30163q mo122080m0() throws IOException {
        if (this.f114738h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        if (this.f114707m != null) {
            if (!this.f114737g) {
                this.f114707m = null;
                return this;
            }
            m122076M0();
        }
        m122072H0();
        this.f114705k.mo157238V("null");
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: x0 */
    public AbstractC30163q mo122084x0(double d11) throws IOException {
        if (!this.f114736f && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d11);
        }
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(Double.toString(d11));
        }
        m122076M0();
        m122072H0();
        this.f114705k.mo157238V(Double.toString(d11));
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: y0 */
    public AbstractC30163q mo122085y0(long j11) throws IOException {
        if (this.f114738h) {
            this.f114738h = false;
            return mo122079l0(Long.toString(j11));
        }
        m122076M0();
        m122072H0();
        this.f114705k.mo157238V(Long.toString(j11));
        int[] iArr = this.f114734d;
        int i11 = this.f114731a - 1;
        iArr[i11] = iArr[i11] + 1;
        return this;
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: z0 */
    public AbstractC30163q mo122086z0(Boolean bool) throws IOException {
        return bool == null ? mo122080m0() : mo122069D0(bool.booleanValue());
    }

    public C30159m(InterfaceC38226m interfaceC38226m) {
        if (interfaceC38226m != null) {
            this.f114705k = interfaceC38226m;
            m122108q0(6);
            return;
        }
        throw new NullPointerException("sink == null");
    }

    /* renamed from: G0 */
    public final void m122071G0() throws IOException {
        int iM122105o0 = m122105o0();
        if (iM122105o0 == 5) {
            this.f114705k.writeByte(44);
        } else if (iM122105o0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m122074J0();
        m122109r0(4);
    }

    /* renamed from: H0 */
    public final void m122072H0() throws IOException {
        int iM122105o0 = m122105o0();
        int i11 = 2;
        if (iM122105o0 != 1) {
            if (iM122105o0 != 2) {
                if (iM122105o0 != 4) {
                    if (iM122105o0 != 9) {
                        i11 = 7;
                        if (iM122105o0 != 6) {
                            if (iM122105o0 == 7) {
                                if (!this.f114736f) {
                                    throw new IllegalStateException("JSON must have only one top-level value.");
                                }
                            } else {
                                throw new IllegalStateException("Nesting problem.");
                            }
                        }
                    } else {
                        throw new IllegalStateException("Sink from valueSink() was not closed");
                    }
                } else {
                    this.f114705k.mo157238V(this.f114706l);
                    i11 = 5;
                }
            } else {
                this.f114705k.writeByte(44);
                m122074J0();
            }
        } else {
            m122074J0();
        }
        m122109r0(i11);
    }

    /* renamed from: I0 */
    public final AbstractC30163q m122073I0(int i11, int i12, char c11) throws IOException {
        int iM122105o0 = m122105o0();
        if (iM122105o0 != i12 && iM122105o0 != i11) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f114707m == null) {
            int i13 = this.f114731a;
            int i14 = this.f114739i;
            if (i13 == (~i14)) {
                this.f114739i = ~i14;
                return this;
            }
            int i15 = i13 - 1;
            this.f114731a = i15;
            this.f114733c[i15] = null;
            int[] iArr = this.f114734d;
            int i16 = i13 - 2;
            iArr[i16] = iArr[i16] + 1;
            if (iM122105o0 == i12) {
                m122074J0();
            }
            this.f114705k.writeByte(c11);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f114707m);
    }

    @Override // com.squareup.moshi.AbstractC30163q
    /* renamed from: s0 */
    public void mo122082s0(String str) {
        String str2;
        super.mo122082s0(str);
        if (!str.isEmpty()) {
            str2 = ": ";
        } else {
            str2 = Constants.COLON_SEPARATOR;
        }
        this.f114706l = str2;
    }
}
