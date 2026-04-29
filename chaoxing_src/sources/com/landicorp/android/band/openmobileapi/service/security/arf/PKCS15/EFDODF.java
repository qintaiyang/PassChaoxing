package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EFDODF extends C28498EF {
    public static final String AC_OID = "1.2.840.114283.200.1.1";
    public static final String TAG = "ACE ARF EF_DODF";

    private byte[] decodeDER(byte[] bArr) throws PKCS15Exception {
        DERParser dERParser = new DERParser(bArr);
        while (!dERParser.isEndofBuffer()) {
            if (dERParser.parseTLV() == -95) {
                dERParser.parseTLV((byte) 48);
                dERParser.skipTLVData();
                dERParser.parseTLV((byte) 48);
                dERParser.skipTLVData();
                byte tlv = dERParser.parseTLV();
                if (tlv == -96) {
                    dERParser.skipTLVData();
                    tlv = dERParser.parseTLV();
                }
                if (tlv != -95) {
                    throw new PKCS15Exception("[Parser] OID Tag expected");
                }
                dERParser.parseTLV((byte) 48);
                short[] sArrSaveContext = dERParser.saveContext();
                if (dERParser.parseOID().compareTo(AC_OID) == 0) {
                    return dERParser.parsePathAttributes();
                }
                dERParser.restoreContext(sArrSaveContext);
                dERParser.skipTLVData();
            } else {
                dERParser.skipTLVData();
            }
        }
        return null;
    }

    public byte[] analyseFile(byte[] bArr) throws PKCS15Exception, SecureElementException {
        Log.v(TAG, "Analysing EF_DODF...");
        if (selectFile(bArr) == 36864) {
            return decodeDER(readBinary(0, -1));
        }
        throw new PKCS15Exception("EF_DODF not found!");
    }

    public EFDODF(SecureElement secureElement) {
        super(secureElement);
    }
}
