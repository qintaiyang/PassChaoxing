package com.landicorp.tms_for_noack;

import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_CRC16 {
    private int gPloy = LDDeviceOperatorMessage.MSG_RESPONSE_DELETE_CONSUME_RECORD;

    public short getCrc(byte[] bArr) {
        short s11 = -1;
        for (byte b11 : bArr) {
            s11 = (short) (s11 ^ (b11 << 8));
            for (int i11 = 0; i11 < 8; i11++) {
                s11 = (short) ((32768 & s11) != 0 ? (s11 << 1) ^ LDDeviceOperatorMessage.MSG_RESPONSE_DELETE_CONSUME_RECORD : s11 << 1);
            }
        }
        return s11;
    }
}
