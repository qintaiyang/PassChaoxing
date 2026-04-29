package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.annotation.SuppressLint;
import android.util.Log;
import com.landicorp.android.band.openmobileapi.internal.Util;
import com.landicorp.android.band.openmobileapi.service.security.arf.DERParser;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15.EF */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28498EF {
    public static final int APDU_SUCCESS = 36864;
    private static final int BUFFER_LEN = 253;

    /* renamed from: EF */
    private static final short f108337EF = 4;
    private static final short LINEAR_FIXED = 1;
    public static final String TAG = "SmartcardService ACE ARF";
    private static final short TRANSPARENT = 0;
    private static final short UNKNOWN = 255;
    private int mFileID;
    private short mFileNbRecords;
    private String mFilePath;
    private int mFileRecordSize;
    private int mFileSize;
    protected SecureElement mSEHandle;
    private short mFileType = 255;
    private short mFileStructure = 255;

    private void decodeFileProperties(byte[] bArr) throws SecureElementException {
        if (bArr != null) {
            if (bArr[0] == 98) {
                decodeUSIMFileProps(bArr);
            } else {
                decodeSIMFileProps(bArr);
            }
        }
    }

    private void decodeSIMFileProps(byte[] bArr) throws SecureElementException {
        if (bArr == null || bArr.length < 15) {
            throw new SecureElementException("Invalid Response data");
        }
        if (((short) (bArr[6] & 255)) == 4) {
            this.mFileType = (short) 4;
        } else {
            this.mFileType = (short) 255;
        }
        byte b11 = bArr[13];
        if (((short) (b11 & 255)) == 0) {
            this.mFileStructure = (short) 0;
        } else if (((short) (b11 & 255)) == 1) {
            this.mFileStructure = (short) 1;
        } else {
            this.mFileStructure = (short) 255;
        }
        int i11 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        this.mFileSize = i11;
        if (this.mFileType != 4 || this.mFileStructure == 0) {
            return;
        }
        int i12 = bArr[14] & 255;
        this.mFileRecordSize = i12;
        this.mFileNbRecords = (short) (i11 / i12);
    }

    private void decodeUSIMFileProps(byte[] bArr) throws SecureElementException {
        try {
            DERParser dERParser = new DERParser(bArr);
            dERParser.parseTLV((byte) 98);
            while (!dERParser.isEndofBuffer()) {
                byte tlv = dERParser.parseTLV();
                if (tlv == Byte.MIN_VALUE) {
                    byte[] tLVData = dERParser.getTLVData();
                    if (tLVData != null && tLVData.length >= 2) {
                        this.mFileSize = (tLVData[1] & 255) | ((tLVData[0] & 255) << 8);
                    }
                } else if (tlv != -126) {
                    dERParser.skipTLVData();
                } else {
                    byte[] tLVData2 = dERParser.getTLVData();
                    if (tLVData2 != null && tLVData2.length >= 2) {
                        byte b11 = tLVData2[0];
                        if (((short) (b11 & 7)) == 1) {
                            this.mFileStructure = (short) 0;
                        } else if (((short) (b11 & 7)) == 2) {
                            this.mFileStructure = (short) 1;
                        } else {
                            this.mFileStructure = (short) 255;
                        }
                        if (((short) (b11 & 56)) == 56) {
                            this.mFileType = (short) 255;
                        } else {
                            this.mFileType = (short) 4;
                        }
                        if (tLVData2.length == 5) {
                            this.mFileRecordSize = tLVData2[3] & 255;
                            this.mFileNbRecords = (short) (tLVData2[4] & 255);
                        }
                    }
                }
            }
        } catch (Exception unused) {
            throw new SecureElementException("Invalid GetResponse");
        }
    }

    public int getFileId() {
        return this.mFileID;
    }

    public short getFileNbRecords() throws SecureElementException {
        short s11 = this.mFileNbRecords;
        if (s11 >= 0) {
            return s11;
        }
        throw new SecureElementException("Incorrect file type");
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public byte[] readBinary(int i11, int i12) throws SecureElementException {
        int i13 = this.mFileSize;
        if (i13 == 0) {
            return null;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        if (this.mFileType != 4) {
            throw new SecureElementException("Incorrect file type");
        }
        if (this.mFileStructure != 0) {
            throw new SecureElementException("Incorrect file structure");
        }
        byte[] bArr = new byte[i12];
        byte[] bArr2 = new byte[5];
        bArr2[1] = -80;
        int i14 = 0;
        while (i12 != 0) {
            int i15 = 253;
            if (i12 < 253) {
                i15 = i12;
            }
            Log.d("SmartcardService ACE ARF", "ReadBinary [" + i11 + ".." + i15 + "b]");
            bArr2[2] = (byte) (i11 >> 8);
            bArr2[3] = (byte) i11;
            bArr2[4] = (byte) i15;
            System.arraycopy(this.mSEHandle.exchangeAPDU(this, bArr2), 0, bArr, i14, i15);
            i12 -= i15;
            i11 += i15;
            i14 += i15;
        }
        return bArr;
    }

    @SuppressLint({"NewApi"})
    public byte[] readRecord(short s11) throws SecureElementException {
        if (this.mFileType != 4) {
            throw new SecureElementException("Incorrect file type");
        }
        if (this.mFileStructure != 1) {
            throw new SecureElementException("Incorrect file structure");
        }
        if (s11 < 0 || s11 > this.mFileNbRecords) {
            throw new SecureElementException("Incorrect record number");
        }
        Log.d("SmartcardService ACE ARF", "ReadRecord [" + ((int) s11) + "/" + this.mFileRecordSize + "b]");
        return Arrays.copyOf(this.mSEHandle.exchangeAPDU(this, new byte[]{0, -78, (byte) s11, 4, (byte) this.mFileRecordSize}), this.mFileRecordSize);
    }

    public int selectFile(byte[] bArr) throws SecureElementException {
        int i11;
        if (bArr == null || bArr.length == 0 || bArr.length % 2 != 0) {
            throw new SecureElementException("Incorrect path");
        }
        int length = bArr.length;
        if (this.mSEHandle.getSeInterface() != 1 || length <= 2) {
            this.mFilePath = "";
            i11 = 0;
        } else {
            i11 = length - 2;
            this.mFilePath = Util.bytesToString(bArr, 0, i11, "");
        }
        byte[] bArr2 = new byte[7];
        bArr2[1] = -92;
        bArr2[3] = 4;
        bArr2[4] = 2;
        this.mFileType = (short) 255;
        this.mFileStructure = (short) 255;
        this.mFileSize = 0;
        this.mFileRecordSize = 0;
        this.mFileNbRecords = (short) 0;
        byte[] bArrExchangeAPDU = null;
        while (i11 < length) {
            int i12 = ((bArr[i11] & 255) << 8) | (bArr[i11 + 1] & 255);
            this.mFileID = i12;
            bArr2[5] = (byte) (i12 >> 8);
            bArr2[6] = (byte) i12;
            bArrExchangeAPDU = this.mSEHandle.exchangeAPDU(this, bArr2);
            int i13 = bArrExchangeAPDU[bArrExchangeAPDU.length - 2] & 255;
            if (i13 != 98 && i13 != 99 && i13 != 144 && i13 != 145) {
                return (i13 << 8) | (bArrExchangeAPDU[bArrExchangeAPDU.length - 1] & 255);
            }
            i11 += 2;
        }
        decodeFileProperties(bArrExchangeAPDU);
        if (this.mFileNbRecords == 0) {
            Log.d("SmartcardService ACE ARF", "SelectFile [" + this.mFileSize + "b]");
            return 36864;
        }
        Log.d("SmartcardService ACE ARF", "SelectFile [" + ((int) this.mFileNbRecords) + "*" + this.mFileRecordSize + "b]");
        return 36864;
    }

    public C28498EF(SecureElement secureElement) {
        this.mSEHandle = secureElement;
    }
}
