package com.landicorp.robert.comm.encode;

import com.landicorp.robert.comm.setting.CSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SquareEncodeForProtocol extends SquareEncode {
    protected final int SINE_WAVE_SIZE;
    protected short[] mSineWave;

    @Override // com.landicorp.robert.comm.encode.SquareEncode, com.landicorp.robert.comm.encode.Encode
    public int EncodeData(short[] sArr, int i11, byte[] bArr, int i12) {
        if (bArr.length >= 2 && bArr[1] == 80) {
            i11 = EncodeSineWave(sArr, i11, i12);
        }
        return super.EncodeData(sArr, i11, bArr, i12);
    }

    @Override // com.landicorp.robert.comm.encode.SquareEncode, com.landicorp.robert.comm.encode.Encode
    public int LengthOfEncodeData(byte[] bArr) {
        return ((bArr.length < 2 || bArr[1] != 80) ? 0 : this.mSineWave.length) + super.LengthOfEncodeData(bArr);
    }

    public int EncodeSineWave(short[] sArr, int i11, int i12) {
        short[] sArr2 = this.mSineWave;
        System.arraycopy(sArr2, 0, sArr, i11, sArr2.length);
        return i11 + this.mSineWave.length;
    }

    public SquareEncodeForProtocol(CSetting cSetting) {
        super(cSetting);
        this.SINE_WAVE_SIZE = 13200;
        this.mSineWave = new short[13200];
        for (int i11 = 0; i11 < 13200; i11++) {
            int i12 = i11 % 4;
            if (i12 == 0) {
                this.mSineWave[i11] = 0;
            } else if (i12 == 1) {
                this.mSineWave[i11] = 30000;
            } else if (i12 == 2) {
                this.mSineWave[i11] = 0;
            } else {
                this.mSineWave[i11] = -30000;
            }
        }
    }
}
