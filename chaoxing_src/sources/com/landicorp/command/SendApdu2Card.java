package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.robert.comm.util.StringUtil;
import com.landicorp.util.BERTLV;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SendApdu2Card extends BaseCommandCell {
    public byte[] apdu;
    public byte cardSlot;
    public BasicReaderListeners.SendAPDUListener sendAPDUListener;

    public SendApdu2Card() {
        super("FE03");
        this.sendAPDUListener = null;
        this.ucP2 = (byte) 0;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        this.ucP1 = Byte.valueOf(this.cardSlot);
        byte[] bArr = this.apdu;
        if (bArr != null && bArr.length > 0) {
            this.map.put(MPosTag.TAG_APDU_CMD, StringUtil.byte2HexStr(bArr));
        }
        return super.toBytes();
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        byte[] valueBytes;
        BERTLV bertlv = parseRespDataToMap().get(MPosTag.TAG_APDU_RESP);
        if (bertlv != null && bertlv.getValueBytes().length > 0) {
            valueBytes = bertlv.getValueBytes();
        } else {
            valueBytes = null;
        }
        BasicReaderListeners.SendAPDUListener sendAPDUListener = this.sendAPDUListener;
        if (sendAPDUListener != null) {
            sendAPDUListener.onSendAPDUSucc(valueBytes);
        }
    }
}
