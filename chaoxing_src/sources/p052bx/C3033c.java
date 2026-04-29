package p052bx;

import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3033c implements Closeable, Flushable {

    /* renamed from: j */
    public static final Pattern f3374j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: k */
    public static final String[] f3375k = new String[128];

    /* renamed from: l */
    public static final String[] f3376l;

    /* renamed from: a */
    public final Writer f3377a;

    /* renamed from: b */
    public int[] f3378b = new int[32];

    /* renamed from: c */
    public int f3379c = 0;

    /* renamed from: d */
    public String f3380d;

    /* renamed from: e */
    public String f3381e;

    /* renamed from: f */
    public boolean f3382f;

    /* renamed from: g */
    public boolean f3383g;

    /* renamed from: h */
    public String f3384h;

    /* renamed from: i */
    public boolean f3385i;

    /* renamed from: q */
    public C3033c mo4764q() throws IOException {
        return m4762p(1, 2, ']');
    }

    /* renamed from: v */
    public C3033c mo4770v() throws IOException {
        return m4762p(3, 5, '}');
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f3375k[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f3375k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f3376l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    /* renamed from: i0 */
    public static boolean m4744i0(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    /* renamed from: B0 */
    public C3033c mo4746B0(Boolean bool) throws IOException {
        if (bool == null) {
            return mo4761o0();
        }
        m4751F0();
        m4755h();
        this.f3377a.write(bool.booleanValue() ? C40111a.f146200j : "false");
        return this;
    }

    /* renamed from: C0 */
    public C3033c mo4747C0(Number number) throws IOException {
        if (number == null) {
            return mo4761o0();
        }
        m4751F0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!m4744i0(cls) && !f3374j.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f3382f) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        m4755h();
        this.f3377a.append((CharSequence) string);
        return this;
    }

    /* renamed from: D */
    public final boolean m4748D() {
        return this.f3385i;
    }

    /* renamed from: D0 */
    public C3033c mo4749D0(String str) throws IOException {
        if (str == null) {
            return mo4761o0();
        }
        m4751F0();
        m4755h();
        m4773x0(str);
        return this;
    }

    /* renamed from: F0 */
    public final void m4751F0() throws IOException {
        if (this.f3384h != null) {
            m4754g();
            m4773x0(this.f3384h);
            this.f3384h = null;
        }
    }

    /* renamed from: c0 */
    public final boolean m4752c0() {
        return this.f3383g;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3377a.close();
        int i11 = this.f3379c;
        if (i11 > 1 || (i11 == 1 && this.f3378b[i11 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f3379c = 0;
    }

    /* renamed from: f0 */
    public boolean m4753f0() {
        return this.f3382f;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f3379c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f3377a.flush();
    }

    /* renamed from: l0 */
    public C3033c mo4758l0(String str) throws IOException {
        if (str == null) {
            return mo4761o0();
        }
        m4751F0();
        m4755h();
        this.f3377a.append((CharSequence) str);
        return this;
    }

    /* renamed from: m0 */
    public C3033c mo4759m0(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f3384h != null) {
            throw new IllegalStateException();
        }
        if (this.f3379c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f3384h = str;
        return this;
    }

    /* renamed from: n0 */
    public final void m4760n0() throws IOException {
        if (this.f3380d == null) {
            return;
        }
        this.f3377a.write(10);
        int i11 = this.f3379c;
        for (int i12 = 1; i12 < i11; i12++) {
            this.f3377a.write(this.f3380d);
        }
    }

    /* renamed from: o0 */
    public C3033c mo4761o0() throws IOException {
        if (this.f3384h != null) {
            if (!this.f3385i) {
                this.f3384h = null;
                return this;
            }
            m4751F0();
        }
        m4755h();
        this.f3377a.write("null");
        return this;
    }

    /* renamed from: q0 */
    public final int m4765q0() {
        int i11 = this.f3379c;
        if (i11 != 0) {
            return this.f3378b[i11 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: r0 */
    public final void m4766r0(int i11) {
        int i12 = this.f3379c;
        int[] iArr = this.f3378b;
        if (i12 == iArr.length) {
            this.f3378b = Arrays.copyOf(iArr, i12 * 2);
        }
        int[] iArr2 = this.f3378b;
        int i13 = this.f3379c;
        this.f3379c = i13 + 1;
        iArr2[i13] = i11;
    }

    /* renamed from: s0 */
    public final void m4767s0(int i11) {
        this.f3378b[this.f3379c - 1] = i11;
    }

    /* renamed from: t0 */
    public final void m4768t0(boolean z11) {
        this.f3383g = z11;
    }

    /* renamed from: v0 */
    public final void m4771v0(boolean z11) {
        this.f3382f = z11;
    }

    /* renamed from: w0 */
    public final void m4772w0(boolean z11) {
        this.f3385i = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4773x0(String str) throws IOException {
        String str2;
        String[] strArr = this.f3383g ? f3376l : f3375k;
        this.f3377a.write(34);
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i11 < i12) {
                        this.f3377a.write(str, i11, i12 - i11);
                    }
                    this.f3377a.write(str2);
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
                this.f3377a.write(str2);
                i11 = i12 + 1;
            }
        }
        if (i11 < length) {
            this.f3377a.write(str, i11, length - i11);
        }
        this.f3377a.write(34);
    }

    public C3033c(Writer writer) {
        m4766r0(6);
        this.f3381e = Constants.COLON_SEPARATOR;
        this.f3385i = true;
        Objects.requireNonNull(writer, "out == null");
        this.f3377a = writer;
    }

    /* renamed from: A0 */
    public C3033c mo4745A0(long j11) throws IOException {
        m4751F0();
        m4755h();
        this.f3377a.write(Long.toString(j11));
        return this;
    }

    /* renamed from: E0 */
    public C3033c mo4750E0(boolean z11) throws IOException {
        String str;
        m4751F0();
        m4755h();
        Writer writer = this.f3377a;
        if (z11) {
            str = C40111a.f146200j;
        } else {
            str = "false";
        }
        writer.write(str);
        return this;
    }

    /* renamed from: g */
    public final void m4754g() throws IOException {
        int iM4765q0 = m4765q0();
        if (iM4765q0 == 5) {
            this.f3377a.write(44);
        } else if (iM4765q0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m4760n0();
        m4767s0(4);
    }

    /* renamed from: h */
    public final void m4755h() throws IOException {
        int iM4765q0 = m4765q0();
        if (iM4765q0 != 1) {
            if (iM4765q0 != 2) {
                if (iM4765q0 != 4) {
                    if (iM4765q0 != 6) {
                        if (iM4765q0 == 7) {
                            if (!this.f3382f) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    m4767s0(7);
                    return;
                }
                this.f3377a.append((CharSequence) this.f3381e);
                m4767s0(5);
                return;
            }
            this.f3377a.append(',');
            m4760n0();
            return;
        }
        m4767s0(2);
        m4760n0();
    }

    /* renamed from: i */
    public C3033c mo4756i() throws IOException {
        m4751F0();
        return m4763p0(1, '[');
    }

    /* renamed from: j */
    public C3033c mo4757j() throws IOException {
        m4751F0();
        return m4763p0(3, '{');
    }

    /* renamed from: p */
    public final C3033c m4762p(int i11, int i12, char c11) throws IOException {
        int iM4765q0 = m4765q0();
        if (iM4765q0 != i12 && iM4765q0 != i11) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f3384h == null) {
            this.f3379c--;
            if (iM4765q0 == i12) {
                m4760n0();
            }
            this.f3377a.write(c11);
            return this;
        }
        throw new IllegalStateException("Dangling name: " + this.f3384h);
    }

    /* renamed from: p0 */
    public final C3033c m4763p0(int i11, char c11) throws IOException {
        m4755h();
        m4766r0(i11);
        this.f3377a.write(c11);
        return this;
    }

    /* renamed from: u0 */
    public final void m4769u0(String str) {
        if (str.length() == 0) {
            this.f3380d = null;
            this.f3381e = Constants.COLON_SEPARATOR;
        } else {
            this.f3380d = str;
            this.f3381e = ": ";
        }
    }

    /* renamed from: y0 */
    public C3033c mo4774y0(double d11) throws IOException {
        m4751F0();
        if (!this.f3382f && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d11);
        }
        m4755h();
        this.f3377a.append((CharSequence) Double.toString(d11));
        return this;
    }

    /* renamed from: z0 */
    public C3033c mo4775z0(float f11) throws IOException {
        m4751F0();
        if (!this.f3382f && (Float.isNaN(f11) || Float.isInfinite(f11))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + f11);
        }
        m4755h();
        this.f3377a.append((CharSequence) Float.toString(f11));
        return this;
    }
}
