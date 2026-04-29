package com.landicorp.android.band.emv;

import android.os.Bundle;
import android.util.Base64;
import com.landicorp.android.band.emv.bean.EMVConstant;
import com.landicorp.android.band.emv.bean.LDCandidateAID;
import com.landicorp.android.band.emv.bean.LDCardHolderAuthenticationData;
import com.landicorp.android.band.emv.bean.LDIssueData;
import com.landicorp.android.band.emv.interfaces.LDEMVFlowListener;
import com.landicorp.android.band.services.LDEMVInterface;
import com.landicorp.android.band.utils.DateUtils;
import com.landicorp.util.ByteUtils;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVTradeOperator implements LDEMVFlowListener.CompleteSelectApplicationListener, LDEMVFlowListener.CompleteCardholderAuthenticationListener, LDEMVFlowListener.CompleteOnlineAuthenticationListener {
    private String mAID;
    private String mAmount;
    private LDCardHolderAuthenticationData mCardHolderAuthenticationData;
    private LDEMVFlowListener.CompleteCardholderAuthenticationListener mCompleteCardholderAuthenticationListener;
    private LDEMVFlowListener.CompleteOnlineAuthenticationListener mCompleteOnlineAuthenticationListener;
    private LDEMVFlowListener.CompleteSelectApplicationListener mComplteSelectApplicationListener;
    private LDEMVFlowListener mEMVFlowListener;
    private List<LDCandidateAID> mLDCandidateAIDs;
    private LDEMVInterface mProxy;
    private int transType;

    private void doProcessEMVFailed(int i11) {
        this.mProxy.emvStop();
        this.mEMVFlowListener.onEMVFailed(i11, null);
    }

    private void doProcessSecondIssueSuccess(byte[] bArr) {
        byte[] bArrHex2byte = ByteUtils.hex2byte("9f279f369f37959a9c");
        byte[] bArrHex2byte2 = ByteUtils.hex2byte("9f269f109f379f36959a829f1a9f339f1e");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bundle bundle = new Bundle();
        int iEmvGetDolData = this.mProxy.emvGetDolData(bArrHex2byte, byteArrayOutputStream);
        if (iEmvGetDolData != 0) {
            if (iEmvGetDolData != 255) {
                return;
            }
            doProcessEMVFailed(iEmvGetDolData);
            return;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        int iEmvGetDolData2 = this.mProxy.emvGetDolData(bArrHex2byte2, byteArrayOutputStream2);
        if (iEmvGetDolData2 != 0) {
            if (iEmvGetDolData2 != 255) {
                return;
            }
            doProcessEMVFailed(iEmvGetDolData);
            return;
        }
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        this.mProxy.emvStop();
        bundle.putString(EMVConstant.TCICC55, new String(Base64.decode(ByteUtils.byteArray2HexString(byteArray), 2)));
        bundle.putString(EMVConstant.SCPICC55, new String(Base64.decode(String.valueOf(ByteUtils.byteArray2HexString(byteArray2)) + ByteUtils.byteArray2HexString(bArr), 2)));
        this.mEMVFlowListener.onEMVSuccess(bundle);
    }

    private void doRequestOnlineProcess() {
        byte[] bArrHex2byte = ByteUtils.hex2byte("9F269F279F109F379F36959a9c9F025F2A829F1A9F039F339F349F359F1E849F099F41");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iEmvGetDolData = this.mProxy.emvGetDolData(bArrHex2byte, byteArrayOutputStream);
        if (iEmvGetDolData == 0) {
            this.mEMVFlowListener.onRequestOnlineAuthentication(byteArrayOutputStream.toByteArray(), getCompleteOnlineAuthenticationListener());
        } else {
            if (iEmvGetDolData != 255) {
                return;
            }
            doProcessEMVFailed(iEmvGetDolData);
        }
    }

    private void setCompleteCardholderAuthenticationListener(LDEMVFlowListener.CompleteCardholderAuthenticationListener completeCardholderAuthenticationListener) {
        this.mCompleteCardholderAuthenticationListener = completeCardholderAuthenticationListener;
    }

    private void setCompleteOnlineAuthenticationListener(LDEMVFlowListener.CompleteOnlineAuthenticationListener completeOnlineAuthenticationListener) {
        this.mCompleteOnlineAuthenticationListener = completeOnlineAuthenticationListener;
    }

    private void setComplteSelectApplicationListener(LDEMVFlowListener.CompleteSelectApplicationListener completeSelectApplicationListener) {
        this.mComplteSelectApplicationListener = completeSelectApplicationListener;
    }

    public String getAID() {
        return this.mAID;
    }

    public String getAmount() {
        return this.mAmount;
    }

    public LDEMVFlowListener.CompleteCardholderAuthenticationListener getCompleteCardholderAuthenticationListener() {
        return this.mCompleteCardholderAuthenticationListener;
    }

    public LDEMVFlowListener.CompleteOnlineAuthenticationListener getCompleteOnlineAuthenticationListener() {
        return this.mCompleteOnlineAuthenticationListener;
    }

    public LDEMVFlowListener.CompleteSelectApplicationListener getComplteSelectApplicationListener() {
        return this.mComplteSelectApplicationListener;
    }

    public LDEMVFlowListener getEMVFlowListener() {
        return this.mEMVFlowListener;
    }

    public void interrupt() {
        doProcessEMVFailed(255);
    }

    @Override // com.landicorp.android.band.emv.interfaces.LDEMVFlowListener.CompleteOnlineAuthenticationListener
    public void onCompleteOnlineAuthentication(LDIssueData lDIssueData) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iEmvSecondIssuance = this.mProxy.emvSecondIssuance(lDIssueData.toLandiBytes(), byteArrayOutputStream);
        if (iEmvSecondIssuance == 0) {
            doProcessSecondIssueSuccess(byteArrayOutputStream.toByteArray());
        } else if (iEmvSecondIssuance == 1 || iEmvSecondIssuance == 255) {
            doProcessEMVFailed(iEmvSecondIssuance);
        }
    }

    @Override // com.landicorp.android.band.emv.interfaces.LDEMVFlowListener.CompleteSelectApplicationListener
    public void onCompleteSelectionApplication(LDCandidateAID lDCandidateAID) {
        Iterator<LDCandidateAID> it = this.mLDCandidateAIDs.iterator();
        int i11 = 1;
        while (it.hasNext() && !Arrays.equals(it.next().getAID(), lDCandidateAID.getAID())) {
            i11++;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iEmvContinueTrade = this.mProxy.emvContinueTrade(i11, byteArrayOutputStream);
        if (iEmvContinueTrade != 1) {
            if (iEmvContinueTrade == 2) {
                doRequestCardholderAuthentication(byteArrayOutputStream);
                return;
            } else if (iEmvContinueTrade == 4) {
                doRequestSelectAID(byteArrayOutputStream);
                return;
            } else if (iEmvContinueTrade != 255) {
                return;
            }
        }
        doProcessEMVFailed(iEmvContinueTrade);
    }

    public void setAID(String str) {
        this.mAID = str;
    }

    public void setAmount(String str) {
        this.mAmount = str;
    }

    public void setEMVFlowListener(LDEMVFlowListener lDEMVFlowListener) {
        this.mEMVFlowListener = lDEMVFlowListener;
    }

    public void setTransType(int i11) {
        this.transType = i11;
    }

    public void start() {
        int i11 = this.transType;
        int i12 = Integer.parseInt(getAmount()) * 100;
        byte[] bArrHex2byte = ByteUtils.hex2byte(DateUtils.currentDateWithFormat("yyMMddHHmmss"));
        int iEmvAddAidItem = this.mProxy.emvAddAidItem(ByteUtils.hexString2ByteArray(getAID()), 0);
        if (iEmvAddAidItem != 0) {
            if (iEmvAddAidItem != 255) {
                return;
            }
            doProcessEMVFailed(iEmvAddAidItem);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iEmvStartTrade = this.mProxy.emvStartTrade(i11, i12, bArrHex2byte, 1, byteArrayOutputStream);
        if (iEmvStartTrade == 1 || iEmvStartTrade == 255 || iEmvStartTrade == 3) {
            doProcessEMVFailed(iEmvStartTrade);
        } else {
            if (iEmvStartTrade != 4) {
                return;
            }
            doRequestSelectAID(byteArrayOutputStream);
        }
    }

    public LDEMVTradeOperator(LDEMVInterface lDEMVInterface) {
        this.mProxy = lDEMVInterface;
        setComplteSelectApplicationListener(this);
        setCompleteCardholderAuthenticationListener(this);
        setCompleteOnlineAuthenticationListener(this);
        this.mProxy.emvInit();
    }

    private void doRequestCardholderAuthentication(ByteArrayOutputStream byteArrayOutputStream) {
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        LDCardHolderAuthenticationData lDCardHolderAuthenticationData = new LDCardHolderAuthenticationData();
        this.mCardHolderAuthenticationData = lDCardHolderAuthenticationData;
        try {
            lDCardHolderAuthenticationData.generateFromLandiBytes(byteArray);
            this.mEMVFlowListener.onRequestCardholderAuthentication(this.mCardHolderAuthenticationData, getCompleteCardholderAuthenticationListener());
        } catch (Exception unused) {
            doProcessEMVFailed(255);
        }
    }

    private void doRequestSelectAID(ByteArrayOutputStream byteArrayOutputStream) {
        List<LDCandidateAID> listGenerateCandidateAIDsFromLandiBytes = LDCandidateAID.generateCandidateAIDsFromLandiBytes(byteArrayOutputStream.toByteArray());
        this.mLDCandidateAIDs = listGenerateCandidateAIDsFromLandiBytes;
        this.mEMVFlowListener.onRequestSelectApplication(listGenerateCandidateAIDsFromLandiBytes, getComplteSelectApplicationListener());
    }

    @Override // com.landicorp.android.band.emv.interfaces.LDEMVFlowListener.CompleteCardholderAuthenticationListener
    public void onCompleteCardholderAuthentication() {
        doRequestOnlineProcess();
    }
}
