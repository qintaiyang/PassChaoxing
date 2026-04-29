package com.landicorp.robert.comm.encode;

import com.landicorp.robert.comm.setting.CSetting;
import kotlin.jvm.internal.C35669r0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SquareEncode extends Encode {
    public static final int BIT0 = 0;
    public static final int BIT1 = 1;
    protected int moduleWidth;
    protected int playBaudRate;
    protected int playSampleRate;
    protected short[] bit1_1 = null;
    protected short[] bit1_2 = null;
    protected short[] bit0_1 = null;
    protected short[] bit0_2 = null;
    protected final int COUNT_PREGUIDE = 40;
    protected final int COUNT_POSTGUIDE = 6;
    protected byte[] mPaddingChars = new byte[10];

    private int ACEncodeBit(short[] sArr, int i11, int i12) {
        int length;
        if (i12 != 0) {
            short[] sArr2 = this.bit1_1;
            if (i11 > 0 && sArr[i11 - 1] > 0) {
                sArr2 = this.bit1_2;
            }
            System.arraycopy(sArr2, 0, sArr, i11, sArr2.length);
            length = sArr2.length;
        } else {
            short[] sArr3 = this.bit0_1;
            if (i11 > 0 && sArr[i11 - 1] > 0) {
                sArr3 = this.bit0_2;
            }
            System.arraycopy(sArr3, 0, sArr, i11, sArr3.length);
            length = sArr3.length;
        }
        return i11 + length;
    }

    private int FillBackGuideData(short[] sArr, int i11, int i12) {
        return FillGuideData(sArr, i11, i12, 0);
    }

    private int FillGuideData(short[] sArr, int i11, int i12, int i13) {
        int i14 = (i11 <= 0 || sArr[i11 + (-1)] <= 0) ? 0 : 1;
        if (i13 == 0) {
            for (int i15 = 0; i15 < i12; i15++) {
                short[] sArr2 = (i15 & 1) == i14 ? this.bit0_1 : this.bit0_2;
                System.arraycopy(sArr2, 0, sArr, i11, sArr2.length);
                i11 += sArr2.length;
            }
            return i11;
        }
        if (i13 != 1) {
            return i11;
        }
        short[] sArr3 = i14 == 1 ? this.bit1_2 : this.bit1_1;
        for (int i16 = 0; i16 < i12; i16++) {
            System.arraycopy(sArr3, 0, sArr, i11, sArr3.length);
            i11 += sArr3.length;
        }
        return i11;
    }

    private int FillLeadGuideData(short[] sArr, int i11, int i12) {
        return FillGuideData(sArr, i11, i12, 1);
    }

    private int ACEncodeByte(short[] sArr, int i11, byte b11) {
        if (sArr == null) {
            return i11;
        }
        int iACEncodeBit = ACEncodeBit(sArr, i11, 0);
        int i12 = 0;
        for (int i13 = 0; i13 < 8; i13++) {
            byte b12 = (byte) ((b11 >> i13) & 1);
            iACEncodeBit = ACEncodeBit(sArr, iACEncodeBit, b12);
            i12 += b12;
        }
        return ACEncodeBit(sArr, ACEncodeBit(sArr, iACEncodeBit, (i12 & 1) == 1 ? 1 : 0), 1);
    }

    private int ACEncodeByteStream(short[] sArr, int i11, byte[] bArr, int i12) {
        if (sArr == null) {
            return i11;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            i11 = ACEncodeByte(sArr, i11, bArr[i13]);
        }
        return i11;
    }

    private int ACEncodeData(short[] sArr, int i11, byte[] bArr, int i12) {
        if (sArr == null) {
            return i11;
        }
        int iACEncodeByteStream = ACEncodeByteStream(sArr, FillLeadGuideData(sArr, i11, 40), bArr, i12);
        byte[] bArr2 = this.mPaddingChars;
        return FillBackGuideData(sArr, ACEncodeByteStream(sArr, iACEncodeByteStream, bArr2, bArr2.length), 6);
    }

    private int ACEncodeMuteStream(short[] sArr, int i11, int i12) {
        while (i12 > 0) {
            sArr[i11] = 0;
            i12--;
            i11++;
        }
        return i11;
    }

    @Override // com.landicorp.robert.comm.encode.Encode
    public int LengthOfEncodeData(byte[] bArr) {
        short[] sArr = this.bit0_1;
        return (sArr.length * 40) + (sArr.length * 11 * bArr.length) + (sArr.length * 11 * this.mPaddingChars.length) + (sArr.length * 6);
    }

    public void initWaveBuffer(int i11) {
        short s11 = (short) (32767 * 0.6d);
        short s12 = (short) ((-32768) * 0.6d);
        int i12 = i11 / 2;
        this.bit1_1 = new short[i11];
        this.bit1_2 = new short[i11];
        this.bit0_1 = new short[i11];
        this.bit0_2 = new short[i11];
        for (int i13 = 0; i13 < i12; i13++) {
            this.bit1_1[i13] = C35669r0.f133702c;
            this.bit1_2[i13] = C35669r0.f133701b;
            this.bit0_1[i13] = C35669r0.f133702c;
            this.bit0_2[i13] = C35669r0.f133701b;
        }
        for (int i14 = i12; i14 < i11; i14++) {
            this.bit1_1[i14] = C35669r0.f133701b;
            this.bit1_2[i14] = C35669r0.f133702c;
            this.bit0_1[i14] = C35669r0.f133702c;
            this.bit0_2[i14] = C35669r0.f133701b;
        }
        short[] sArr = this.bit1_1;
        int i15 = i12 - 1;
        sArr[i15] = s11;
        sArr[0] = s11;
        int i16 = i11 - 1;
        sArr[i16] = s12;
        sArr[i12] = s12;
        short[] sArr2 = this.bit1_2;
        sArr2[i15] = s12;
        sArr2[0] = s12;
        sArr2[i16] = s11;
        sArr2[i12] = s11;
        short[] sArr3 = this.bit0_1;
        sArr3[i16] = s11;
        sArr3[0] = s11;
        short[] sArr4 = this.bit0_2;
        sArr4[i16] = s12;
        sArr4[0] = s12;
    }

    public SquareEncode(CSetting cSetting) {
        int i11 = 0;
        this.playBaudRate = 0;
        this.playSampleRate = 0;
        this.moduleWidth = 0;
        this.playBaudRate = cSetting.getPlayBaudRate();
        int playSampleRate = cSetting.getPlaySampleRate();
        this.playSampleRate = playSampleRate;
        int i12 = playSampleRate / this.playBaudRate;
        this.moduleWidth = i12;
        if (i12 < 4) {
            throw new IllegalArgumentException("SquareEncode Exception:NOT SUPPORT ARGUMENTS [moduleWidth = " + this.moduleWidth + "]");
        }
        while (true) {
            byte[] bArr = this.mPaddingChars;
            if (i11 >= bArr.length) {
                initWaveBuffer(this.moduleWidth);
                return;
            } else {
                bArr[i11] = 5;
                i11++;
            }
        }
    }

    @Override // com.landicorp.robert.comm.encode.Encode
    public int EncodeData(short[] sArr, int i11, byte[] bArr, int i12) {
        return ACEncodeData(sArr, i11, bArr, i12);
    }

    @Override // com.landicorp.robert.comm.encode.Encode
    public int EncodeMuteStream(short[] sArr, int i11, int i12) {
        return ACEncodeMuteStream(sArr, i11, i12);
    }
}
