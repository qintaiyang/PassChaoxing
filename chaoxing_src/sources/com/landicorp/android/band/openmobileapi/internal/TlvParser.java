package com.landicorp.android.band.openmobileapi.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class TlvParser {
    public abstract byte[] getLengthBytes(byte[] bArr, int i11) throws IllegalArgumentException;

    public abstract int getLengthValue(byte[] bArr);

    public abstract byte[] getTagBytes(byte[] bArr, int i11) throws IllegalArgumentException;

    public boolean isValidTlvStructure(byte[] bArr) {
        int length = 0;
        while (length < bArr.length) {
            try {
                int length2 = length + getTagBytes(bArr, length).length;
                byte[] lengthBytes = getLengthBytes(bArr, length2);
                length = length2 + lengthBytes.length + getLengthValue(lengthBytes);
            } catch (Exception unused) {
                return false;
            }
        }
        return length == bArr.length;
    }

    public int searchTag(byte[] bArr, byte[] bArr2, int i11) throws IllegalArgumentException {
        if (i11 < 0) {
            throw new IllegalArgumentException(ErrorStrings.paramInvalidValue("startPosition"));
        }
        while (i11 < bArr.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(bArr, i11, this);
            if (Arrays.equals(bArr2, tlvEntryWrapper.getTag())) {
                return i11;
            }
            i11 += tlvEntryWrapper.getTotalLength();
        }
        throw new IllegalArgumentException(ErrorStrings.TLV_TAG_NOT_FOUND);
    }

    public byte[] getValidTlvData(byte[] bArr) {
        if (isValidTlvStructure(bArr)) {
            return bArr;
        }
        int i11 = 0;
        while (true) {
            try {
                int length = getTagBytes(bArr, i11).length + i11;
                byte[] lengthBytes = getLengthBytes(bArr, length);
                int length2 = length + lengthBytes.length + getLengthValue(lengthBytes);
                if (length2 > bArr.length) {
                    break;
                }
                i11 = length2;
            } catch (Exception unused) {
            }
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        return bArr2;
    }

    public List<TlvEntryWrapper> parseArray(byte[] bArr) {
        byte[] validTlvData = getValidTlvData(bArr);
        ArrayList arrayList = new ArrayList();
        int totalLength = 0;
        while (totalLength < validTlvData.length) {
            TlvEntryWrapper tlvEntryWrapper = new TlvEntryWrapper(validTlvData, totalLength, this);
            arrayList.add(tlvEntryWrapper);
            totalLength += tlvEntryWrapper.getTotalLength();
        }
        return arrayList;
    }
}
