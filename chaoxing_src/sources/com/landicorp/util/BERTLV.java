package com.landicorp.util;

import com.landicorp.util.TlvUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BERTLV {
    private int length;
    private byte[] rawEncodedLengthBytes;
    private byte[] tagBytes;
    private byte[] valueBytes;

    public BERTLV(byte[] bArr, int i11, byte[] bArr2, byte[] bArr3) {
        if (i11 != bArr3.length) {
            throw new IllegalArgumentException("length != bytes.length");
        }
        try {
            if (TlvUtils.readLength(new ByteArrayInputStream(bArr2)) != i11) {
                throw new IllegalArgumentException("length != the length rawEncodedLengthBytes stands for");
            }
            this.tagBytes = bArr;
            this.rawEncodedLengthBytes = bArr2;
            this.valueBytes = bArr3;
            this.length = i11;
        } catch (TlvUtils.TLVParseException unused) {
            throw new IllegalArgumentException("rawEncodedLengthBytes is wrong");
        }
    }

    public int getLength() {
        return this.length;
    }

    public byte[] getRawEncodedLengthBytes() {
        return this.rawEncodedLengthBytes;
    }

    public int getTLVLength() {
        return this.tagBytes.length + this.rawEncodedLengthBytes.length + this.valueBytes.length;
    }

    public byte[] getTagBytes() {
        return this.tagBytes;
    }

    public byte[] getValueBytes() {
        return this.valueBytes;
    }

    public byte[] toBERTLVByteArray() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(this.tagBytes.length + this.rawEncodedLengthBytes.length + this.valueBytes.length);
        byte[] bArr = this.tagBytes;
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byte[] bArr2 = this.rawEncodedLengthBytes;
        byteArrayOutputStream.write(bArr2, 0, bArr2.length);
        byte[] bArr3 = this.valueBytes;
        byteArrayOutputStream.write(bArr3, 0, bArr3.length);
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "BER-TLV[" + com.landicorp.utils.ByteUtils.byteArray2HexString(this.tagBytes) + ", " + com.landicorp.utils.ByteUtils.byteArray2HexString(this.rawEncodedLengthBytes) + "), " + com.landicorp.utils.ByteUtils.byteArray2HexString(this.valueBytes) + "]";
    }

    public BERTLV(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.tagBytes = bArr;
        this.rawEncodedLengthBytes = bArr2;
        this.valueBytes = bArr3;
        try {
            int length = TlvUtils.readLength(new ByteArrayInputStream(bArr2));
            this.length = length;
            if (bArr3.length != length) {
                throw new IllegalArgumentException("the length rawEncodedLengthBytes stands for != valueBytes.length");
            }
        } catch (TlvUtils.TLVParseException unused) {
            throw new IllegalArgumentException("rawEncodedLengthBytes is wrong");
        }
    }

    public BERTLV(String str, byte[] bArr) {
        byte[] bArrHexString2ByteArray = com.landicorp.utils.ByteUtils.hexString2ByteArray(str);
        this.tagBytes = bArrHexString2ByteArray;
        if (bArrHexString2ByteArray != null) {
            this.length = bArr.length;
            this.rawEncodedLengthBytes = TlvUtils.makeLength(bArr.length);
            this.valueBytes = bArr;
        } else {
            throw new IllegalArgumentException("wrong tag : " + str);
        }
    }

    public BERTLV(byte[] bArr, byte[] bArr2) {
        this.tagBytes = bArr;
        this.length = bArr2.length;
        this.rawEncodedLengthBytes = TlvUtils.makeLength(bArr2.length);
        this.valueBytes = bArr2;
    }
}
