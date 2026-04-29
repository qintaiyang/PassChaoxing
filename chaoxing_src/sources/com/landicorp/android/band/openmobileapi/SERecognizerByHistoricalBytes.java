package com.landicorp.android.band.openmobileapi;

import com.landicorp.android.band.openmobileapi.internal.ErrorStrings;
import com.landicorp.android.band.openmobileapi.internal.HistoricalBytesUtilities;
import com.umeng.analytics.pro.C30836f;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SERecognizerByHistoricalBytes extends SERecognizer {
    public static final int HISTORICAL_BYTES_MAX_LENGTH = 15;
    public static final int HISTORICAL_BYTES_MIN_LENGTH = 0;
    private byte[] mHistBytes;

    @Override // com.landicorp.android.band.openmobileapi.SERecognizer
    public boolean isMatching(Session session) throws IllegalArgumentException {
        if (session == null) {
            throw new IllegalArgumentException(ErrorStrings.paramNull(C30836f.f118337aC));
        }
        return Arrays.equals(this.mHistBytes, HistoricalBytesUtilities.getHistBytes(session.getATR()));
    }

    public SERecognizerByHistoricalBytes(byte[] bArr) throws IllegalArgumentException {
        if (bArr != null) {
            if (bArr.length >= 0 && bArr.length <= 15) {
                byte[] bArr2 = new byte[bArr.length];
                this.mHistBytes = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                return;
            }
            throw new IllegalArgumentException(ErrorStrings.paramInvalidArrayLength("values"));
        }
        throw new IllegalArgumentException(ErrorStrings.paramNull("values"));
    }
}
