package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class HexUtil {

    /* renamed from: a */
    private static final String f105440a = "";

    /* renamed from: b */
    private static final String f105441b = "HexUtil";

    public static String byteArray2HexStr(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static byte[] hexStr2ByteArray(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes("UTF-8");
            for (int i11 = 0; i11 < length; i11++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("0x");
                int i12 = i11 * 2;
                sb2.append(new String(new byte[]{bytes[i12]}, "UTF-8"));
                bArr[i11] = (byte) (((byte) (Byte.decode(sb2.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i12 + 1]}, "UTF-8")).byteValue());
            }
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            Log.e(f105441b, "hex string 2 byte UnsupportedEncodingException or NumberFormatException : " + e.getMessage());
        } catch (NumberFormatException e12) {
            e = e12;
            Log.e(f105441b, "hex string 2 byte UnsupportedEncodingException or NumberFormatException : " + e.getMessage());
        } catch (Exception e13) {
            Log.e(f105441b, "byte array 2 hex string exception : " + e13.getMessage());
        }
        return bArr;
    }

    private HexUtil() {
    }

    public static String byteArray2HexStr(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return byteArray2HexStr(str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                Log.e(f105441b, "byte array 2 hex string UnsupportedEncodingException : " + e11.getMessage());
                return "";
            } catch (Exception e12) {
                Log.e(f105441b, "byte array 2 hex string exception : " + e12.getMessage());
                return "";
            }
        }
        return "";
    }
}
