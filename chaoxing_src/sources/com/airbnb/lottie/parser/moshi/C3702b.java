package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.alibaba.fastjson2.InterfaceC3877j;
import java.io.EOFException;
import java.io.IOException;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import org.apache.http.message.BasicHeaderValueFormatter;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.parser.moshi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3702b extends JsonReader {

    /* renamed from: A */
    public static final int f7225A = 7;

    /* renamed from: B */
    public static final int f7226B = 8;

    /* renamed from: C */
    public static final int f7227C = 9;

    /* renamed from: D */
    public static final int f7228D = 10;

    /* renamed from: E */
    public static final int f7229E = 11;

    /* renamed from: F */
    public static final int f7230F = 12;

    /* renamed from: G */
    public static final int f7231G = 13;

    /* renamed from: H */
    public static final int f7232H = 14;

    /* renamed from: I */
    public static final int f7233I = 15;

    /* renamed from: J */
    public static final int f7234J = 16;

    /* renamed from: K */
    public static final int f7235K = 17;

    /* renamed from: L */
    public static final int f7236L = 18;

    /* renamed from: M */
    public static final int f7237M = 0;

    /* renamed from: N */
    public static final int f7238N = 1;

    /* renamed from: O */
    public static final int f7239O = 2;

    /* renamed from: P */
    public static final int f7240P = 3;

    /* renamed from: Q */
    public static final int f7241Q = 4;

    /* renamed from: R */
    public static final int f7242R = 5;

    /* renamed from: S */
    public static final int f7243S = 6;

    /* renamed from: T */
    public static final int f7244T = 7;

    /* renamed from: n */
    public static final long f7245n = -922337203685477580L;

    /* renamed from: o */
    public static final ByteString f7246o = ByteString.encodeUtf8("'\\");

    /* renamed from: p */
    public static final ByteString f7247p = ByteString.encodeUtf8(BasicHeaderValueFormatter.UNSAFE_CHARS);

    /* renamed from: q */
    public static final ByteString f7248q = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: r */
    public static final ByteString f7249r = ByteString.encodeUtf8("\n\r");

    /* renamed from: s */
    public static final ByteString f7250s = ByteString.encodeUtf8("*/");

    /* renamed from: t */
    public static final int f7251t = 0;

    /* renamed from: u */
    public static final int f7252u = 1;

    /* renamed from: v */
    public static final int f7253v = 2;

    /* renamed from: w */
    public static final int f7254w = 3;

    /* renamed from: x */
    public static final int f7255x = 4;

    /* renamed from: y */
    public static final int f7256y = 5;

    /* renamed from: z */
    public static final int f7257z = 6;

    /* renamed from: h */
    public final BufferedSource f7258h;

    /* renamed from: i */
    public final C38223l f7259i;

    /* renamed from: j */
    public int f7260j = 0;

    /* renamed from: k */
    public long f7261k;

    /* renamed from: l */
    public int f7262l;

    /* renamed from: m */
    @Nullable
    public String f7263m;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7260j = 0;
        this.f7188b[0] = 8;
        this.f7187a = 1;
        this.f7259i.clear();
        this.f7258h.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f7259i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f7258h.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        m9563s0();
        r3 = r6.f7259i.m157685s0(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f7259i.readByte();
        r6.f7259i.readByte();
        m9561E0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f7259i.readByte();
        r6.f7259i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (m9560D0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        throw m9543r0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        m9563s0();
        m9561E0();
     */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m9567w0(boolean z11) throws IOException {
        byte bM157685s0;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (!this.f7258h.request(i12)) {
                    if (z11) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM157685s0 = this.f7259i.m157685s0(i11);
                if (bM157685s0 != 10 && bM157685s0 != 32 && bM157685s0 != 13 && bM157685s0 != 9) {
                    break;
                }
                i11 = i12;
            }
        }
        return bM157685s0;
    }

    /* renamed from: x0 */
    public final String m9568x0(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jMo157156f = this.f7258h.mo157156f(byteString);
            if (jMo157156f == -1) {
                throw m9543r0("Unterminated string");
            }
            if (this.f7259i.m157685s0(jMo157156f) != 92) {
                if (sb2 == null) {
                    String strMo157166y = this.f7259i.mo157166y(jMo157156f);
                    this.f7259i.readByte();
                    return strMo157166y;
                }
                sb2.append(this.f7259i.mo157166y(jMo157156f));
                this.f7259i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f7259i.mo157166y(jMo157156f));
            this.f7259i.readByte();
            sb2.append(m9558B0());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (m9566v0(r1) != false) goto L66;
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
    
        r19.f7261k = r8;
        r19.f7259i.skip(r5);
        r19.f7260j = 16;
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
    
        r19.f7262l = r5;
        r19.f7260j = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bc, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
    
        return 0;
     */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m9557A0() throws IOException {
        long j11;
        int i11;
        int i12 = 0;
        char c11 = 0;
        boolean z11 = true;
        long j12 = 0;
        boolean z12 = false;
        while (true) {
            int i13 = i12 + 1;
            if (!this.f7258h.request(i13)) {
                j11 = 0;
                i11 = 0;
                break;
            }
            j11 = 0;
            byte bM157685s0 = this.f7259i.m157685s0(i12);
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

    /* renamed from: B0 */
    public final char m9558B0() throws IOException {
        int i11;
        if (!this.f7258h.request(1L)) {
            throw m9543r0("Unterminated escape sequence");
        }
        byte b11 = this.f7259i.readByte();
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
            if (this.f7191e) {
                return (char) b11;
            }
            throw m9543r0("Invalid escape sequence: \\" + ((char) b11));
        }
        if (!this.f7258h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bM157685s0 = this.f7259i.m157685s0(i12);
            char c12 = (char) (c11 << 4);
            if (bM157685s0 >= 48 && bM157685s0 <= 57) {
                i11 = bM157685s0 - 48;
            } else if (bM157685s0 >= 97 && bM157685s0 <= 102) {
                i11 = bM157685s0 + InterfaceC3877j.a.f7845n;
            } else {
                if (bM157685s0 < 65 || bM157685s0 > 70) {
                    throw m9543r0("\\u" + this.f7259i.mo157166y(4L));
                }
                i11 = bM157685s0 - 55;
            }
            c11 = (char) (c12 + i11);
        }
        this.f7259i.skip(4L);
        return c11;
    }

    /* renamed from: C0 */
    public final void m9559C0(ByteString byteString) throws IOException {
        while (true) {
            long jMo157156f = this.f7258h.mo157156f(byteString);
            if (jMo157156f == -1) {
                throw m9543r0("Unterminated string");
            }
            if (this.f7259i.m157685s0(jMo157156f) != 92) {
                this.f7259i.skip(jMo157156f + 1);
                return;
            } else {
                this.f7259i.skip(jMo157156f + 1);
                m9558B0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: D */
    public int mo9529D() throws IOException, NumberFormatException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 16) {
            long j11 = this.f7261k;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f7260j = 0;
                int[] iArr = this.f7190d;
                int i12 = this.f7187a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.f7261k + " at path " + getPath());
        }
        if (iM9564t0 == 17) {
            this.f7263m = this.f7259i.mo157166y(this.f7262l);
        } else if (iM9564t0 == 9 || iM9564t0 == 8) {
            String strM9568x0 = iM9564t0 == 9 ? m9568x0(f7247p) : m9568x0(f7246o);
            this.f7263m = strM9568x0;
            try {
                int i13 = Integer.parseInt(strM9568x0);
                this.f7260j = 0;
                int[] iArr2 = this.f7190d;
                int i14 = this.f7187a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iM9564t0 != 11) {
            throw new JsonDataException("Expected an int but was " + mo9536l0() + " at path " + getPath());
        }
        this.f7260j = 11;
        try {
            double d11 = Double.parseDouble(this.f7263m);
            int i15 = (int) d11;
            if (i15 == d11) {
                this.f7263m = null;
                this.f7260j = 0;
                int[] iArr3 = this.f7190d;
                int i16 = this.f7187a - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return i15;
            }
            throw new JsonDataException("Expected an int but was " + this.f7263m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f7263m + " at path " + getPath());
        }
    }

    /* renamed from: D0 */
    public final boolean m9560D0() throws IOException {
        long jMo157152d = this.f7258h.mo157152d(f7250s);
        boolean z11 = jMo157152d != -1;
        C38223l c38223l = this.f7259i;
        c38223l.skip(z11 ? jMo157152d + r1.size() : c38223l.size());
        return z11;
    }

    /* renamed from: E0 */
    public final void m9561E0() throws IOException {
        long jMo157156f = this.f7258h.mo157156f(f7249r);
        C38223l c38223l = this.f7259i;
        c38223l.skip(jMo157156f != -1 ? jMo157156f + 1 : c38223l.size());
    }

    /* renamed from: F0 */
    public final void m9562F0() throws IOException {
        long jMo157156f = this.f7258h.mo157156f(f7248q);
        C38223l c38223l = this.f7259i;
        if (jMo157156f == -1) {
            jMo157156f = c38223l.size();
        }
        c38223l.skip(jMo157156f);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: c0 */
    public String mo9530c0() throws IOException {
        String strM9568x0;
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 14) {
            strM9568x0 = m9569y0();
        } else if (iM9564t0 == 13) {
            strM9568x0 = m9568x0(f7247p);
        } else if (iM9564t0 == 12) {
            strM9568x0 = m9568x0(f7246o);
        } else {
            if (iM9564t0 != 15) {
                throw new JsonDataException("Expected a name but was " + mo9536l0() + " at path " + getPath());
            }
            strM9568x0 = this.f7263m;
        }
        this.f7260j = 0;
        this.f7189c[this.f7187a - 1] = strM9568x0;
        return strM9568x0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: f0 */
    public String mo9531f0() throws IOException {
        String strMo157166y;
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 10) {
            strMo157166y = m9569y0();
        } else if (iM9564t0 == 9) {
            strMo157166y = m9568x0(f7247p);
        } else if (iM9564t0 == 8) {
            strMo157166y = m9568x0(f7246o);
        } else if (iM9564t0 == 11) {
            strMo157166y = this.f7263m;
            this.f7263m = null;
        } else if (iM9564t0 == 16) {
            strMo157166y = Long.toString(this.f7261k);
        } else {
            if (iM9564t0 != 17) {
                throw new JsonDataException("Expected a string but was " + mo9536l0() + " at path " + getPath());
            }
            strMo157166y = this.f7259i.mo157166y(this.f7262l);
        }
        this.f7260j = 0;
        int[] iArr = this.f7190d;
        int i11 = this.f7187a - 1;
        iArr[i11] = iArr[i11] + 1;
        return strMo157166y;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: g */
    public void mo9532g() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 3) {
            m9537m0(1);
            this.f7190d[this.f7187a - 1] = 0;
            this.f7260j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo9536l0() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: h */
    public void mo9533h() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 1) {
            m9537m0(3);
            this.f7260j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo9536l0() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: i */
    public void mo9534i() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo9536l0() + " at path " + getPath());
        }
        int i11 = this.f7187a;
        this.f7187a = i11 - 1;
        int[] iArr = this.f7190d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f7260j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: j */
    public void mo9535j() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo9536l0() + " at path " + getPath());
        }
        int i11 = this.f7187a;
        int i12 = i11 - 1;
        this.f7187a = i12;
        this.f7189c[i12] = null;
        int[] iArr = this.f7190d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f7260j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: l0 */
    public JsonReader.Token mo9536l0() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        switch (iM9564t0) {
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

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: n0 */
    public int mo9538n0(JsonReader.C3693a c3693a) throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 < 12 || iM9564t0 > 15) {
            return -1;
        }
        if (iM9564t0 == 15) {
            return m9565u0(this.f7263m, c3693a);
        }
        int iMo157159k0 = this.f7258h.mo157159k0(c3693a.f7194b);
        if (iMo157159k0 != -1) {
            this.f7260j = 0;
            this.f7189c[this.f7187a - 1] = c3693a.f7193a[iMo157159k0];
            return iMo157159k0;
        }
        String str = this.f7189c[this.f7187a - 1];
        String strMo9530c0 = mo9530c0();
        int iM9565u0 = m9565u0(strMo9530c0, c3693a);
        if (iM9565u0 == -1) {
            this.f7260j = 15;
            this.f7263m = strMo9530c0;
            this.f7189c[this.f7187a - 1] = str;
        }
        return iM9565u0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: o0 */
    public void mo9539o0() throws IOException {
        if (this.f7192f) {
            throw new JsonDataException("Cannot skip unexpected " + mo9536l0() + " at " + getPath());
        }
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 14) {
            m9562F0();
        } else if (iM9564t0 == 13) {
            m9559C0(f7247p);
        } else if (iM9564t0 == 12) {
            m9559C0(f7246o);
        } else if (iM9564t0 != 15) {
            throw new JsonDataException("Expected a name but was " + mo9536l0() + " at path " + getPath());
        }
        this.f7260j = 0;
        this.f7189c[this.f7187a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: p */
    public boolean mo9540p() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        return (iM9564t0 == 2 || iM9564t0 == 4 || iM9564t0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: p0 */
    public void mo9541p0() throws IOException {
        if (this.f7192f) {
            throw new JsonDataException("Cannot skip unexpected " + mo9536l0() + " at " + getPath());
        }
        int i11 = 0;
        do {
            int iM9564t0 = this.f7260j;
            if (iM9564t0 == 0) {
                iM9564t0 = m9564t0();
            }
            if (iM9564t0 == 3) {
                m9537m0(1);
            } else if (iM9564t0 == 1) {
                m9537m0(3);
            } else {
                if (iM9564t0 == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo9536l0() + " at path " + getPath());
                    }
                    this.f7187a--;
                } else if (iM9564t0 == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo9536l0() + " at path " + getPath());
                    }
                    this.f7187a--;
                } else if (iM9564t0 == 14 || iM9564t0 == 10) {
                    m9562F0();
                } else if (iM9564t0 == 9 || iM9564t0 == 13) {
                    m9559C0(f7247p);
                } else if (iM9564t0 == 8 || iM9564t0 == 12) {
                    m9559C0(f7246o);
                } else if (iM9564t0 == 17) {
                    this.f7259i.skip(this.f7262l);
                } else if (iM9564t0 == 18) {
                    throw new JsonDataException("Expected a value but was " + mo9536l0() + " at path " + getPath());
                }
                this.f7260j = 0;
            }
            i11++;
            this.f7260j = 0;
        } while (i11 != 0);
        int[] iArr = this.f7190d;
        int i12 = this.f7187a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f7189c[i12 - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: q */
    public boolean mo9542q() throws IOException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 5) {
            this.f7260j = 0;
            int[] iArr = this.f7190d;
            int i11 = this.f7187a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iM9564t0 == 6) {
            this.f7260j = 0;
            int[] iArr2 = this.f7190d;
            int i12 = this.f7187a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo9536l0() + " at path " + getPath());
    }

    /* renamed from: s0 */
    public final void m9563s0() throws IOException {
        if (!this.f7191e) {
            throw m9543r0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: t0 */
    public final int m9564t0() throws IOException {
        int[] iArr = this.f7188b;
        int i11 = this.f7187a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iM9567w0 = m9567w0(true);
            this.f7259i.readByte();
            if (iM9567w0 != 44) {
                if (iM9567w0 != 59) {
                    if (iM9567w0 != 93) {
                        throw m9543r0("Unterminated array");
                    }
                    this.f7260j = 4;
                    return 4;
                }
                m9563s0();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5) {
                    int iM9567w02 = m9567w0(true);
                    this.f7259i.readByte();
                    if (iM9567w02 != 44) {
                        if (iM9567w02 != 59) {
                            if (iM9567w02 != 125) {
                                throw m9543r0("Unterminated object");
                            }
                            this.f7260j = 2;
                            return 2;
                        }
                        m9563s0();
                    }
                }
                int iM9567w03 = m9567w0(true);
                if (iM9567w03 == 34) {
                    this.f7259i.readByte();
                    this.f7260j = 13;
                    return 13;
                }
                if (iM9567w03 == 39) {
                    this.f7259i.readByte();
                    m9563s0();
                    this.f7260j = 12;
                    return 12;
                }
                if (iM9567w03 != 125) {
                    m9563s0();
                    if (!m9566v0((char) iM9567w03)) {
                        throw m9543r0("Expected name");
                    }
                    this.f7260j = 14;
                    return 14;
                }
                if (i12 == 5) {
                    throw m9543r0("Expected name");
                }
                this.f7259i.readByte();
                this.f7260j = 2;
                return 2;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iM9567w04 = m9567w0(true);
                this.f7259i.readByte();
                if (iM9567w04 != 58) {
                    if (iM9567w04 != 61) {
                        throw m9543r0("Expected ':'");
                    }
                    m9563s0();
                    if (this.f7258h.request(1L) && this.f7259i.m157685s0(0L) == 62) {
                        this.f7259i.readByte();
                    }
                }
            } else if (i12 == 6) {
                iArr[i11 - 1] = 7;
            } else if (i12 == 7) {
                if (m9567w0(false) == -1) {
                    this.f7260j = 18;
                    return 18;
                }
                m9563s0();
            } else if (i12 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM9567w05 = m9567w0(true);
        if (iM9567w05 == 34) {
            this.f7259i.readByte();
            this.f7260j = 9;
            return 9;
        }
        if (iM9567w05 == 39) {
            m9563s0();
            this.f7259i.readByte();
            this.f7260j = 8;
            return 8;
        }
        if (iM9567w05 != 44 && iM9567w05 != 59) {
            if (iM9567w05 == 91) {
                this.f7259i.readByte();
                this.f7260j = 3;
                return 3;
            }
            if (iM9567w05 != 93) {
                if (iM9567w05 == 123) {
                    this.f7259i.readByte();
                    this.f7260j = 1;
                    return 1;
                }
                int iM9570z0 = m9570z0();
                if (iM9570z0 != 0) {
                    return iM9570z0;
                }
                int iM9557A0 = m9557A0();
                if (iM9557A0 != 0) {
                    return iM9557A0;
                }
                if (!m9566v0(this.f7259i.m157685s0(0L))) {
                    throw m9543r0("Expected value");
                }
                m9563s0();
                this.f7260j = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f7259i.readByte();
                this.f7260j = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw m9543r0("Unexpected value");
        }
        m9563s0();
        this.f7260j = 7;
        return 7;
    }

    public String toString() {
        return "JsonReader(" + this.f7258h + ")";
    }

    /* renamed from: u0 */
    public final int m9565u0(String str, JsonReader.C3693a c3693a) {
        int length = c3693a.f7193a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(c3693a.f7193a[i11])) {
                this.f7260j = 0;
                this.f7189c[this.f7187a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: v */
    public double mo9544v() throws IOException, NumberFormatException {
        int iM9564t0 = this.f7260j;
        if (iM9564t0 == 0) {
            iM9564t0 = m9564t0();
        }
        if (iM9564t0 == 16) {
            this.f7260j = 0;
            int[] iArr = this.f7190d;
            int i11 = this.f7187a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f7261k;
        }
        if (iM9564t0 == 17) {
            this.f7263m = this.f7259i.mo157166y(this.f7262l);
        } else if (iM9564t0 == 9) {
            this.f7263m = m9568x0(f7247p);
        } else if (iM9564t0 == 8) {
            this.f7263m = m9568x0(f7246o);
        } else if (iM9564t0 == 10) {
            this.f7263m = m9569y0();
        } else if (iM9564t0 != 11) {
            throw new JsonDataException("Expected a double but was " + mo9536l0() + " at path " + getPath());
        }
        this.f7260j = 11;
        try {
            double d11 = Double.parseDouble(this.f7263m);
            if (this.f7191e || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
                this.f7263m = null;
                this.f7260j = 0;
                int[] iArr2 = this.f7190d;
                int i12 = this.f7187a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return d11;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d11 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f7263m + " at path " + getPath());
        }
    }

    /* renamed from: v0 */
    public final boolean m9566v0(int i11) throws IOException {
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
        m9563s0();
        return false;
    }

    /* renamed from: y0 */
    public final String m9569y0() throws IOException {
        long jMo157156f = this.f7258h.mo157156f(f7248q);
        return jMo157156f != -1 ? this.f7259i.mo157166y(jMo157156f) : this.f7259i.mo157140K();
    }

    /* renamed from: z0 */
    public final int m9570z0() throws IOException {
        String str;
        String str2;
        int i11;
        byte bM157685s0 = this.f7259i.m157685s0(0L);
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
            if (!this.f7258h.request(i13)) {
                return 0;
            }
            byte bM157685s02 = this.f7259i.m157685s0(i12);
            if (bM157685s02 != str.charAt(i12) && bM157685s02 != str2.charAt(i12)) {
                return 0;
            }
            i12 = i13;
        }
        if (this.f7258h.request(length + 1) && m9566v0(this.f7259i.m157685s0(length))) {
            return 0;
        }
        this.f7259i.skip(length);
        this.f7260j = i11;
        return i11;
    }

    public C3702b(BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            this.f7258h = bufferedSource;
            this.f7259i = bufferedSource.mo157158k();
            m9537m0(6);
            return;
        }
        throw new NullPointerException("source == null");
    }
}
