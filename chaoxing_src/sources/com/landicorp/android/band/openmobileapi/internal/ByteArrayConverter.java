package com.landicorp.android.band.openmobileapi.internal;

import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ByteArrayConverter {
    public static String byteArrayToHexString(byte[] bArr, int i11, int i12) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(String.format("%02x", Integer.valueOf(bArr[i11 + i13] & 255)));
        }
        return sb2.toString();
    }

    public static int byteArrayToInt(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return bArr[0] & 255;
        }
        if (length == 2) {
            return (bArr[1] & 255) | ((bArr[0] & 255) << 8);
        }
        if (length != 3) {
            return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        }
        return (bArr[2] & 255) | ((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    public static String byteArrayToPathString(byte[] bArr) throws IllegalArgumentException {
        if (bArr.length % 2 != 0) {
            throw new IllegalArgumentException("Invald path");
        }
        byte[] bArr2 = new byte[2];
        String strConcat = "";
        for (int i11 = 0; i11 < bArr.length; i11 += 2) {
            System.arraycopy(bArr, i11, bArr2, 0, 2);
            String strByteArrayToHexString = byteArrayToHexString(bArr2);
            if (!strByteArrayToHexString.equalsIgnoreCase("3F00")) {
                strConcat = strConcat.concat(strByteArrayToHexString);
                if (i11 != bArr.length - 2) {
                    strConcat = strConcat.concat(Constants.COLON_SEPARATOR);
                }
            }
        }
        return strConcat;
    }

    public static byte[] hexStringToByteArray(String str, int i11, int i12) {
        if (i12 % 2 != 0) {
            throw new IllegalArgumentException("length must be multiple of 2");
        }
        String upperCase = str.toUpperCase();
        byte[] bArr = new byte[upperCase.length() / 2];
        for (int i13 = 0; i13 < i12; i13 += 2) {
            char cCharAt = upperCase.charAt(i13 + i11);
            char cCharAt2 = upperCase.charAt(i13 + 1 + i11);
            if (!isHexChar(cCharAt) || !isHexChar(cCharAt2)) {
                throw new IllegalArgumentException("Invalid char found");
            }
            bArr[i13 / 2] = (byte) ((Character.digit(cCharAt, 16) << 4) + Character.digit(cCharAt2, 16));
        }
        return bArr;
    }

    public static byte[] intToByteArray(int i11) {
        return new byte[]{(byte) (i11 >>> 24), (byte) (i11 >>> 16), (byte) (i11 >>> 8), (byte) i11};
    }

    private ByteArrayConverter() {
    }

    public static boolean isHexChar(char c11) {
        if (Character.isLowerCase(c11)) {
            c11 = Character.toUpperCase(c11);
        }
        if (c11 < '0' || c11 > '9') {
            if (c11 >= 'A' && c11 <= 'F') {
                return true;
            }
            return false;
        }
        return true;
    }

    public static String byteArrayToHexString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        return byteArrayToHexString(bArr, 0, bArr.length);
    }

    public static byte[] hexStringToByteArray(String str) {
        return hexStringToByteArray(str, 0, str.length());
    }
}
