package com.landicorp.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ByteUtils {
    private static String bcd2Str(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            char c11 = (char) (((b11 & InterfaceC3877j.a.f7822b0) >> 4) & 15);
            int i12 = i11 * 2;
            cArr[i12] = (char) (c11 > '\t' ? c11 + '7' : c11 + '0');
            char c12 = (char) (b11 & 15);
            cArr[i12 + 1] = (char) (c12 > '\t' ? c12 + '7' : c12 + '0');
        }
        return new String(cArr);
    }

    public static int booleanArray2i(boolean[] zArr) {
        int length = zArr.length;
        int iPow = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (zArr[i11]) {
                iPow += (int) Math.pow(2.0d, (length - i11) - 1);
            }
        }
        return iPow;
    }

    public static int byte2Int(byte[] bArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i11 += (bArr[i12] & 255) << ((3 - i12) * 8);
        }
        return i11;
    }

    public static String byteArray2HexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b11)));
        }
        return sb2.toString();
    }

    public static int byteArrayToInt(byte[] bArr, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            i12 += (bArr[i13 + i11] & 255) << ((3 - i13) * 8);
        }
        return i12;
    }

    public static int bytecmp(byte[] bArr, byte[] bArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (bArr[i12] != bArr2[i12]) {
                return 1;
            }
        }
        return 0;
    }

    public static String getBCDString(byte[] bArr, int i11, int i12) {
        int i13 = (i12 - i11) + 1;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return byteArray2HexString(bArr2);
    }

    public static String getHexString(byte[] bArr, int i11, int i12) {
        int i13 = (i12 - i11) + 1;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return byteArray2HexStringWithSpace(bArr2);
    }

    public static byte[] hexString2ByteArray(String str) {
        if (str == null || str.length() % 2 != 0) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i11 = 0; i11 < str.length() / 2; i11++) {
            int i12 = i11 * 2;
            char cCharAt = str.charAt(i12);
            char cCharAt2 = str.charAt(i12 + 1);
            byte bHexChar2Byte = hexChar2Byte(cCharAt);
            byte bHexChar2Byte2 = hexChar2Byte(cCharAt2);
            if (bHexChar2Byte < 0 || bHexChar2Byte2 < 0) {
                return null;
            }
            bArr[i11] = (byte) ((bHexChar2Byte << 4) + bHexChar2Byte2);
        }
        return bArr;
    }

    public static boolean isBitSet(byte b11, int i11) {
        if (i11 >= 1 && i11 <= 8) {
            return ((b11 >> (i11 - 1)) & 1) == 1;
        }
        throw new IllegalArgumentException("parameter 'bitPos' must be between 1 and 8. bitPos=" + i11);
    }

    public static byte[] ASCII_To_BCD(byte[] bArr, int i11) {
        byte bAsc_to_bcd;
        byte[] bArr2 = new byte[i11 / 2];
        int i12 = 0;
        for (int i13 = 0; i13 < (i11 + 1) / 2; i13++) {
            int i14 = i12 + 1;
            bArr2[i13] = asc_to_bcd(bArr[i12]);
            if (i14 >= i11) {
                i12 = i14;
                bAsc_to_bcd = 0;
            } else {
                i12 += 2;
                bAsc_to_bcd = asc_to_bcd(bArr[i14]);
            }
            bArr2[i13] = (byte) (bAsc_to_bcd + (bArr2[i13] << 4));
        }
        return bArr2;
    }

    public static byte[] amountVarAsc2Bcd(byte[] bArr) {
        if (bArr == null || bArr.length > 12) {
            throw new IllegalArgumentException("Wrong varAscBytes");
        }
        byte[] bArr2 = new byte[12];
        System.arraycopy(bArr, 0, bArr2, 12 - bArr.length, bArr.length);
        if (bArr.length < 12) {
            Arrays.fill(bArr2, 0, 12 - bArr.length, (byte) 48);
        }
        return ASCII_To_BCD(bArr2, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte asc_to_bcd(byte b11) {
        int i11;
        if (b11 < 48 || b11 > 57) {
            i11 = (b11 < 65 || b11 > 70) ? (b11 < 97 || b11 > 102) ? b11 - 48 : b11 + InterfaceC3877j.a.f7845n : b11 - 55;
        }
        return (byte) i11;
    }

    public static String byte2hex(byte[] bArr) {
        String string = "";
        for (int i11 = 0; i11 < bArr.length; i11++) {
            String hexString = Integer.toHexString(bArr[i11] & 255);
            string = hexString.length() == 1 ? String.valueOf(string) + "0" + hexString : String.valueOf(string) + hexString;
            if (i11 < bArr.length - 1) {
                string = new StringBuilder(String.valueOf(string)).toString();
            }
        }
        return string.toUpperCase();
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

    public static boolean[] getBooleanArray(byte b11) {
        boolean[] zArr = new boolean[8];
        for (int i11 = 7; i11 >= 0; i11--) {
            boolean z11 = true;
            if ((b11 & 1) != 1) {
                z11 = false;
            }
            zArr[i11] = z11;
            b11 = (byte) (b11 >> 1);
        }
        return zArr;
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

    public static byte[] intToByteArray(int i11) {
        int iNumberOfLeadingZeros = (40 - Integer.numberOfLeadingZeros(i11 < 0 ? ~i11 : i11)) / 8;
        byte[] bArr = new byte[4];
        for (int i12 = 0; i12 < iNumberOfLeadingZeros; i12++) {
            bArr[3 - i12] = (byte) (i11 >>> (i12 * 8));
        }
        return bArr;
    }

    public static byte[] toByteArray(int i11, int i12) {
        byte[] bArr = new byte[i12];
        for (int i13 = 0; i13 < 4 && i13 < i12; i13++) {
            bArr[(i12 - 1) - i13] = (byte) ((i11 >> (i13 * 8)) & 255);
        }
        return bArr;
    }

    public static String asc2Bcd(String str) {
        return bcd2Str(ASCII_To_BCD(str.getBytes(), str.length()));
    }

    public static byte[] hex2byte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) Integer.parseInt(str.substring(i12, i12 + 2), 16);
        }
        return bArr;
    }

    public static List<Byte> hexString2ByteList(String str) {
        byte[] bArrHexString2ByteArray = hexString2ByteArray(str);
        ArrayList arrayList = new ArrayList();
        for (byte b11 : bArrHexString2ByteArray) {
            arrayList.add(Byte.valueOf(b11));
        }
        return arrayList;
    }

    public static String byteArray2HexString(List<Byte> list) {
        byte[] bArr = new byte[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            bArr[i11] = list.get(i11).byteValue();
        }
        return byteArray2HexString(bArr);
    }
}
