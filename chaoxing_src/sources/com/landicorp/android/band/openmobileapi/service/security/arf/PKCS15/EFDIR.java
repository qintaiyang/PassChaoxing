package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EFDIR extends C28498EF {
    public static final byte[] EFDIR_PATH = {63, 0, InterfaceC3877j.a.f7824c0, 0};
    public static final String TAG = "ACE ARF EF_Dir";

    private byte[] decodeDER(byte[] bArr, byte[] bArr2) throws PKCS15Exception {
        DERParser dERParser = new DERParser(bArr);
        dERParser.parseTLV(ASN1.TAG_ApplTemplate);
        dERParser.parseTLV(ASN1.TAG_ApplIdentifier);
        if (!Arrays.equals(dERParser.getTLVData(), bArr2)) {
            return null;
        }
        byte tlv = dERParser.parseTLV();
        if (tlv == 80) {
            dERParser.getTLVData();
            dERParser.parseTLV(ASN1.TAG_ApplPath);
        } else if (tlv != 81) {
            throw new PKCS15Exception("[Parser] Application Tag expected");
        }
        return dERParser.getTLVData();
    }

    public byte[] lookupAID(byte[] bArr) throws PKCS15Exception, SecureElementException {
        Log.v(TAG, "Analysing EF_DIR...");
        if (selectFile(EFDIR_PATH) != 36864) {
            throw new PKCS15Exception("EF_DIR not found!!");
        }
        short s11 = 1;
        byte[] bArr2 = null;
        while (s11 <= getFileNbRecords()) {
            short s12 = (short) (s11 + 1);
            byte[] bArrDecodeDER = decodeDER(readRecord(s11), bArr);
            if (bArrDecodeDER != null) {
                return bArrDecodeDER;
            }
            bArr2 = bArrDecodeDER;
            s11 = s12;
        }
        return bArr2;
    }

    public EFDIR(SecureElement secureElement) {
        super(secureElement);
    }
}
