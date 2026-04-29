package com.baidu.speech.utils.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CommonUtility {
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    private static int[] computeFailure(byte[] bArr) {
        int[] iArr = new int[bArr.length];
        int i11 = 0;
        for (int i12 = 1; i12 < bArr.length; i12++) {
            while (i11 > 0 && bArr[i11] != bArr[i12]) {
                i11 = iArr[i11 - 1];
            }
            if (bArr[i11] == bArr[i12]) {
                i11++;
            }
            iArr[i12] = i11;
        }
        return iArr;
    }

    public static int indexOf(byte[] bArr, byte[] bArr2, int i11) {
        int[] iArrComputeFailure;
        try {
            iArrComputeFailure = computeFailure(bArr2);
        } catch (Exception unused) {
        }
        if (bArr.length == 0 || i11 >= bArr.length) {
            return -1;
        }
        int i12 = 0;
        while (i11 < bArr.length) {
            while (i12 > 0 && bArr2[i12] != bArr[i11]) {
                i12 = iArrComputeFailure[i12 - 1];
            }
            if (bArr2[i12] == bArr[i11]) {
                i12++;
            }
            if (i12 == bArr2.length) {
                return (i11 - bArr2.length) + 1;
            }
            i11++;
        }
        return -1;
    }

    public static boolean ping6(String str) throws IOException {
        try {
            String str2 = "ping6 -c 1 -W 1 " + str;
            return Runtime.getRuntime().exec(str2).waitFor() == 0 || Runtime.getRuntime().exec(str2).waitFor() == 0 || Runtime.getRuntime().exec(str2).waitFor() == 0;
        } catch (IOException | InterruptedException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public static byte[] shortArrayToByteArray(short[] sArr) {
        int length = sArr.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(sArr.length * 2);
        byteBufferAllocate.clear();
        byteBufferAllocate.order(ByteOrder.nativeOrder());
        for (int i11 = 0; i11 < length; i11++) {
            byteBufferAllocate.putShort(i11 * 2, sArr[i11]);
        }
        return byteBufferAllocate.array();
    }

    public static byte[] AES_cbc_decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher.getMaxAllowedKeyLength(ALGORITHM);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C37811a.f139583c);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return new byte[0];
        }
    }

    public static String AES_cbc_encrypt(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher.getMaxAllowedKeyLength(ALGORITHM);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("utf-8"), C37811a.f139583c);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(1, secretKeySpec, new IvParameterSpec(str3.getBytes("utf-8")));
            return parseByte2HexStr(cipher.doFinal(str.getBytes("utf-8")));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static byte[] addCAFHeaderForPCMData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        long length = ((16 * (44 + bArr.length)) * 1) / 8;
        byte[] bArr2 = {82, 73, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, (byte) (r3 & 255), (byte) ((r3 >> 8) & 255), (byte) ((r3 >> 16) & 255), (byte) ((r3 >> 24) & 255), 87, 65, 86, 69, 102, InterfaceC3877j.a.f7858t0, 116, ISO7816.INS_VERIFY_20, 16, 0, 0, 0, 1, 0, (byte) 1, 0, (byte) 128, (byte) 62, (byte) 0, (byte) 0, (byte) (length & 255), (byte) ((length >> 8) & 255), (byte) ((length >> 16) & 255), (byte) ((length >> 24) & 255), 2, 0, 16, 0, 100, ASN1.TAG_ApplTemplate, 116, ASN1.TAG_ApplTemplate, (byte) (r1 & 255), (byte) ((r1 >> 8) & 255), (byte) ((r1 >> 16) & 255), (byte) ((r1 >> 24) & 255)};
        byte[] bArr3 = new byte[44 + bArr.length];
        System.arraycopy(bArr2, 0, bArr3, 0, 44);
        System.arraycopy(bArr, 0, bArr3, 44, bArr.length);
        return bArr3;
    }

    public static void asserts(boolean z11, String str) {
        if (!z11) {
            throw new AssertionError(str);
        }
    }

    public static byte[] copyBytesOfRange(byte[] bArr, int i11, int i12) {
        if (i11 > i12 || i11 < 0 || i12 < 0 || i12 > bArr.length) {
            return null;
        }
        byte[] bArr2 = new byte[i12 - i11];
        for (int i13 = i11; i13 < i12; i13++) {
            bArr2[i13 - i11] = bArr[i13];
        }
        return bArr2;
    }

    public static NetworkInfo getNetworkInfo(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static String parseByte2HexStr(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            sb2.append(hexString.toUpperCase());
        }
        return sb2.toString();
    }

    public static String urlEncoded(HashMap<String, String> map) throws UnsupportedEncodingException {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (String str2 : map.keySet()) {
            String str3 = map.get(str2);
            if (str3 == null) {
                str3 = "";
            }
            String strEncode = URLEncoder.encode(str3, "utf-8");
            Object[] objArr = new Object[2];
            if (i11 == 0) {
                objArr[0] = str2;
                objArr[1] = strEncode;
                str = String.format("%s=%s", objArr);
            } else {
                objArr[0] = str2;
                objArr[1] = strEncode;
                str = String.format("&%s=%s", objArr);
            }
            sb2.append(str);
            i11++;
        }
        return sb2.toString();
    }

    public static String generateSerialNumber() {
        return UUID.randomUUID().toString();
    }

    public static boolean isNetworkConnected(Context context) {
        NetworkInfo networkInfo = getNetworkInfo(context);
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public static boolean isWifiConnected(Context context) {
        NetworkInfo networkInfo = getNetworkInfo(context);
        if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1) {
            return true;
        }
        return false;
    }

    public static byte[] parseHexStr2Byte(String str) throws NumberFormatException {
        if (str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i11 = 0; i11 < str.length() / 2; i11++) {
            int i12 = i11 * 2;
            int i13 = i12 + 1;
            bArr[i11] = (byte) ((Integer.parseInt(str.substring(i12, i13), 16) * 16) + Integer.parseInt(str.substring(i13, i12 + 2), 16));
        }
        return bArr;
    }
}
