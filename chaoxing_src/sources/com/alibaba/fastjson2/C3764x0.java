package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import java.nio.charset.StandardCharsets;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3764x0 extends C3373o1 {

    /* renamed from: Y */
    public final String f7260Y;

    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo6819e3() {
        boolean z9;
        boolean z10;
        String str;
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            if (c10 != '+' && c10 != '-') {
                if (c10 == '[') {
                    return m6883w3(mo6805a2());
                }
                if (c10 != 'f') {
                    if (c10 == 'n') {
                        mo6787U2();
                        return null;
                    }
                    if (c10 != 't') {
                        if (c10 == '{') {
                            return m6886x3(mo6802Z2());
                        }
                        switch (c10) {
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
                                throw new JSONException("TODO : " + this.f5919d);
                        }
                    }
                }
                boolean zMo6835j2 = mo6835j2();
                this.f5924i = zMo6835j2;
                return zMo6835j2 ? C7227a.f22670j : C7227a.f22671k;
            }
            mo6799Y2();
            return m6744A0().toString();
        }
        byte b2 = (byte) c10;
        int i9 = this.f5918c;
        int i10 = ((this.f6206Q - i9) & (-4)) + i9;
        int i11 = i9;
        int i12 = 0;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        while (i11 < i10) {
            byte[] bArr = this.f6203N;
            byte b14 = bArr[i11];
            byte b15 = bArr[i11 + 1];
            byte b16 = bArr[i11 + 2];
            byte b17 = bArr[i11 + 3];
            if (b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92) {
                b13 = b17;
                b10 = b14;
                b11 = b15;
                b12 = b16;
                break;
            }
            if (b14 == b2 || b15 == b2 || b16 == b2 || b17 == b2) {
                b13 = b17;
                b10 = b14;
                b11 = b15;
                b12 = b16;
                z9 = true;
                break;
            }
            i11 += 4;
            i12 += 4;
            b13 = b17;
            b10 = b14;
            b11 = b15;
            b12 = b16;
        }
        z9 = false;
        if (!z9) {
            z10 = false;
            while (i11 < this.f6206Q) {
                byte[] bArr2 = this.f6203N;
                byte b18 = bArr2[i11];
                if (b18 == 92) {
                    int i13 = i11 + 1;
                    byte b19 = bArr2[i13];
                    if (b19 == 117) {
                        i13 = i11 + 5;
                    } else if (b19 == 120) {
                        i13 = i11 + 3;
                    }
                    i11 = i13 + 1;
                    z10 = true;
                } else if (b18 != b2) {
                    i11++;
                }
                i12++;
            }
            throw new JSONException("invalid escape character EOI");
        }
        if (b10 != b2) {
            if (b11 == b2) {
                i11++;
                i12++;
            } else if (b12 == b2) {
                i11 += 2;
                i12 += 2;
            } else if (b13 == b2) {
                i11 += 3;
                i12 += 3;
            }
        }
        z10 = false;
        if (z10) {
            char[] cArr = new char[i12];
            int i14 = 0;
            while (true) {
                byte[] bArr3 = this.f6203N;
                char cM6732i0 = (char) bArr3[i9];
                if (cM6732i0 == '\\') {
                    int i15 = i9 + 1;
                    char c11 = (char) bArr3[i15];
                    if (c11 == '\"' || c11 == '\\') {
                        i9 = i15;
                        cM6732i0 = c11;
                    } else if (c11 == 'u') {
                        char c12 = (char) bArr3[i9 + 2];
                        char c13 = (char) bArr3[i9 + 3];
                        char c14 = (char) bArr3[i9 + 4];
                        i9 += 5;
                        cM6732i0 = JSONReader.m6732i0(c12, c13, c14, (char) bArr3[i9]);
                    } else if (c11 != 'x') {
                        cM6732i0 = JSONReader.m6729c0(c11);
                        i9 = i15;
                    } else {
                        char c15 = (char) bArr3[i9 + 2];
                        i9 += 3;
                        cM6732i0 = JSONReader.m6730f0(c15, (char) bArr3[i9]);
                    }
                } else if (cM6732i0 == b2) {
                    break;
                }
                cArr[i14] = cM6732i0;
                i9++;
                i14++;
            }
            str = new String(cArr);
            i11 = i9;
        } else {
            String str2 = this.f7260Y;
            if (str2 != null) {
                str = str2.substring(this.f5918c, i11);
            } else {
                byte[] bArr4 = this.f6203N;
                int i16 = this.f5918c;
                str = new String(bArr4, i16, i11 - i16, StandardCharsets.US_ASCII);
            }
        }
        if ((this.f5916a.f5949m & JSONReader.Feature.TrimString.mask) != 0) {
            str = str.trim();
        }
        int i17 = i11 + 1;
        int i18 = this.f6206Q;
        if (i17 == i18) {
            this.f5918c = i18;
            this.f5919d = (char) 26;
            this.f5920e = false;
            return str;
        }
        byte b20 = this.f6203N[i17];
        while (b20 <= 32 && ((1 << b20) & JSONReader.f5910M) != 0) {
            i17++;
            b20 = this.f6203N[i17];
        }
        boolean z11 = b20 == 44;
        this.f5920e = z11;
        if (!z11) {
            this.f5918c = i17 + 1;
            this.f5919d = (char) b20;
            return str;
        }
        int i19 = i17 + 1;
        this.f5918c = i19;
        if (i19 >= this.f6206Q) {
            this.f5919d = (char) 26;
            return str;
        }
        byte[] bArr5 = this.f6203N;
        this.f5918c = i17 + 2;
        this.f5919d = (char) bArr5[i19];
        while (true) {
            char c16 = this.f5919d;
            if (c16 > ' ' || ((1 << c16) & JSONReader.f5910M) == 0) {
                break;
            }
            int i20 = this.f5918c;
            if (i20 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr6 = this.f6203N;
                this.f5918c = i20 + 1;
                this.f5919d = (char) bArr6[i20];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public void mo6824g1() {
        int i9 = this.f5918c;
        if (i9 >= this.f6206Q) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = (char) (this.f6203N[i9] & 255);
        while (true) {
            char c10 = this.f5919d;
            if (c10 != 0 && (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0)) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6206Q) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = (char) (this.f6203N[i10] & 255);
        }
        this.f5918c++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r1 != ',') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        r14.f5920e = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r2 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        r1 = r14.f5918c + 1;
        r14.f5918c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
    
        if (r1 < r14.f6206Q) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        r14.f5919d = (char) r14.f6203N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if (r14.f5918c < r14.f6206Q) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        if (r1 > ' ') goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0083, code lost:
    
        r1 = r14.f5918c + 1;
        r14.f5918c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008a, code lost:
    
        if (r1 < r14.f6206Q) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        r14.f5919d = (char) r14.f6203N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0097, code lost:
    
        r14.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009c, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6828h1() {
        int i9;
        int i10;
        byte b2 = this.f5919d;
        boolean z9 = false;
        if ((b2 == 34 || b2 == 39) && (i9 = this.f5918c) < (i10 = this.f6206Q)) {
            byte[] bArr = this.f6203N;
            if (bArr[i9] == b2) {
                int i11 = i9 + 1;
                this.f5918c = i11;
                this.f5919d = i11 == i10 ? (char) 26 : (char) bArr[i11];
                while (true) {
                    char c10 = this.f5919d;
                    if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i12 = this.f5918c + 1;
                    this.f5918c = i12;
                    if (i12 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                        return true;
                    }
                    this.f5919d = (char) this.f6203N[i12];
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r16 = 0;
     */
    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: i3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6833i3() {
        long j9;
        long j10;
        int i9;
        char cM6732i0;
        long j11;
        long j12;
        byte b2 = this.f5919d;
        if (b2 != 34 && b2 != 39) {
            return -1L;
        }
        this.f5921f = false;
        int i10 = this.f5918c;
        this.f6207R = i10;
        boolean z9 = C3359l.f6161f;
        byte b10 = InterfaceC3351j.a.f6137w0;
        if (z9) {
            int i11 = 0;
            j10 = 0;
            while (true) {
                if (i10 < this.f6206Q) {
                    byte[] bArr = this.f6203N;
                    byte bM6732i0 = bArr[i10];
                    if (bM6732i0 != b2) {
                        if (bM6732i0 == 92) {
                            this.f5921f = true;
                            int i12 = i10 + 1;
                            j9 = 0;
                            byte b11 = bArr[i12];
                            if (b11 == 117) {
                                byte b12 = bArr[i10 + 2];
                                byte b13 = bArr[i10 + 3];
                                byte b14 = bArr[i10 + 4];
                                i10 += 5;
                                bM6732i0 = JSONReader.m6732i0(b12, b13, b14, bArr[i10]);
                            } else if (b11 != 120) {
                                i10 = i12;
                                bM6732i0 = JSONReader.m6729c0(b11);
                            } else {
                                byte b15 = bArr[i10 + 2];
                                i10 += 3;
                                bM6732i0 = JSONReader.m6730f0(b15, bArr[i10]);
                            }
                        } else {
                            j9 = 0;
                        }
                        if (bM6732i0 <= 255 && i11 < 8 && (i11 != 0 || bM6732i0 != 0)) {
                            switch (i11) {
                                case 0:
                                    j10 = bM6732i0;
                                    continue;
                                    i10++;
                                    i11++;
                                case 1:
                                    j11 = bM6732i0 << 8;
                                    j12 = 255;
                                    break;
                                case 2:
                                    j11 = bM6732i0 << InterfaceC3351j.a.f6093a0;
                                    j12 = 65535;
                                    break;
                                case 3:
                                    j11 = bM6732i0 << 24;
                                    j12 = 16777215;
                                    break;
                                case 4:
                                    j11 = bM6732i0 << 32;
                                    j12 = 4294967295L;
                                    break;
                                case 5:
                                    j11 = bM6732i0 << 40;
                                    j12 = 1099511627775L;
                                    break;
                                case 6:
                                    j11 = bM6732i0 << 48;
                                    j12 = 281474976710655L;
                                    break;
                                case 7:
                                    j11 = bM6732i0 << 56;
                                    j12 = 72057594037927935L;
                                    break;
                                default:
                                    i10++;
                                    i11++;
                            }
                            j10 = (j10 & j12) + j11;
                            i10++;
                            i11++;
                        }
                    } else if (i11 == 0) {
                        i10 = this.f6207R;
                        j10 = 0;
                    } else {
                        this.f6209T = i11;
                        this.f6208S = i10;
                        i10++;
                    }
                }
            }
            i10 = this.f6207R;
        } else {
            j9 = 0;
        }
        j10 = j9;
        if (j10 == j9) {
            j10 = -3750763034362895579L;
            int i13 = 0;
            while (true) {
                byte[] bArr2 = this.f6203N;
                byte b16 = bArr2[i10];
                if (b16 == 92) {
                    this.f5921f = true;
                    int i14 = i10 + 1;
                    byte b17 = bArr2[i14];
                    if (b17 == 117) {
                        byte b18 = bArr2[i10 + 2];
                        byte b19 = bArr2[i10 + 3];
                        byte b20 = bArr2[i10 + 4];
                        i9 = i10 + 5;
                        cM6732i0 = JSONReader.m6732i0(b18, b19, b20, bArr2[i9]);
                    } else if (b17 != b10) {
                        cM6732i0 = JSONReader.m6729c0(b17);
                        j10 = (cM6732i0 ^ j10) * 1099511628211L;
                        i10 = i14 + 1;
                    } else {
                        byte b21 = bArr2[i10 + 2];
                        i9 = i10 + 3;
                        cM6732i0 = JSONReader.m6730f0(b21, bArr2[i9]);
                    }
                    i14 = i9;
                    j10 = (cM6732i0 ^ j10) * 1099511628211L;
                    i10 = i14 + 1;
                } else if (b16 == 34) {
                    this.f6209T = i13;
                    this.f6208S = i10;
                    this.f5933r = null;
                    i10++;
                } else {
                    i10++;
                    j10 = ((b16 < 0 ? b16 & 255 : b16) ^ j10) * 1099511628211L;
                }
                i13++;
                b10 = InterfaceC3351j.a.f6137w0;
            }
        }
        byte b22 = i10 == this.f6206Q ? (byte) 26 : this.f6203N[i10];
        while (b22 <= 32 && ((1 << b22) & JSONReader.f5910M) != j9) {
            i10++;
            b22 = this.f6203N[i10];
        }
        boolean z10 = b22 == 44;
        this.f5920e = z10;
        if (z10) {
            i10++;
            byte b23 = i10 != this.f6206Q ? this.f6203N[i10] : (byte) 26;
            while (b23 <= 32 && ((1 << b23) & JSONReader.f5910M) != j9) {
                i10++;
                b23 = this.f6203N[i10];
            }
            b22 = b23;
        }
        this.f5918c = i10 + 1;
        this.f5919d = (char) b22;
        return j10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        r13.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: k1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6837k1(char c10) {
        char c11;
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i9 = this.f5918c;
            if (i9 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr = this.f6203N;
                this.f5918c = i9 + 1;
                this.f5919d = (char) bArr[i9];
            }
        }
        if (c11 == c10) {
            this.f5920e = c10 == ',';
            int i10 = this.f5918c;
            if (i10 < this.f6206Q) {
                this.f5919d = (char) (this.f6203N[i10] & 255);
                while (true) {
                    char c12 = this.f5919d;
                    if (c12 != 0 && (c12 > ' ' || ((1 << c12) & JSONReader.f5910M) == 0)) {
                        break;
                    }
                    int i11 = this.f5918c + 1;
                    this.f5918c = i11;
                    if (i11 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                        return true;
                    }
                    this.f5919d = (char) (this.f6203N[i11] & 255);
                }
            } else {
                this.f5919d = (char) 26;
                return true;
            }
        } else {
            return false;
        }
    }

    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    public String mo6850n2() {
        long j9;
        long j10;
        int i9;
        byte b2;
        long j11;
        byte b10;
        long j12;
        long j13;
        long j14;
        long j15;
        byte b11;
        byte b12 = this.f5919d;
        if (b12 != 34 && b12 != 39) {
            return null;
        }
        this.f5921f = false;
        int i10 = this.f5918c;
        this.f6207R = i10;
        int i11 = 0;
        while (true) {
            if (i10 >= this.f6206Q) {
                break;
            }
            byte[] bArr = this.f6203N;
            byte b13 = bArr[i10];
            if (b13 == 92) {
                this.f5921f = true;
                int i12 = i10 + 1;
                byte b14 = bArr[i12];
                if (b14 == 117) {
                    i12 = i10 + 5;
                } else if (b14 == 120) {
                    i12 = i10 + 3;
                }
                i10 = i12 + 1;
            } else if (b13 == b12) {
                this.f6209T = i11;
                this.f6208S = i10;
                int i13 = i10 + 1;
                byte b15 = bArr[i13];
                while (b15 <= 32 && ((1 << b15) & JSONReader.f5910M) != 0) {
                    i13++;
                    b15 = this.f6203N[i13];
                }
                if (b15 != 58) {
                    throw new JSONException("syntax error : " + i13);
                }
                i10 = i13 + 1;
                if (i10 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                    throw new JSONException("syntax error : " + i10);
                }
                byte b16 = this.f6203N[i10];
                while (b16 <= 32 && ((1 << b16) & JSONReader.f5910M) != 0) {
                    i10++;
                    b16 = this.f6203N[i10];
                }
                this.f5918c = i10 + 1;
                this.f5919d = (char) b16;
            } else {
                i10++;
            }
            i11++;
        }
        int i14 = this.f6208S;
        int i15 = this.f6207R;
        if (i14 < i15) {
            throw new JSONException("syntax error : " + i10);
        }
        if (!this.f5921f) {
            int i16 = i14 - i15;
            switch (i16) {
                case 1:
                    j9 = -1;
                    j10 = this.f6203N[i15];
                    j12 = j10;
                    j13 = j9;
                    break;
                case 2:
                    j9 = -1;
                    byte[] bArr2 = this.f6203N;
                    i9 = bArr2[i15 + 1] << 8;
                    b2 = bArr2[i15];
                    j10 = i9 + (b2 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 3:
                    j9 = -1;
                    byte[] bArr3 = this.f6203N;
                    i9 = (bArr3[i15 + 2] << InterfaceC3351j.a.f6093a0) + ((bArr3[i15 + 1] & 255) << 8);
                    b2 = bArr3[i15];
                    j10 = i9 + (b2 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 4:
                    j9 = -1;
                    byte[] bArr4 = this.f6203N;
                    i9 = (bArr4[i15 + 3] << 24) + ((bArr4[i15 + 2] & 255) << 16) + ((bArr4[i15 + 1] & 255) << 8);
                    b2 = bArr4[i15];
                    j10 = i9 + (b2 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 5:
                    j9 = -1;
                    j11 = (r2[i15 + 4] << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8);
                    b10 = this.f6203N[i15];
                    j10 = j11 + (b10 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 6:
                    j9 = -1;
                    j11 = (r2[i15 + 5] << 40) + ((r2[i15 + 4] & 255) << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8);
                    b10 = this.f6203N[i15];
                    j10 = j11 + (b10 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 7:
                    j9 = -1;
                    j11 = (r2[i15 + 6] << 48) + ((r2[i15 + 5] & 255) << 40) + ((r2[i15 + 4] & 255) << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8);
                    b10 = this.f6203N[i15];
                    j10 = j11 + (b10 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 8:
                    j9 = -1;
                    j11 = (r2[i15 + 7] << 56) + ((r2[i15 + 6] & 255) << 48) + ((r2[i15 + 5] & 255) << 40) + ((r2[i15 + 4] & 255) << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8);
                    b10 = this.f6203N[i15];
                    j10 = j11 + (b10 & 255);
                    j12 = j10;
                    j13 = j9;
                    break;
                case 9:
                    j9 = -1;
                    byte[] bArr5 = this.f6203N;
                    j14 = bArr5[i15];
                    j15 = (bArr5[i15 + 8] << 56) + ((bArr5[i15 + 7] & 255) << 48) + ((bArr5[i15 + 6] & 255) << 40) + ((bArr5[i15 + 5] & 255) << 32) + ((bArr5[i15 + 4] & 255) << 24) + ((bArr5[i15 + 3] & 255) << 16) + ((bArr5[i15 + 2] & 255) << 8);
                    b11 = bArr5[i15 + 1];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 10:
                    j9 = -1;
                    byte[] bArr6 = this.f6203N;
                    j14 = (bArr6[i15 + 1] << 8) + bArr6[i15];
                    j15 = (bArr6[i15 + 9] << 56) + ((bArr6[i15 + 8] & 255) << 48) + ((bArr6[i15 + 7] & 255) << 40) + ((bArr6[i15 + 6] & 255) << 32) + ((bArr6[i15 + 5] & 255) << 24) + ((bArr6[i15 + 4] & 255) << 16) + ((bArr6[i15 + 3] & 255) << 8);
                    b11 = bArr6[i15 + 2];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 11:
                    j9 = -1;
                    byte[] bArr7 = this.f6203N;
                    j14 = (bArr7[i15 + 2] << InterfaceC3351j.a.f6093a0) + (bArr7[i15 + 1] << 8) + bArr7[i15];
                    j15 = (bArr7[i15 + 10] << 56) + ((bArr7[i15 + 9] & 255) << 48) + ((bArr7[i15 + 8] & 255) << 40) + ((bArr7[i15 + 7] & 255) << 32) + ((bArr7[i15 + 6] & 255) << 24) + ((bArr7[i15 + 5] & 255) << 16) + ((bArr7[i15 + 4] & 255) << 8);
                    b11 = bArr7[i15 + 3];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 12:
                    j9 = -1;
                    byte[] bArr8 = this.f6203N;
                    j14 = (bArr8[i15 + 3] << 24) + (bArr8[i15 + 2] << InterfaceC3351j.a.f6093a0) + (bArr8[i15 + 1] << 8) + bArr8[i15];
                    j15 = (bArr8[i15 + 11] << 56) + ((bArr8[i15 + 10] & 255) << 48) + ((bArr8[i15 + 9] & 255) << 40) + ((bArr8[i15 + 8] & 255) << 32) + ((bArr8[i15 + 7] & 255) << 24) + ((bArr8[i15 + 6] & 255) << 16) + ((bArr8[i15 + 5] & 255) << 8);
                    b11 = bArr8[i15 + 4];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 13:
                    j9 = -1;
                    j14 = (r2[i15 + 4] << 32) + (r2[i15 + 3] << 24) + (r2[i15 + 2] << 16) + (r2[i15 + 1] << 8) + r2[i15];
                    j15 = (r2[i15 + 12] << 56) + ((r2[i15 + 11] & 255) << 48) + ((r2[i15 + 10] & 255) << 40) + ((r2[i15 + 9] & 255) << 32) + ((r2[i15 + 8] & 255) << 24) + ((r2[i15 + 7] & 255) << 16) + ((r2[i15 + 6] & 255) << 8);
                    b11 = this.f6203N[i15 + 5];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 14:
                    j9 = -1;
                    j14 = (r2[i15 + 5] << 40) + ((r2[i15 + 4] & 255) << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8) + (r2[i15] & 255);
                    j15 = (r2[i15 + 13] << 56) + ((r2[i15 + 12] & 255) << 48) + ((r2[i15 + 11] & 255) << 40) + ((r2[i15 + 10] & 255) << 32) + ((r2[i15 + 9] & 255) << 24) + ((r2[i15 + 8] & 255) << 16) + ((r2[i15 + 7] & 255) << 8);
                    b11 = this.f6203N[i15 + 6];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 15:
                    j9 = -1;
                    j14 = (r2[i15 + 6] << 48) + ((r2[i15 + 5] & 255) << 40) + ((r2[i15 + 4] & 255) << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8) + (r2[i15] & 255);
                    j15 = (r2[i15 + 14] << 56) + ((r2[i15 + 13] & 255) << 48) + ((r2[i15 + 12] & 255) << 40) + ((r2[i15 + 11] & 255) << 32) + ((r2[i15 + 10] & 255) << 24) + ((r2[i15 + 9] & 255) << 16) + ((r2[i15 + 8] & 255) << 8);
                    b11 = this.f6203N[i15 + 7];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                case 16:
                    j9 = -1;
                    j14 = (r2[i15 + 7] << 56) + ((r2[i15 + 6] & 255) << 48) + ((r2[i15 + 5] & 255) << 40) + ((r2[i15 + 4] & 255) << 32) + ((r2[i15 + 3] & 255) << 24) + ((r2[i15 + 2] & 255) << 16) + ((r2[i15 + 1] & 255) << 8) + (r2[i15] & 255);
                    j15 = (r2[i15 + 15] << 56) + ((r2[i15 + 14] & 255) << 48) + ((r2[i15 + 13] & 255) << 40) + ((r2[i15 + 12] & 255) << 32) + ((r2[i15 + 11] & 255) << 24) + ((r2[i15 + 10] & 255) << 16) + ((r2[i15 + 9] & 255) << 8);
                    b11 = this.f6203N[i15 + 8];
                    j12 = j14;
                    j13 = j15 + (b11 & 255);
                    break;
                default:
                    j12 = -1;
                    j13 = -1;
                    j9 = -1;
                    break;
            }
            if (j12 != j9) {
                if (j13 != j9) {
                    int length = ((int) j13) & (r3.length - 1);
                    C3359l.b bVar = C3359l.f6168m[length];
                    if (bVar == null) {
                        char[] cArr = new char[i16];
                        for (int i17 = 0; i17 < i16; i17++) {
                            cArr[i17] = (char) (this.f6203N[this.f6207R + i17] & 255);
                        }
                        String str = new String(cArr);
                        C3359l.f6168m[length] = new C3359l.b(str, j12, j13);
                        return str;
                    }
                    if (bVar.f6183b == j12 && bVar.f6184c == j13) {
                        return bVar.f6182a;
                    }
                } else {
                    int length2 = ((int) j12) & (r3.length - 1);
                    C3359l.c cVar = C3359l.f6167l[length2];
                    if (cVar == null) {
                        char[] cArr2 = new char[i16];
                        for (int i18 = 0; i18 < i16; i18++) {
                            cArr2[i18] = (char) (this.f6203N[this.f6207R + i18] & 255);
                        }
                        String str2 = new String(cArr2);
                        C3359l.f6167l[length2] = new C3359l.c(str2, j12);
                        return str2;
                    }
                    if (cVar.f6186b == j12) {
                        return cVar.f6185a;
                    }
                }
            }
        }
        return mo6874u0();
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0379 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6854o2() {
        char c10;
        char c11;
        char c12;
        char c13;
        long j9;
        long j10;
        byte b2;
        int i9;
        char cM6732i0;
        char cM6729c0;
        int i10;
        long j11;
        long j12;
        String str;
        String strMo6874u0;
        char c14 = this.f5919d;
        if (c14 != '\"' && c14 != '\'') {
            if ((this.f5916a.f5949m & JSONReader.Feature.AllowUnQuotedFieldNames.mask) != 0 && JSONReader.m6724P0(c14)) {
                return mo6858p2();
            }
            if (this.f5919d == '}' || mo6788V0()) {
                return -1L;
            }
            if (this.f5919d != '[' || this.f6207R <= 0 || (strMo6874u0 = mo6874u0()) == null) {
                str = "illegal fieldName input" + this.f5919d;
            } else {
                str = "illegal fieldName input " + this.f5919d + ", previous fieldName " + strMo6874u0;
            }
            throw new JSONException(mo6765K0(str));
        }
        this.f5933r = null;
        this.f5921f = false;
        int i11 = this.f5918c;
        this.f6207R = i11;
        boolean z9 = C3359l.f6161f;
        if (z9) {
            int i12 = i11 + 9;
            c11 = '8';
            if (i12 < this.f6206Q) {
                byte[] bArr = this.f6203N;
                c12 = '0';
                byte b10 = bArr[i11];
                if (b10 == c14) {
                    j10 = 0;
                    c10 = ' ';
                    c13 = '(';
                } else {
                    c13 = '(';
                    int i13 = i11 + 1;
                    byte b11 = bArr[i13];
                    if (b11 != c14 || b10 == 0 || b10 == 92 || b10 > 255) {
                        int i14 = i11 + 2;
                        byte b12 = bArr[i14];
                        if (b12 != c14 || b11 == 0 || b10 == 92 || b11 == 92 || b10 > 255 || b11 > 255) {
                            int i15 = i11 + 3;
                            j9 = 255;
                            byte b13 = bArr[i15];
                            if (b13 != c14 || b12 == 0 || b10 == 92 || b11 == 92 || b12 == 92 || b10 > 255 || b11 > 255 || b12 > 255) {
                                int i16 = i11 + 4;
                                c10 = ' ';
                                byte b14 = bArr[i16];
                                if (b14 != c14 || b13 == 0 || b10 == 92 || b11 == 92 || b12 == 92 || b13 == 92 || b10 > 255 || b11 > 255 || b12 > 255 || b13 > 255) {
                                    int i17 = i11 + 5;
                                    byte b15 = bArr[i17];
                                    if (b15 != c14 || b14 == 0 || b10 == 92 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b10 > 255 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255) {
                                        int i18 = i11 + 6;
                                        byte b16 = bArr[i18];
                                        if (b16 != c14 || b15 == 0 || b10 == 92 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b10 > 255 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255) {
                                            int i19 = i11 + 7;
                                            byte b17 = bArr[i19];
                                            if (b17 != c14 || b16 == 0 || b10 == 92 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b10 > 255 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255) {
                                                int i20 = i11 + 8;
                                                if (bArr[i20] != c14 || b17 == 0 || b10 == 92 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b10 > 255 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255) {
                                                    j10 = 0;
                                                } else {
                                                    this.f6209T = 8;
                                                    this.f6208S = i20;
                                                    i11 = i12;
                                                    j10 = (b17 << 56) + ((b16 & 255) << 48) + ((b15 & 255) << 40) + ((b14 & 255) << 32) + ((b13 & 255) << 24) + ((b12 & 255) << 16) + ((b11 & 255) << 8) + (b10 & 255);
                                                }
                                            } else {
                                                j10 = (b10 & 255) + (b16 << 48) + ((b15 & 255) << 40) + ((b14 & 255) << 32) + ((b13 & 255) << 24) + ((b12 & 255) << 16) + ((b11 & 255) << 8);
                                                this.f6209T = 7;
                                                this.f6208S = i19;
                                                i11 += 8;
                                            }
                                        } else {
                                            j10 = (b15 << 40) + ((b14 & 255) << 32) + ((b13 & 255) << 24) + ((b12 & 255) << 16) + ((b11 & 255) << 8) + (b10 & 255);
                                            this.f6209T = 6;
                                            this.f6208S = i18;
                                            i11 += 7;
                                        }
                                    } else {
                                        j10 = (b14 << 32) + ((b13 & 255) << 24) + ((b12 & 255) << 16) + ((b11 & 255) << 8) + (b10 & 255);
                                        this.f6209T = 5;
                                        this.f6208S = i17;
                                        i11 += 6;
                                    }
                                } else {
                                    j10 = (b13 << 24) + ((b12 & 255) << 16) + ((b11 & 255) << 8) + (b10 & 255);
                                    this.f6209T = 4;
                                    this.f6208S = i16;
                                    i11 += 5;
                                }
                            } else {
                                j10 = (b12 << InterfaceC3351j.a.f6093a0) + ((b11 & 255) << 8) + (b10 & 255);
                                this.f6209T = 3;
                                this.f6208S = i15;
                                i11 += 4;
                                c10 = ' ';
                            }
                            if (z9 && j10 == 0) {
                                i10 = 0;
                                while (true) {
                                    if (i11 < this.f6206Q) {
                                        byte[] bArr2 = this.f6203N;
                                        byte bM6732i0 = bArr2[i11];
                                        if (bM6732i0 != c14) {
                                            if (bM6732i0 == 92) {
                                                this.f5921f = true;
                                                int i21 = i11 + 1;
                                                byte b18 = bArr2[i21];
                                                if (b18 == 117) {
                                                    byte b19 = bArr2[i11 + 2];
                                                    byte b20 = bArr2[i11 + 3];
                                                    byte b21 = bArr2[i11 + 4];
                                                    i11 += 5;
                                                    bM6732i0 = JSONReader.m6732i0(b19, b20, b21, bArr2[i11]);
                                                } else if (b18 != 120) {
                                                    bM6732i0 = JSONReader.m6729c0(b18);
                                                    i11 = i21;
                                                } else {
                                                    byte b22 = bArr2[i11 + 2];
                                                    i11 += 3;
                                                    bM6732i0 = JSONReader.m6730f0(b22, bArr2[i11]);
                                                }
                                            }
                                            if (bM6732i0 <= 255 && i10 < 8 && (i10 != 0 || bM6732i0 != 0)) {
                                                switch (i10) {
                                                    case 0:
                                                        j10 = bM6732i0;
                                                        break;
                                                    case 1:
                                                        j10 = (bM6732i0 << 8) + (j10 & j9);
                                                        break;
                                                    case 2:
                                                        j11 = bM6732i0 << InterfaceC3351j.a.f6093a0;
                                                        j12 = 65535;
                                                        j10 = j11 + (j10 & j12);
                                                        break;
                                                    case 3:
                                                        j11 = bM6732i0 << 24;
                                                        j12 = 16777215;
                                                        j10 = j11 + (j10 & j12);
                                                        break;
                                                    case 4:
                                                        j11 = bM6732i0 << c10;
                                                        j12 = 4294967295L;
                                                        j10 = j11 + (j10 & j12);
                                                        break;
                                                    case 5:
                                                        j11 = bM6732i0 << c13;
                                                        j12 = 1099511627775L;
                                                        j10 = j11 + (j10 & j12);
                                                        break;
                                                    case 6:
                                                        j11 = bM6732i0 << c12;
                                                        j12 = 281474976710655L;
                                                        j10 = j11 + (j10 & j12);
                                                        break;
                                                    case 7:
                                                        j11 = bM6732i0 << c11;
                                                        j12 = 72057594037927935L;
                                                        j10 = j11 + (j10 & j12);
                                                        break;
                                                }
                                                i11++;
                                                i10++;
                                            }
                                        } else if (i10 == 0) {
                                            i11 = this.f6207R;
                                        } else {
                                            this.f6209T = i10;
                                            this.f6208S = i11;
                                            i11++;
                                        }
                                    }
                                }
                                i11 = this.f6207R;
                                j10 = 0;
                            }
                            if (j10 == 0) {
                                j10 = -3750763034362895579L;
                                int i22 = 0;
                                while (true) {
                                    byte[] bArr3 = this.f6203N;
                                    byte b23 = bArr3[i11];
                                    if (b23 == 92) {
                                        this.f5921f = true;
                                        int i23 = i11 + 1;
                                        byte b24 = bArr3[i23];
                                        if (b24 == 117) {
                                            byte b25 = bArr3[i11 + 2];
                                            byte b26 = bArr3[i11 + 3];
                                            byte b27 = bArr3[i11 + 4];
                                            i9 = i11 + 5;
                                            cM6732i0 = JSONReader.m6732i0(b25, b26, b27, bArr3[i9]);
                                        } else if (b24 != 120) {
                                            cM6729c0 = JSONReader.m6729c0(b24);
                                            j10 = (cM6729c0 ^ j10) * 1099511628211L;
                                            i11 = i23 + 1;
                                        } else {
                                            byte b28 = bArr3[i11 + 2];
                                            i9 = i11 + 3;
                                            cM6732i0 = JSONReader.m6730f0(b28, bArr3[i9]);
                                        }
                                        i23 = i9;
                                        cM6729c0 = cM6732i0;
                                        j10 = (cM6729c0 ^ j10) * 1099511628211L;
                                        i11 = i23 + 1;
                                    } else if (b23 == c14) {
                                        this.f6209T = i22;
                                        this.f6208S = i11;
                                        i11++;
                                    } else {
                                        i11++;
                                        j10 = (j10 ^ (b23 & 255)) * 1099511628211L;
                                    }
                                    i22++;
                                }
                            }
                            if (i11 >= this.f6206Q) {
                                b2 = this.f6203N[i11];
                                while (b2 <= 32 && ((1 << b2) & JSONReader.f5910M) != 0) {
                                    i11++;
                                    b2 = this.f6203N[i11];
                                }
                            } else {
                                b2 = 26;
                            }
                            if (b2 == 58) {
                                throw new JSONException(mo6765K0("expect ':', but " + ((int) b2)));
                            }
                            int i24 = i11 + 1;
                            byte b29 = i24 == this.f6206Q ? (byte) 26 : this.f6203N[i24];
                            while (b29 <= 32 && ((1 << b29) & JSONReader.f5910M) != 0) {
                                i24++;
                                b29 = this.f6203N[i24];
                            }
                            this.f5918c = i24 + 1;
                            this.f5919d = (char) b29;
                            return j10;
                        }
                        j10 = (b11 << 8) + (b10 & 255);
                        this.f6209T = 2;
                        this.f6208S = i14;
                        i11 += 3;
                        c10 = ' ';
                        j9 = 255;
                        if (z9) {
                            i10 = 0;
                            while (true) {
                                if (i11 < this.f6206Q) {
                                }
                                i11++;
                                i10++;
                            }
                            i11 = this.f6207R;
                            j10 = 0;
                        }
                        if (j10 == 0) {
                        }
                        if (i11 >= this.f6206Q) {
                        }
                        if (b2 == 58) {
                        }
                    } else {
                        j10 = b10;
                        this.f6209T = 1;
                        this.f6208S = i13;
                        i11 += 2;
                        c10 = ' ';
                    }
                }
                j9 = 255;
                if (z9) {
                }
                if (j10 == 0) {
                }
                if (i11 >= this.f6206Q) {
                }
                if (b2 == 58) {
                }
            } else {
                c10 = ' ';
            }
        } else {
            c10 = ' ';
            c11 = '8';
        }
        c12 = '0';
        c13 = '(';
        j9 = 255;
        j10 = 0;
        if (z9) {
        }
        if (j10 == 0) {
        }
        if (i11 >= this.f6206Q) {
        }
        if (b2 == 58) {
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
    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    public java.lang.String mo6874u0() {
        /*
            r8 = this;
            int r0 = r8.f6208S
            int r1 = r8.f6207R
            int r2 = r0 - r1
            boolean r3 = r8.f5921f
            if (r3 != 0) goto L1d
            java.lang.String r3 = r8.f7260Y
            if (r3 == 0) goto L13
            java.lang.String r0 = r3.substring(r1, r0)
            return r0
        L13:
            java.lang.String r0 = new java.lang.String
            byte[] r3 = r8.f6203N
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.ISO_8859_1
            r0.<init>(r3, r1, r2, r4)
            return r0
        L1d:
            int r0 = r8.f6209T
            char[] r0 = new char[r0]
            r2 = 0
        L22:
            int r3 = r8.f6208S
            if (r1 >= r3) goto L87
            byte[] r3 = r8.f6203N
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
            char r1 = com.alibaba.fastjson2.JSONReader.m6729c0(r5)
            r7 = r4
            r4 = r1
            r1 = r7
            goto L80
        L56:
            int r4 = r1 + 2
            r4 = r3[r4]
            int r1 = r1 + 3
            r3 = r3[r1]
            char r4 = com.alibaba.fastjson2.JSONReader.m6730f0(r4, r3)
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
            char r4 = com.alibaba.fastjson2.JSONReader.m6732i0(r4, r5, r6, r3)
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
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C3764x0.mo6874u0():java.lang.String");
    }

    @Override // com.alibaba.fastjson2.C3373o1
    /* renamed from: y3 */
    public void mo7360y3() {
        byte[] bArr;
        int i9;
        String str;
        byte b2 = this.f5919d;
        int i10 = this.f5918c;
        this.f5922g = false;
        int i11 = 0;
        while (true) {
            bArr = this.f6203N;
            i9 = this.f5918c;
            byte b10 = bArr[i9];
            if (b10 == 92) {
                this.f5922g = true;
                int i12 = i9 + 1;
                this.f5918c = i12;
                byte b11 = bArr[i12];
                if (b11 == 117) {
                    this.f5918c = i9 + 5;
                } else if (b11 == 120) {
                    this.f5918c = i9 + 3;
                }
                this.f5918c++;
            } else if (b10 == b2) {
                break;
            } else {
                this.f5918c = i9 + 1;
            }
            i11++;
        }
        if (this.f5922g) {
            char[] cArr = new char[i11];
            this.f5918c = i10;
            int i13 = 0;
            while (true) {
                byte[] bArr2 = this.f6203N;
                int i14 = this.f5918c;
                char cM6732i0 = (char) bArr2[i14];
                if (cM6732i0 == '\\') {
                    int i15 = i14 + 1;
                    this.f5918c = i15;
                    cM6732i0 = (char) bArr2[i15];
                    if (cM6732i0 != '\"' && cM6732i0 != '\\') {
                        if (cM6732i0 == 'u') {
                            int i16 = i14 + 2;
                            this.f5918c = i16;
                            byte b12 = bArr2[i16];
                            int i17 = i14 + 3;
                            this.f5918c = i17;
                            byte b13 = bArr2[i17];
                            int i18 = i14 + 4;
                            this.f5918c = i18;
                            byte b14 = bArr2[i18];
                            int i19 = i14 + 5;
                            this.f5918c = i19;
                            cM6732i0 = JSONReader.m6732i0(b12, b13, b14, bArr2[i19]);
                        } else if (cM6732i0 != 'x') {
                            cM6732i0 = JSONReader.m6729c0(cM6732i0);
                        } else {
                            int i20 = i14 + 2;
                            this.f5918c = i20;
                            byte b15 = bArr2[i20];
                            int i21 = i14 + 3;
                            this.f5918c = i21;
                            cM6732i0 = JSONReader.m6730f0(b15, bArr2[i21]);
                        }
                    }
                } else if (cM6732i0 == '\"') {
                    break;
                }
                cArr[i13] = cM6732i0;
                this.f5918c++;
                i13++;
            }
            str = new String(cArr);
        } else {
            str = new String(bArr, i10, i9 - i10, StandardCharsets.US_ASCII);
        }
        byte[] bArr3 = this.f6203N;
        int i22 = this.f5918c + 1;
        this.f5918c = i22;
        byte b16 = bArr3[i22];
        while (b16 <= 32 && ((1 << b16) & JSONReader.f5910M) != 0) {
            byte[] bArr4 = this.f6203N;
            int i23 = this.f5918c + 1;
            this.f5918c = i23;
            b16 = bArr4[i23];
        }
        boolean z9 = b16 == 44;
        this.f5920e = z9;
        if (z9) {
            this.f5918c++;
            mo6824g1();
        } else {
            this.f5918c++;
            this.f5919d = (char) b16;
        }
        this.f5933r = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7 A[RETURN] */
    @Override // com.alibaba.fastjson2.C3373o1, com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6889z0() {
        byte b2;
        byte b10;
        long j9;
        long j10;
        int i9 = this.f6207R;
        boolean z9 = C3359l.f6161f;
        byte b11 = InterfaceC3351j.a.f6137w0;
        byte b12 = 117;
        byte b13 = 92;
        if (z9) {
            int i10 = 0;
            long j11 = 0;
            while (i9 < this.f6206Q) {
                byte[] bArr = this.f6203N;
                byte bM6732i0 = bArr[i9];
                if (bM6732i0 == b13) {
                    int i11 = i9 + 1;
                    byte b14 = bArr[i11];
                    if (b14 == 117) {
                        byte b15 = bArr[i9 + 2];
                        byte b16 = bArr[i9 + 3];
                        byte b17 = bArr[i9 + 4];
                        i9 += 5;
                        bM6732i0 = JSONReader.m6732i0(b15, b16, b17, bArr[i9]);
                    } else if (b14 != b11) {
                        bM6732i0 = JSONReader.m6729c0(b14);
                        i9 = i11;
                    } else {
                        byte b18 = bArr[i9 + 2];
                        i9 += 3;
                        bM6732i0 = JSONReader.m6730f0(b18, bArr[i9]);
                    }
                } else {
                    if (bM6732i0 == 34) {
                    }
                    if (j11 != 0) {
                        return j11;
                    }
                }
                if (bM6732i0 > 255 || bM6732i0 < 0 || i10 >= 8 || (i10 == 0 && bM6732i0 == 0)) {
                    i9 = this.f6207R;
                    j11 = 0;
                    if (j11 != 0) {
                    }
                } else {
                    if ((bM6732i0 != 95 && bM6732i0 != 45) || (b10 = this.f6203N[i9 + 1]) == 34 || b10 == 39 || b10 == bM6732i0) {
                        if (bM6732i0 >= 65 && bM6732i0 <= 90) {
                            bM6732i0 = (char) (bM6732i0 + 32);
                        }
                        switch (i10) {
                            case 0:
                                j11 = bM6732i0;
                                break;
                            case 1:
                                j9 = bM6732i0 << 8;
                                j10 = 255;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 2:
                                j9 = bM6732i0 << InterfaceC3351j.a.f6093a0;
                                j10 = 65535;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 3:
                                j9 = bM6732i0 << 24;
                                j10 = 16777215;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 4:
                                j9 = bM6732i0 << 32;
                                j10 = 4294967295L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 5:
                                j9 = bM6732i0 << 40;
                                j10 = 1099511627775L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 6:
                                j9 = bM6732i0 << 48;
                                j10 = 281474976710655L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 7:
                                j9 = bM6732i0 << 56;
                                j10 = 72057594037927935L;
                                j11 = (j11 & j10) + j9;
                                break;
                        }
                        i10++;
                    }
                    i9++;
                    b11 = InterfaceC3351j.a.f6137w0;
                    b13 = 92;
                }
            }
            if (j11 != 0) {
            }
        }
        long j12 = -3750763034362895579L;
        while (i9 < this.f6206Q) {
            byte[] bArr2 = this.f6203N;
            byte bM6732i02 = bArr2[i9];
            if (bM6732i02 == 92) {
                int i12 = i9 + 1;
                byte b19 = bArr2[i12];
                if (b19 == b12) {
                    byte b20 = bArr2[i9 + 2];
                    byte b21 = bArr2[i9 + 3];
                    byte b22 = bArr2[i9 + 4];
                    i9 += 5;
                    bM6732i02 = JSONReader.m6732i0(b20, b21, b22, bArr2[i9]);
                } else if (b19 != 120) {
                    bM6732i02 = JSONReader.m6729c0(b19);
                    i9 = i12;
                } else {
                    byte b23 = bArr2[i9 + 2];
                    i9 += 3;
                    bM6732i02 = JSONReader.m6730f0(b23, bArr2[i9]);
                }
            } else if (bM6732i02 == 34) {
                return j12;
            }
            i9++;
            if ((bM6732i02 != 95 && bM6732i02 != 45) || (b2 = this.f6203N[i9]) == 34 || b2 == 39 || b2 == bM6732i02) {
                if (bM6732i02 >= 65 && bM6732i02 <= 90) {
                    bM6732i02 = (char) (bM6732i02 + 32);
                }
                j12 = 1099511628211L * ((bM6732i02 < 0 ? bM6732i02 & 255 : bM6732i02) ^ j12);
            }
            b12 = 117;
        }
        return j12;
    }

    public C3764x0(JSONReader.C3311b c3311b, String str, byte[] bArr, int i9, int i10) {
        super(c3311b, bArr, i9, i10);
        this.f7260Y = str;
        this.f6210U = true;
    }
}
