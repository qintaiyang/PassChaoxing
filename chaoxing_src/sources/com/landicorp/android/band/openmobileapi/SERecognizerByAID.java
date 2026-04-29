package com.landicorp.android.band.openmobileapi;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import com.umeng.analytics.pro.C30836f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SERecognizerByAID extends SERecognizer {
    public static final int AID_MAX_LENGTH = 16;
    public static final int AID_MIN_LENGTH = 5;
    private static final String LOG_TAG = "SERecognizerByAID";
    private byte[] mAID;

    @Override // com.landicorp.android.band.openmobileapi.SERecognizer
    public boolean isMatching(Session session) throws IllegalArgumentException {
        if (session == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull(C30836f.f118337aC));
        }
        try {
            Channel channelOpenLogicalChannel = session.openLogicalChannel(this.mAID);
            if (channelOpenLogicalChannel == null) {
                return false;
            }
            channelOpenLogicalChannel.close();
            return true;
        } catch (Exception e11) {
            Log.e(LOG_TAG, "Catch general Exception", e11);
            return false;
        }
    }

    public SERecognizerByAID(byte[] bArr) throws IllegalArgumentException {
        if (bArr != null) {
            if (bArr.length >= 5 && bArr.length <= 16) {
                byte[] bArr2 = new byte[bArr.length];
                this.mAID = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                return;
            }
            throw new IllegalArgumentException(ErrorStrings.paramInvalidValue("aid"));
        }
        throw new IllegalArgumentException(ErrorStrings.paramNull("aid"));
    }
}
