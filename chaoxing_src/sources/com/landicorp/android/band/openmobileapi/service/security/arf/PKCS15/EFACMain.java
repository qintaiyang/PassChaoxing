package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EFACMain extends C28498EF {
    public static final short REFRESH_TAG_LEN = 8;
    public static final String TAG = "ACE ARF EF_ACMain";
    private byte[] mACMainPath;

    private byte[] decodeDER(byte[] bArr) throws PKCS15Exception {
        DERParser dERParser = new DERParser(bArr);
        dERParser.parseTLV((byte) 48);
        if (dERParser.parseTLV((byte) 4) != 8) {
            throw new PKCS15Exception("[Parser] RefreshTag length not valid");
        }
        byte[] tLVData = dERParser.getTLVData();
        if (Arrays.equals(tLVData, this.mSEHandle.getRefreshTag())) {
            return null;
        }
        this.mSEHandle.setRefreshTag(tLVData);
        return dERParser.parsePathAttributes();
    }

    public byte[] analyseFile() throws PKCS15Exception, SecureElementException {
        Log.v(TAG, "Analysing EF_ACMain...");
        if (selectFile(this.mACMainPath) == 36864) {
            return decodeDER(readBinary(0, -1));
        }
        throw new PKCS15Exception("EF_ACMain not found!");
    }

    public EFACMain(SecureElement secureElement, byte[] bArr) {
        super(secureElement);
        this.mACMainPath = bArr;
    }
}
