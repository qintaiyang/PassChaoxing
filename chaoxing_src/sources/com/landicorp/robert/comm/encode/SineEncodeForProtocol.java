package com.landicorp.robert.comm.encode;

import com.landicorp.robert.comm.setting.CSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SineEncodeForProtocol extends SquareEncodeForProtocol {
    @Override // com.landicorp.robert.comm.encode.SquareEncode
    public void initWaveBuffer(int i11) {
        this.bit1_1 = new short[i11];
        this.bit1_2 = new short[i11];
        this.bit0_1 = new short[i11];
        this.bit0_2 = new short[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.bit1_1[i12] = (short) (Math.sin((i12 / i11) * 6.283185307179586d) * 32767.0d);
            this.bit1_2[i12] = (short) (-this.bit1_1[i12]);
        }
        for (int i13 = 0; i13 < i11; i13++) {
            this.bit0_1[i13] = (short) (Math.sin((i13 / i11) * 3.141592653589793d) * 32767.0d);
            this.bit0_2[i13] = (short) (-this.bit0_1[i13]);
        }
    }

    public SineEncodeForProtocol(CSetting cSetting) {
        super(cSetting);
    }
}
