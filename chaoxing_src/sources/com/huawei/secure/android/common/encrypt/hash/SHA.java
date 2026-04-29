package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class SHA {

    /* renamed from: a */
    private static final String f105231a = "SHA";

    /* renamed from: c */
    private static final String f105233c = "";

    /* renamed from: b */
    private static final String f105232b = "SHA-256";

    /* renamed from: d */
    private static final String[] f105234d = {f105232b, "SHA-384", "SHA-512"};

    public static byte[] shaEncryptByte(byte[] bArr, String str) throws NoSuchAlgorithmException {
        if (bArr == null || TextUtils.isEmpty(str)) {
            C27868b.m112717b(f105231a, "content or algorithm is null.");
            return new byte[0];
        }
        if (!m112671a(str)) {
            C27868b.m112717b(f105231a, "algorithm is not safe or legal");
            return new byte[0];
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            C27868b.m112717b(f105231a, "Error in generate SHA NoSuchAlgorithmException");
            return new byte[0];
        }
    }

    /* renamed from: a */
    private static boolean m112671a(String str) {
        for (String str2 : f105234d) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static String sha256Encrypt(String str) {
        return shaEncrypt(str, f105232b);
    }

    private SHA() {
    }

    public static String shaEncrypt(String str, String str2) throws UnsupportedEncodingException {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!m112671a(str2)) {
                C27868b.m112717b(f105231a, "algorithm is not safe or legal");
                return "";
            }
            try {
                bytes = str.getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                bytes = new byte[0];
                C27868b.m112717b(f105231a, "Error in generate SHA UnsupportedEncodingException");
            }
            return HexUtil.byteArray2HexStr(shaEncryptByte(bytes, str2));
        }
        C27868b.m112717b(f105231a, "content or algorithm is null.");
        return "";
    }

    public static boolean validateSHA(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            return str2.equals(shaEncrypt(str, str3));
        }
        return false;
    }

    public static boolean validateSHA256(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return str2.equals(sha256Encrypt(str));
        }
        return false;
    }
}
