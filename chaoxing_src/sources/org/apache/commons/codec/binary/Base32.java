package org.apache.commons.codec.binary;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25};
    private static final byte[] ENCODE_TABLE = {65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, CommPackage.ETB, 24, 25, 26, 27, 28, 29, 30, 31, ISO7816.INS_VERIFY_20};
    private static final byte[] HEX_ENCODE_TABLE = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7836i0, InterfaceC3877j.a.f7838j0, 73, InterfaceC3877j.a.f7850p0, 75, 76, 77, 78, ASN1.TAG_ApplIdentifier, 80, ASN1.TAG_ApplPath, 82, 83, 84, 85, 86};
    private static final int MASK_5BITS = 31;
    private long bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    public Base32(boolean z11) {
        this(0, null, z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void decode(byte[] bArr, int i11, int i12) {
        byte b11;
        if (this.eof) {
            return;
        }
        ?? r22 = 1;
        if (i12 < 0) {
            this.eof = true;
        }
        int i13 = i11;
        int i14 = 0;
        while (true) {
            if (i14 >= i12) {
                break;
            }
            int i15 = i13 + 1;
            byte b12 = bArr[i13];
            if (b12 == 61) {
                this.eof = r22;
                break;
            }
            ensureBufferSize(this.decodeSize);
            if (b12 >= 0) {
                byte[] bArr2 = this.decodeTable;
                if (b12 < bArr2.length && (b11 = bArr2[b12]) >= 0) {
                    int i16 = (this.modulus + r22) % 8;
                    this.modulus = i16;
                    this.bitWorkArea = (this.bitWorkArea << 5) + b11;
                    if (i16 == 0) {
                        byte[] bArr3 = this.buffer;
                        int i17 = this.pos;
                        int i18 = i17 + 1;
                        this.pos = i18;
                        bArr3[i17] = (byte) ((r10 >> 32) & 255);
                        int i19 = i17 + 2;
                        this.pos = i19;
                        bArr3[i18] = (byte) ((r10 >> 24) & 255);
                        int i21 = i17 + 3;
                        this.pos = i21;
                        bArr3[i19] = (byte) ((r10 >> 16) & 255);
                        int i22 = i17 + 4;
                        this.pos = i22;
                        bArr3[i21] = (byte) ((r10 >> 8) & 255);
                        this.pos = i17 + 5;
                        bArr3[i22] = (byte) (r10 & 255);
                    }
                }
            }
            i14++;
            i13 = i15;
            r22 = 1;
        }
        if (!this.eof || this.modulus < 2) {
            return;
        }
        ensureBufferSize(this.decodeSize);
        switch (this.modulus) {
            case 2:
                byte[] bArr4 = this.buffer;
                int i23 = this.pos;
                this.pos = i23 + 1;
                bArr4[i23] = (byte) ((this.bitWorkArea >> 2) & 255);
                break;
            case 3:
                byte[] bArr5 = this.buffer;
                int i24 = this.pos;
                this.pos = i24 + 1;
                bArr5[i24] = (byte) ((this.bitWorkArea >> 7) & 255);
                break;
            case 4:
                this.bitWorkArea = this.bitWorkArea >> 4;
                byte[] bArr6 = this.buffer;
                int i25 = this.pos;
                int i26 = i25 + 1;
                this.pos = i26;
                bArr6[i25] = (byte) ((r4 >> 12) & 255);
                this.pos = i25 + 2;
                bArr6[i26] = (byte) (r6 & 255);
                break;
            case 5:
                this.bitWorkArea = this.bitWorkArea >> 1;
                byte[] bArr7 = this.buffer;
                int i27 = this.pos;
                int i28 = i27 + 1;
                this.pos = i28;
                bArr7[i27] = (byte) ((r1 >> 17) & 255);
                int i29 = i27 + 2;
                this.pos = i29;
                bArr7[i28] = (byte) ((r1 >> 9) & 255);
                this.pos = i27 + 3;
                bArr7[i29] = (byte) (r5 & 255);
                break;
            case 6:
                this.bitWorkArea = this.bitWorkArea >> 6;
                byte[] bArr8 = this.buffer;
                int i31 = this.pos;
                int i32 = i31 + 1;
                this.pos = i32;
                bArr8[i31] = (byte) ((r1 >> 22) & 255);
                int i33 = i31 + 2;
                this.pos = i33;
                bArr8[i32] = (byte) ((r1 >> 14) & 255);
                this.pos = i31 + 3;
                bArr8[i33] = (byte) (r5 & 255);
                break;
            case 7:
                this.bitWorkArea = this.bitWorkArea >> 3;
                byte[] bArr9 = this.buffer;
                int i34 = this.pos;
                int i35 = i34 + 1;
                this.pos = i35;
                bArr9[i34] = (byte) ((r1 >> 27) & 255);
                int i36 = i34 + 2;
                this.pos = i36;
                bArr9[i35] = (byte) ((r1 >> 19) & 255);
                int i37 = i34 + 3;
                this.pos = i37;
                bArr9[i36] = (byte) ((r1 >> 11) & 255);
                this.pos = i34 + 4;
                bArr9[i37] = (byte) (r4 & 255);
                break;
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i11, int i12) {
        int i13;
        if (this.eof) {
            return;
        }
        if (i12 >= 0) {
            int i14 = i11;
            int i15 = 0;
            while (i15 < i12) {
                ensureBufferSize(this.encodeSize);
                int i16 = (this.modulus + 1) % 5;
                this.modulus = i16;
                int i17 = i14 + 1;
                int i18 = bArr[i14];
                if (i18 < 0) {
                    i18 += 256;
                }
                long j11 = (this.bitWorkArea << 8) + i18;
                this.bitWorkArea = j11;
                if (i16 == 0) {
                    byte[] bArr2 = this.buffer;
                    int i19 = this.pos;
                    int i21 = i19 + 1;
                    this.pos = i21;
                    byte[] bArr3 = this.encodeTable;
                    bArr2[i19] = bArr3[((int) (j11 >> 35)) & 31];
                    int i22 = i19 + 2;
                    this.pos = i22;
                    i13 = i17;
                    bArr2[i21] = bArr3[((int) (j11 >> 30)) & 31];
                    int i23 = i19 + 3;
                    this.pos = i23;
                    bArr2[i22] = bArr3[((int) (j11 >> 25)) & 31];
                    int i24 = i19 + 4;
                    this.pos = i24;
                    bArr2[i23] = bArr3[((int) (j11 >> 20)) & 31];
                    int i25 = i19 + 5;
                    this.pos = i25;
                    bArr2[i24] = bArr3[((int) (j11 >> 15)) & 31];
                    int i26 = i19 + 6;
                    this.pos = i26;
                    bArr2[i25] = bArr3[((int) (j11 >> 10)) & 31];
                    int i27 = i19 + 7;
                    this.pos = i27;
                    bArr2[i26] = bArr3[((int) (j11 >> 5)) & 31];
                    int i28 = i19 + 8;
                    this.pos = i28;
                    bArr2[i27] = bArr3[((int) j11) & 31];
                    int i29 = this.currentLinePos + 8;
                    this.currentLinePos = i29;
                    int i31 = this.lineLength;
                    if (i31 > 0 && i31 <= i29) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, bArr2, i28, bArr4.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                } else {
                    i13 = i17;
                }
                i15++;
                i14 = i13;
            }
            return;
        }
        this.eof = true;
        if (this.modulus == 0 && this.lineLength == 0) {
            return;
        }
        ensureBufferSize(this.encodeSize);
        int i32 = this.pos;
        int i33 = this.modulus;
        if (i33 == 1) {
            byte[] bArr5 = this.buffer;
            int i34 = i32 + 1;
            this.pos = i34;
            byte[] bArr6 = this.encodeTable;
            long j12 = this.bitWorkArea;
            bArr5[i32] = bArr6[((int) (j12 >> 3)) & 31];
            int i35 = i32 + 2;
            this.pos = i35;
            bArr5[i34] = bArr6[((int) (j12 << 2)) & 31];
            int i36 = i32 + 3;
            this.pos = i36;
            bArr5[i35] = kotlin.p721io.encoding.Base64.f133528k;
            int i37 = i32 + 4;
            this.pos = i37;
            bArr5[i36] = kotlin.p721io.encoding.Base64.f133528k;
            int i38 = i32 + 5;
            this.pos = i38;
            bArr5[i37] = kotlin.p721io.encoding.Base64.f133528k;
            int i39 = i32 + 6;
            this.pos = i39;
            bArr5[i38] = kotlin.p721io.encoding.Base64.f133528k;
            int i41 = i32 + 7;
            this.pos = i41;
            bArr5[i39] = kotlin.p721io.encoding.Base64.f133528k;
            this.pos = i32 + 8;
            bArr5[i41] = kotlin.p721io.encoding.Base64.f133528k;
        } else if (i33 == 2) {
            byte[] bArr7 = this.buffer;
            int i42 = i32 + 1;
            this.pos = i42;
            byte[] bArr8 = this.encodeTable;
            long j13 = this.bitWorkArea;
            bArr7[i32] = bArr8[((int) (j13 >> 11)) & 31];
            int i43 = i32 + 2;
            this.pos = i43;
            bArr7[i42] = bArr8[((int) (j13 >> 6)) & 31];
            int i44 = i32 + 3;
            this.pos = i44;
            bArr7[i43] = bArr8[((int) (j13 >> 1)) & 31];
            int i45 = i32 + 4;
            this.pos = i45;
            bArr7[i44] = bArr8[((int) (j13 << 4)) & 31];
            int i46 = i32 + 5;
            this.pos = i46;
            bArr7[i45] = kotlin.p721io.encoding.Base64.f133528k;
            int i47 = i32 + 6;
            this.pos = i47;
            bArr7[i46] = kotlin.p721io.encoding.Base64.f133528k;
            int i48 = i32 + 7;
            this.pos = i48;
            bArr7[i47] = kotlin.p721io.encoding.Base64.f133528k;
            this.pos = i32 + 8;
            bArr7[i48] = kotlin.p721io.encoding.Base64.f133528k;
        } else if (i33 == 3) {
            byte[] bArr9 = this.buffer;
            int i49 = i32 + 1;
            this.pos = i49;
            byte[] bArr10 = this.encodeTable;
            long j14 = this.bitWorkArea;
            bArr9[i32] = bArr10[((int) (j14 >> 19)) & 31];
            int i51 = i32 + 2;
            this.pos = i51;
            bArr9[i49] = bArr10[((int) (j14 >> 14)) & 31];
            int i52 = i32 + 3;
            this.pos = i52;
            bArr9[i51] = bArr10[((int) (j14 >> 9)) & 31];
            int i53 = i32 + 4;
            this.pos = i53;
            bArr9[i52] = bArr10[((int) (j14 >> 4)) & 31];
            int i54 = i32 + 5;
            this.pos = i54;
            bArr9[i53] = bArr10[((int) (j14 << 1)) & 31];
            int i55 = i32 + 6;
            this.pos = i55;
            bArr9[i54] = kotlin.p721io.encoding.Base64.f133528k;
            int i56 = i32 + 7;
            this.pos = i56;
            bArr9[i55] = kotlin.p721io.encoding.Base64.f133528k;
            this.pos = i32 + 8;
            bArr9[i56] = kotlin.p721io.encoding.Base64.f133528k;
        } else if (i33 == 4) {
            byte[] bArr11 = this.buffer;
            int i57 = i32 + 1;
            this.pos = i57;
            byte[] bArr12 = this.encodeTable;
            long j15 = this.bitWorkArea;
            bArr11[i32] = bArr12[((int) (j15 >> 27)) & 31];
            int i58 = i32 + 2;
            this.pos = i58;
            bArr11[i57] = bArr12[((int) (j15 >> 22)) & 31];
            int i59 = i32 + 3;
            this.pos = i59;
            bArr11[i58] = bArr12[((int) (j15 >> 17)) & 31];
            int i61 = i32 + 4;
            this.pos = i61;
            bArr11[i59] = bArr12[((int) (j15 >> 12)) & 31];
            int i62 = i32 + 5;
            this.pos = i62;
            bArr11[i61] = bArr12[((int) (j15 >> 7)) & 31];
            int i63 = i32 + 6;
            this.pos = i63;
            bArr11[i62] = bArr12[((int) (j15 >> 2)) & 31];
            int i64 = i32 + 7;
            this.pos = i64;
            bArr11[i63] = bArr12[((int) (j15 << 3)) & 31];
            this.pos = i32 + 8;
            bArr11[i64] = kotlin.p721io.encoding.Base64.f133528k;
        }
        int i65 = this.currentLinePos;
        int i66 = this.pos;
        int i67 = i65 + (i66 - i32);
        this.currentLinePos = i67;
        if (this.lineLength <= 0 || i67 <= 0) {
            return;
        }
        byte[] bArr13 = this.lineSeparator;
        System.arraycopy(bArr13, 0, this.buffer, i66, bArr13.length);
        this.pos += this.lineSeparator.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b11) {
        if (b11 < 0) {
            return false;
        }
        byte[] bArr = this.decodeTable;
        return b11 < bArr.length && bArr[b11] != -1;
    }

    public Base32(int i11) {
        this(i11, CHUNK_SEPARATOR);
    }

    public Base32(int i11, byte[] bArr) {
        this(i11, bArr, false);
    }

    public Base32(int i11, byte[] bArr, boolean z11) {
        super(5, 8, i11, bArr == null ? 0 : bArr.length);
        if (z11) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i11 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else if (bArr != null) {
            if (!containsAlphabetOrPad(bArr)) {
                this.encodeSize = bArr.length + 8;
                byte[] bArr2 = new byte[bArr.length];
                this.lineSeparator = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + StringUtils.newStringUtf8(bArr) + "]");
            }
        } else {
            throw new IllegalArgumentException("lineLength " + i11 + " > 0, but lineSeparator is null");
        }
        this.decodeSize = this.encodeSize - 1;
    }
}
