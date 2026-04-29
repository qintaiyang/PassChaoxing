package com.landicorp.android.band.emv;

import com.landicorp.android.band.emv.bean.LDEMVTradeRecord;
import com.landicorp.android.band.services.LDEMVInterface;
import com.landicorp.util.ByteUtils;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetEMVLogOperator {
    private String mAID;
    private LDEMVInterface mProxy;

    public String getAID() {
        return this.mAID;
    }

    public void setAID(String str) {
        this.mAID = str;
    }

    public List<LDEMVTradeRecord> start() {
        String str = this.mAID;
        if (str != null) {
            this.mProxy.emvAddAidItem(ByteUtils.hex2byte(str), 0);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        List<LDEMVTradeRecord> listGenerateCandidateAIDsFromLandiBytes = this.mProxy.emvGetTradeLog(byteArrayOutputStream) != 0 ? null : LDEMVTradeRecord.generateCandidateAIDsFromLandiBytes(byteArrayOutputStream.toByteArray());
        this.mProxy.emvStop();
        return listGenerateCandidateAIDsFromLandiBytes;
    }

    public LDGetEMVLogOperator(LDEMVInterface lDEMVInterface) {
        this.mProxy = lDEMVInterface;
        lDEMVInterface.emvInit();
    }
}
