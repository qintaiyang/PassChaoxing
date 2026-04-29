package com.ksy.statlibrary.util;

import android.util.Base64;
import android.util.Log;
import com.ksy.statlibrary.log.LogClient;
import e80.C32752f0;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AuthUtils {
    public static final String AUTH_TAG = "auth";
    public static final String METHOD_INTERVALQUERY = "intervalquery";
    public static final String METHOD_MONITORCLIENT = "monitorclient";
    static String TAG = "AuthUtils";

    public static String base64(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    private static byte[] HmacSHA1Encrypt(String str, String str2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), C32752f0.f126343g);
        Mac mac = Mac.getInstance(C32752f0.f126343g);
        mac.init(secretKeySpec);
        return mac.doFinal(str2.getBytes("UTF-8"));
    }

    private static String MD5(byte[] bArr) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i11 = 0;
            for (byte b11 : bArrDigest) {
                int i12 = i11 + 1;
                cArr2[i11] = cArr[(b11 >>> 4) & 15];
                i11 += 2;
                cArr2[i12] = cArr[b11 & 15];
            }
            return new String(cArr2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private static String calculateSignature(String str, String str2, String str3, String str4, String str5) {
        String strBase64;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("GET\n");
        sb2.append(str4);
        sb2.append("\n");
        if (str2 != null) {
            sb2.append("contmd5=");
            sb2.append(URLEncoder.encode(str2));
            sb2.append("&");
        }
        sb2.append("method=");
        sb2.append(str5);
        sb2.append("&uniqname=");
        sb2.append(URLEncoder.encode(str3));
        String string = sb2.toString();
        if (LogClient.getInstance().isEnableLog()) {
            Log.d("auth", "StringToSign = " + string);
        }
        try {
            strBase64 = base64(HmacSHA1Encrypt(str, string));
        } catch (Exception e11) {
            e11.printStackTrace();
            strBase64 = null;
        }
        Log.d("auth", "Signature = " + strBase64);
        return strBase64;
    }

    public static String getAuthUrlIntervalSuffix(String str, String str2, String str3, String str4) {
        return "accesskey=" + URLEncoder.encode(str) + "&expire=" + str3 + "&uniqname=" + URLEncoder.encode(str4) + "&method=" + METHOD_INTERVALQUERY + "&signature=" + URLEncoder.encode(calculateSignature(str2, null, str4, str3, METHOD_INTERVALQUERY));
    }

    public static String getAuthUrlSuffix(String str, String str2, String str3, byte[] bArr, String str4) throws NoSuchAlgorithmException {
        String strMD5 = MD5(bArr);
        return "accesskey=" + URLEncoder.encode(str) + "&expire=" + str3 + "&uniqname=" + URLEncoder.encode(str4) + "&contmd5=" + strMD5 + "&signature=" + URLEncoder.encode(calculateSignature(str2, strMD5, str4, str3, METHOD_MONITORCLIENT));
    }
}
