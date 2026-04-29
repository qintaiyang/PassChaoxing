package com.landicorp.robert.comm.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import io.noties.markwon.ext.latex.C34207e;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StringUtil {
    public static String byte2HexStr(byte[] bArr, boolean z11) {
        StringBuilder sb2 = new StringBuilder("");
        if (bArr != null) {
            for (byte b11 : bArr) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb2.append(hexString);
                if (z11) {
                    sb2.append(" ");
                }
            }
        }
        return sb2.toString().toUpperCase().trim();
    }

    public static short[] byteArraytoShort(byte[] bArr) {
        short[] sArr = new short[bArr.length / 2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr.length) {
            sArr[i12] = (short) (((short) (bArr[i11] & 255)) | ((short) ((bArr[i11 + 1] << 8) & 65280)));
            i11 += 2;
            i12++;
        }
        return sArr;
    }

    public static int byteToInt(byte[] bArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i11 += (bArr[i12] & 255) << (i12 * 8);
        }
        return i11;
    }

    public static byte[] intToByte(int i11) {
        byte[] bArr = new byte[4];
        for (int i12 = 0; i12 < 4; i12++) {
            bArr[i12] = (byte) ((i11 >> (i12 * 8)) & 255);
        }
        return bArr;
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().equals("") || str.trim().equals("null");
    }

    public static byte[] shortArrayToByteArray(short[] sArr) {
        byte[] bArr = new byte[sArr.length * 2];
        for (int i11 = 0; i11 < sArr.length; i11++) {
            byte[] bArrShortToByteArray = shortToByteArray(sArr[i11]);
            int i12 = i11 * 2;
            bArr[i12] = bArrShortToByteArray[0];
            bArr[i12 + 1] = bArrShortToByteArray[1];
        }
        return bArr;
    }

    public static boolean isEqualsByte(byte[] bArr, int i11, byte[] bArr2, int i12) {
        byte[] bArr3 = new byte[i12];
        System.arraycopy(bArr, i11, bArr3, 0, i12);
        return Arrays.equals(bArr3, bArr2);
    }

    public static byte[] shortToByteArray(short s11) {
        return new byte[]{(byte) (s11 & 255), (byte) ((s11 & 65280) >> 8)};
    }

    public static String str2DateTime(String str, String str2, String str3) throws ParseException {
        try {
            return new SimpleDateFormat(str2).format(new SimpleDateFormat(str).parse(str3));
        } catch (ParseException unused) {
            return "";
        }
    }

    public static String str2HexStr(String str) {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb2 = new StringBuilder("");
        byte[] bytes = str.getBytes();
        for (int i11 = 0; i11 < bytes.length; i11++) {
            sb2.append(charArray[(bytes[i11] & InterfaceC3877j.a.f7822b0) >> 4]);
            sb2.append(charArray[bytes[i11] & 15]);
            sb2.append(C34207e.f129636e);
        }
        return sb2.toString().trim();
    }

    public static String strToUnicode(String str) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            String hexString = Integer.toHexString(cCharAt);
            if (cCharAt > 128) {
                sb2.append("\\u" + hexString);
            } else {
                sb2.append("\\u00" + hexString);
            }
        }
        return sb2.toString();
    }

    public static byte[] ByteList2byteArray(List<Byte> list) {
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i11 = 0; i11 < size; i11++) {
            bArr[i11] = list.get(i11).byteValue();
        }
        return bArr;
    }

    public static byte[] hexStr2Bytes(String str) {
        int length = str.length() / 2;
        System.out.println(length);
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            int i13 = i12 + 1;
            bArr[i11] = Integer.decode("0x" + str.substring(i12, i13) + str.substring(i13, i12 + 2)).byteValue();
        }
        return bArr;
    }

    public static String hexStr2Str(String str) {
        char[] charArray = str.toCharArray();
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) ((("0123456789ABCDEF".indexOf(charArray[i12]) * 16) + "0123456789ABCDEF".indexOf(charArray[i12 + 1])) & 255);
        }
        try {
            return new String(bArr, "ISO-8859-1");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static boolean isNumber(String str) throws NumberFormatException {
        try {
            Float.parseFloat(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String unicodeToString(String str) {
        int length = str.length() / 6;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 * 6;
            i11++;
            String strSubstring = str.substring(i12, i11 * 6);
            sb2.append(new String(Character.toChars(Integer.valueOf(String.valueOf(strSubstring.substring(2, 4)) + "00", 16).intValue() + Integer.valueOf(strSubstring.substring(4), 16).intValue())));
        }
        return sb2.toString();
    }

    public static String byte2HexStr(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("");
        if (bArr != null) {
            for (byte b11 : bArr) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb2.append(hexString);
            }
        }
        return sb2.toString().toUpperCase().trim();
    }
}
