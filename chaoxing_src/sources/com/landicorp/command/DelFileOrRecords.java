package com.landicorp.command;

import com.landicorp.bandBase.BaseCommandCell;
import com.landicorp.bandBase.BasicReaderListeners;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DelFileOrRecords extends BaseCommandCell {
    public BasicReaderListeners.DelFilesOrRecordsListener delFilesOrRecordsListener;
    public boolean isRestartRead;
    public byte readFileType;

    public DelFileOrRecords() {
        super("FC03");
        this.delFilesOrRecordsListener = null;
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public void processResponseData() {
        BasicReaderListeners.DelFilesOrRecordsListener delFilesOrRecordsListener = this.delFilesOrRecordsListener;
        if (delFilesOrRecordsListener != null) {
            delFilesOrRecordsListener.onDelSucc();
        }
    }

    @Override // com.landicorp.bandBase.BaseCommandCell
    public byte[] toBytes() {
        this.ucP1 = Byte.valueOf(this.readFileType);
        this.ucP2 = (byte) 0;
        return super.toBytes();
    }
}
