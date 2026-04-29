package p052bx;

import com.google.gson.internal.AbstractC26927e;
import com.google.gson.internal.bind.C26923a;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import kotlin.text.C36700v0;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3031a implements Closeable {

    /* renamed from: A */
    public static final int f3323A = 10;

    /* renamed from: B */
    public static final int f3324B = 11;

    /* renamed from: C */
    public static final int f3325C = 12;

    /* renamed from: D */
    public static final int f3326D = 13;

    /* renamed from: E */
    public static final int f3327E = 14;

    /* renamed from: F */
    public static final int f3328F = 15;

    /* renamed from: G */
    public static final int f3329G = 16;

    /* renamed from: H */
    public static final int f3330H = 17;

    /* renamed from: I */
    public static final int f3331I = 0;

    /* renamed from: J */
    public static final int f3332J = 1;

    /* renamed from: K */
    public static final int f3333K = 2;

    /* renamed from: L */
    public static final int f3334L = 3;

    /* renamed from: M */
    public static final int f3335M = 4;

    /* renamed from: N */
    public static final int f3336N = 5;

    /* renamed from: O */
    public static final int f3337O = 6;

    /* renamed from: P */
    public static final int f3338P = 7;

    /* renamed from: Q */
    public static final int f3339Q = 1024;

    /* renamed from: p */
    public static final long f3340p = -922337203685477580L;

    /* renamed from: q */
    public static final int f3341q = 0;

    /* renamed from: r */
    public static final int f3342r = 1;

    /* renamed from: s */
    public static final int f3343s = 2;

    /* renamed from: t */
    public static final int f3344t = 3;

    /* renamed from: u */
    public static final int f3345u = 4;

    /* renamed from: v */
    public static final int f3346v = 5;

    /* renamed from: w */
    public static final int f3347w = 6;

    /* renamed from: x */
    public static final int f3348x = 7;

    /* renamed from: y */
    public static final int f3349y = 8;

    /* renamed from: z */
    public static final int f3350z = 9;

    /* renamed from: a */
    public final Reader f3351a;

    /* renamed from: i */
    public long f3359i;

    /* renamed from: j */
    public int f3360j;

    /* renamed from: k */
    public String f3361k;

    /* renamed from: l */
    public int[] f3362l;

    /* renamed from: n */
    public String[] f3364n;

    /* renamed from: o */
    public int[] f3365o;

    /* renamed from: b */
    public boolean f3352b = false;

    /* renamed from: c */
    public final char[] f3353c = new char[1024];

    /* renamed from: d */
    public int f3354d = 0;

    /* renamed from: e */
    public int f3355e = 0;

    /* renamed from: f */
    public int f3356f = 0;

    /* renamed from: g */
    public int f3357g = 0;

    /* renamed from: h */
    public int f3358h = 0;

    /* renamed from: m */
    public int f3363m = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bx.a$a */
    public class a extends AbstractC26927e {
        @Override // com.google.gson.internal.AbstractC26927e
        /* renamed from: a */
        public void mo4743a(C3031a c3031a) throws IOException {
            if (c3031a instanceof C26923a) {
                ((C26923a) c3031a).m108209P0();
                return;
            }
            int iM4729p = c3031a.f3358h;
            if (iM4729p == 0) {
                iM4729p = c3031a.m4729p();
            }
            if (iM4729p == 13) {
                c3031a.f3358h = 9;
                return;
            }
            if (iM4729p == 12) {
                c3031a.f3358h = 8;
                return;
            }
            if (iM4729p == 14) {
                c3031a.f3358h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + c3031a.mo4741y0() + c3031a.m4727n0());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        m4722i();
     */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m4716H0() throws IOException {
        do {
            int i11 = 0;
            while (true) {
                int i12 = this.f3354d;
                if (i12 + i11 < this.f3355e) {
                    char c11 = this.f3353c[i12 + i11];
                    if (c11 != '\t' && c11 != '\n' && c11 != '\f' && c11 != '\r' && c11 != ' ') {
                        if (c11 != '#') {
                            if (c11 != ',') {
                                if (c11 != '/' && c11 != '=') {
                                    if (c11 != '{' && c11 != '}' && c11 != ':') {
                                        if (c11 != ';') {
                                            switch (c11) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.f3354d = i12 + i11;
                }
            }
            this.f3354d += i11;
            return;
        } while (m4711D(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: I0 */
    public void mo4717I0() throws IOException {
        int i11 = 0;
        do {
            int iM4729p = this.f3358h;
            if (iM4729p == 0) {
                iM4729p = m4729p();
            }
            switch (iM4729p) {
                case 1:
                    m4709B0(3);
                    i11++;
                    this.f3358h = 0;
                    break;
                case 2:
                    if (i11 == 0) {
                        this.f3364n[this.f3363m - 1] = null;
                    }
                    this.f3363m--;
                    i11--;
                    this.f3358h = 0;
                    break;
                case 3:
                    m4709B0(1);
                    i11++;
                    this.f3358h = 0;
                    break;
                case 4:
                    this.f3363m--;
                    i11--;
                    this.f3358h = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f3358h = 0;
                    break;
                case 8:
                    m4713E0('\'');
                    this.f3358h = 0;
                    break;
                case 9:
                    m4713E0(C36700v0.f136558b);
                    this.f3358h = 0;
                    break;
                case 10:
                    m4716H0();
                    this.f3358h = 0;
                    break;
                case 12:
                    m4713E0('\'');
                    if (i11 == 0) {
                        this.f3364n[this.f3363m - 1] = "<skipped>";
                    }
                    this.f3358h = 0;
                    break;
                case 13:
                    m4713E0(C36700v0.f136558b);
                    if (i11 == 0) {
                        this.f3364n[this.f3363m - 1] = "<skipped>";
                    }
                    this.f3358h = 0;
                    break;
                case 14:
                    m4716H0();
                    if (i11 == 0) {
                        this.f3364n[this.f3363m - 1] = "<skipped>";
                    }
                    this.f3358h = 0;
                    break;
                case 16:
                    this.f3354d += this.f3360j;
                    this.f3358h = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i11 > 0);
        int[] iArr = this.f3365o;
        int i12 = this.f3363m - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3358h = 0;
        this.f3362l[0] = 8;
        this.f3363m = 1;
        this.f3351a.close();
    }

    /* renamed from: f0 */
    public String mo4719f0() {
        return m4707c0(true);
    }

    public String getPath() {
        return m4707c0(false);
    }

    /* renamed from: j */
    public final void m4724j() throws IOException {
        m4735t0(true);
        int i11 = this.f3354d;
        this.f3354d = i11 - 1;
        if (i11 + 4 <= this.f3355e || m4711D(5)) {
            int i12 = this.f3354d;
            char[] cArr = this.f3353c;
            if (cArr[i12] == ')' && cArr[i12 + 1] == ']' && cArr[i12 + 2] == '}' && cArr[i12 + 3] == '\'' && cArr[i12 + 4] == '\n') {
                this.f3354d = i12 + 5;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        m4722i();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m4740x0() throws IOException {
        String string;
        StringBuilder sb2 = null;
        int i11 = 0;
        do {
            int i12 = 0;
            while (true) {
                int i13 = this.f3354d;
                if (i13 + i12 < this.f3355e) {
                    char c11 = this.f3353c[i13 + i12];
                    if (c11 != '\t' && c11 != '\n' && c11 != '\f' && c11 != '\r' && c11 != ' ') {
                        if (c11 != '#') {
                            if (c11 != ',') {
                                if (c11 != '/' && c11 != '=') {
                                    if (c11 != '{' && c11 != '}' && c11 != ':') {
                                        if (c11 != ';') {
                                            switch (c11) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i12++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i12 >= this.f3353c.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i12, 16));
                    }
                    sb2.append(this.f3353c, this.f3354d, i12);
                    this.f3354d += i12;
                } else if (m4711D(i12 + 1)) {
                }
            }
            i11 = i12;
            if (sb2 != null) {
                string = new String(this.f3353c, this.f3354d, i11);
            } else {
                sb2.append(this.f3353c, this.f3354d, i11);
                string = sb2.toString();
            }
            this.f3354d += i11;
            return string;
        } while (m4711D(1));
        if (sb2 != null) {
        }
        this.f3354d += i11;
        return string;
    }

    static {
        AbstractC26927e.f101460a = new a();
    }

    /* renamed from: c0 */
    private String m4707c0(boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('$');
        int i11 = 0;
        while (true) {
            int i12 = this.f3363m;
            if (i11 >= i12) {
                return sb2.toString();
            }
            int i13 = this.f3362l[i11];
            if (i13 == 1 || i13 == 2) {
                int i14 = this.f3365o[i11];
                if (z11 && i14 > 0 && i11 == i12 - 1) {
                    i14--;
                }
                sb2.append('[');
                sb2.append(i14);
                sb2.append(']');
            } else if (i13 == 3 || i13 == 4 || i13 == 5) {
                sb2.append('.');
                String str = this.f3364n[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i11++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
    
        if (m4726m0(r14) != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0094, code lost:
    
        if (r9 != 2) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0096, code lost:
    
        if (r10 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009c, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009e, code lost:
    
        if (r13 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a2, code lost:
    
        if (r11 != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a4, code lost:
    
        if (r13 != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a6, code lost:
    
        if (r13 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00aa, code lost:
    
        r19.f3359i = r11;
        r19.f3354d += r8;
        r19.f3358h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b5, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b6, code lost:
    
        if (r9 == 2) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b9, code lost:
    
        if (r9 == 4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bc, code lost:
    
        if (r9 != 7) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00bf, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c0, code lost:
    
        r19.f3360j = r8;
        r19.f3358h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c6, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c7, code lost:
    
        return 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e1  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m4708A0() throws IOException {
        char c11;
        int i11;
        char[] cArr = this.f3353c;
        int i12 = this.f3354d;
        int i13 = this.f3355e;
        int i14 = 0;
        int i15 = 0;
        char c12 = 0;
        boolean z11 = true;
        long j11 = 0;
        boolean z12 = false;
        while (true) {
            if (i12 + i15 != i13) {
                c11 = cArr[i12 + i15];
                i11 = 0;
                if (c11 == '+') {
                    if (c11 == 'E' || c11 == 'e') {
                        if (c12 != 2 && c12 != 4) {
                            return 0;
                        }
                        c12 = 5;
                    } else if (c11 != '-') {
                        if (c11 != '.') {
                            if (c11 < '0' || c11 > '9') {
                                break;
                            }
                            if (c12 == 1 || c12 == 0) {
                                j11 = -(c11 - '0');
                                c12 = 2;
                            } else if (c12 == 2) {
                                if (j11 == 0) {
                                    return 0;
                                }
                                long j12 = (10 * j11) - (c11 - '0');
                                z11 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                                j11 = j12;
                            } else if (c12 == 3) {
                                c12 = 4;
                            } else if (c12 == 5 || c12 == 6) {
                                c12 = 7;
                            }
                        } else {
                            if (c12 != 2) {
                                return 0;
                            }
                            c12 = 3;
                        }
                    } else if (c12 == 0) {
                        c12 = 1;
                        z12 = true;
                    } else if (c12 != 5) {
                        return 0;
                    }
                    i15++;
                    i14 = 0;
                } else if (c12 != 5) {
                    return 0;
                }
                c12 = 6;
                i15++;
                i14 = 0;
            } else {
                if (i15 == cArr.length) {
                    return i14;
                }
                if (!m4711D(i15 + 1)) {
                    i11 = 0;
                    break;
                }
                i12 = this.f3354d;
                i13 = this.f3355e;
                c11 = cArr[i12 + i15];
                i11 = 0;
                if (c11 == '+') {
                }
                c12 = 6;
                i15++;
                i14 = 0;
            }
        }
    }

    /* renamed from: B0 */
    public final void m4709B0(int i11) {
        int i12 = this.f3363m;
        int[] iArr = this.f3362l;
        if (i12 == iArr.length) {
            int i13 = i12 * 2;
            this.f3362l = Arrays.copyOf(iArr, i13);
            this.f3365o = Arrays.copyOf(this.f3365o, i13);
            this.f3364n = (String[]) Arrays.copyOf(this.f3364n, i13);
        }
        int[] iArr2 = this.f3362l;
        int i14 = this.f3363m;
        this.f3363m = i14 + 1;
        iArr2[i14] = i11;
    }

    /* renamed from: C0 */
    public final char m4710C0() throws IOException {
        int i11;
        if (this.f3354d == this.f3355e && !m4711D(1)) {
            throw m4718J0("Unterminated escape sequence");
        }
        char[] cArr = this.f3353c;
        int i12 = this.f3354d;
        int i13 = i12 + 1;
        this.f3354d = i13;
        char c11 = cArr[i12];
        if (c11 == '\n') {
            this.f3356f++;
            this.f3357g = i13;
            return c11;
        }
        if (c11 == '\"' || c11 == '\'' || c11 == '/' || c11 == '\\') {
            return c11;
        }
        if (c11 == 'b') {
            return '\b';
        }
        if (c11 == 'f') {
            return '\f';
        }
        if (c11 == 'n') {
            return '\n';
        }
        if (c11 == 'r') {
            return '\r';
        }
        if (c11 == 't') {
            return '\t';
        }
        if (c11 != 'u') {
            throw m4718J0("Invalid escape sequence");
        }
        if (i12 + 5 > this.f3355e && !m4711D(4)) {
            throw m4718J0("Unterminated escape sequence");
        }
        int i14 = this.f3354d;
        int i15 = i14 + 4;
        char c12 = 0;
        while (i14 < i15) {
            char c13 = this.f3353c[i14];
            char c14 = (char) (c12 << 4);
            if (c13 >= '0' && c13 <= '9') {
                i11 = c13 - '0';
            } else if (c13 >= 'a' && c13 <= 'f') {
                i11 = c13 - 'W';
            } else {
                if (c13 < 'A' || c13 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f3353c, this.f3354d, 4));
                }
                i11 = c13 - '7';
            }
            c12 = (char) (c14 + i11);
            i14++;
        }
        this.f3354d += 4;
        return c12;
    }

    /* renamed from: D */
    public final boolean m4711D(int i11) throws IOException {
        int i12;
        int i13;
        char[] cArr = this.f3353c;
        int i14 = this.f3357g;
        int i15 = this.f3354d;
        this.f3357g = i14 - i15;
        int i16 = this.f3355e;
        if (i16 != i15) {
            int i17 = i16 - i15;
            this.f3355e = i17;
            System.arraycopy(cArr, i15, cArr, 0, i17);
        } else {
            this.f3355e = 0;
        }
        this.f3354d = 0;
        do {
            Reader reader = this.f3351a;
            int i18 = this.f3355e;
            int i19 = reader.read(cArr, i18, cArr.length - i18);
            if (i19 == -1) {
                return false;
            }
            i12 = this.f3355e + i19;
            this.f3355e = i12;
            if (this.f3356f == 0 && (i13 = this.f3357g) == 0 && i12 > 0 && cArr[0] == 65279) {
                this.f3354d++;
                this.f3357g = i13 + 1;
                i11++;
            }
        } while (i12 < i11);
        return true;
    }

    /* renamed from: D0 */
    public final void m4712D0(boolean z11) {
        this.f3352b = z11;
    }

    /* renamed from: E0 */
    public final void m4713E0(char c11) throws IOException {
        char[] cArr = this.f3353c;
        do {
            int i11 = this.f3354d;
            int i12 = this.f3355e;
            while (i11 < i12) {
                int i13 = i11 + 1;
                char c12 = cArr[i11];
                if (c12 == c11) {
                    this.f3354d = i13;
                    return;
                }
                if (c12 == '\\') {
                    this.f3354d = i13;
                    m4710C0();
                    i11 = this.f3354d;
                    i12 = this.f3355e;
                } else {
                    if (c12 == '\n') {
                        this.f3356f++;
                        this.f3357g = i13;
                    }
                    i11 = i13;
                }
            }
            this.f3354d = i11;
        } while (m4711D(1));
        throw m4718J0("Unterminated string");
    }

    /* renamed from: G0 */
    public final void m4715G0() throws IOException {
        char c11;
        do {
            if (this.f3354d >= this.f3355e && !m4711D(1)) {
                return;
            }
            char[] cArr = this.f3353c;
            int i11 = this.f3354d;
            int i12 = i11 + 1;
            this.f3354d = i12;
            c11 = cArr[i11];
            if (c11 == '\n') {
                this.f3356f++;
                this.f3357g = i12;
                return;
            }
        } while (c11 != '\r');
    }

    /* renamed from: J0 */
    public final IOException m4718J0(String str) throws IOException {
        throw new MalformedJsonException(str + m4727n0());
    }

    /* renamed from: g */
    public void mo4720g() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 3) {
            m4709B0(1);
            this.f3365o[this.f3363m - 1] = 0;
            this.f3358h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo4741y0() + m4727n0());
        }
    }

    /* renamed from: h */
    public void mo4721h() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 1) {
            m4709B0(3);
            this.f3358h = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo4741y0() + m4727n0());
        }
    }

    /* renamed from: i */
    public final void m4722i() throws IOException {
        if (!this.f3352b) {
            throw m4718J0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: i0 */
    public boolean mo4723i0() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        return (iM4729p == 2 || iM4729p == 4 || iM4729p == 17) ? false : true;
    }

    /* renamed from: l0 */
    public final boolean m4725l0() {
        return this.f3352b;
    }

    /* renamed from: m0 */
    public final boolean m4726m0(char c11) throws IOException {
        if (c11 == '\t' || c11 == '\n' || c11 == '\f' || c11 == '\r' || c11 == ' ') {
            return false;
        }
        if (c11 != '#') {
            if (c11 == ',') {
                return false;
            }
            if (c11 != '/' && c11 != '=') {
                if (c11 == '{' || c11 == '}' || c11 == ':') {
                    return false;
                }
                if (c11 != ';') {
                    switch (c11) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m4722i();
        return false;
    }

    /* renamed from: n0 */
    public String m4727n0() {
        return " at line " + (this.f3356f + 1) + " column " + ((this.f3354d - this.f3357g) + 1) + " path " + getPath();
    }

    /* renamed from: o0 */
    public boolean mo4728o0() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 5) {
            this.f3358h = 0;
            int[] iArr = this.f3365o;
            int i11 = this.f3363m - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iM4729p == 6) {
            this.f3358h = 0;
            int[] iArr2 = this.f3365o;
            int i12 = this.f3363m - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + mo4741y0() + m4727n0());
    }

    /* renamed from: p */
    public int m4729p() throws IOException {
        int iM4735t0;
        int[] iArr = this.f3362l;
        int i11 = this.f3363m;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iM4735t02 = m4735t0(true);
            if (iM4735t02 != 44) {
                if (iM4735t02 != 59) {
                    if (iM4735t02 != 93) {
                        throw m4718J0("Unterminated array");
                    }
                    this.f3358h = 4;
                    return 4;
                }
                m4722i();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5 && (iM4735t0 = m4735t0(true)) != 44) {
                    if (iM4735t0 != 59) {
                        if (iM4735t0 != 125) {
                            throw m4718J0("Unterminated object");
                        }
                        this.f3358h = 2;
                        return 2;
                    }
                    m4722i();
                }
                int iM4735t03 = m4735t0(true);
                if (iM4735t03 == 34) {
                    this.f3358h = 13;
                    return 13;
                }
                if (iM4735t03 == 39) {
                    m4722i();
                    this.f3358h = 12;
                    return 12;
                }
                if (iM4735t03 == 125) {
                    if (i12 == 5) {
                        throw m4718J0("Expected name");
                    }
                    this.f3358h = 2;
                    return 2;
                }
                m4722i();
                this.f3354d--;
                if (!m4726m0((char) iM4735t03)) {
                    throw m4718J0("Expected name");
                }
                this.f3358h = 14;
                return 14;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iM4735t04 = m4735t0(true);
                if (iM4735t04 != 58) {
                    if (iM4735t04 != 61) {
                        throw m4718J0("Expected ':'");
                    }
                    m4722i();
                    if (this.f3354d < this.f3355e || m4711D(1)) {
                        char[] cArr = this.f3353c;
                        int i13 = this.f3354d;
                        if (cArr[i13] == '>') {
                            this.f3354d = i13 + 1;
                        }
                    }
                }
            } else if (i12 == 6) {
                if (this.f3352b) {
                    m4724j();
                }
                this.f3362l[this.f3363m - 1] = 7;
            } else if (i12 == 7) {
                if (m4735t0(false) == -1) {
                    this.f3358h = 17;
                    return 17;
                }
                m4722i();
                this.f3354d--;
            } else if (i12 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM4735t05 = m4735t0(true);
        if (iM4735t05 == 34) {
            this.f3358h = 9;
            return 9;
        }
        if (iM4735t05 == 39) {
            m4722i();
            this.f3358h = 8;
            return 8;
        }
        if (iM4735t05 != 44 && iM4735t05 != 59) {
            if (iM4735t05 == 91) {
                this.f3358h = 3;
                return 3;
            }
            if (iM4735t05 != 93) {
                if (iM4735t05 == 123) {
                    this.f3358h = 1;
                    return 1;
                }
                this.f3354d--;
                int iM4742z0 = m4742z0();
                if (iM4742z0 != 0) {
                    return iM4742z0;
                }
                int iM4708A0 = m4708A0();
                if (iM4708A0 != 0) {
                    return iM4708A0;
                }
                if (!m4726m0(this.f3353c[this.f3354d])) {
                    throw m4718J0("Expected value");
                }
                m4722i();
                this.f3358h = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f3358h = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw m4718J0("Unexpected value");
        }
        m4722i();
        this.f3354d--;
        this.f3358h = 7;
        return 7;
    }

    /* renamed from: p0 */
    public double mo4730p0() throws IOException, NumberFormatException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 15) {
            this.f3358h = 0;
            int[] iArr = this.f3365o;
            int i11 = this.f3363m - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f3359i;
        }
        if (iM4729p == 16) {
            this.f3361k = new String(this.f3353c, this.f3354d, this.f3360j);
            this.f3354d += this.f3360j;
        } else if (iM4729p == 8 || iM4729p == 9) {
            this.f3361k = m4738v0(iM4729p == 8 ? '\'' : C36700v0.f136558b);
        } else if (iM4729p == 10) {
            this.f3361k = m4740x0();
        } else if (iM4729p != 11) {
            throw new IllegalStateException("Expected a double but was " + mo4741y0() + m4727n0());
        }
        this.f3358h = 11;
        double d11 = Double.parseDouble(this.f3361k);
        if (!this.f3352b && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d11 + m4727n0());
        }
        this.f3361k = null;
        this.f3358h = 0;
        int[] iArr2 = this.f3365o;
        int i12 = this.f3363m - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return d11;
    }

    /* renamed from: q */
    public void mo4731q() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + mo4741y0() + m4727n0());
        }
        int i11 = this.f3363m;
        this.f3363m = i11 - 1;
        int[] iArr = this.f3365o;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f3358h = 0;
    }

    /* renamed from: q0 */
    public int mo4732q0() throws IOException, NumberFormatException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 15) {
            long j11 = this.f3359i;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f3358h = 0;
                int[] iArr = this.f3365o;
                int i12 = this.f3363m - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new NumberFormatException("Expected an int but was " + this.f3359i + m4727n0());
        }
        if (iM4729p == 16) {
            this.f3361k = new String(this.f3353c, this.f3354d, this.f3360j);
            this.f3354d += this.f3360j;
        } else {
            if (iM4729p != 8 && iM4729p != 9 && iM4729p != 10) {
                throw new IllegalStateException("Expected an int but was " + mo4741y0() + m4727n0());
            }
            if (iM4729p == 10) {
                this.f3361k = m4740x0();
            } else {
                this.f3361k = m4738v0(iM4729p == 8 ? '\'' : C36700v0.f136558b);
            }
            try {
                int i13 = Integer.parseInt(this.f3361k);
                this.f3358h = 0;
                int[] iArr2 = this.f3365o;
                int i14 = this.f3363m - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        }
        this.f3358h = 11;
        double d11 = Double.parseDouble(this.f3361k);
        int i15 = (int) d11;
        if (i15 != d11) {
            throw new NumberFormatException("Expected an int but was " + this.f3361k + m4727n0());
        }
        this.f3361k = null;
        this.f3358h = 0;
        int[] iArr3 = this.f3365o;
        int i16 = this.f3363m - 1;
        iArr3[i16] = iArr3[i16] + 1;
        return i15;
    }

    /* renamed from: r0 */
    public long mo4733r0() throws IOException, NumberFormatException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 15) {
            this.f3358h = 0;
            int[] iArr = this.f3365o;
            int i11 = this.f3363m - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f3359i;
        }
        if (iM4729p == 16) {
            this.f3361k = new String(this.f3353c, this.f3354d, this.f3360j);
            this.f3354d += this.f3360j;
        } else {
            if (iM4729p != 8 && iM4729p != 9 && iM4729p != 10) {
                throw new IllegalStateException("Expected a long but was " + mo4741y0() + m4727n0());
            }
            if (iM4729p == 10) {
                this.f3361k = m4740x0();
            } else {
                this.f3361k = m4738v0(iM4729p == 8 ? '\'' : C36700v0.f136558b);
            }
            try {
                long j11 = Long.parseLong(this.f3361k);
                this.f3358h = 0;
                int[] iArr2 = this.f3365o;
                int i12 = this.f3363m - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return j11;
            } catch (NumberFormatException unused) {
            }
        }
        this.f3358h = 11;
        double d11 = Double.parseDouble(this.f3361k);
        long j12 = (long) d11;
        if (j12 != d11) {
            throw new NumberFormatException("Expected a long but was " + this.f3361k + m4727n0());
        }
        this.f3361k = null;
        this.f3358h = 0;
        int[] iArr3 = this.f3365o;
        int i13 = this.f3363m - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return j12;
    }

    /* renamed from: s0 */
    public String mo4734s0() throws IOException {
        String strM4738v0;
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 14) {
            strM4738v0 = m4740x0();
        } else if (iM4729p == 12) {
            strM4738v0 = m4738v0('\'');
        } else {
            if (iM4729p != 13) {
                throw new IllegalStateException("Expected a name but was " + mo4741y0() + m4727n0());
            }
            strM4738v0 = m4738v0(C36700v0.f136558b);
        }
        this.f3358h = 0;
        this.f3364n[this.f3363m - 1] = strM4738v0;
        return strM4738v0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        return r5;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m4735t0(boolean z11) throws IOException {
        char[] cArr = this.f3353c;
        int i11 = this.f3354d;
        int i12 = this.f3355e;
        while (true) {
            if (i11 == i12) {
                this.f3354d = i11;
                if (!m4711D(1)) {
                    if (!z11) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m4727n0());
                }
                i11 = this.f3354d;
                i12 = this.f3355e;
            }
            int i13 = i11 + 1;
            char c11 = cArr[i11];
            if (c11 == '\n') {
                this.f3356f++;
                this.f3357g = i13;
            } else if (c11 != ' ' && c11 != '\r' && c11 != '\t') {
                if (c11 == '/') {
                    this.f3354d = i13;
                    if (i13 == i12) {
                        this.f3354d = i11;
                        boolean zM4711D = m4711D(2);
                        this.f3354d++;
                        if (!zM4711D) {
                            break;
                        }
                        break;
                        break;
                    }
                    m4722i();
                    int i14 = this.f3354d;
                    char c12 = cArr[i14];
                    if (c12 == '*') {
                        this.f3354d = i14 + 1;
                        if (!m4714F0("*/")) {
                            throw m4718J0("Unterminated comment");
                        }
                        i11 = this.f3354d + 2;
                        i12 = this.f3355e;
                    } else {
                        if (c12 != '/') {
                            break;
                        }
                        this.f3354d = i14 + 1;
                        m4715G0();
                        i11 = this.f3354d;
                        i12 = this.f3355e;
                    }
                } else {
                    if (c11 != '#') {
                        this.f3354d = i13;
                        return c11;
                    }
                    this.f3354d = i13;
                    m4722i();
                    m4715G0();
                    i11 = this.f3354d;
                    i12 = this.f3355e;
                }
            }
            i11 = i13;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + m4727n0();
    }

    /* renamed from: u0 */
    public void mo4736u0() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 7) {
            this.f3358h = 0;
            int[] iArr = this.f3365o;
            int i11 = this.f3363m - 1;
            iArr[i11] = iArr[i11] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo4741y0() + m4727n0());
    }

    /* renamed from: v */
    public void mo4737v() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + mo4741y0() + m4727n0());
        }
        int i11 = this.f3363m;
        int i12 = i11 - 1;
        this.f3363m = i12;
        this.f3364n[i12] = null;
        int[] iArr = this.f3365o;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f3358h = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f3354d = r2;
     */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m4738v0(char c11) throws IOException {
        char[] cArr = this.f3353c;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f3354d;
            int i12 = this.f3355e;
            while (true) {
                int i13 = i12;
                int i14 = i11;
                while (i11 < i13) {
                    int i15 = i11 + 1;
                    char c12 = cArr[i11];
                    if (c12 == c11) {
                        this.f3354d = i15;
                        int i16 = (i15 - i14) - 1;
                        if (sb2 == null) {
                            return new String(cArr, i14, i16);
                        }
                        sb2.append(cArr, i14, i16);
                        return sb2.toString();
                    }
                    if (c12 == '\\') {
                        this.f3354d = i15;
                        int i17 = i15 - i14;
                        int i18 = i17 - 1;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i17 * 2, 16));
                        }
                        sb2.append(cArr, i14, i18);
                        sb2.append(m4710C0());
                        i11 = this.f3354d;
                        i12 = this.f3355e;
                    } else {
                        if (c12 == '\n') {
                            this.f3356f++;
                            this.f3357g = i15;
                        }
                        i11 = i15;
                    }
                }
                break;
            }
        } while (m4711D(1));
        throw m4718J0("Unterminated string");
    }

    /* renamed from: w0 */
    public String mo4739w0() throws IOException {
        String str;
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        if (iM4729p == 10) {
            str = m4740x0();
        } else if (iM4729p == 8) {
            str = m4738v0('\'');
        } else if (iM4729p == 9) {
            str = m4738v0(C36700v0.f136558b);
        } else if (iM4729p == 11) {
            str = this.f3361k;
            this.f3361k = null;
        } else if (iM4729p == 15) {
            str = Long.toString(this.f3359i);
        } else {
            if (iM4729p != 16) {
                throw new IllegalStateException("Expected a string but was " + mo4741y0() + m4727n0());
            }
            str = new String(this.f3353c, this.f3354d, this.f3360j);
            this.f3354d += this.f3360j;
        }
        this.f3358h = 0;
        int[] iArr = this.f3365o;
        int i11 = this.f3363m - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    /* renamed from: y0 */
    public JsonToken mo4741y0() throws IOException {
        int iM4729p = this.f3358h;
        if (iM4729p == 0) {
            iM4729p = m4729p();
        }
        switch (iM4729p) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: z0 */
    public final int m4742z0() throws IOException {
        String str;
        String str2;
        int i11;
        char c11 = this.f3353c[this.f3354d];
        if (c11 == 't' || c11 == 'T') {
            str = C40111a.f146200j;
            str2 = "TRUE";
            i11 = 5;
        } else if (c11 == 'f' || c11 == 'F') {
            str = "false";
            str2 = "FALSE";
            i11 = 6;
        } else {
            if (c11 != 'n' && c11 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i11 = 7;
        }
        int length = str.length();
        for (int i12 = 1; i12 < length; i12++) {
            if (this.f3354d + i12 >= this.f3355e && !m4711D(i12 + 1)) {
                return 0;
            }
            char c12 = this.f3353c[this.f3354d + i12];
            if (c12 != str.charAt(i12) && c12 != str2.charAt(i12)) {
                return 0;
            }
        }
        if ((this.f3354d + length < this.f3355e || m4711D(length + 1)) && m4726m0(this.f3353c[this.f3354d + length])) {
            return 0;
        }
        this.f3354d += length;
        this.f3358h = i11;
        return i11;
    }

    public C3031a(Reader reader) {
        int[] iArr = new int[32];
        this.f3362l = iArr;
        iArr[0] = 6;
        this.f3364n = new String[32];
        this.f3365o = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f3351a = reader;
    }

    /* renamed from: F0 */
    public final boolean m4714F0(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f3354d + length > this.f3355e && !m4711D(length)) {
                return false;
            }
            char[] cArr = this.f3353c;
            int i11 = this.f3354d;
            if (cArr[i11] == '\n') {
                this.f3356f++;
                this.f3357g = i11 + 1;
            } else {
                for (int i12 = 0; i12 < length; i12++) {
                    if (this.f3353c[this.f3354d + i12] != str.charAt(i12)) {
                        break;
                    }
                }
                return true;
            }
            this.f3354d++;
        }
    }
}
