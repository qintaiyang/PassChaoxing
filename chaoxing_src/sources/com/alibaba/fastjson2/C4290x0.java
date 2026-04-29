package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONReader;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import io.noties.markwon.ext.latex.C34207e;
import java.nio.charset.StandardCharsets;
import okhttp3.internal.p819ws.WebSocketProtocol;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4290x0 extends C3899o1 {

    /* renamed from: Y */
    public final String f8987Y;

    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo10101e3() {
        boolean z11;
        boolean z12;
        String str;
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            if (c11 != '+' && c11 != '-') {
                if (c11 == '[') {
                    return m10165w3(mo10087a2());
                }
                if (c11 != 'f') {
                    if (c11 == 'n') {
                        mo10069U2();
                        return null;
                    }
                    if (c11 != 't') {
                        if (c11 == '{') {
                            return m10168x3(mo10084Z2());
                        }
                        switch (c11) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            default:
                                throw new JSONException("TODO : " + this.f7646d);
                        }
                    }
                }
                boolean zMo10117j2 = mo10117j2();
                this.f7651i = zMo10117j2;
                return zMo10117j2 ? C40111a.f146200j : "false";
            }
            mo10081Y2();
            return m10026A0().toString();
        }
        byte b11 = (byte) c11;
        int i11 = this.f7645c;
        int i12 = ((this.f7933Q - i11) & (-4)) + i11;
        int i13 = i11;
        int i14 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        while (i13 < i12) {
            byte[] bArr = this.f7930N;
            byte b16 = bArr[i13];
            byte b17 = bArr[i13 + 1];
            byte b18 = bArr[i13 + 2];
            byte b19 = bArr[i13 + 3];
            if (b16 == 92 || b17 == 92 || b18 == 92 || b19 == 92) {
                b15 = b19;
                b12 = b16;
                b13 = b17;
                b14 = b18;
                break;
            }
            if (b16 == b11 || b17 == b11 || b18 == b11 || b19 == b11) {
                b15 = b19;
                b12 = b16;
                b13 = b17;
                b14 = b18;
                z11 = true;
                break;
            }
            i13 += 4;
            i14 += 4;
            b15 = b19;
            b12 = b16;
            b13 = b17;
            b14 = b18;
        }
        z11 = false;
        if (!z11) {
            z12 = false;
            while (i13 < this.f7933Q) {
                byte[] bArr2 = this.f7930N;
                byte b21 = bArr2[i13];
                if (b21 == 92) {
                    int i15 = i13 + 1;
                    byte b22 = bArr2[i15];
                    if (b22 == 117) {
                        i15 = i13 + 5;
                    } else if (b22 == 120) {
                        i15 = i13 + 3;
                    }
                    i13 = i15 + 1;
                    z12 = true;
                } else if (b21 != b11) {
                    i13++;
                }
                i14++;
            }
            throw new JSONException("invalid escape character EOI");
        }
        if (b12 != b11) {
            if (b13 == b11) {
                i13++;
                i14++;
            } else if (b14 == b11) {
                i13 += 2;
                i14 += 2;
            } else if (b15 == b11) {
                i13 += 3;
                i14 += 3;
            }
        }
        z12 = false;
        if (z12) {
            char[] cArr = new char[i14];
            int i16 = 0;
            while (true) {
                byte[] bArr3 = this.f7930N;
                char cM10014i0 = (char) bArr3[i11];
                if (cM10014i0 == '\\') {
                    int i17 = i11 + 1;
                    char c12 = (char) bArr3[i17];
                    if (c12 == '\"' || c12 == '\\') {
                        i11 = i17;
                        cM10014i0 = c12;
                    } else if (c12 == 'u') {
                        char c13 = (char) bArr3[i11 + 2];
                        char c14 = (char) bArr3[i11 + 3];
                        char c15 = (char) bArr3[i11 + 4];
                        i11 += 5;
                        cM10014i0 = JSONReader.m10014i0(c13, c14, c15, (char) bArr3[i11]);
                    } else if (c12 != 'x') {
                        cM10014i0 = JSONReader.m10011c0(c12);
                        i11 = i17;
                    } else {
                        char c16 = (char) bArr3[i11 + 2];
                        i11 += 3;
                        cM10014i0 = JSONReader.m10012f0(c16, (char) bArr3[i11]);
                    }
                } else if (cM10014i0 == b11) {
                    break;
                }
                cArr[i16] = cM10014i0;
                i11++;
                i16++;
            }
            str = new String(cArr);
            i13 = i11;
        } else {
            String str2 = this.f8987Y;
            if (str2 != null) {
                str = str2.substring(this.f7645c, i13);
            } else {
                byte[] bArr4 = this.f7930N;
                int i18 = this.f7645c;
                str = new String(bArr4, i18, i13 - i18, StandardCharsets.US_ASCII);
            }
        }
        if ((this.f7643a.f7676m & JSONReader.Feature.TrimString.mask) != 0) {
            str = str.trim();
        }
        int i19 = i13 + 1;
        int i21 = this.f7933Q;
        if (i19 == i21) {
            this.f7645c = i21;
            this.f7646d = (char) 26;
            this.f7647e = false;
            return str;
        }
        byte b23 = this.f7930N[i19];
        while (b23 <= 32 && ((1 << b23) & JSONReader.f7637M) != 0) {
            i19++;
            b23 = this.f7930N[i19];
        }
        boolean z13 = b23 == 44;
        this.f7647e = z13;
        if (!z13) {
            this.f7645c = i19 + 1;
            this.f7646d = (char) b23;
            return str;
        }
        int i22 = i19 + 1;
        this.f7645c = i22;
        if (i22 >= this.f7933Q) {
            this.f7646d = (char) 26;
            return str;
        }
        byte[] bArr5 = this.f7930N;
        this.f7645c = i19 + 2;
        this.f7646d = (char) bArr5[i22];
        while (true) {
            char c17 = this.f7646d;
            if (c17 > ' ' || ((1 << c17) & JSONReader.f7637M) == 0) {
                break;
            }
            int i23 = this.f7645c;
            if (i23 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr6 = this.f7930N;
                this.f7645c = i23 + 1;
                this.f7646d = (char) bArr6[i23];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public void mo10106g1() {
        int i11 = this.f7645c;
        if (i11 >= this.f7933Q) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = (char) (this.f7930N[i11] & 255);
        while (true) {
            char c11 = this.f7646d;
            if (c11 != 0 && (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0)) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7933Q) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = (char) (this.f7930N[i12] & 255);
        }
        this.f7645c++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r1 != ',') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        r14.f7647e = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r2 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        r1 = r14.f7645c + 1;
        r14.f7645c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
    
        if (r1 < r14.f7933Q) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        r14.f7646d = (char) r14.f7930N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if (r14.f7645c < r14.f7933Q) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        if (r1 > ' ') goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        r1 = r14.f7645c + 1;
        r14.f7645c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008a, code lost:
    
        if (r1 < r14.f7933Q) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        r14.f7646d = (char) r14.f7930N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0097, code lost:
    
        r14.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009c, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10110h1() {
        int i11;
        int i12;
        byte b11 = this.f7646d;
        boolean z11 = false;
        if ((b11 == 34 || b11 == 39) && (i11 = this.f7645c) < (i12 = this.f7933Q)) {
            byte[] bArr = this.f7930N;
            if (bArr[i11] == b11) {
                int i13 = i11 + 1;
                this.f7645c = i13;
                this.f7646d = i13 == i12 ? (char) 26 : (char) bArr[i13];
                while (true) {
                    char c11 = this.f7646d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i14 = this.f7645c + 1;
                    this.f7645c = i14;
                    if (i14 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                        return true;
                    }
                    this.f7646d = (char) this.f7930N[i14];
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r16 = 0;
     */
    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: i3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10115i3() {
        long j11;
        long j12;
        int i11;
        char cM10014i0;
        long j13;
        long j14;
        byte b11 = this.f7646d;
        if (b11 != 34 && b11 != 39) {
            return -1L;
        }
        this.f7648f = false;
        int i12 = this.f7645c;
        this.f7934R = i12;
        boolean z11 = C3885l.f7888f;
        byte b12 = InterfaceC3877j.a.f7864w0;
        if (z11) {
            int i13 = 0;
            j12 = 0;
            while (true) {
                if (i12 < this.f7933Q) {
                    byte[] bArr = this.f7930N;
                    byte bM10014i0 = bArr[i12];
                    if (bM10014i0 != b11) {
                        if (bM10014i0 == 92) {
                            this.f7648f = true;
                            int i14 = i12 + 1;
                            j11 = 0;
                            byte b13 = bArr[i14];
                            if (b13 == 117) {
                                byte b14 = bArr[i12 + 2];
                                byte b15 = bArr[i12 + 3];
                                byte b16 = bArr[i12 + 4];
                                i12 += 5;
                                bM10014i0 = JSONReader.m10014i0(b14, b15, b16, bArr[i12]);
                            } else if (b13 != 120) {
                                i12 = i14;
                                bM10014i0 = JSONReader.m10011c0(b13);
                            } else {
                                byte b17 = bArr[i12 + 2];
                                i12 += 3;
                                bM10014i0 = JSONReader.m10012f0(b17, bArr[i12]);
                            }
                        } else {
                            j11 = 0;
                        }
                        if (bM10014i0 <= 255 && i13 < 8 && (i13 != 0 || bM10014i0 != 0)) {
                            switch (i13) {
                                case 0:
                                    j12 = bM10014i0;
                                    continue;
                                    i12++;
                                    i13++;
                                case 1:
                                    j13 = bM10014i0 << 8;
                                    j14 = 255;
                                    break;
                                case 2:
                                    j13 = bM10014i0 << 16;
                                    j14 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                    break;
                                case 3:
                                    j13 = bM10014i0 << 24;
                                    j14 = 16777215;
                                    break;
                                case 4:
                                    j13 = bM10014i0 << 32;
                                    j14 = 4294967295L;
                                    break;
                                case 5:
                                    j13 = bM10014i0 << 40;
                                    j14 = 1099511627775L;
                                    break;
                                case 6:
                                    j13 = bM10014i0 << 48;
                                    j14 = 281474976710655L;
                                    break;
                                case 7:
                                    j13 = bM10014i0 << 56;
                                    j14 = 72057594037927935L;
                                    break;
                                default:
                                    i12++;
                                    i13++;
                            }
                            j12 = (j12 & j14) + j13;
                            i12++;
                            i13++;
                        }
                    } else if (i13 == 0) {
                        i12 = this.f7934R;
                        j12 = 0;
                    } else {
                        this.f7936T = i13;
                        this.f7935S = i12;
                        i12++;
                    }
                }
            }
            i12 = this.f7934R;
        } else {
            j11 = 0;
        }
        j12 = j11;
        if (j12 == j11) {
            j12 = -3750763034362895579L;
            int i15 = 0;
            while (true) {
                byte[] bArr2 = this.f7930N;
                byte b18 = bArr2[i12];
                if (b18 == 92) {
                    this.f7648f = true;
                    int i16 = i12 + 1;
                    byte b19 = bArr2[i16];
                    if (b19 == 117) {
                        byte b21 = bArr2[i12 + 2];
                        byte b22 = bArr2[i12 + 3];
                        byte b23 = bArr2[i12 + 4];
                        i11 = i12 + 5;
                        cM10014i0 = JSONReader.m10014i0(b21, b22, b23, bArr2[i11]);
                    } else if (b19 != b12) {
                        cM10014i0 = JSONReader.m10011c0(b19);
                        j12 = (cM10014i0 ^ j12) * 1099511628211L;
                        i12 = i16 + 1;
                    } else {
                        byte b24 = bArr2[i12 + 2];
                        i11 = i12 + 3;
                        cM10014i0 = JSONReader.m10012f0(b24, bArr2[i11]);
                    }
                    i16 = i11;
                    j12 = (cM10014i0 ^ j12) * 1099511628211L;
                    i12 = i16 + 1;
                } else if (b18 == 34) {
                    this.f7936T = i15;
                    this.f7935S = i12;
                    this.f7660r = null;
                    i12++;
                } else {
                    i12++;
                    j12 = ((b18 < 0 ? b18 & 255 : b18) ^ j12) * 1099511628211L;
                }
                i15++;
                b12 = InterfaceC3877j.a.f7864w0;
            }
        }
        byte b25 = i12 == this.f7933Q ? (byte) 26 : this.f7930N[i12];
        while (b25 <= 32 && ((1 << b25) & JSONReader.f7637M) != j11) {
            i12++;
            b25 = this.f7930N[i12];
        }
        boolean z12 = b25 == 44;
        this.f7647e = z12;
        if (z12) {
            i12++;
            byte b26 = i12 != this.f7933Q ? this.f7930N[i12] : (byte) 26;
            while (b26 <= 32 && ((1 << b26) & JSONReader.f7637M) != j11) {
                i12++;
                b26 = this.f7930N[i12];
            }
            b25 = b26;
        }
        this.f7645c = i12 + 1;
        this.f7646d = (char) b25;
        return j12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        r13.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: k1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10119k1(char c11) {
        char c12;
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i11 = this.f7645c;
            if (i11 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr = this.f7930N;
                this.f7645c = i11 + 1;
                this.f7646d = (char) bArr[i11];
            }
        }
        if (c12 == c11) {
            this.f7647e = c11 == ',';
            int i12 = this.f7645c;
            if (i12 < this.f7933Q) {
                this.f7646d = (char) (this.f7930N[i12] & 255);
                while (true) {
                    char c13 = this.f7646d;
                    if (c13 != 0 && (c13 > ' ' || ((1 << c13) & JSONReader.f7637M) == 0)) {
                        break;
                    }
                    int i13 = this.f7645c + 1;
                    this.f7645c = i13;
                    if (i13 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                        return true;
                    }
                    this.f7646d = (char) (this.f7930N[i13] & 255);
                }
            } else {
                this.f7646d = (char) 26;
                return true;
            }
        } else {
            return false;
        }
    }

    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    public String mo10132n2() {
        long j11;
        long j12;
        int i11;
        byte b11;
        long j13;
        byte b12;
        long j14;
        long j15;
        long j16;
        long j17;
        byte b13;
        byte b14 = this.f7646d;
        if (b14 != 34 && b14 != 39) {
            return null;
        }
        this.f7648f = false;
        int i12 = this.f7645c;
        this.f7934R = i12;
        int i13 = 0;
        while (true) {
            if (i12 >= this.f7933Q) {
                break;
            }
            byte[] bArr = this.f7930N;
            byte b15 = bArr[i12];
            if (b15 == 92) {
                this.f7648f = true;
                int i14 = i12 + 1;
                byte b16 = bArr[i14];
                if (b16 == 117) {
                    i14 = i12 + 5;
                } else if (b16 == 120) {
                    i14 = i12 + 3;
                }
                i12 = i14 + 1;
            } else if (b15 == b14) {
                this.f7936T = i13;
                this.f7935S = i12;
                int i15 = i12 + 1;
                byte b17 = bArr[i15];
                while (b17 <= 32 && ((1 << b17) & JSONReader.f7637M) != 0) {
                    i15++;
                    b17 = this.f7930N[i15];
                }
                if (b17 != 58) {
                    throw new JSONException("syntax error : " + i15);
                }
                i12 = i15 + 1;
                if (i12 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                    throw new JSONException("syntax error : " + i12);
                }
                byte b18 = this.f7930N[i12];
                while (b18 <= 32 && ((1 << b18) & JSONReader.f7637M) != 0) {
                    i12++;
                    b18 = this.f7930N[i12];
                }
                this.f7645c = i12 + 1;
                this.f7646d = (char) b18;
            } else {
                i12++;
            }
            i13++;
        }
        int i16 = this.f7935S;
        int i17 = this.f7934R;
        if (i16 < i17) {
            throw new JSONException("syntax error : " + i12);
        }
        if (!this.f7648f) {
            int i18 = i16 - i17;
            switch (i18) {
                case 1:
                    j11 = -1;
                    j12 = this.f7930N[i17];
                    j14 = j12;
                    j15 = j11;
                    break;
                case 2:
                    j11 = -1;
                    byte[] bArr2 = this.f7930N;
                    i11 = bArr2[i17 + 1] << 8;
                    b11 = bArr2[i17];
                    j12 = i11 + (b11 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 3:
                    j11 = -1;
                    byte[] bArr3 = this.f7930N;
                    i11 = (bArr3[i17 + 2] << 16) + ((bArr3[i17 + 1] & 255) << 8);
                    b11 = bArr3[i17];
                    j12 = i11 + (b11 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 4:
                    j11 = -1;
                    byte[] bArr4 = this.f7930N;
                    i11 = (bArr4[i17 + 3] << 24) + ((bArr4[i17 + 2] & 255) << 16) + ((bArr4[i17 + 1] & 255) << 8);
                    b11 = bArr4[i17];
                    j12 = i11 + (b11 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 5:
                    j11 = -1;
                    j13 = (r2[i17 + 4] << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8);
                    b12 = this.f7930N[i17];
                    j12 = j13 + (b12 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 6:
                    j11 = -1;
                    j13 = (r2[i17 + 5] << 40) + ((r2[i17 + 4] & 255) << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8);
                    b12 = this.f7930N[i17];
                    j12 = j13 + (b12 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 7:
                    j11 = -1;
                    j13 = (r2[i17 + 6] << 48) + ((r2[i17 + 5] & 255) << 40) + ((r2[i17 + 4] & 255) << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8);
                    b12 = this.f7930N[i17];
                    j12 = j13 + (b12 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 8:
                    j11 = -1;
                    j13 = (r2[i17 + 7] << 56) + ((r2[i17 + 6] & 255) << 48) + ((r2[i17 + 5] & 255) << 40) + ((r2[i17 + 4] & 255) << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8);
                    b12 = this.f7930N[i17];
                    j12 = j13 + (b12 & 255);
                    j14 = j12;
                    j15 = j11;
                    break;
                case 9:
                    j11 = -1;
                    byte[] bArr5 = this.f7930N;
                    j16 = bArr5[i17];
                    j17 = (bArr5[i17 + 8] << 56) + ((bArr5[i17 + 7] & 255) << 48) + ((bArr5[i17 + 6] & 255) << 40) + ((bArr5[i17 + 5] & 255) << 32) + ((bArr5[i17 + 4] & 255) << 24) + ((bArr5[i17 + 3] & 255) << 16) + ((bArr5[i17 + 2] & 255) << 8);
                    b13 = bArr5[i17 + 1];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 10:
                    j11 = -1;
                    byte[] bArr6 = this.f7930N;
                    j16 = (bArr6[i17 + 1] << 8) + bArr6[i17];
                    j17 = (bArr6[i17 + 9] << 56) + ((bArr6[i17 + 8] & 255) << 48) + ((bArr6[i17 + 7] & 255) << 40) + ((bArr6[i17 + 6] & 255) << 32) + ((bArr6[i17 + 5] & 255) << 24) + ((bArr6[i17 + 4] & 255) << 16) + ((bArr6[i17 + 3] & 255) << 8);
                    b13 = bArr6[i17 + 2];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 11:
                    j11 = -1;
                    byte[] bArr7 = this.f7930N;
                    j16 = (bArr7[i17 + 2] << 16) + (bArr7[i17 + 1] << 8) + bArr7[i17];
                    j17 = (bArr7[i17 + 10] << 56) + ((bArr7[i17 + 9] & 255) << 48) + ((bArr7[i17 + 8] & 255) << 40) + ((bArr7[i17 + 7] & 255) << 32) + ((bArr7[i17 + 6] & 255) << 24) + ((bArr7[i17 + 5] & 255) << 16) + ((bArr7[i17 + 4] & 255) << 8);
                    b13 = bArr7[i17 + 3];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 12:
                    j11 = -1;
                    byte[] bArr8 = this.f7930N;
                    j16 = (bArr8[i17 + 3] << 24) + (bArr8[i17 + 2] << 16) + (bArr8[i17 + 1] << 8) + bArr8[i17];
                    j17 = (bArr8[i17 + 11] << 56) + ((bArr8[i17 + 10] & 255) << 48) + ((bArr8[i17 + 9] & 255) << 40) + ((bArr8[i17 + 8] & 255) << 32) + ((bArr8[i17 + 7] & 255) << 24) + ((bArr8[i17 + 6] & 255) << 16) + ((bArr8[i17 + 5] & 255) << 8);
                    b13 = bArr8[i17 + 4];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 13:
                    j11 = -1;
                    j16 = (r2[i17 + 4] << 32) + (r2[i17 + 3] << 24) + (r2[i17 + 2] << 16) + (r2[i17 + 1] << 8) + r2[i17];
                    j17 = (r2[i17 + 12] << 56) + ((r2[i17 + 11] & 255) << 48) + ((r2[i17 + 10] & 255) << 40) + ((r2[i17 + 9] & 255) << 32) + ((r2[i17 + 8] & 255) << 24) + ((r2[i17 + 7] & 255) << 16) + ((r2[i17 + 6] & 255) << 8);
                    b13 = this.f7930N[i17 + 5];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 14:
                    j11 = -1;
                    j16 = (r2[i17 + 5] << 40) + ((r2[i17 + 4] & 255) << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8) + (r2[i17] & 255);
                    j17 = (r2[i17 + 13] << 56) + ((r2[i17 + 12] & 255) << 48) + ((r2[i17 + 11] & 255) << 40) + ((r2[i17 + 10] & 255) << 32) + ((r2[i17 + 9] & 255) << 24) + ((r2[i17 + 8] & 255) << 16) + ((r2[i17 + 7] & 255) << 8);
                    b13 = this.f7930N[i17 + 6];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 15:
                    j11 = -1;
                    j16 = (r2[i17 + 6] << 48) + ((r2[i17 + 5] & 255) << 40) + ((r2[i17 + 4] & 255) << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8) + (r2[i17] & 255);
                    j17 = (r2[i17 + 14] << 56) + ((r2[i17 + 13] & 255) << 48) + ((r2[i17 + 12] & 255) << 40) + ((r2[i17 + 11] & 255) << 32) + ((r2[i17 + 10] & 255) << 24) + ((r2[i17 + 9] & 255) << 16) + ((r2[i17 + 8] & 255) << 8);
                    b13 = this.f7930N[i17 + 7];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                case 16:
                    j11 = -1;
                    j16 = (r2[i17 + 7] << 56) + ((r2[i17 + 6] & 255) << 48) + ((r2[i17 + 5] & 255) << 40) + ((r2[i17 + 4] & 255) << 32) + ((r2[i17 + 3] & 255) << 24) + ((r2[i17 + 2] & 255) << 16) + ((r2[i17 + 1] & 255) << 8) + (r2[i17] & 255);
                    j17 = (r2[i17 + 15] << 56) + ((r2[i17 + 14] & 255) << 48) + ((r2[i17 + 13] & 255) << 40) + ((r2[i17 + 12] & 255) << 32) + ((r2[i17 + 11] & 255) << 24) + ((r2[i17 + 10] & 255) << 16) + ((r2[i17 + 9] & 255) << 8);
                    b13 = this.f7930N[i17 + 8];
                    j14 = j16;
                    j15 = j17 + (b13 & 255);
                    break;
                default:
                    j14 = -1;
                    j15 = -1;
                    j11 = -1;
                    break;
            }
            if (j14 != j11) {
                if (j15 != j11) {
                    int length = ((int) j15) & (r3.length - 1);
                    C3885l.b bVar = C3885l.f7895m[length];
                    if (bVar == null) {
                        char[] cArr = new char[i18];
                        for (int i19 = 0; i19 < i18; i19++) {
                            cArr[i19] = (char) (this.f7930N[this.f7934R + i19] & 255);
                        }
                        String str = new String(cArr);
                        C3885l.f7895m[length] = new C3885l.b(str, j14, j15);
                        return str;
                    }
                    if (bVar.f7910b == j14 && bVar.f7911c == j15) {
                        return bVar.f7909a;
                    }
                } else {
                    int length2 = ((int) j14) & (r3.length - 1);
                    C3885l.c cVar = C3885l.f7894l[length2];
                    if (cVar == null) {
                        char[] cArr2 = new char[i18];
                        for (int i21 = 0; i21 < i18; i21++) {
                            cArr2[i21] = (char) (this.f7930N[this.f7934R + i21] & 255);
                        }
                        String str2 = new String(cArr2);
                        C3885l.f7894l[length2] = new C3885l.c(str2, j14);
                        return str2;
                    }
                    if (cVar.f7913b == j14) {
                        return cVar.f7912a;
                    }
                }
            }
        }
        return mo10156u0();
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0379 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10136o2() {
        char c11;
        char c12;
        char c13;
        char c14;
        long j11;
        long j12;
        byte b11;
        int i11;
        char cM10014i0;
        char cM10011c0;
        int i12;
        long j13;
        long j14;
        String str;
        String strMo10156u0;
        char c15 = this.f7646d;
        if (c15 != '\"' && c15 != '\'') {
            if ((this.f7643a.f7676m & JSONReader.Feature.AllowUnQuotedFieldNames.mask) != 0 && JSONReader.m10006P0(c15)) {
                return mo10140p2();
            }
            if (this.f7646d == '}' || mo10070V0()) {
                return -1L;
            }
            if (this.f7646d != '[' || this.f7934R <= 0 || (strMo10156u0 = mo10156u0()) == null) {
                str = "illegal fieldName input" + this.f7646d;
            } else {
                str = "illegal fieldName input " + this.f7646d + ", previous fieldName " + strMo10156u0;
            }
            throw new JSONException(mo10047K0(str));
        }
        this.f7660r = null;
        this.f7648f = false;
        int i13 = this.f7645c;
        this.f7934R = i13;
        boolean z11 = C3885l.f7888f;
        if (z11) {
            int i14 = i13 + 9;
            c12 = '8';
            if (i14 < this.f7933Q) {
                byte[] bArr = this.f7930N;
                c13 = '0';
                byte b12 = bArr[i13];
                if (b12 == c15) {
                    j12 = 0;
                    c11 = C34207e.f129636e;
                    c14 = '(';
                } else {
                    c14 = '(';
                    int i15 = i13 + 1;
                    byte b13 = bArr[i15];
                    if (b13 != c15 || b12 == 0 || b12 == 92 || b12 > 255) {
                        int i16 = i13 + 2;
                        byte b14 = bArr[i16];
                        if (b14 != c15 || b13 == 0 || b12 == 92 || b13 == 92 || b12 > 255 || b13 > 255) {
                            int i17 = i13 + 3;
                            j11 = 255;
                            byte b15 = bArr[i17];
                            if (b15 != c15 || b14 == 0 || b12 == 92 || b13 == 92 || b14 == 92 || b12 > 255 || b13 > 255 || b14 > 255) {
                                int i18 = i13 + 4;
                                c11 = C34207e.f129636e;
                                byte b16 = bArr[i18];
                                if (b16 != c15 || b15 == 0 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255) {
                                    int i19 = i13 + 5;
                                    byte b17 = bArr[i19];
                                    if (b17 != c15 || b16 == 0 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255) {
                                        int i21 = i13 + 6;
                                        byte b18 = bArr[i21];
                                        if (b18 != c15 || b17 == 0 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255) {
                                            int i22 = i13 + 7;
                                            byte b19 = bArr[i22];
                                            if (b19 != c15 || b18 == 0 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b18 == 92 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b18 > 255) {
                                                int i23 = i13 + 8;
                                                if (bArr[i23] != c15 || b19 == 0 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b18 == 92 || b19 == 92 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b18 > 255 || b19 > 255) {
                                                    j12 = 0;
                                                } else {
                                                    this.f7936T = 8;
                                                    this.f7935S = i23;
                                                    i13 = i14;
                                                    j12 = (b19 << 56) + ((b18 & 255) << 48) + ((b17 & 255) << 40) + ((b16 & 255) << 32) + ((b15 & 255) << 24) + ((b14 & 255) << 16) + ((b13 & 255) << 8) + (b12 & 255);
                                                }
                                            } else {
                                                j12 = (b12 & 255) + (b18 << 48) + ((b17 & 255) << 40) + ((b16 & 255) << 32) + ((b15 & 255) << 24) + ((b14 & 255) << 16) + ((b13 & 255) << 8);
                                                this.f7936T = 7;
                                                this.f7935S = i22;
                                                i13 += 8;
                                            }
                                        } else {
                                            j12 = (b17 << 40) + ((b16 & 255) << 32) + ((b15 & 255) << 24) + ((b14 & 255) << 16) + ((b13 & 255) << 8) + (b12 & 255);
                                            this.f7936T = 6;
                                            this.f7935S = i21;
                                            i13 += 7;
                                        }
                                    } else {
                                        j12 = (b16 << 32) + ((b15 & 255) << 24) + ((b14 & 255) << 16) + ((b13 & 255) << 8) + (b12 & 255);
                                        this.f7936T = 5;
                                        this.f7935S = i19;
                                        i13 += 6;
                                    }
                                } else {
                                    j12 = (b15 << 24) + ((b14 & 255) << 16) + ((b13 & 255) << 8) + (b12 & 255);
                                    this.f7936T = 4;
                                    this.f7935S = i18;
                                    i13 += 5;
                                }
                            } else {
                                j12 = (b14 << 16) + ((b13 & 255) << 8) + (b12 & 255);
                                this.f7936T = 3;
                                this.f7935S = i17;
                                i13 += 4;
                                c11 = C34207e.f129636e;
                            }
                            if (z11 && j12 == 0) {
                                i12 = 0;
                                while (true) {
                                    if (i13 < this.f7933Q) {
                                        byte[] bArr2 = this.f7930N;
                                        byte bM10014i0 = bArr2[i13];
                                        if (bM10014i0 != c15) {
                                            if (bM10014i0 == 92) {
                                                this.f7648f = true;
                                                int i24 = i13 + 1;
                                                byte b21 = bArr2[i24];
                                                if (b21 == 117) {
                                                    byte b22 = bArr2[i13 + 2];
                                                    byte b23 = bArr2[i13 + 3];
                                                    byte b24 = bArr2[i13 + 4];
                                                    i13 += 5;
                                                    bM10014i0 = JSONReader.m10014i0(b22, b23, b24, bArr2[i13]);
                                                } else if (b21 != 120) {
                                                    bM10014i0 = JSONReader.m10011c0(b21);
                                                    i13 = i24;
                                                } else {
                                                    byte b25 = bArr2[i13 + 2];
                                                    i13 += 3;
                                                    bM10014i0 = JSONReader.m10012f0(b25, bArr2[i13]);
                                                }
                                            }
                                            if (bM10014i0 <= 255 && i12 < 8 && (i12 != 0 || bM10014i0 != 0)) {
                                                switch (i12) {
                                                    case 0:
                                                        j12 = bM10014i0;
                                                        break;
                                                    case 1:
                                                        j12 = (bM10014i0 << 8) + (j12 & j11);
                                                        break;
                                                    case 2:
                                                        j13 = bM10014i0 << 16;
                                                        j14 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                                        j12 = j13 + (j12 & j14);
                                                        break;
                                                    case 3:
                                                        j13 = bM10014i0 << 24;
                                                        j14 = 16777215;
                                                        j12 = j13 + (j12 & j14);
                                                        break;
                                                    case 4:
                                                        j13 = bM10014i0 << c11;
                                                        j14 = 4294967295L;
                                                        j12 = j13 + (j12 & j14);
                                                        break;
                                                    case 5:
                                                        j13 = bM10014i0 << c14;
                                                        j14 = 1099511627775L;
                                                        j12 = j13 + (j12 & j14);
                                                        break;
                                                    case 6:
                                                        j13 = bM10014i0 << c13;
                                                        j14 = 281474976710655L;
                                                        j12 = j13 + (j12 & j14);
                                                        break;
                                                    case 7:
                                                        j13 = bM10014i0 << c12;
                                                        j14 = 72057594037927935L;
                                                        j12 = j13 + (j12 & j14);
                                                        break;
                                                }
                                                i13++;
                                                i12++;
                                            }
                                        } else if (i12 == 0) {
                                            i13 = this.f7934R;
                                        } else {
                                            this.f7936T = i12;
                                            this.f7935S = i13;
                                            i13++;
                                        }
                                    }
                                }
                                i13 = this.f7934R;
                                j12 = 0;
                            }
                            if (j12 == 0) {
                                j12 = -3750763034362895579L;
                                int i25 = 0;
                                while (true) {
                                    byte[] bArr3 = this.f7930N;
                                    byte b26 = bArr3[i13];
                                    if (b26 == 92) {
                                        this.f7648f = true;
                                        int i26 = i13 + 1;
                                        byte b27 = bArr3[i26];
                                        if (b27 == 117) {
                                            byte b28 = bArr3[i13 + 2];
                                            byte b29 = bArr3[i13 + 3];
                                            byte b31 = bArr3[i13 + 4];
                                            i11 = i13 + 5;
                                            cM10014i0 = JSONReader.m10014i0(b28, b29, b31, bArr3[i11]);
                                        } else if (b27 != 120) {
                                            cM10011c0 = JSONReader.m10011c0(b27);
                                            j12 = (cM10011c0 ^ j12) * 1099511628211L;
                                            i13 = i26 + 1;
                                        } else {
                                            byte b32 = bArr3[i13 + 2];
                                            i11 = i13 + 3;
                                            cM10014i0 = JSONReader.m10012f0(b32, bArr3[i11]);
                                        }
                                        i26 = i11;
                                        cM10011c0 = cM10014i0;
                                        j12 = (cM10011c0 ^ j12) * 1099511628211L;
                                        i13 = i26 + 1;
                                    } else if (b26 == c15) {
                                        this.f7936T = i25;
                                        this.f7935S = i13;
                                        i13++;
                                    } else {
                                        i13++;
                                        j12 = (j12 ^ (b26 & 255)) * 1099511628211L;
                                    }
                                    i25++;
                                }
                            }
                            if (i13 >= this.f7933Q) {
                                b11 = this.f7930N[i13];
                                while (b11 <= 32 && ((1 << b11) & JSONReader.f7637M) != 0) {
                                    i13++;
                                    b11 = this.f7930N[i13];
                                }
                            } else {
                                b11 = 26;
                            }
                            if (b11 == 58) {
                                throw new JSONException(mo10047K0("expect ':', but " + ((int) b11)));
                            }
                            int i27 = i13 + 1;
                            byte b33 = i27 == this.f7933Q ? (byte) 26 : this.f7930N[i27];
                            while (b33 <= 32 && ((1 << b33) & JSONReader.f7637M) != 0) {
                                i27++;
                                b33 = this.f7930N[i27];
                            }
                            this.f7645c = i27 + 1;
                            this.f7646d = (char) b33;
                            return j12;
                        }
                        j12 = (b13 << 8) + (b12 & 255);
                        this.f7936T = 2;
                        this.f7935S = i16;
                        i13 += 3;
                        c11 = C34207e.f129636e;
                        j11 = 255;
                        if (z11) {
                            i12 = 0;
                            while (true) {
                                if (i13 < this.f7933Q) {
                                }
                                i13++;
                                i12++;
                            }
                            i13 = this.f7934R;
                            j12 = 0;
                        }
                        if (j12 == 0) {
                        }
                        if (i13 >= this.f7933Q) {
                        }
                        if (b11 == 58) {
                        }
                    } else {
                        j12 = b12;
                        this.f7936T = 1;
                        this.f7935S = i15;
                        i13 += 2;
                        c11 = C34207e.f129636e;
                    }
                }
                j11 = 255;
                if (z11) {
                }
                if (j12 == 0) {
                }
                if (i13 >= this.f7933Q) {
                }
                if (b11 == 58) {
                }
            } else {
                c11 = C34207e.f129636e;
            }
        } else {
            c11 = C34207e.f129636e;
            c12 = '8';
        }
        c13 = '0';
        c14 = '(';
        j11 = 255;
        j12 = 0;
        if (z11) {
        }
        if (j12 == 0) {
        }
        if (i13 >= this.f7933Q) {
        }
        if (b11 == 58) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    public java.lang.String mo10156u0() {
        /*
            r8 = this;
            int r0 = r8.f7935S
            int r1 = r8.f7934R
            int r2 = r0 - r1
            boolean r3 = r8.f7648f
            if (r3 != 0) goto L1d
            java.lang.String r3 = r8.f8987Y
            if (r3 == 0) goto L13
            java.lang.String r0 = r3.substring(r1, r0)
            return r0
        L13:
            java.lang.String r0 = new java.lang.String
            byte[] r3 = r8.f7930N
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.ISO_8859_1
            r0.<init>(r3, r1, r2, r4)
            return r0
        L1d:
            int r0 = r8.f7936T
            char[] r0 = new char[r0]
            r2 = 0
        L22:
            int r3 = r8.f7935S
            if (r1 >= r3) goto L87
            byte[] r3 = r8.f7930N
            r4 = r3[r1]
            char r4 = (char) r4
            r5 = 92
            if (r4 != r5) goto L7b
            int r4 = r1 + 1
            r5 = r3[r4]
            char r5 = (char) r5
            r6 = 42
            if (r5 == r6) goto L78
            r6 = 43
            if (r5 == r6) goto L78
            r6 = 64
            if (r5 == r6) goto L78
            r6 = 117(0x75, float:1.64E-43)
            if (r5 == r6) goto L63
            r6 = 120(0x78, float:1.68E-43)
            if (r5 == r6) goto L56
            switch(r5) {
                case 45: goto L78;
                case 46: goto L78;
                case 47: goto L78;
                default: goto L4b;
            }
        L4b:
            switch(r5) {
                case 60: goto L78;
                case 61: goto L78;
                case 62: goto L78;
                default: goto L4e;
            }
        L4e:
            char r1 = com.alibaba.fastjson2.JSONReader.m10011c0(r5)
            r7 = r4
            r4 = r1
            r1 = r7
            goto L80
        L56:
            int r4 = r1 + 2
            r4 = r3[r4]
            int r1 = r1 + 3
            r3 = r3[r1]
            char r4 = com.alibaba.fastjson2.JSONReader.m10012f0(r4, r3)
            goto L80
        L63:
            int r4 = r1 + 2
            r4 = r3[r4]
            int r5 = r1 + 3
            r5 = r3[r5]
            int r6 = r1 + 4
            r6 = r3[r6]
            int r1 = r1 + 5
            r3 = r3[r1]
            char r4 = com.alibaba.fastjson2.JSONReader.m10014i0(r4, r5, r6, r3)
            goto L80
        L78:
            r1 = r4
            r4 = r5
            goto L80
        L7b:
            r3 = 34
            if (r4 != r3) goto L80
            goto L87
        L80:
            r0[r2] = r4
            int r1 = r1 + 1
            int r2 = r2 + 1
            goto L22
        L87:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C4290x0.mo10156u0():java.lang.String");
    }

    @Override // com.alibaba.fastjson2.C3899o1
    /* renamed from: y3 */
    public void mo10642y3() {
        byte[] bArr;
        int i11;
        String str;
        byte b11 = this.f7646d;
        int i12 = this.f7645c;
        this.f7649g = false;
        int i13 = 0;
        while (true) {
            bArr = this.f7930N;
            i11 = this.f7645c;
            byte b12 = bArr[i11];
            if (b12 == 92) {
                this.f7649g = true;
                int i14 = i11 + 1;
                this.f7645c = i14;
                byte b13 = bArr[i14];
                if (b13 == 117) {
                    this.f7645c = i11 + 5;
                } else if (b13 == 120) {
                    this.f7645c = i11 + 3;
                }
                this.f7645c++;
            } else if (b12 == b11) {
                break;
            } else {
                this.f7645c = i11 + 1;
            }
            i13++;
        }
        if (this.f7649g) {
            char[] cArr = new char[i13];
            this.f7645c = i12;
            int i15 = 0;
            while (true) {
                byte[] bArr2 = this.f7930N;
                int i16 = this.f7645c;
                char cM10014i0 = (char) bArr2[i16];
                if (cM10014i0 == '\\') {
                    int i17 = i16 + 1;
                    this.f7645c = i17;
                    cM10014i0 = (char) bArr2[i17];
                    if (cM10014i0 != '\"' && cM10014i0 != '\\') {
                        if (cM10014i0 == 'u') {
                            int i18 = i16 + 2;
                            this.f7645c = i18;
                            byte b14 = bArr2[i18];
                            int i19 = i16 + 3;
                            this.f7645c = i19;
                            byte b15 = bArr2[i19];
                            int i21 = i16 + 4;
                            this.f7645c = i21;
                            byte b16 = bArr2[i21];
                            int i22 = i16 + 5;
                            this.f7645c = i22;
                            cM10014i0 = JSONReader.m10014i0(b14, b15, b16, bArr2[i22]);
                        } else if (cM10014i0 != 'x') {
                            cM10014i0 = JSONReader.m10011c0(cM10014i0);
                        } else {
                            int i23 = i16 + 2;
                            this.f7645c = i23;
                            byte b17 = bArr2[i23];
                            int i24 = i16 + 3;
                            this.f7645c = i24;
                            cM10014i0 = JSONReader.m10012f0(b17, bArr2[i24]);
                        }
                    }
                } else if (cM10014i0 == '\"') {
                    break;
                }
                cArr[i15] = cM10014i0;
                this.f7645c++;
                i15++;
            }
            str = new String(cArr);
        } else {
            str = new String(bArr, i12, i11 - i12, StandardCharsets.US_ASCII);
        }
        byte[] bArr3 = this.f7930N;
        int i25 = this.f7645c + 1;
        this.f7645c = i25;
        byte b18 = bArr3[i25];
        while (b18 <= 32 && ((1 << b18) & JSONReader.f7637M) != 0) {
            byte[] bArr4 = this.f7930N;
            int i26 = this.f7645c + 1;
            this.f7645c = i26;
            b18 = bArr4[i26];
        }
        boolean z11 = b18 == 44;
        this.f7647e = z11;
        if (z11) {
            this.f7645c++;
            mo10106g1();
        } else {
            this.f7645c++;
            this.f7646d = (char) b18;
        }
        this.f7660r = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7 A[RETURN] */
    @Override // com.alibaba.fastjson2.C3899o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10171z0() {
        byte b11;
        byte b12;
        long j11;
        long j12;
        int i11 = this.f7934R;
        boolean z11 = C3885l.f7888f;
        byte b13 = InterfaceC3877j.a.f7864w0;
        byte b14 = 117;
        byte b15 = 92;
        if (z11) {
            int i12 = 0;
            long j13 = 0;
            while (i11 < this.f7933Q) {
                byte[] bArr = this.f7930N;
                byte bM10014i0 = bArr[i11];
                if (bM10014i0 == b15) {
                    int i13 = i11 + 1;
                    byte b16 = bArr[i13];
                    if (b16 == 117) {
                        byte b17 = bArr[i11 + 2];
                        byte b18 = bArr[i11 + 3];
                        byte b19 = bArr[i11 + 4];
                        i11 += 5;
                        bM10014i0 = JSONReader.m10014i0(b17, b18, b19, bArr[i11]);
                    } else if (b16 != b13) {
                        bM10014i0 = JSONReader.m10011c0(b16);
                        i11 = i13;
                    } else {
                        byte b21 = bArr[i11 + 2];
                        i11 += 3;
                        bM10014i0 = JSONReader.m10012f0(b21, bArr[i11]);
                    }
                } else {
                    if (bM10014i0 == 34) {
                    }
                    if (j13 != 0) {
                        return j13;
                    }
                }
                if (bM10014i0 > 255 || bM10014i0 < 0 || i12 >= 8 || (i12 == 0 && bM10014i0 == 0)) {
                    i11 = this.f7934R;
                    j13 = 0;
                    if (j13 != 0) {
                    }
                } else {
                    if ((bM10014i0 != 95 && bM10014i0 != 45) || (b12 = this.f7930N[i11 + 1]) == 34 || b12 == 39 || b12 == bM10014i0) {
                        if (bM10014i0 >= 65 && bM10014i0 <= 90) {
                            bM10014i0 = (char) (bM10014i0 + ISO7816.INS_VERIFY_20);
                        }
                        switch (i12) {
                            case 0:
                                j13 = bM10014i0;
                                break;
                            case 1:
                                j11 = bM10014i0 << 8;
                                j12 = 255;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 2:
                                j11 = bM10014i0 << 16;
                                j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 3:
                                j11 = bM10014i0 << 24;
                                j12 = 16777215;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 4:
                                j11 = bM10014i0 << 32;
                                j12 = 4294967295L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 5:
                                j11 = bM10014i0 << 40;
                                j12 = 1099511627775L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 6:
                                j11 = bM10014i0 << 48;
                                j12 = 281474976710655L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 7:
                                j11 = bM10014i0 << 56;
                                j12 = 72057594037927935L;
                                j13 = (j13 & j12) + j11;
                                break;
                        }
                        i12++;
                    }
                    i11++;
                    b13 = InterfaceC3877j.a.f7864w0;
                    b15 = 92;
                }
            }
            if (j13 != 0) {
            }
        }
        long j14 = -3750763034362895579L;
        while (i11 < this.f7933Q) {
            byte[] bArr2 = this.f7930N;
            byte bM10014i02 = bArr2[i11];
            if (bM10014i02 == 92) {
                int i14 = i11 + 1;
                byte b22 = bArr2[i14];
                if (b22 == b14) {
                    byte b23 = bArr2[i11 + 2];
                    byte b24 = bArr2[i11 + 3];
                    byte b25 = bArr2[i11 + 4];
                    i11 += 5;
                    bM10014i02 = JSONReader.m10014i0(b23, b24, b25, bArr2[i11]);
                } else if (b22 != 120) {
                    bM10014i02 = JSONReader.m10011c0(b22);
                    i11 = i14;
                } else {
                    byte b26 = bArr2[i11 + 2];
                    i11 += 3;
                    bM10014i02 = JSONReader.m10012f0(b26, bArr2[i11]);
                }
            } else if (bM10014i02 == 34) {
                return j14;
            }
            i11++;
            if ((bM10014i02 != 95 && bM10014i02 != 45) || (b11 = this.f7930N[i11]) == 34 || b11 == 39 || b11 == bM10014i02) {
                if (bM10014i02 >= 65 && bM10014i02 <= 90) {
                    bM10014i02 = (char) (bM10014i02 + ISO7816.INS_VERIFY_20);
                }
                j14 = 1099511628211L * ((bM10014i02 < 0 ? bM10014i02 & 255 : bM10014i02) ^ j14);
            }
            b14 = 117;
        }
        return j14;
    }

    public C4290x0(JSONReader.C3837b c3837b, String str, byte[] bArr, int i11, int i12) {
        super(c3837b, bArr, i11, i12);
        this.f8987Y = str;
        this.f7937U = true;
    }
}
