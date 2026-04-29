package com.landicorp.android.band.emv;

import com.landicorp.android.band.emv.bean.LDCandidateAID;
import com.landicorp.android.band.emv.bean.LDCardHolderAuthenticationData;
import com.landicorp.android.band.emv.bean.LDEMVAccountInfo;
import com.landicorp.android.band.services.LDEMVInterface;
import com.landicorp.android.band.utils.DateUtils;
import com.landicorp.util.ByteUtils;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVGetInfoOperator {
    private String mAID;
    private List<LDCandidateAID> mLDCandidateAIDs;
    private LDEMVInterface mProxy;

    private LDEMVAccountInfo getAssignAIDInfo() {
        int i11;
        LDEMVAccountInfo lDEMVAccountInfo = new LDEMVAccountInfo();
        if (this.mAID != null) {
            Iterator<LDCandidateAID> it = this.mLDCandidateAIDs.iterator();
            i11 = 1;
            while (it.hasNext() && !Arrays.equals(it.next().getAID(), ByteUtils.hex2byte(this.mAID))) {
                i11++;
            }
        } else {
            i11 = 1;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iEmvContinueTrade = this.mProxy.emvContinueTrade(i11, byteArrayOutputStream);
        if (iEmvContinueTrade != 1) {
            if (iEmvContinueTrade == 2) {
                LDCardHolderAuthenticationData lDCardHolderAuthenticationData = new LDCardHolderAuthenticationData();
                try {
                    lDCardHolderAuthenticationData.generateFromLandiBytes(byteArrayOutputStream.toByteArray());
                    lDEMVAccountInfo.setPan(lDCardHolderAuthenticationData.getPan());
                    lDEMVAccountInfo.setPanSN(lDCardHolderAuthenticationData.getPanSN());
                    lDEMVAccountInfo.setExpireDate(lDCardHolderAuthenticationData.getExpireDate());
                    lDEMVAccountInfo.setOfflineBalance(lDCardHolderAuthenticationData.getOfflineBalance());
                    lDEMVAccountInfo.setSecondTrackData(lDCardHolderAuthenticationData.getSecondTrackData());
                    lDEMVAccountInfo.setCurrencyCode(lDCardHolderAuthenticationData.getCurrencyCode());
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    if (this.mProxy.emvGetDolData(ByteUtils.hex2byte("9F269F279F109F379F36959a9c9F025F2A829F1A9F039F339F349F359F1E849F099F41"), byteArrayOutputStream2) == 0) {
                        lDEMVAccountInfo.setField55Data(byteArrayOutputStream2.toByteArray());
                        return lDEMVAccountInfo;
                    }
                } catch (Exception unused) {
                }
            } else if (iEmvContinueTrade != 4 && iEmvContinueTrade != 255) {
                return lDEMVAccountInfo;
            }
        }
        return null;
    }

    public String getAID() {
        return this.mAID;
    }

    public void setAID(String str) {
        this.mAID = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LDEMVAccountInfo start() {
        LDEMVAccountInfo assignAIDInfo;
        byte[] bArrHex2byte = ByteUtils.hex2byte(DateUtils.currentDateWithFormat("yyMMddHHmmss"));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (this.mProxy.emvStartTrade(0, 0, bArrHex2byte, 0, byteArrayOutputStream) != 4) {
            assignAIDInfo = null;
        } else {
            List<LDCandidateAID> candidateAIDs = getCandidateAIDs(byteArrayOutputStream);
            this.mLDCandidateAIDs = candidateAIDs;
            if (candidateAIDs != null) {
                assignAIDInfo = getAssignAIDInfo();
            }
        }
        this.mProxy.emvStop();
        return assignAIDInfo;
    }

    public LDEMVGetInfoOperator(LDEMVInterface lDEMVInterface) {
        this.mProxy = lDEMVInterface;
        lDEMVInterface.emvInit();
    }

    private List<LDCandidateAID> getCandidateAIDs(ByteArrayOutputStream byteArrayOutputStream) {
        return LDCandidateAID.generateCandidateAIDsFromLandiBytes(byteArrayOutputStream.toByteArray());
    }
}
