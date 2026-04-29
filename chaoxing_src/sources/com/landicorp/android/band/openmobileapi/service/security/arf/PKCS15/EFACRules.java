package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AID_REF_DO;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EFACRules extends C28498EF {
    public static final byte[] DEFAULT_APP = new byte[0];
    public static final String TAG = "ACE ARF EF_ACRules";
    protected Map<String, byte[]> mAcConditionDataCache;

    private void decodeDER(byte[] bArr) throws PKCS15Exception {
        byte[] tLVData;
        int i11;
        DERParser dERParser = new DERParser(bArr);
        while (!dERParser.isEndofBuffer()) {
            dERParser.parseTLV((byte) 48);
            byte tlv = dERParser.parseTLV();
            if (tlv != -127) {
                i11 = 79;
                if (tlv == -126) {
                    tLVData = DEFAULT_APP;
                } else {
                    if (tlv != -96) {
                        throw new PKCS15Exception("[Parser] Unexpected ACRules entry");
                    }
                    dERParser.parseTLV((byte) 4);
                    tLVData = dERParser.getTLVData();
                }
            } else {
                tLVData = null;
                i11 = 192;
            }
            byte[] pathAttributes = dERParser.parsePathAttributes();
            if (pathAttributes != null) {
                String strBytesToString = Util.bytesToString(pathAttributes);
                EFACConditions eFACConditions = new EFACConditions(this.mSEHandle, new AID_REF_DO(i11, tLVData));
                if (this.mAcConditionDataCache.containsKey(strBytesToString)) {
                    eFACConditions.addRestrictedHashesFromData(this.mAcConditionDataCache.get(strBytesToString));
                } else {
                    eFACConditions.addRestrictedHashes(pathAttributes);
                    if (eFACConditions.getData() != null) {
                        this.mAcConditionDataCache.put(strBytesToString, eFACConditions.getData());
                    }
                }
            }
        }
    }

    public void analyseFile(byte[] bArr) throws PKCS15Exception, SecureElementException {
        Log.v(TAG, "Analysing EF_ACRules...");
        this.mAcConditionDataCache.clear();
        if (selectFile(bArr) != 36864) {
            throw new PKCS15Exception("EF_ACRules not found!!");
        }
        decodeDER(readBinary(0, -1));
    }

    public EFACRules(SecureElement secureElement) {
        super(secureElement);
        this.mAcConditionDataCache = new HashMap();
    }
}
