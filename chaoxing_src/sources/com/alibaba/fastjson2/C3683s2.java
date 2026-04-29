package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONWriter;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.s2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3683s2 extends C3386r2 {
    @Override // com.alibaba.fastjson2.C3386r2, com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo7023p2(String str) {
        boolean z9;
        int i9;
        if (str == null) {
            if (m7028r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                mo7023p2("");
                return;
            } else {
                mo6995g2();
                return;
            }
        }
        boolean z10 = (this.f5967a.f5991k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 8;
            if (i11 > length) {
                z9 = false;
                break;
            }
            char c10 = charArray[i10];
            char c11 = charArray[i10 + 1];
            char c12 = charArray[i10 + 2];
            char c13 = charArray[i10 + 3];
            char c14 = charArray[i10 + 4];
            char c15 = charArray[i10 + 5];
            char c16 = charArray[i10 + 6];
            char c17 = charArray[i10 + 7];
            char c18 = this.f5978l;
            if (c10 == c18 || c11 == c18 || c12 == c18 || c13 == c18 || c14 == c18 || c15 == c18 || c16 == c18 || c17 == c18 || c10 == '\\' || c11 == '\\' || c12 == '\\' || c13 == '\\' || c14 == '\\' || c15 == '\\' || c16 == '\\' || c17 == '\\' || c10 < ' ' || c11 < ' ' || c12 < ' ' || c13 < ' ' || c14 < ' ' || c15 < ' ' || c16 < ' ' || c17 < ' ' || (z10 && (c10 > 127 || c11 > 127 || c12 > 127 || c13 > 127 || c14 > 127 || c15 > 127 || c16 > 127 || c17 > 127))) {
                break;
            } else {
                i10 = i11;
            }
        }
        z9 = true;
        if (!z9) {
            while (true) {
                int i12 = i10 + 4;
                if (i12 > length) {
                    break;
                }
                char c19 = charArray[i10];
                char c20 = charArray[i10 + 1];
                char c21 = charArray[i10 + 2];
                char c22 = charArray[i10 + 3];
                char c23 = this.f5978l;
                if (c19 == c23 || c20 == c23 || c21 == c23 || c22 == c23 || c19 == '\\' || c20 == '\\' || c21 == '\\' || c22 == '\\' || c19 < ' ' || c20 < ' ' || c21 < ' ' || c22 < ' ' || (z10 && (c19 > 127 || c20 > 127 || c21 > 127 || c22 > 127))) {
                    break;
                } else {
                    i10 = i12;
                }
            }
            z9 = true;
        }
        if (!z9 && (i9 = i10 + 2) <= length) {
            char c24 = charArray[i10];
            char c25 = charArray[i10 + 1];
            char c26 = this.f5978l;
            if (c24 == c26 || c25 == c26 || c24 == '\\' || c25 == '\\' || c24 < ' ' || c25 < ' ' || (z10 && (c24 > 127 || c25 > 127))) {
                z9 = true;
            } else {
                i10 = i9;
            }
        }
        if (!z9 && i10 + 1 == length) {
            char c27 = charArray[i10];
            z9 = c27 == this.f5978l || c27 == '\\' || c27 < ' ' || (z10 && c27 > 127);
        }
        if (!z9) {
            int i13 = this.f5973g + length + 2;
            char[] cArr = this.f6225o;
            if (i13 - cArr.length > 0) {
                int length2 = cArr.length;
                int i14 = length2 + (length2 >> 1);
                if (i14 - i13 >= 0) {
                    i13 = i14;
                }
                if (i13 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6225o = Arrays.copyOf(cArr, i13);
            }
            char[] cArr2 = this.f6225o;
            int i15 = this.f5973g;
            int i16 = i15 + 1;
            this.f5973g = i16;
            cArr2[i15] = this.f5978l;
            System.arraycopy(charArray, 0, cArr2, i16, charArray.length);
            int i17 = this.f5973g + length;
            char[] cArr3 = this.f6225o;
            this.f5973g = i17 + 1;
            cArr3[i17] = this.f5978l;
            return;
        }
        if (z10) {
            m7372z2(this.f5973g + (length * 6) + 2);
        } else {
            m7372z2(this.f5973g + (length * 2) + 2);
        }
        char[] cArr4 = this.f6225o;
        int i18 = this.f5973g;
        this.f5973g = i18 + 1;
        cArr4[i18] = this.f5978l;
        for (char c28 : charArray) {
            if (c28 == '\"' || c28 == '\'') {
                if (c28 == this.f5978l) {
                    char[] cArr5 = this.f6225o;
                    int i19 = this.f5973g;
                    this.f5973g = i19 + 1;
                    cArr5[i19] = '\\';
                }
                char[] cArr6 = this.f6225o;
                int i20 = this.f5973g;
                this.f5973g = i20 + 1;
                cArr6[i20] = c28;
            } else if (c28 != '\\') {
                switch (c28) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        char[] cArr7 = this.f6225o;
                        int i21 = this.f5973g;
                        int i22 = i21 + 1;
                        this.f5973g = i22;
                        cArr7[i21] = '\\';
                        int i23 = i21 + 2;
                        this.f5973g = i23;
                        cArr7[i22] = 'u';
                        int i24 = i21 + 3;
                        this.f5973g = i24;
                        cArr7[i23] = '0';
                        int i25 = i21 + 4;
                        this.f5973g = i25;
                        cArr7[i24] = '0';
                        int i26 = i21 + 5;
                        this.f5973g = i26;
                        cArr7[i25] = '0';
                        this.f5973g = i21 + 6;
                        cArr7[i26] = (char) (c28 + '0');
                        break;
                    case '\b':
                        char[] cArr8 = this.f6225o;
                        int i27 = this.f5973g;
                        int i28 = i27 + 1;
                        this.f5973g = i28;
                        cArr8[i27] = '\\';
                        this.f5973g = i27 + 2;
                        cArr8[i28] = 'b';
                        break;
                    case '\t':
                        char[] cArr9 = this.f6225o;
                        int i29 = this.f5973g;
                        int i30 = i29 + 1;
                        this.f5973g = i30;
                        cArr9[i29] = '\\';
                        this.f5973g = i29 + 2;
                        cArr9[i30] = 't';
                        break;
                    case '\n':
                        char[] cArr10 = this.f6225o;
                        int i31 = this.f5973g;
                        int i32 = i31 + 1;
                        this.f5973g = i32;
                        cArr10[i31] = '\\';
                        this.f5973g = i31 + 2;
                        cArr10[i32] = 'n';
                        break;
                    case 11:
                    case 14:
                    case 15:
                        char[] cArr11 = this.f6225o;
                        int i33 = this.f5973g;
                        int i34 = i33 + 1;
                        this.f5973g = i34;
                        cArr11[i33] = '\\';
                        int i35 = i33 + 2;
                        this.f5973g = i35;
                        cArr11[i34] = 'u';
                        int i36 = i33 + 3;
                        this.f5973g = i36;
                        cArr11[i35] = '0';
                        int i37 = i33 + 4;
                        this.f5973g = i37;
                        cArr11[i36] = '0';
                        int i38 = i33 + 5;
                        this.f5973g = i38;
                        cArr11[i37] = '0';
                        this.f5973g = i33 + 6;
                        cArr11[i38] = (char) (c28 + 'W');
                        break;
                    case '\f':
                        char[] cArr12 = this.f6225o;
                        int i39 = this.f5973g;
                        int i40 = i39 + 1;
                        this.f5973g = i40;
                        cArr12[i39] = '\\';
                        this.f5973g = i39 + 2;
                        cArr12[i40] = 'f';
                        break;
                    case '\r':
                        char[] cArr13 = this.f6225o;
                        int i41 = this.f5973g;
                        int i42 = i41 + 1;
                        this.f5973g = i42;
                        cArr13[i41] = '\\';
                        this.f5973g = i41 + 2;
                        cArr13[i42] = 'r';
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
                        char[] cArr14 = this.f6225o;
                        int i43 = this.f5973g;
                        int i44 = i43 + 1;
                        this.f5973g = i44;
                        cArr14[i43] = '\\';
                        int i45 = i43 + 2;
                        this.f5973g = i45;
                        cArr14[i44] = 'u';
                        int i46 = i43 + 3;
                        this.f5973g = i46;
                        cArr14[i45] = '0';
                        int i47 = i43 + 4;
                        this.f5973g = i47;
                        cArr14[i46] = '0';
                        int i48 = i43 + 5;
                        this.f5973g = i48;
                        cArr14[i47] = '1';
                        this.f5973g = i43 + 6;
                        cArr14[i48] = (char) (c28 + ' ');
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        char[] cArr15 = this.f6225o;
                        int i49 = this.f5973g;
                        int i50 = i49 + 1;
                        this.f5973g = i50;
                        cArr15[i49] = '\\';
                        int i51 = i49 + 2;
                        this.f5973g = i51;
                        cArr15[i50] = 'u';
                        int i52 = i49 + 3;
                        this.f5973g = i52;
                        cArr15[i51] = '0';
                        int i53 = i49 + 4;
                        this.f5973g = i53;
                        cArr15[i52] = '0';
                        int i54 = i49 + 5;
                        this.f5973g = i54;
                        cArr15[i53] = '1';
                        this.f5973g = i49 + 6;
                        cArr15[i54] = (char) (c28 + 'G');
                        break;
                    default:
                        if (!z10 || c28 <= 127) {
                            char[] cArr16 = this.f6225o;
                            int i55 = this.f5973g;
                            this.f5973g = i55 + 1;
                            cArr16[i55] = c28;
                            break;
                        } else {
                            char[] cArr17 = this.f6225o;
                            int i56 = this.f5973g;
                            int i57 = i56 + 1;
                            this.f5973g = i57;
                            cArr17[i56] = '\\';
                            int i58 = i56 + 2;
                            this.f5973g = i58;
                            cArr17[i57] = 'u';
                            int i59 = i56 + 3;
                            this.f5973g = i59;
                            char[] cArr18 = JSONWriter.f5966n;
                            cArr17[i58] = cArr18[(c28 >>> '\f') & 15];
                            int i60 = i56 + 4;
                            this.f5973g = i60;
                            cArr17[i59] = cArr18[(c28 >>> '\b') & 15];
                            int i61 = i56 + 5;
                            this.f5973g = i61;
                            cArr17[i60] = cArr18[(c28 >>> 4) & 15];
                            this.f5973g = i56 + 6;
                            cArr17[i61] = cArr18[c28 & 15];
                            break;
                        }
                }
            } else {
                char[] cArr19 = this.f6225o;
                int i62 = this.f5973g;
                int i63 = i62 + 1;
                this.f5973g = i63;
                cArr19[i62] = '\\';
                this.f5973g = i62 + 2;
                cArr19[i63] = c28;
            }
        }
        char[] cArr20 = this.f6225o;
        int i64 = this.f5973g;
        this.f5973g = i64 + 1;
        cArr20[i64] = this.f5978l;
    }

    public C3683s2(JSONWriter.C3313a c3313a) {
        super(c3313a);
    }
}
