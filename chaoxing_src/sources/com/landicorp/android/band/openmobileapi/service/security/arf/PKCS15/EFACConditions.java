package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.security.ApduFilter;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AID_REF_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Hash_REF_DO;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EFACConditions extends C28498EF {
    public static final String TAG = "ACE ARF EF_ACConditions";
    private AID_REF_DO mAid_Ref_Do;
    private byte[] mData;

    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void decodeDER(byte[] bArr) throws PKCS15Exception {
        short[] sArrSaveContext;
        Hash_REF_DO hash_REF_DO;
        DERParser dERParser;
        DERParser dERParser2 = new DERParser(bArr);
        ChannelAccess channelAccess = new ChannelAccess();
        Hash_REF_DO hash_REF_DO2 = new Hash_REF_DO();
        if (dERParser2.isEndofBuffer()) {
            this.mSEHandle.putAccessRule(this.mAid_Ref_Do, hash_REF_DO2, channelAccess);
            return;
        }
        while (!dERParser2.isEndofBuffer()) {
            ChannelAccess channelAccess2 = new ChannelAccess();
            ChannelAccess.ACCESS access = ChannelAccess.ACCESS.ALLOWED;
            channelAccess2.setAccess(access, "");
            channelAccess2.setApduAccess(access);
            channelAccess2.setNFCEventAccess(access);
            channelAccess2.setUseApduFilter(false);
            if (dERParser2.parseTLV((byte) 48) > 0) {
                DERParser dERParser3 = new DERParser(dERParser2.getTLVData());
                try {
                    sArrSaveContext = dERParser3.saveContext();
                } catch (PKCS15Exception unused) {
                    sArrSaveContext = null;
                }
                try {
                    dERParser3.parseTLV((byte) 4);
                    byte[] tLVData = dERParser3.getTLVData();
                    if (tLVData.length != 20 && tLVData.length != 0) {
                        throw new PKCS15Exception("Invalid hash found!");
                    }
                    hash_REF_DO = new Hash_REF_DO(tLVData);
                } catch (PKCS15Exception unused2) {
                    hash_REF_DO = new Hash_REF_DO();
                    if (sArrSaveContext != null) {
                        dERParser3.restoreContext(sArrSaveContext);
                    }
                    if (!dERParser3.isEndofBuffer()) {
                        dERParser = new DERParser(dERParser3.getTLVData());
                        while (!dERParser.isEndofBuffer()) {
                        }
                    }
                    hash_REF_DO2 = hash_REF_DO;
                    this.mSEHandle.putAccessRule(this.mAid_Ref_Do, hash_REF_DO2, channelAccess2);
                }
                if (!dERParser3.isEndofBuffer() && dERParser3.parseTLV() == -96) {
                    dERParser = new DERParser(dERParser3.getTLVData());
                    while (!dERParser.isEndofBuffer()) {
                        byte tlv = dERParser.parseTLV();
                        if (tlv == -96) {
                            DERParser dERParser4 = new DERParser(dERParser.getTLVData());
                            byte tlv2 = dERParser4.parseTLV();
                            if (tlv2 == Byte.MIN_VALUE) {
                                channelAccess2.setApduAccess(dERParser4.getTLVData()[0] == 1 ? ChannelAccess.ACCESS.ALLOWED : ChannelAccess.ACCESS.DENIED);
                            } else {
                                if (tlv2 != -95) {
                                    throw new PKCS15Exception("Invalid element found!");
                                }
                                DERParser dERParser5 = new DERParser(dERParser4.getTLVData());
                                if (dERParser5.parseTLV() != 4) {
                                    throw new PKCS15Exception("Invalid element found!");
                                }
                                Vector vector = new Vector();
                                vector.add(new ApduFilter(dERParser5.getTLVData()));
                                while (!dERParser5.isEndofBuffer()) {
                                    if (dERParser5.parseTLV() == 4) {
                                        vector.add(new ApduFilter(dERParser5.getTLVData()));
                                    }
                                }
                                channelAccess2.setUseApduFilter(true);
                                channelAccess2.setApduFilter((ApduFilter[]) vector.toArray(new ApduFilter[vector.size()]));
                            }
                        } else {
                            if (tlv != -95) {
                                throw new PKCS15Exception("Invalid element found!");
                            }
                            DERParser dERParser6 = new DERParser(dERParser.getTLVData());
                            if (dERParser6.parseTLV() != Byte.MIN_VALUE) {
                                throw new PKCS15Exception("Invalid element found!");
                            }
                            channelAccess2.setNFCEventAccess(dERParser6.getTLVData()[0] == 1 ? ChannelAccess.ACCESS.ALLOWED : ChannelAccess.ACCESS.DENIED);
                        }
                    }
                }
                hash_REF_DO2 = hash_REF_DO;
            }
            this.mSEHandle.putAccessRule(this.mAid_Ref_Do, hash_REF_DO2, channelAccess2);
        }
    }

    public void addRestrictedHashes(byte[] bArr) {
        try {
            if (selectFile(bArr) != 36864) {
                Log.e(TAG, "EF_ACConditions not found!");
                return;
            }
            byte[] binary = readBinary(0, -1);
            this.mData = binary;
            decodeDER(binary);
        } catch (Exception e11) {
            Log.e(TAG, "Exception: " + e11.getMessage());
        }
    }

    public void addRestrictedHashesFromData(byte[] bArr) {
        try {
            Log.v(TAG, "Analysing cached EF_ACConditions data...");
            if (bArr == null) {
                Log.e(TAG, "EF_ACConditions data not available!");
            } else {
                this.mData = bArr;
                decodeDER(bArr);
            }
        } catch (Exception e11) {
            Log.e(TAG, "Exception: " + e11.getMessage());
        }
    }

    public byte[] getData() {
        return this.mData;
    }

    public EFACConditions(SecureElement secureElement, AID_REF_DO aid_ref_do) {
        super(secureElement);
        this.mData = null;
        this.mAid_Ref_Do = aid_ref_do;
    }
}
