package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.robert.comm.util.StringUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SEL78ReadPage extends BaseCommandCell {
    public byte page;
    public BasicReaderListeners.ReadSEL78PageListener readSEL78PageListener;

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        this.ucP1 = (byte) 5;
        this.ucP2 = (byte) 0;
        this.map.put(BaseCommandCell.TAG_RAW_SEND_DATA, StringUtil.byte2HexStr(new byte[]{this.page}));
        return super.toBytes();
    }

    public SEL78ReadPage() {
        super("FE05");
        this.page = (byte) 0;
        this.readSEL78PageListener = null;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.ReadSEL78PageListener readSEL78PageListener;
        byte[] bArr = this.respRawData;
        if (bArr == null || bArr.length != 4 || (readSEL78PageListener = this.readSEL78PageListener) == null) {
            return;
        }
        readSEL78PageListener.onReadSel78PageSucc(bArr);
    }
}
