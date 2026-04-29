package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EFODF extends C28498EF {
    public static final byte[] EFODF_PATH = {80, 49};
    public static final String TAG = "SmartcardService ACE ARF";

    private byte[] decodeDER(byte[] bArr) throws PKCS15Exception {
        DERParser dERParser = new DERParser(bArr);
        while (!dERParser.isEndofBuffer()) {
            if (dERParser.parseTLV() == -89) {
                return dERParser.parsePathAttributes();
            }
            dERParser.skipTLVData();
        }
        return null;
    }

    public byte[] analyseFile(byte[] bArr) throws PKCS15Exception, SecureElementException {
        byte[] bArr2;
        Log.v("SmartcardService ACE ARF", "Analysing EF_ODF...");
        if (bArr != null) {
            int length = bArr.length;
            byte[] bArr3 = EFODF_PATH;
            bArr2 = new byte[length + bArr3.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(bArr3, 0, bArr2, bArr.length, bArr3.length);
        } else {
            bArr2 = EFODF_PATH;
        }
        if (selectFile(bArr2) == 36864) {
            return decodeDER(readBinary(0, -1));
        }
        throw new PKCS15Exception("EF_ODF not found!!");
    }

    public EFODF(SecureElement secureElement) {
        super(secureElement);
    }
}
