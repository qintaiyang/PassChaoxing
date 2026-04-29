package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.robert.comm.util.StringUtil;
import com.landicorp.util.BERTLV;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PowerUpCard extends BaseCommandCell {
    public byte cardSlot;
    public BasicReaderListeners.PowerUpICCardListener powerUpICCardListener;

    public PowerUpCard() {
        super("FE02");
        this.powerUpICCardListener = null;
        this.ucP2 = (byte) 0;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        this.ucP1 = Byte.valueOf(this.cardSlot);
        return super.toBytes();
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        String strByte2HexStr;
        BERTLV bertlv = parseRespDataToMap().get(MPosTag.TAG_ICC_ATR);
        if (bertlv != null) {
            strByte2HexStr = StringUtil.byte2HexStr(bertlv.getValueBytes());
        } else {
            strByte2HexStr = null;
        }
        BasicReaderListeners.PowerUpICCardListener powerUpICCardListener = this.powerUpICCardListener;
        if (powerUpICCardListener != null) {
            powerUpICCardListener.onPowerUpICCardSucc(strByte2HexStr);
        }
    }
}
