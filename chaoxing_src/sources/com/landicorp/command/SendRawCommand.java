package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SendRawCommand extends BaseCommandCell {
    public byte cardSlot;
    public byte[] rawCommand;
    public BasicReaderListeners.SendRawDataListener sendRawDataListener;

    public SendRawCommand() {
        super("0000");
        this.sendRawDataListener = null;
        this.ucP2 = (byte) 0;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.SendRawDataListener sendRawDataListener = this.sendRawDataListener;
        if (sendRawDataListener != null) {
            sendRawDataListener.onSendRawDataSucc(this.respRawData);
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        return this.rawCommand;
    }
}
