package com.landicorp.android.band.openmobileapi.service.security.arf;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15.PKCS15Exception;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DERParser {
    public static final String TAG = "AccessControl";
    private byte[] mDERBuffer;
    private short mDERIndex;
    private short mDERSize;
    private short mTLVDataSize;

    private int readIntBase128() {
        byte b11;
        int i11 = 0;
        do {
            byte[] bArr = this.mDERBuffer;
            short s11 = this.mDERIndex;
            b11 = bArr[s11];
            i11 = (i11 << 7) + (b11 & Byte.MAX_VALUE);
            this.mDERIndex = (short) (s11 + 1);
        } while ((b11 & 128) != 0);
        return i11;
    }

    public String parseOID() throws PKCS15Exception {
        if (parseTLV((byte) 6) == 0) {
            throw new PKCS15Exception("[Parser] OID Length is null");
        }
        int i11 = this.mDERIndex + this.mTLVDataSize;
        StringBuffer stringBuffer = new StringBuffer();
        int intBase128 = readIntBase128();
        if (intBase128 <= 79) {
            stringBuffer.append(intBase128 / 40);
            stringBuffer.append('.');
            stringBuffer.append(intBase128 % 40);
        } else {
            stringBuffer.append("2.");
            stringBuffer.append(intBase128 - 80);
        }
        while (this.mDERIndex < i11) {
            stringBuffer.append('.');
            stringBuffer.append(readIntBase128());
        }
        Log.d(TAG, "Found OID: " + stringBuffer.toString());
        return stringBuffer.toString();
    }

    public byte parseTLV() throws PKCS15Exception {
        byte tLVType = getTLVType();
        this.mTLVDataSize = getTLVSize();
        return tLVType;
    }

    public byte[] getTLVData() {
        byte[] bArr = this.mDERBuffer;
        short s11 = this.mDERIndex;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (int) s11, this.mTLVDataSize + s11);
        this.mDERIndex = (short) (this.mDERIndex + this.mTLVDataSize);
        return bArrCopyOfRange;
    }

    public boolean isEndofBuffer() throws PKCS15Exception {
        short s11;
        short s12 = this.mDERIndex;
        if (s12 == this.mDERSize) {
            return true;
        }
        if (this.mDERBuffer[s12] != -1) {
            return false;
        }
        do {
            s11 = (short) (this.mDERIndex + 1);
            this.mDERIndex = s11;
            if (s11 >= this.mDERSize) {
                return true;
            }
        } while (this.mDERBuffer[s11] == -1);
        throw new PKCS15Exception("[Parser] Incorrect file format");
    }

    public byte[] parsePathAttributes() throws PKCS15Exception {
        parseTLV((byte) 48);
        parseTLV((byte) 4);
        return getTLVData();
    }

    public void restoreContext(short[] sArr) throws PKCS15Exception {
        if (sArr == null || sArr.length != 2) {
            throw new PKCS15Exception("[Parser] Invalid context");
        }
        short s11 = sArr[0];
        if (s11 < 0 || s11 > this.mDERSize) {
            throw new PKCS15Exception("[Parser] Index out of bound");
        }
        this.mDERIndex = s11;
        this.mTLVDataSize = sArr[1];
    }

    public short[] saveContext() {
        return new short[]{this.mDERIndex, this.mTLVDataSize};
    }

    public void skipTLVData() {
        this.mDERIndex = (short) (this.mDERIndex + this.mTLVDataSize);
    }

    public DERParser(byte[] bArr) throws PKCS15Exception {
        short s11;
        this.mTLVDataSize = (short) 0;
        this.mDERBuffer = bArr;
        this.mDERIndex = (short) 0;
        this.mDERSize = (short) 0;
        if (bArr != null) {
            short length = (short) bArr.length;
            this.mDERSize = length;
            this.mTLVDataSize = length;
            if (length != 0 && bArr[0] == -1) {
                this.mTLVDataSize = (short) 0;
                do {
                    s11 = (short) (this.mDERIndex + 1);
                    this.mDERIndex = s11;
                    if (s11 >= this.mDERSize) {
                        return;
                    }
                } while (this.mDERBuffer[s11] == -1);
                throw new PKCS15Exception("[Parser] Incorrect file format");
            }
        }
    }

    private short getTLVSize() throws PKCS15Exception {
        if (!isEndofBuffer()) {
            byte[] bArr = this.mDERBuffer;
            short s11 = this.mDERIndex;
            this.mDERIndex = (short) (s11 + 1);
            int i11 = bArr[s11] & 255;
            if (i11 >= 128) {
                int i12 = 0;
                for (int i13 = i11 - 128; i13 > 0; i13--) {
                    if (!isEndofBuffer()) {
                        byte[] bArr2 = this.mDERBuffer;
                        short s12 = this.mDERIndex;
                        this.mDERIndex = (short) (s12 + 1);
                        i12 = (i12 << 8) + (bArr2[s12] & 255);
                    } else {
                        throw new PKCS15Exception("[Parser] Cannot retreive size");
                    }
                }
                i11 = i12;
            }
            if (this.mDERIndex + i11 <= this.mDERSize) {
                return (short) i11;
            }
            throw new PKCS15Exception("[Parser] Not enough data");
        }
        throw new PKCS15Exception("[Parser] Cannot retreive size");
    }

    private byte getTLVType() throws PKCS15Exception {
        if (!isEndofBuffer()) {
            byte[] bArr = this.mDERBuffer;
            short s11 = this.mDERIndex;
            this.mDERIndex = (short) (s11 + 1);
            return bArr[s11];
        }
        throw new PKCS15Exception("[Parser] Cannot retreive type");
    }

    public short parseTLV(byte b11) throws PKCS15Exception {
        if (getTLVType() == b11) {
            short tLVSize = getTLVSize();
            this.mTLVDataSize = tLVSize;
            return tLVSize;
        }
        throw new PKCS15Exception("[Parser] Unexpected type");
    }
}
