package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;
import com.landicorp.robert.comm.util.StringUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ReadFilesRecords extends BaseCommandCell {
    public byte[] fileName;
    public boolean isRestartRead;
    public byte readFileType;
    public BasicReaderListeners.ReadFilesOrRecordsListener readFilesOrRecordsListener;

    public ReadFilesRecords() {
        super("FC02");
        this.readFilesOrRecordsListener = null;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.ReadFilesOrRecordsListener readFilesOrRecordsListener = this.readFilesOrRecordsListener;
        if (readFilesOrRecordsListener != null) {
            readFilesOrRecordsListener.onReadSucc(this.respRawData);
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseDataNeedGoOn() {
        BasicReaderListeners.ReadFilesOrRecordsListener readFilesOrRecordsListener = this.readFilesOrRecordsListener;
        if (readFilesOrRecordsListener != null) {
            readFilesOrRecordsListener.onReadSuccNeedGoOn(this.respRawData);
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        this.ucP1 = Byte.valueOf(this.readFileType);
        if (this.isRestartRead) {
            this.ucP2 = (byte) 0;
        } else {
            this.ucP2 = (byte) 1;
        }
        byte[] bArr = this.fileName;
        if (bArr != null && bArr.length > 0) {
            this.map.put(BaseCommandCell.TAG_RAW_SEND_DATA, StringUtil.byte2HexStr(bArr));
        }
        return super.toBytes();
    }
}
