package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.EOFException;
import java.io.IOException;
import okio.BufferedSource;
import okio.ByteString;
import okio.l;
import p179d1.InterfaceC5687r;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.parser.moshi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3177b extends JsonReader {

    /* renamed from: A */
    public static final int f5498A = 7;

    /* renamed from: B */
    public static final int f5499B = 8;

    /* renamed from: C */
    public static final int f5500C = 9;

    /* renamed from: D */
    public static final int f5501D = 10;

    /* renamed from: E */
    public static final int f5502E = 11;

    /* renamed from: F */
    public static final int f5503F = 12;

    /* renamed from: G */
    public static final int f5504G = 13;

    /* renamed from: H */
    public static final int f5505H = 14;

    /* renamed from: I */
    public static final int f5506I = 15;

    /* renamed from: J */
    public static final int f5507J = 16;

    /* renamed from: K */
    public static final int f5508K = 17;

    /* renamed from: L */
    public static final int f5509L = 18;

    /* renamed from: M */
    public static final int f5510M = 0;

    /* renamed from: N */
    public static final int f5511N = 1;

    /* renamed from: O */
    public static final int f5512O = 2;

    /* renamed from: P */
    public static final int f5513P = 3;

    /* renamed from: Q */
    public static final int f5514Q = 4;

    /* renamed from: R */
    public static final int f5515R = 5;

    /* renamed from: S */
    public static final int f5516S = 6;

    /* renamed from: T */
    public static final int f5517T = 7;

    /* renamed from: n */
    public static final long f5518n = -922337203685477580L;

    /* renamed from: o */
    public static final ByteString f5519o = ByteString.encodeUtf8("'\\");

    /* renamed from: p */
    public static final ByteString f5520p = ByteString.encodeUtf8("\"\\");

    /* renamed from: q */
    public static final ByteString f5521q = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: r */
    public static final ByteString f5522r = ByteString.encodeUtf8("\n\r");

    /* renamed from: s */
    public static final ByteString f5523s = ByteString.encodeUtf8("*/");

    /* renamed from: t */
    public static final int f5524t = 0;

    /* renamed from: u */
    public static final int f5525u = 1;

    /* renamed from: v */
    public static final int f5526v = 2;

    /* renamed from: w */
    public static final int f5527w = 3;

    /* renamed from: x */
    public static final int f5528x = 4;

    /* renamed from: y */
    public static final int f5529y = 5;

    /* renamed from: z */
    public static final int f5530z = 6;

    /* renamed from: h */
    public final BufferedSource f5531h;

    /* renamed from: i */
    public final l f5532i;

    /* renamed from: j */
    public int f5533j = 0;

    /* renamed from: k */
    public long f5534k;

    /* renamed from: l */
    public int f5535l;

    /* renamed from: m */
    @Nullable
    public String f5536m;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5533j = 0;
        this.f5461b[0] = 8;
        this.f5460a = 1;
        this.f5532i.clear();
        this.f5531h.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f5532i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f5531h.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        m6275s0();
        r3 = r6.f5532i.s0(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f5532i.readByte();
        r6.f5532i.readByte();
        m6273E0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f5532i.readByte();
        r6.f5532i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (m6272D0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        throw m6255r0("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        m6275s0();
        m6273E0();
     */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m6279w0(boolean z9) throws IOException {
        byte bS0;
        while (true) {
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                if (!this.f5531h.request(i10)) {
                    if (z9) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bS0 = this.f5532i.s0(i9);
                if (bS0 != 10 && bS0 != 32 && bS0 != 13 && bS0 != 9) {
                    break;
                }
                i9 = i10;
            }
        }
        return bS0;
    }

    /* renamed from: x0 */
    public final String m6280x0(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jF = this.f5531h.f(byteString);
            if (jF == -1) {
                throw m6255r0("Unterminated string");
            }
            if (this.f5532i.s0(jF) != 92) {
                if (sb == null) {
                    String strY = this.f5532i.y(jF);
                    this.f5532i.readByte();
                    return strY;
                }
                sb.append(this.f5532i.y(jF));
                this.f5532i.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f5532i.y(jF));
            this.f5532i.readByte();
            sb.append(m6270B0());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (m6278v0(r1) != false) goto L66;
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
    
        r19.f5534k = r8;
        r19.f5532i.skip(r5);
        r19.f5533j = 16;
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
    
        r19.f5535l = r5;
        r19.f5533j = 17;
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
    public final int m6269A0() throws IOException {
        long j9;
        int i9;
        int i10 = 0;
        char c10 = 0;
        boolean z9 = true;
        long j10 = 0;
        boolean z10 = false;
        while (true) {
            int i11 = i10 + 1;
            if (!this.f5531h.request(i11)) {
                j9 = 0;
                i9 = 0;
                break;
            }
            j9 = 0;
            byte bS0 = this.f5532i.s0(i10);
            i9 = 0;
            if (bS0 != 43) {
                if (bS0 == 69 || bS0 == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bS0 != 45) {
                    if (bS0 != 46) {
                        if (bS0 < 48 || bS0 > 57) {
                            break;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j10 = -(bS0 + InterfaceC3351j.a.f6084S);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j10 == 0) {
                                return 0;
                            }
                            long j11 = (10 * j10) - (bS0 + InterfaceC3351j.a.f6084S);
                            z9 &= j10 > f5518n || (j10 == f5518n && j11 < j10);
                            j10 = j11;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z10 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i10 = i11;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i10 = i11;
        }
    }

    /* renamed from: B0 */
    public final char m6270B0() throws IOException {
        int i9;
        if (!this.f5531h.request(1L)) {
            throw m6255r0("Unterminated escape sequence");
        }
        byte b2 = this.f5532i.readByte();
        if (b2 == 10 || b2 == 34 || b2 == 39 || b2 == 47 || b2 == 92) {
            return (char) b2;
        }
        if (b2 == 98) {
            return '\b';
        }
        if (b2 == 102) {
            return '\f';
        }
        if (b2 == 110) {
            return '\n';
        }
        if (b2 == 114) {
            return '\r';
        }
        if (b2 == 116) {
            return '\t';
        }
        if (b2 != 117) {
            if (this.f5464e) {
                return (char) b2;
            }
            throw m6255r0("Invalid escape sequence: \\" + ((char) b2));
        }
        if (!this.f5531h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c10 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            byte bS0 = this.f5532i.s0(i10);
            char c11 = (char) (c10 << 4);
            if (bS0 >= 48 && bS0 <= 57) {
                i9 = bS0 + InterfaceC3351j.a.f6084S;
            } else if (bS0 >= 97 && bS0 <= 102) {
                i9 = bS0 + InterfaceC3351j.a.f6118n;
            } else {
                if (bS0 < 65 || bS0 > 70) {
                    throw m6255r0("\\u" + this.f5532i.y(4L));
                }
                i9 = bS0 - 55;
            }
            c10 = (char) (c11 + i9);
        }
        this.f5532i.skip(4L);
        return c10;
    }

    /* renamed from: C0 */
    public final void m6271C0(ByteString byteString) throws IOException {
        while (true) {
            long jF = this.f5531h.f(byteString);
            if (jF == -1) {
                throw m6255r0("Unterminated string");
            }
            if (this.f5532i.s0(jF) != 92) {
                this.f5532i.skip(jF + 1);
                return;
            } else {
                this.f5532i.skip(jF + 1);
                m6270B0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: D */
    public int mo6241D() throws IOException, NumberFormatException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 16) {
            long j9 = this.f5534k;
            int i9 = (int) j9;
            if (j9 == i9) {
                this.f5533j = 0;
                int[] iArr = this.f5463d;
                int i10 = this.f5460a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i9;
            }
            throw new JsonDataException("Expected an int but was " + this.f5534k + " at path " + getPath());
        }
        if (iM6276t0 == 17) {
            this.f5536m = this.f5532i.y(this.f5535l);
        } else if (iM6276t0 == 9 || iM6276t0 == 8) {
            String strM6280x0 = iM6276t0 == 9 ? m6280x0(f5520p) : m6280x0(f5519o);
            this.f5536m = strM6280x0;
            try {
                int i11 = Integer.parseInt(strM6280x0);
                this.f5533j = 0;
                int[] iArr2 = this.f5463d;
                int i12 = this.f5460a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        } else if (iM6276t0 != 11) {
            throw new JsonDataException("Expected an int but was " + mo6248l0() + " at path " + getPath());
        }
        this.f5533j = 11;
        try {
            double d10 = Double.parseDouble(this.f5536m);
            int i13 = (int) d10;
            if (i13 == d10) {
                this.f5536m = null;
                this.f5533j = 0;
                int[] iArr3 = this.f5463d;
                int i14 = this.f5460a - 1;
                iArr3[i14] = iArr3[i14] + 1;
                return i13;
            }
            throw new JsonDataException("Expected an int but was " + this.f5536m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f5536m + " at path " + getPath());
        }
    }

    /* renamed from: D0 */
    public final boolean m6272D0() throws IOException {
        long jD = this.f5531h.d(f5523s);
        boolean z9 = jD != -1;
        l lVar = this.f5532i;
        lVar.skip(z9 ? jD + r1.size() : lVar.size());
        return z9;
    }

    /* renamed from: E0 */
    public final void m6273E0() throws IOException {
        long jF = this.f5531h.f(f5522r);
        l lVar = this.f5532i;
        lVar.skip(jF != -1 ? jF + 1 : lVar.size());
    }

    /* renamed from: F0 */
    public final void m6274F0() throws IOException {
        long jF = this.f5531h.f(f5521q);
        l lVar = this.f5532i;
        if (jF == -1) {
            jF = lVar.size();
        }
        lVar.skip(jF);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: c0 */
    public String mo6242c0() throws IOException {
        String strM6280x0;
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 14) {
            strM6280x0 = m6281y0();
        } else if (iM6276t0 == 13) {
            strM6280x0 = m6280x0(f5520p);
        } else if (iM6276t0 == 12) {
            strM6280x0 = m6280x0(f5519o);
        } else {
            if (iM6276t0 != 15) {
                throw new JsonDataException("Expected a name but was " + mo6248l0() + " at path " + getPath());
            }
            strM6280x0 = this.f5536m;
        }
        this.f5533j = 0;
        this.f5462c[this.f5460a - 1] = strM6280x0;
        return strM6280x0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: f0 */
    public String mo6243f0() throws IOException {
        String strY;
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 10) {
            strY = m6281y0();
        } else if (iM6276t0 == 9) {
            strY = m6280x0(f5520p);
        } else if (iM6276t0 == 8) {
            strY = m6280x0(f5519o);
        } else if (iM6276t0 == 11) {
            strY = this.f5536m;
            this.f5536m = null;
        } else if (iM6276t0 == 16) {
            strY = Long.toString(this.f5534k);
        } else {
            if (iM6276t0 != 17) {
                throw new JsonDataException("Expected a string but was " + mo6248l0() + " at path " + getPath());
            }
            strY = this.f5532i.y(this.f5535l);
        }
        this.f5533j = 0;
        int[] iArr = this.f5463d;
        int i9 = this.f5460a - 1;
        iArr[i9] = iArr[i9] + 1;
        return strY;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: g */
    public void mo6244g() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 3) {
            m6249m0(1);
            this.f5463d[this.f5460a - 1] = 0;
            this.f5533j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo6248l0() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: h */
    public void mo6245h() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 1) {
            m6249m0(3);
            this.f5533j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo6248l0() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: i */
    public void mo6246i() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo6248l0() + " at path " + getPath());
        }
        int i9 = this.f5460a;
        this.f5460a = i9 - 1;
        int[] iArr = this.f5463d;
        int i10 = i9 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f5533j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: j */
    public void mo6247j() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo6248l0() + " at path " + getPath());
        }
        int i9 = this.f5460a;
        int i10 = i9 - 1;
        this.f5460a = i10;
        this.f5462c[i10] = null;
        int[] iArr = this.f5463d;
        int i11 = i9 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f5533j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: l0 */
    public JsonReader.Token mo6248l0() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        switch (iM6276t0) {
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
    public int mo6250n0(JsonReader.C3168a c3168a) throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 < 12 || iM6276t0 > 15) {
            return -1;
        }
        if (iM6276t0 == 15) {
            return m6277u0(this.f5536m, c3168a);
        }
        int iK0 = this.f5531h.k0(c3168a.f5467b);
        if (iK0 != -1) {
            this.f5533j = 0;
            this.f5462c[this.f5460a - 1] = c3168a.f5466a[iK0];
            return iK0;
        }
        String str = this.f5462c[this.f5460a - 1];
        String strMo6242c0 = mo6242c0();
        int iM6277u0 = m6277u0(strMo6242c0, c3168a);
        if (iM6277u0 == -1) {
            this.f5533j = 15;
            this.f5536m = strMo6242c0;
            this.f5462c[this.f5460a - 1] = str;
        }
        return iM6277u0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: o0 */
    public void mo6251o0() throws IOException {
        if (this.f5465f) {
            throw new JsonDataException("Cannot skip unexpected " + mo6248l0() + " at " + getPath());
        }
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 14) {
            m6274F0();
        } else if (iM6276t0 == 13) {
            m6271C0(f5520p);
        } else if (iM6276t0 == 12) {
            m6271C0(f5519o);
        } else if (iM6276t0 != 15) {
            throw new JsonDataException("Expected a name but was " + mo6248l0() + " at path " + getPath());
        }
        this.f5533j = 0;
        this.f5462c[this.f5460a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: p */
    public boolean mo6252p() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        return (iM6276t0 == 2 || iM6276t0 == 4 || iM6276t0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: p0 */
    public void mo6253p0() throws IOException {
        if (this.f5465f) {
            throw new JsonDataException("Cannot skip unexpected " + mo6248l0() + " at " + getPath());
        }
        int i9 = 0;
        do {
            int iM6276t0 = this.f5533j;
            if (iM6276t0 == 0) {
                iM6276t0 = m6276t0();
            }
            if (iM6276t0 == 3) {
                m6249m0(1);
            } else if (iM6276t0 == 1) {
                m6249m0(3);
            } else {
                if (iM6276t0 == 4) {
                    i9--;
                    if (i9 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo6248l0() + " at path " + getPath());
                    }
                    this.f5460a--;
                } else if (iM6276t0 == 2) {
                    i9--;
                    if (i9 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo6248l0() + " at path " + getPath());
                    }
                    this.f5460a--;
                } else if (iM6276t0 == 14 || iM6276t0 == 10) {
                    m6274F0();
                } else if (iM6276t0 == 9 || iM6276t0 == 13) {
                    m6271C0(f5520p);
                } else if (iM6276t0 == 8 || iM6276t0 == 12) {
                    m6271C0(f5519o);
                } else if (iM6276t0 == 17) {
                    this.f5532i.skip(this.f5535l);
                } else if (iM6276t0 == 18) {
                    throw new JsonDataException("Expected a value but was " + mo6248l0() + " at path " + getPath());
                }
                this.f5533j = 0;
            }
            i9++;
            this.f5533j = 0;
        } while (i9 != 0);
        int[] iArr = this.f5463d;
        int i10 = this.f5460a;
        int i11 = i10 - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f5462c[i10 - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: q */
    public boolean mo6254q() throws IOException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 5) {
            this.f5533j = 0;
            int[] iArr = this.f5463d;
            int i9 = this.f5460a - 1;
            iArr[i9] = iArr[i9] + 1;
            return true;
        }
        if (iM6276t0 == 6) {
            this.f5533j = 0;
            int[] iArr2 = this.f5463d;
            int i10 = this.f5460a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo6248l0() + " at path " + getPath());
    }

    /* renamed from: s0 */
    public final void m6275s0() throws IOException {
        if (!this.f5464e) {
            throw m6255r0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: t0 */
    public final int m6276t0() throws IOException {
        int[] iArr = this.f5461b;
        int i9 = this.f5460a;
        int i10 = iArr[i9 - 1];
        if (i10 == 1) {
            iArr[i9 - 1] = 2;
        } else if (i10 == 2) {
            int iM6279w0 = m6279w0(true);
            this.f5532i.readByte();
            if (iM6279w0 != 44) {
                if (iM6279w0 != 59) {
                    if (iM6279w0 != 93) {
                        throw m6255r0("Unterminated array");
                    }
                    this.f5533j = 4;
                    return 4;
                }
                m6275s0();
            }
        } else {
            if (i10 == 3 || i10 == 5) {
                iArr[i9 - 1] = 4;
                if (i10 == 5) {
                    int iM6279w02 = m6279w0(true);
                    this.f5532i.readByte();
                    if (iM6279w02 != 44) {
                        if (iM6279w02 != 59) {
                            if (iM6279w02 != 125) {
                                throw m6255r0("Unterminated object");
                            }
                            this.f5533j = 2;
                            return 2;
                        }
                        m6275s0();
                    }
                }
                int iM6279w03 = m6279w0(true);
                if (iM6279w03 == 34) {
                    this.f5532i.readByte();
                    this.f5533j = 13;
                    return 13;
                }
                if (iM6279w03 == 39) {
                    this.f5532i.readByte();
                    m6275s0();
                    this.f5533j = 12;
                    return 12;
                }
                if (iM6279w03 != 125) {
                    m6275s0();
                    if (!m6278v0((char) iM6279w03)) {
                        throw m6255r0("Expected name");
                    }
                    this.f5533j = 14;
                    return 14;
                }
                if (i10 == 5) {
                    throw m6255r0("Expected name");
                }
                this.f5532i.readByte();
                this.f5533j = 2;
                return 2;
            }
            if (i10 == 4) {
                iArr[i9 - 1] = 5;
                int iM6279w04 = m6279w0(true);
                this.f5532i.readByte();
                if (iM6279w04 != 58) {
                    if (iM6279w04 != 61) {
                        throw m6255r0("Expected ':'");
                    }
                    m6275s0();
                    if (this.f5531h.request(1L) && this.f5532i.s0(0L) == 62) {
                        this.f5532i.readByte();
                    }
                }
            } else if (i10 == 6) {
                iArr[i9 - 1] = 7;
            } else if (i10 == 7) {
                if (m6279w0(false) == -1) {
                    this.f5533j = 18;
                    return 18;
                }
                m6275s0();
            } else if (i10 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM6279w05 = m6279w0(true);
        if (iM6279w05 == 34) {
            this.f5532i.readByte();
            this.f5533j = 9;
            return 9;
        }
        if (iM6279w05 == 39) {
            m6275s0();
            this.f5532i.readByte();
            this.f5533j = 8;
            return 8;
        }
        if (iM6279w05 != 44 && iM6279w05 != 59) {
            if (iM6279w05 == 91) {
                this.f5532i.readByte();
                this.f5533j = 3;
                return 3;
            }
            if (iM6279w05 != 93) {
                if (iM6279w05 == 123) {
                    this.f5532i.readByte();
                    this.f5533j = 1;
                    return 1;
                }
                int iM6282z0 = m6282z0();
                if (iM6282z0 != 0) {
                    return iM6282z0;
                }
                int iM6269A0 = m6269A0();
                if (iM6269A0 != 0) {
                    return iM6269A0;
                }
                if (!m6278v0(this.f5532i.s0(0L))) {
                    throw m6255r0("Expected value");
                }
                m6275s0();
                this.f5533j = 10;
                return 10;
            }
            if (i10 == 1) {
                this.f5532i.readByte();
                this.f5533j = 4;
                return 4;
            }
        }
        if (i10 != 1 && i10 != 2) {
            throw m6255r0("Unexpected value");
        }
        m6275s0();
        this.f5533j = 7;
        return 7;
    }

    public String toString() {
        return "JsonReader(" + this.f5531h + ")";
    }

    /* renamed from: u0 */
    public final int m6277u0(String str, JsonReader.C3168a c3168a) {
        int length = c3168a.f5466a.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (str.equals(c3168a.f5466a[i9])) {
                this.f5533j = 0;
                this.f5462c[this.f5460a - 1] = str;
                return i9;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: v */
    public double mo6256v() throws IOException, NumberFormatException {
        int iM6276t0 = this.f5533j;
        if (iM6276t0 == 0) {
            iM6276t0 = m6276t0();
        }
        if (iM6276t0 == 16) {
            this.f5533j = 0;
            int[] iArr = this.f5463d;
            int i9 = this.f5460a - 1;
            iArr[i9] = iArr[i9] + 1;
            return this.f5534k;
        }
        if (iM6276t0 == 17) {
            this.f5536m = this.f5532i.y(this.f5535l);
        } else if (iM6276t0 == 9) {
            this.f5536m = m6280x0(f5520p);
        } else if (iM6276t0 == 8) {
            this.f5536m = m6280x0(f5519o);
        } else if (iM6276t0 == 10) {
            this.f5536m = m6281y0();
        } else if (iM6276t0 != 11) {
            throw new JsonDataException("Expected a double but was " + mo6248l0() + " at path " + getPath());
        }
        this.f5533j = 11;
        try {
            double d10 = Double.parseDouble(this.f5536m);
            if (this.f5464e || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f5536m = null;
                this.f5533j = 0;
                int[] iArr2 = this.f5463d;
                int i10 = this.f5460a - 1;
                iArr2[i10] = iArr2[i10] + 1;
                return d10;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f5536m + " at path " + getPath());
        }
    }

    /* renamed from: v0 */
    public final boolean m6278v0(int i9) throws IOException {
        if (i9 == 9 || i9 == 10 || i9 == 12 || i9 == 13 || i9 == 32) {
            return false;
        }
        if (i9 != 35) {
            if (i9 == 44) {
                return false;
            }
            if (i9 != 47 && i9 != 61) {
                if (i9 == 123 || i9 == 125 || i9 == 58) {
                    return false;
                }
                if (i9 != 59) {
                    switch (i9) {
                        case 91:
                        case 93:
                            return false;
                        case InterfaceC5687r.f17509R /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m6275s0();
        return false;
    }

    /* renamed from: y0 */
    public final String m6281y0() throws IOException {
        long jF = this.f5531h.f(f5521q);
        return jF != -1 ? this.f5532i.y(jF) : this.f5532i.K();
    }

    /* renamed from: z0 */
    public final int m6282z0() throws IOException {
        String str;
        String str2;
        int i9;
        byte bS0 = this.f5532i.s0(0L);
        if (bS0 == 116 || bS0 == 84) {
            str = C7227a.f22670j;
            str2 = "TRUE";
            i9 = 5;
        } else if (bS0 == 102 || bS0 == 70) {
            str = C7227a.f22671k;
            str2 = "FALSE";
            i9 = 6;
        } else {
            if (bS0 != 110 && bS0 != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i9 = 7;
        }
        int length = str.length();
        int i10 = 1;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (!this.f5531h.request(i11)) {
                return 0;
            }
            char cS0 = this.f5532i.s0(i10);
            if (cS0 != str.charAt(i10) && cS0 != str2.charAt(i10)) {
                return 0;
            }
            i10 = i11;
        }
        if (this.f5531h.request(length + 1) && m6278v0(this.f5532i.s0(length))) {
            return 0;
        }
        this.f5532i.skip(length);
        this.f5533j = i9;
        return i9;
    }

    public C3177b(BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            this.f5531h = bufferedSource;
            this.f5532i = bufferedSource.k();
            m6249m0(6);
            return;
        }
        throw new NullPointerException("source == null");
    }
}
