package com.landicorp.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ByteUtils {
    public static String getBCDString(byte[] bArr, int i11, int i12) {
        int i13 = (i12 - i11) + 1;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return byteArray2HexString(bArr2);
    }

    public static byte[] getData(byte[] bArr, int i11, int i12) {
        int i13 = (i12 - i11) + 1;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return bArr2;
    }

    public static String getHexString(byte[] bArr, int i11, int i12) {
        int i13 = (i12 - i11) + 1;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return byteArray2HexString(bArr2);
    }

    public static byte[] hexString2ByteArray(String str) {
        if (str == null) {
            return null;
        }
        String strReplaceAll = str.replaceAll(" ", "");
        if (strReplaceAll.length() % 2 != 0) {
            return null;
        }
        byte[] bArr = new byte[strReplaceAll.length() / 2];
        for (int i11 = 0; i11 < strReplaceAll.length() / 2; i11++) {
            int i12 = i11 * 2;
            char cCharAt = strReplaceAll.charAt(i12);
            char cCharAt2 = strReplaceAll.charAt(i12 + 1);
            byte bHexChar2Byte = hexChar2Byte(cCharAt);
            byte bHexChar2Byte2 = hexChar2Byte(cCharAt2);
            if (bHexChar2Byte < 0 || bHexChar2Byte2 < 0) {
                return null;
            }
            bArr[i11] = (byte) ((bHexChar2Byte << 4) + bHexChar2Byte2);
        }
        return bArr;
    }

    public static String byteArray2HexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() < 2) {
                hexString = "0" + hexString;
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static String byteArray2HexStringWithSpace(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() < 2) {
                hexString = "0" + hexString;
            }
            sb2.append(hexString);
            sb2.append(" ");
        }
        return sb2.toString();
    }

    public static byte hexChar2Byte(char c11) {
        int i11;
        if (c11 >= '0' && c11 <= '9') {
            i11 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i11 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                return (byte) -1;
            }
            i11 = c11 - '7';
        }
        return (byte) i11;
    }
}
