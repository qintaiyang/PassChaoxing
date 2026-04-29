package com.squareup.moshi;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.squareup.moshi.JsonReader;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import javax.annotation.Nullable;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import okio.C38239s0;
import org.apache.http.message.BasicHeaderValueFormatter;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30158l extends JsonReader {

    /* renamed from: A */
    public static final int f114664A = 6;

    /* renamed from: B */
    public static final int f114665B = 7;

    /* renamed from: C */
    public static final int f114666C = 8;

    /* renamed from: D */
    public static final int f114667D = 9;

    /* renamed from: E */
    public static final int f114668E = 10;

    /* renamed from: F */
    public static final int f114669F = 11;

    /* renamed from: G */
    public static final int f114670G = 12;

    /* renamed from: H */
    public static final int f114671H = 13;

    /* renamed from: I */
    public static final int f114672I = 14;

    /* renamed from: J */
    public static final int f114673J = 15;

    /* renamed from: K */
    public static final int f114674K = 16;

    /* renamed from: L */
    public static final int f114675L = 17;

    /* renamed from: M */
    public static final int f114676M = 18;

    /* renamed from: N */
    public static final int f114677N = 0;

    /* renamed from: O */
    public static final int f114678O = 1;

    /* renamed from: P */
    public static final int f114679P = 2;

    /* renamed from: Q */
    public static final int f114680Q = 3;

    /* renamed from: R */
    public static final int f114681R = 4;

    /* renamed from: S */
    public static final int f114682S = 5;

    /* renamed from: T */
    public static final int f114683T = 6;

    /* renamed from: U */
    public static final int f114684U = 7;

    /* renamed from: o */
    public static final long f114685o = -922337203685477580L;

    /* renamed from: p */
    public static final ByteString f114686p = ByteString.encodeUtf8("'\\");

    /* renamed from: q */
    public static final ByteString f114687q = ByteString.encodeUtf8(BasicHeaderValueFormatter.UNSAFE_CHARS);

    /* renamed from: r */
    public static final ByteString f114688r = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: s */
    public static final ByteString f114689s = ByteString.encodeUtf8("\n\r");

    /* renamed from: t */
    public static final ByteString f114690t = ByteString.encodeUtf8("*/");

    /* renamed from: u */
    public static final int f114691u = 0;

    /* renamed from: v */
    public static final int f114692v = 1;

    /* renamed from: w */
    public static final int f114693w = 2;

    /* renamed from: x */
    public static final int f114694x = 3;

    /* renamed from: y */
    public static final int f114695y = 4;

    /* renamed from: z */
    public static final int f114696z = 5;

    /* renamed from: h */
    public final BufferedSource f114697h;

    /* renamed from: i */
    public final C38223l f114698i;

    /* renamed from: j */
    public int f114699j;

    /* renamed from: k */
    public long f114700k;

    /* renamed from: l */
    public int f114701l;

    /* renamed from: m */
    @Nullable
    public String f114702m;

    /* renamed from: n */
    @Nullable
    public C30161o f114703n;

    public C30158l(BufferedSource bufferedSource) {
        this.f114699j = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f114697h = bufferedSource;
        this.f114698i = bufferedSource.getBuffer();
        m121992t0(6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f114698i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f114697h.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        m122050F0();
        r3 = r6.f114698i.m157685s0(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f114698i.readByte();
        r6.f114698i.readByte();
        m122063S0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f114698i.readByte();
        r6.f114698i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (m122062R0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        throw m121972C0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        m122050F0();
        m122063S0();
     */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m122055K0(boolean z11) throws IOException {
        byte bM157685s0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (!this.f114697h.request(i12)) {
                    if (z11) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM157685s0 = this.f114698i.m157685s0(i11);
                if (bM157685s0 != 10 && bM157685s0 != 32 && bM157685s0 != 13 && bM157685s0 != 9) {
                    break;
                }
                i11 = i12;
            }
        }
        return bM157685s0;
    }

    /* renamed from: L0 */
    public final String m122056L0(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jMo157156f = this.f114697h.mo157156f(byteString);
            if (jMo157156f == -1) {
                throw m121972C0("Unterminated string");
            }
            if (this.f114698i.m157685s0(jMo157156f) != 92) {
                if (sb2 == null) {
                    String strMo157166y = this.f114698i.mo157166y(jMo157156f);
                    this.f114698i.readByte();
                    return strMo157166y;
                }
                sb2.append(this.f114698i.mo157166y(jMo157156f));
                this.f114698i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f114698i.mo157166y(jMo157156f));
            this.f114698i.readByte();
            sb2.append(m122060P0());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f114699j = 0;
        this.f114566b[0] = 8;
        this.f114565a = 1;
        this.f114698i.clear();
        this.f114697h.close();
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: A0 */
    public void mo121970A0() throws IOException {
        if (this.f114570f) {
            JsonReader.Token tokenMo121989q0 = mo121989q0();
            mo121983l0();
            throw new JsonDataException("Cannot skip unexpected " + tokenMo121989q0 + " at " + getPath());
        }
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 14) {
            m122064T0();
        } else if (iM122051G0 == 13) {
            m122061Q0(f114687q);
        } else if (iM122051G0 == 12) {
            m122061Q0(f114686p);
        } else if (iM122051G0 != 15) {
            throw new JsonDataException("Expected a name but was " + mo121989q0() + " at path " + getPath());
        }
        this.f114699j = 0;
        this.f114567c[this.f114565a - 1] = "null";
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: B0 */
    public void mo121971B0() throws IOException {
        if (this.f114570f) {
            throw new JsonDataException("Cannot skip unexpected " + mo121989q0() + " at " + getPath());
        }
        int i11 = 0;
        do {
            int iM122051G0 = this.f114699j;
            if (iM122051G0 == 0) {
                iM122051G0 = m122051G0();
            }
            if (iM122051G0 == 3) {
                m121992t0(1);
            } else if (iM122051G0 == 1) {
                m121992t0(3);
            } else {
                if (iM122051G0 == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo121989q0() + " at path " + getPath());
                    }
                    this.f114565a--;
                } else if (iM122051G0 == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo121989q0() + " at path " + getPath());
                    }
                    this.f114565a--;
                } else if (iM122051G0 == 14 || iM122051G0 == 10) {
                    m122064T0();
                } else if (iM122051G0 == 9 || iM122051G0 == 13) {
                    m122061Q0(f114687q);
                } else if (iM122051G0 == 8 || iM122051G0 == 12) {
                    m122061Q0(f114686p);
                } else if (iM122051G0 == 17) {
                    this.f114698i.skip(this.f114701l);
                } else if (iM122051G0 == 18) {
                    throw new JsonDataException("Expected a value but was " + mo121989q0() + " at path " + getPath());
                }
                this.f114699j = 0;
            }
            i11++;
            this.f114699j = 0;
        } while (i11 != 0);
        int[] iArr = this.f114568d;
        int i12 = this.f114565a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f114567c[i12 - 1] = "null";
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: D */
    public boolean mo121973D() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 5) {
            this.f114699j = 0;
            int[] iArr = this.f114568d;
            int i11 = this.f114565a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iM122051G0 == 6) {
            this.f114699j = 0;
            int[] iArr2 = this.f114568d;
            int i12 = this.f114565a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo121989q0() + " at path " + getPath());
    }

    /* renamed from: F0 */
    public final void m122050F0() throws IOException {
        if (!this.f114569e) {
            throw m121972C0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: G0 */
    public final int m122051G0() throws IOException {
        int[] iArr = this.f114566b;
        int i11 = this.f114565a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iM122055K0 = m122055K0(true);
            this.f114698i.readByte();
            if (iM122055K0 != 44) {
                if (iM122055K0 != 59) {
                    if (iM122055K0 != 93) {
                        throw m121972C0("Unterminated array");
                    }
                    this.f114699j = 4;
                    return 4;
                }
                m122050F0();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5) {
                    int iM122055K02 = m122055K0(true);
                    this.f114698i.readByte();
                    if (iM122055K02 != 44) {
                        if (iM122055K02 != 59) {
                            if (iM122055K02 != 125) {
                                throw m121972C0("Unterminated object");
                            }
                            this.f114699j = 2;
                            return 2;
                        }
                        m122050F0();
                    }
                }
                int iM122055K03 = m122055K0(true);
                if (iM122055K03 == 34) {
                    this.f114698i.readByte();
                    this.f114699j = 13;
                    return 13;
                }
                if (iM122055K03 == 39) {
                    this.f114698i.readByte();
                    m122050F0();
                    this.f114699j = 12;
                    return 12;
                }
                if (iM122055K03 != 125) {
                    m122050F0();
                    if (!m122054J0((char) iM122055K03)) {
                        throw m121972C0("Expected name");
                    }
                    this.f114699j = 14;
                    return 14;
                }
                if (i12 == 5) {
                    throw m121972C0("Expected name");
                }
                this.f114698i.readByte();
                this.f114699j = 2;
                return 2;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iM122055K04 = m122055K0(true);
                this.f114698i.readByte();
                if (iM122055K04 != 58) {
                    if (iM122055K04 != 61) {
                        throw m121972C0("Expected ':'");
                    }
                    m122050F0();
                    if (this.f114697h.request(1L) && this.f114698i.m157685s0(0L) == 62) {
                        this.f114698i.readByte();
                    }
                }
            } else if (i12 == 6) {
                iArr[i11 - 1] = 7;
            } else if (i12 == 7) {
                if (m122055K0(false) == -1) {
                    this.f114699j = 18;
                    return 18;
                }
                m122050F0();
            } else {
                if (i12 == 9) {
                    this.f114703n.m122093h();
                    this.f114703n = null;
                    this.f114565a--;
                    return m122051G0();
                }
                if (i12 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iM122055K05 = m122055K0(true);
        if (iM122055K05 == 34) {
            this.f114698i.readByte();
            this.f114699j = 9;
            return 9;
        }
        if (iM122055K05 == 39) {
            m122050F0();
            this.f114698i.readByte();
            this.f114699j = 8;
            return 8;
        }
        if (iM122055K05 != 44 && iM122055K05 != 59) {
            if (iM122055K05 == 91) {
                this.f114698i.readByte();
                this.f114699j = 3;
                return 3;
            }
            if (iM122055K05 != 93) {
                if (iM122055K05 == 123) {
                    this.f114698i.readByte();
                    this.f114699j = 1;
                    return 1;
                }
                int iM122058N0 = m122058N0();
                if (iM122058N0 != 0) {
                    return iM122058N0;
                }
                int iM122059O0 = m122059O0();
                if (iM122059O0 != 0) {
                    return iM122059O0;
                }
                if (!m122054J0(this.f114698i.m157685s0(0L))) {
                    throw m121972C0("Expected value");
                }
                m122050F0();
                this.f114699j = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f114698i.readByte();
                this.f114699j = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw m121972C0("Unexpected value");
        }
        m122050F0();
        this.f114699j = 7;
        return 7;
    }

    /* renamed from: H0 */
    public final int m122052H0(String str, JsonReader.C30138b c30138b) {
        int length = c30138b.f114573a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(c30138b.f114573a[i11])) {
                this.f114699j = 0;
                this.f114567c[this.f114565a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: I0 */
    public final int m122053I0(String str, JsonReader.C30138b c30138b) {
        int length = c30138b.f114573a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(c30138b.f114573a[i11])) {
                this.f114699j = 0;
                int[] iArr = this.f114568d;
                int i12 = this.f114565a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: J0 */
    public final boolean m122054J0(int i11) throws IOException {
        if (i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 32) {
            return false;
        }
        if (i11 != 35) {
            if (i11 == 44) {
                return false;
            }
            if (i11 != 47 && i11 != 61) {
                if (i11 == 123 || i11 == 125 || i11 == 58) {
                    return false;
                }
                if (i11 != 59) {
                    switch (i11) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m122050F0();
        return false;
    }

    /* renamed from: M0 */
    public final String m122057M0() throws IOException {
        long jMo157156f = this.f114697h.mo157156f(f114688r);
        return jMo157156f != -1 ? this.f114698i.mo157166y(jMo157156f) : this.f114698i.mo157140K();
    }

    /* renamed from: N0 */
    public final int m122058N0() throws IOException {
        String str;
        String str2;
        int i11;
        byte bM157685s0 = this.f114698i.m157685s0(0L);
        if (bM157685s0 == 116 || bM157685s0 == 84) {
            str = C40111a.f146200j;
            str2 = "TRUE";
            i11 = 5;
        } else if (bM157685s0 == 102 || bM157685s0 == 70) {
            str = "false";
            str2 = "FALSE";
            i11 = 6;
        } else {
            if (bM157685s0 != 110 && bM157685s0 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i11 = 7;
        }
        int length = str.length();
        int i12 = 1;
        while (i12 < length) {
            int i13 = i12 + 1;
            if (!this.f114697h.request(i13)) {
                return 0;
            }
            byte bM157685s02 = this.f114698i.m157685s0(i12);
            if (bM157685s02 != str.charAt(i12) && bM157685s02 != str2.charAt(i12)) {
                return 0;
            }
            i12 = i13;
        }
        if (this.f114697h.request(length + 1) && m122054J0(this.f114698i.m157685s0(length))) {
            return 0;
        }
        this.f114698i.skip(length);
        this.f114699j = i11;
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (m122054J0(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008a, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008c, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009a, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009c, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a0, code lost:
    
        r19.f114700k = r8;
        r19.f114698i.skip(r5);
        r19.f114699j = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ad, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b2, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b5, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b6, code lost:
    
        r19.f114701l = r5;
        r19.f114699j = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bc, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
    
        return 0;
     */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m122059O0() throws IOException {
        long j11;
        int i11;
        int i12 = 0;
        char c11 = 0;
        boolean z11 = true;
        long j12 = 0;
        boolean z12 = false;
        while (true) {
            int i13 = i12 + 1;
            if (!this.f114697h.request(i13)) {
                j11 = 0;
                i11 = 0;
                break;
            }
            j11 = 0;
            byte bM157685s0 = this.f114698i.m157685s0(i12);
            i11 = 0;
            if (bM157685s0 != 43) {
                if (bM157685s0 == 69 || bM157685s0 == 101) {
                    if (c11 != 2 && c11 != 4) {
                        return 0;
                    }
                    c11 = 5;
                } else if (bM157685s0 != 45) {
                    if (bM157685s0 != 46) {
                        if (bM157685s0 < 48 || bM157685s0 > 57) {
                            break;
                        }
                        if (c11 == 1 || c11 == 0) {
                            j12 = -(bM157685s0 - 48);
                            c11 = 2;
                        } else if (c11 == 2) {
                            if (j12 == 0) {
                                return 0;
                            }
                            long j13 = (10 * j12) - (bM157685s0 - 48);
                            z11 &= j12 > -922337203685477580L || (j12 == -922337203685477580L && j13 < j12);
                            j12 = j13;
                        } else if (c11 == 3) {
                            c11 = 4;
                        } else if (c11 == 5 || c11 == 6) {
                            c11 = 7;
                        }
                    } else {
                        if (c11 != 2) {
                            return 0;
                        }
                        c11 = 3;
                    }
                } else if (c11 == 0) {
                    c11 = 1;
                    z12 = true;
                } else if (c11 != 5) {
                    return 0;
                }
                i12 = i13;
            } else if (c11 != 5) {
                return 0;
            }
            c11 = 6;
            i12 = i13;
        }
    }

    /* renamed from: P0 */
    public final char m122060P0() throws IOException {
        int i11;
        if (!this.f114697h.request(1L)) {
            throw m121972C0("Unterminated escape sequence");
        }
        byte b11 = this.f114698i.readByte();
        if (b11 == 10 || b11 == 34 || b11 == 39 || b11 == 47 || b11 == 92) {
            return (char) b11;
        }
        if (b11 == 98) {
            return '\b';
        }
        if (b11 == 102) {
            return '\f';
        }
        if (b11 == 110) {
            return '\n';
        }
        if (b11 == 114) {
            return '\r';
        }
        if (b11 == 116) {
            return '\t';
        }
        if (b11 != 117) {
            if (this.f114569e) {
                return (char) b11;
            }
            throw m121972C0("Invalid escape sequence: \\" + ((char) b11));
        }
        if (!this.f114697h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bM157685s0 = this.f114698i.m157685s0(i12);
            char c12 = (char) (c11 << 4);
            if (bM157685s0 >= 48 && bM157685s0 <= 57) {
                i11 = bM157685s0 - 48;
            } else if (bM157685s0 >= 97 && bM157685s0 <= 102) {
                i11 = bM157685s0 + InterfaceC3877j.a.f7845n;
            } else {
                if (bM157685s0 < 65 || bM157685s0 > 70) {
                    throw m121972C0("\\u" + this.f114698i.mo157166y(4L));
                }
                i11 = bM157685s0 - 55;
            }
            c11 = (char) (c12 + i11);
        }
        this.f114698i.skip(4L);
        return c11;
    }

    /* renamed from: Q0 */
    public final void m122061Q0(ByteString byteString) throws IOException {
        while (true) {
            long jMo157156f = this.f114697h.mo157156f(byteString);
            if (jMo157156f == -1) {
                throw m121972C0("Unterminated string");
            }
            if (this.f114698i.m157685s0(jMo157156f) != 92) {
                this.f114698i.skip(jMo157156f + 1);
                return;
            } else {
                this.f114698i.skip(jMo157156f + 1);
                m122060P0();
            }
        }
    }

    /* renamed from: R0 */
    public final boolean m122062R0() throws IOException {
        long jMo157152d = this.f114697h.mo157152d(f114690t);
        boolean z11 = jMo157152d != -1;
        C38223l c38223l = this.f114698i;
        c38223l.skip(z11 ? jMo157152d + r1.size() : c38223l.size());
        return z11;
    }

    /* renamed from: S0 */
    public final void m122063S0() throws IOException {
        long jMo157156f = this.f114697h.mo157156f(f114689s);
        C38223l c38223l = this.f114698i;
        c38223l.skip(jMo157156f != -1 ? jMo157156f + 1 : c38223l.size());
    }

    /* renamed from: T0 */
    public final void m122064T0() throws IOException {
        long jMo157156f = this.f114697h.mo157156f(f114688r);
        C38223l c38223l = this.f114698i;
        if (jMo157156f == -1) {
            jMo157156f = c38223l.size();
        }
        c38223l.skip(jMo157156f);
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: c0 */
    public double mo121976c0() throws IOException, NumberFormatException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 16) {
            this.f114699j = 0;
            int[] iArr = this.f114568d;
            int i11 = this.f114565a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f114700k;
        }
        if (iM122051G0 == 17) {
            this.f114702m = this.f114698i.mo157166y(this.f114701l);
        } else if (iM122051G0 == 9) {
            this.f114702m = m122056L0(f114687q);
        } else if (iM122051G0 == 8) {
            this.f114702m = m122056L0(f114686p);
        } else if (iM122051G0 == 10) {
            this.f114702m = m122057M0();
        } else if (iM122051G0 != 11) {
            throw new JsonDataException("Expected a double but was " + mo121989q0() + " at path " + getPath());
        }
        this.f114699j = 11;
        try {
            double d11 = Double.parseDouble(this.f114702m);
            if (this.f114569e || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
                this.f114702m = null;
                this.f114699j = 0;
                int[] iArr2 = this.f114568d;
                int i12 = this.f114565a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return d11;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d11 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f114702m + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: f0 */
    public int mo121977f0() throws IOException, NumberFormatException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 16) {
            long j11 = this.f114700k;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f114699j = 0;
                int[] iArr = this.f114568d;
                int i12 = this.f114565a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.f114700k + " at path " + getPath());
        }
        if (iM122051G0 == 17) {
            this.f114702m = this.f114698i.mo157166y(this.f114701l);
        } else if (iM122051G0 == 9 || iM122051G0 == 8) {
            String strM122056L0 = iM122051G0 == 9 ? m122056L0(f114687q) : m122056L0(f114686p);
            this.f114702m = strM122056L0;
            try {
                int i13 = Integer.parseInt(strM122056L0);
                this.f114699j = 0;
                int[] iArr2 = this.f114568d;
                int i14 = this.f114565a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iM122051G0 != 11) {
            throw new JsonDataException("Expected an int but was " + mo121989q0() + " at path " + getPath());
        }
        this.f114699j = 11;
        try {
            double d11 = Double.parseDouble(this.f114702m);
            int i15 = (int) d11;
            if (i15 == d11) {
                this.f114702m = null;
                this.f114699j = 0;
                int[] iArr3 = this.f114568d;
                int i16 = this.f114565a - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return i15;
            }
            throw new JsonDataException("Expected an int but was " + this.f114702m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f114702m + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: g */
    public void mo121978g() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 3) {
            m121992t0(1);
            this.f114568d[this.f114565a - 1] = 0;
            this.f114699j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo121989q0() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: h */
    public void mo121979h() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 1) {
            m121992t0(3);
            this.f114699j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo121989q0() + " at path " + getPath());
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: i */
    public void mo121980i() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo121989q0() + " at path " + getPath());
        }
        int i11 = this.f114565a;
        this.f114565a = i11 - 1;
        int[] iArr = this.f114568d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f114699j = 0;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: i0 */
    public long mo121981i0() throws IOException, NumberFormatException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 16) {
            this.f114699j = 0;
            int[] iArr = this.f114568d;
            int i11 = this.f114565a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f114700k;
        }
        if (iM122051G0 == 17) {
            this.f114702m = this.f114698i.mo157166y(this.f114701l);
        } else if (iM122051G0 == 9 || iM122051G0 == 8) {
            String strM122056L0 = iM122051G0 == 9 ? m122056L0(f114687q) : m122056L0(f114686p);
            this.f114702m = strM122056L0;
            try {
                long j11 = Long.parseLong(strM122056L0);
                this.f114699j = 0;
                int[] iArr2 = this.f114568d;
                int i12 = this.f114565a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return j11;
            } catch (NumberFormatException unused) {
            }
        } else if (iM122051G0 != 11) {
            throw new JsonDataException("Expected a long but was " + mo121989q0() + " at path " + getPath());
        }
        this.f114699j = 11;
        try {
            long jLongValueExact = new BigDecimal(this.f114702m).longValueExact();
            this.f114702m = null;
            this.f114699j = 0;
            int[] iArr3 = this.f114568d;
            int i13 = this.f114565a - 1;
            iArr3[i13] = iArr3[i13] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new JsonDataException("Expected a long but was " + this.f114702m + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: j */
    public void mo121982j() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo121989q0() + " at path " + getPath());
        }
        int i11 = this.f114565a;
        int i12 = i11 - 1;
        this.f114565a = i12;
        this.f114567c[i12] = null;
        int[] iArr = this.f114568d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f114699j = 0;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: l0 */
    public String mo121983l0() throws IOException {
        String strM122056L0;
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 14) {
            strM122056L0 = m122057M0();
        } else if (iM122051G0 == 13) {
            strM122056L0 = m122056L0(f114687q);
        } else if (iM122051G0 == 12) {
            strM122056L0 = m122056L0(f114686p);
        } else {
            if (iM122051G0 != 15) {
                throw new JsonDataException("Expected a name but was " + mo121989q0() + " at path " + getPath());
            }
            strM122056L0 = this.f114702m;
            this.f114702m = null;
        }
        this.f114699j = 0;
        this.f114567c[this.f114565a - 1] = strM122056L0;
        return strM122056L0;
    }

    @Override // com.squareup.moshi.JsonReader
    @Nullable
    /* renamed from: m0 */
    public <T> T mo121984m0() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 7) {
            this.f114699j = 0;
            int[] iArr = this.f114568d;
            int i11 = this.f114565a - 1;
            iArr[i11] = iArr[i11] + 1;
            return null;
        }
        throw new JsonDataException("Expected null but was " + mo121989q0() + " at path " + getPath());
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    @Override // com.squareup.moshi.JsonReader
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BufferedSource mo121985n0() throws IOException {
        int i11;
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        C38223l c38223l = new C38223l();
        ByteString byteString = C30161o.f114719m;
        if (iM122051G0 == 3) {
            c38223l.mo157238V("[");
            byteString = C30161o.f114714h;
        } else {
            if (iM122051G0 != 1) {
                if (iM122051G0 == 9) {
                    c38223l.mo157238V("\"");
                    byteString = C30161o.f114716j;
                } else if (iM122051G0 == 8) {
                    c38223l.mo157238V("'");
                    byteString = C30161o.f114715i;
                } else if (iM122051G0 == 17 || iM122051G0 == 16 || iM122051G0 == 10) {
                    c38223l.mo157238V(mo121986o0());
                } else if (iM122051G0 == 5) {
                    c38223l.mo157238V(C40111a.f146200j);
                } else if (iM122051G0 == 6) {
                    c38223l.mo157238V("false");
                } else if (iM122051G0 == 7) {
                    c38223l.mo157238V("null");
                } else {
                    if (iM122051G0 != 11) {
                        throw new JsonDataException("Expected a value but was " + mo121989q0() + " at path " + getPath());
                    }
                    String strMo121986o0 = mo121986o0();
                    AbstractC30163q abstractC30163qM122097n0 = AbstractC30163q.m122097n0(c38223l);
                    try {
                        abstractC30163qM122097n0.mo122068B0(strMo121986o0);
                        abstractC30163qM122097n0.close();
                    } catch (Throwable th2) {
                        if (abstractC30163qM122097n0 != null) {
                            try {
                                abstractC30163qM122097n0.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                i11 = 0;
                if (this.f114699j != 0) {
                    int[] iArr = this.f114568d;
                    int i12 = this.f114565a - 1;
                    iArr[i12] = iArr[i12] + 1;
                    this.f114699j = 0;
                }
                this.f114703n = new C30161o(this.f114697h, c38223l, byteString, i11);
                m121992t0(9);
                return C38239s0.m157770e(this.f114703n);
            }
            c38223l.mo157238V("{");
            byteString = C30161o.f114714h;
        }
        i11 = 1;
        if (this.f114699j != 0) {
        }
        this.f114703n = new C30161o(this.f114697h, c38223l, byteString, i11);
        m121992t0(9);
        return C38239s0.m157770e(this.f114703n);
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: o0 */
    public String mo121986o0() throws IOException {
        String strMo157166y;
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 == 10) {
            strMo157166y = m122057M0();
        } else if (iM122051G0 == 9) {
            strMo157166y = m122056L0(f114687q);
        } else if (iM122051G0 == 8) {
            strMo157166y = m122056L0(f114686p);
        } else if (iM122051G0 == 11) {
            strMo157166y = this.f114702m;
            this.f114702m = null;
        } else if (iM122051G0 == 16) {
            strMo157166y = Long.toString(this.f114700k);
        } else {
            if (iM122051G0 != 17) {
                throw new JsonDataException("Expected a string but was " + mo121989q0() + " at path " + getPath());
            }
            strMo157166y = this.f114698i.mo157166y(this.f114701l);
        }
        this.f114699j = 0;
        int[] iArr = this.f114568d;
        int i11 = this.f114565a - 1;
        iArr[i11] = iArr[i11] + 1;
        return strMo157166y;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: q */
    public boolean mo121988q() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        return (iM122051G0 == 2 || iM122051G0 == 4 || iM122051G0 == 18) ? false : true;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: q0 */
    public JsonReader.Token mo121989q0() throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        switch (iM122051G0) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: r0 */
    public JsonReader mo121990r0() {
        return new C30158l(this);
    }

    public String toString() {
        return "JsonReader(" + this.f114697h + ")";
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: v0 */
    public int mo121995v0(JsonReader.C30138b c30138b) throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 < 12 || iM122051G0 > 15) {
            return -1;
        }
        if (iM122051G0 == 15) {
            return m122052H0(this.f114702m, c30138b);
        }
        int iMo157159k0 = this.f114697h.mo157159k0(c30138b.f114574b);
        if (iMo157159k0 != -1) {
            this.f114699j = 0;
            this.f114567c[this.f114565a - 1] = c30138b.f114573a[iMo157159k0];
            return iMo157159k0;
        }
        String str = this.f114567c[this.f114565a - 1];
        String strMo121983l0 = mo121983l0();
        int iM122052H0 = m122052H0(strMo121983l0, c30138b);
        if (iM122052H0 == -1) {
            this.f114699j = 15;
            this.f114702m = strMo121983l0;
            this.f114567c[this.f114565a - 1] = str;
        }
        return iM122052H0;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: w0 */
    public int mo121996w0(JsonReader.C30138b c30138b) throws IOException {
        int iM122051G0 = this.f114699j;
        if (iM122051G0 == 0) {
            iM122051G0 = m122051G0();
        }
        if (iM122051G0 < 8 || iM122051G0 > 11) {
            return -1;
        }
        if (iM122051G0 == 11) {
            return m122053I0(this.f114702m, c30138b);
        }
        int iMo157159k0 = this.f114697h.mo157159k0(c30138b.f114574b);
        if (iMo157159k0 != -1) {
            this.f114699j = 0;
            int[] iArr = this.f114568d;
            int i11 = this.f114565a - 1;
            iArr[i11] = iArr[i11] + 1;
            return iMo157159k0;
        }
        String strMo121986o0 = mo121986o0();
        int iM122053I0 = m122053I0(strMo121986o0, c30138b);
        if (iM122053I0 == -1) {
            this.f114699j = 11;
            this.f114702m = strMo121986o0;
            this.f114568d[this.f114565a - 1] = r0[r1] - 1;
        }
        return iM122053I0;
    }

    @Override // com.squareup.moshi.JsonReader
    /* renamed from: s0 */
    public void mo121991s0() throws IOException {
        if (mo121988q()) {
            this.f114702m = mo121983l0();
            this.f114699j = 11;
        }
    }

    public C30158l(C30158l c30158l) {
        super(c30158l);
        this.f114699j = 0;
        BufferedSource bufferedSourcePeek = c30158l.f114697h.peek();
        this.f114697h = bufferedSourcePeek;
        this.f114698i = bufferedSourcePeek.getBuffer();
        this.f114699j = c30158l.f114699j;
        this.f114700k = c30158l.f114700k;
        this.f114701l = c30158l.f114701l;
        this.f114702m = c30158l.f114702m;
        try {
            bufferedSourcePeek.mo157150b0(c30158l.f114698i.size());
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
