package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONWriter;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.s2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4209s2 extends C3912r2 {
    @Override // com.alibaba.fastjson2.C3912r2, com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo10305p2(String str) {
        boolean z11;
        int i11;
        if (str == null) {
            if (m10310r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                mo10305p2("");
                return;
            } else {
                mo10277g2();
                return;
            }
        }
        boolean z12 = (this.f7694a.f7718k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i12 = 0;
        while (true) {
            int i13 = i12 + 8;
            if (i13 > length) {
                z11 = false;
                break;
            }
            char c11 = charArray[i12];
            char c12 = charArray[i12 + 1];
            char c13 = charArray[i12 + 2];
            char c14 = charArray[i12 + 3];
            char c15 = charArray[i12 + 4];
            char c16 = charArray[i12 + 5];
            char c17 = charArray[i12 + 6];
            char c18 = charArray[i12 + 7];
            char c19 = this.f7705l;
            if (c11 == c19 || c12 == c19 || c13 == c19 || c14 == c19 || c15 == c19 || c16 == c19 || c17 == c19 || c18 == c19 || c11 == '\\' || c12 == '\\' || c13 == '\\' || c14 == '\\' || c15 == '\\' || c16 == '\\' || c17 == '\\' || c18 == '\\' || c11 < ' ' || c12 < ' ' || c13 < ' ' || c14 < ' ' || c15 < ' ' || c16 < ' ' || c17 < ' ' || c18 < ' ' || (z12 && (c11 > 127 || c12 > 127 || c13 > 127 || c14 > 127 || c15 > 127 || c16 > 127 || c17 > 127 || c18 > 127))) {
                break;
            } else {
                i12 = i13;
            }
        }
        z11 = true;
        if (!z11) {
            while (true) {
                int i14 = i12 + 4;
                if (i14 > length) {
                    break;
                }
                char c21 = charArray[i12];
                char c22 = charArray[i12 + 1];
                char c23 = charArray[i12 + 2];
                char c24 = charArray[i12 + 3];
                char c25 = this.f7705l;
                if (c21 == c25 || c22 == c25 || c23 == c25 || c24 == c25 || c21 == '\\' || c22 == '\\' || c23 == '\\' || c24 == '\\' || c21 < ' ' || c22 < ' ' || c23 < ' ' || c24 < ' ' || (z12 && (c21 > 127 || c22 > 127 || c23 > 127 || c24 > 127))) {
                    break;
                } else {
                    i12 = i14;
                }
            }
            z11 = true;
        }
        if (!z11 && (i11 = i12 + 2) <= length) {
            char c26 = charArray[i12];
            char c27 = charArray[i12 + 1];
            char c28 = this.f7705l;
            if (c26 == c28 || c27 == c28 || c26 == '\\' || c27 == '\\' || c26 < ' ' || c27 < ' ' || (z12 && (c26 > 127 || c27 > 127))) {
                z11 = true;
            } else {
                i12 = i11;
            }
        }
        if (!z11 && i12 + 1 == length) {
            char c29 = charArray[i12];
            z11 = c29 == this.f7705l || c29 == '\\' || c29 < ' ' || (z12 && c29 > 127);
        }
        if (!z11) {
            int i15 = this.f7700g + length + 2;
            char[] cArr = this.f7952o;
            if (i15 - cArr.length > 0) {
                int length2 = cArr.length;
                int i16 = length2 + (length2 >> 1);
                if (i16 - i15 >= 0) {
                    i15 = i16;
                }
                if (i15 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7952o = Arrays.copyOf(cArr, i15);
            }
            char[] cArr2 = this.f7952o;
            int i17 = this.f7700g;
            int i18 = i17 + 1;
            this.f7700g = i18;
            cArr2[i17] = this.f7705l;
            System.arraycopy(charArray, 0, cArr2, i18, charArray.length);
            int i19 = this.f7700g + length;
            char[] cArr3 = this.f7952o;
            this.f7700g = i19 + 1;
            cArr3[i19] = this.f7705l;
            return;
        }
        if (z12) {
            m10654z2(this.f7700g + (length * 6) + 2);
        } else {
            m10654z2(this.f7700g + (length * 2) + 2);
        }
        char[] cArr4 = this.f7952o;
        int i21 = this.f7700g;
        this.f7700g = i21 + 1;
        cArr4[i21] = this.f7705l;
        for (char c31 : charArray) {
            if (c31 == '\"' || c31 == '\'') {
                if (c31 == this.f7705l) {
                    char[] cArr5 = this.f7952o;
                    int i22 = this.f7700g;
                    this.f7700g = i22 + 1;
                    cArr5[i22] = '\\';
                }
                char[] cArr6 = this.f7952o;
                int i23 = this.f7700g;
                this.f7700g = i23 + 1;
                cArr6[i23] = c31;
            } else if (c31 != '\\') {
                switch (c31) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        char[] cArr7 = this.f7952o;
                        int i24 = this.f7700g;
                        int i25 = i24 + 1;
                        this.f7700g = i25;
                        cArr7[i24] = '\\';
                        int i26 = i24 + 2;
                        this.f7700g = i26;
                        cArr7[i25] = 'u';
                        int i27 = i24 + 3;
                        this.f7700g = i27;
                        cArr7[i26] = '0';
                        int i28 = i24 + 4;
                        this.f7700g = i28;
                        cArr7[i27] = '0';
                        int i29 = i24 + 5;
                        this.f7700g = i29;
                        cArr7[i28] = '0';
                        this.f7700g = i24 + 6;
                        cArr7[i29] = (char) (c31 + '0');
                        break;
                    case '\b':
                        char[] cArr8 = this.f7952o;
                        int i31 = this.f7700g;
                        int i32 = i31 + 1;
                        this.f7700g = i32;
                        cArr8[i31] = '\\';
                        this.f7700g = i31 + 2;
                        cArr8[i32] = 'b';
                        break;
                    case '\t':
                        char[] cArr9 = this.f7952o;
                        int i33 = this.f7700g;
                        int i34 = i33 + 1;
                        this.f7700g = i34;
                        cArr9[i33] = '\\';
                        this.f7700g = i33 + 2;
                        cArr9[i34] = 't';
                        break;
                    case '\n':
                        char[] cArr10 = this.f7952o;
                        int i35 = this.f7700g;
                        int i36 = i35 + 1;
                        this.f7700g = i36;
                        cArr10[i35] = '\\';
                        this.f7700g = i35 + 2;
                        cArr10[i36] = 'n';
                        break;
                    case 11:
                    case 14:
                    case 15:
                        char[] cArr11 = this.f7952o;
                        int i37 = this.f7700g;
                        int i38 = i37 + 1;
                        this.f7700g = i38;
                        cArr11[i37] = '\\';
                        int i39 = i37 + 2;
                        this.f7700g = i39;
                        cArr11[i38] = 'u';
                        int i41 = i37 + 3;
                        this.f7700g = i41;
                        cArr11[i39] = '0';
                        int i42 = i37 + 4;
                        this.f7700g = i42;
                        cArr11[i41] = '0';
                        int i43 = i37 + 5;
                        this.f7700g = i43;
                        cArr11[i42] = '0';
                        this.f7700g = i37 + 6;
                        cArr11[i43] = (char) (c31 + 'W');
                        break;
                    case '\f':
                        char[] cArr12 = this.f7952o;
                        int i44 = this.f7700g;
                        int i45 = i44 + 1;
                        this.f7700g = i45;
                        cArr12[i44] = '\\';
                        this.f7700g = i44 + 2;
                        cArr12[i45] = 'f';
                        break;
                    case '\r':
                        char[] cArr13 = this.f7952o;
                        int i46 = this.f7700g;
                        int i47 = i46 + 1;
                        this.f7700g = i47;
                        cArr13[i46] = '\\';
                        this.f7700g = i46 + 2;
                        cArr13[i47] = 'r';
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        char[] cArr14 = this.f7952o;
                        int i48 = this.f7700g;
                        int i49 = i48 + 1;
                        this.f7700g = i49;
                        cArr14[i48] = '\\';
                        int i51 = i48 + 2;
                        this.f7700g = i51;
                        cArr14[i49] = 'u';
                        int i52 = i48 + 3;
                        this.f7700g = i52;
                        cArr14[i51] = '0';
                        int i53 = i48 + 4;
                        this.f7700g = i53;
                        cArr14[i52] = '0';
                        int i54 = i48 + 5;
                        this.f7700g = i54;
                        cArr14[i53] = '1';
                        this.f7700g = i48 + 6;
                        cArr14[i54] = (char) (c31 + C34207e.f129636e);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        char[] cArr15 = this.f7952o;
                        int i55 = this.f7700g;
                        int i56 = i55 + 1;
                        this.f7700g = i56;
                        cArr15[i55] = '\\';
                        int i57 = i55 + 2;
                        this.f7700g = i57;
                        cArr15[i56] = 'u';
                        int i58 = i55 + 3;
                        this.f7700g = i58;
                        cArr15[i57] = '0';
                        int i59 = i55 + 4;
                        this.f7700g = i59;
                        cArr15[i58] = '0';
                        int i61 = i55 + 5;
                        this.f7700g = i61;
                        cArr15[i59] = '1';
                        this.f7700g = i55 + 6;
                        cArr15[i61] = (char) (c31 + 'G');
                        break;
                    default:
                        if (!z12 || c31 <= 127) {
                            char[] cArr16 = this.f7952o;
                            int i62 = this.f7700g;
                            this.f7700g = i62 + 1;
                            cArr16[i62] = c31;
                            break;
                        } else {
                            char[] cArr17 = this.f7952o;
                            int i63 = this.f7700g;
                            int i64 = i63 + 1;
                            this.f7700g = i64;
                            cArr17[i63] = '\\';
                            int i65 = i63 + 2;
                            this.f7700g = i65;
                            cArr17[i64] = 'u';
                            int i66 = i63 + 3;
                            this.f7700g = i66;
                            char[] cArr18 = JSONWriter.f7693n;
                            cArr17[i65] = cArr18[(c31 >>> '\f') & 15];
                            int i67 = i63 + 4;
                            this.f7700g = i67;
                            cArr17[i66] = cArr18[(c31 >>> '\b') & 15];
                            int i68 = i63 + 5;
                            this.f7700g = i68;
                            cArr17[i67] = cArr18[(c31 >>> 4) & 15];
                            this.f7700g = i63 + 6;
                            cArr17[i68] = cArr18[c31 & 15];
                            break;
                        }
                }
            } else {
                char[] cArr19 = this.f7952o;
                int i69 = this.f7700g;
                int i71 = i69 + 1;
                this.f7700g = i71;
                cArr19[i69] = '\\';
                this.f7700g = i69 + 2;
                cArr19[i71] = c31;
            }
        }
        char[] cArr20 = this.f7952o;
        int i72 = this.f7700g;
        this.f7700g = i72 + 1;
        cArr20[i72] = this.f7705l;
    }

    public C4209s2(JSONWriter.C3839a c3839a) {
        super(c3839a);
    }
}
