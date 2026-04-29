package com.landicorp.android.band.emv.interfaces;

import android.os.Bundle;
import com.landicorp.android.band.emv.bean.LDCandidateAID;
import com.landicorp.android.band.emv.bean.LDCardHolderAuthenticationData;
import com.landicorp.android.band.emv.bean.LDIssueData;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface LDEMVFlowListener {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CompleteCardholderAuthenticationListener {
        void onCompleteCardholderAuthentication();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CompleteOnlineAuthenticationListener {
        void onCompleteOnlineAuthentication(LDIssueData lDIssueData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CompleteSelectApplicationListener {
        void onCompleteSelectionApplication(LDCandidateAID lDCandidateAID);
    }

    void onEMVFailed(int i11, String str);

    void onEMVSuccess(Bundle bundle);

    void onRequestCardholderAuthentication(LDCardHolderAuthenticationData lDCardHolderAuthenticationData, CompleteCardholderAuthenticationListener completeCardholderAuthenticationListener);

    void onRequestOnlineAuthentication(byte[] bArr, CompleteOnlineAuthenticationListener completeOnlineAuthenticationListener);

    void onRequestSelectApplication(List<LDCandidateAID> list, CompleteSelectApplicationListener completeSelectApplicationListener);
}
