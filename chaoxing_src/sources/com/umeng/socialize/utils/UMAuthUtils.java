package com.umeng.socialize.utils;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMAuthUtils {
    public static String decrypt(String str, String str2) throws Exception {
        int length;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = str2.getBytes();
            if (bytes.length < 16) {
                bytes = new byte[16];
                Arrays.fill(bytes, (byte) 1);
                System.arraycopy(bytes, 0, str2.getBytes(), 0, str2.length());
                length = 16;
            } else {
                length = 32;
                if (bytes.length <= 32) {
                    if (bytes.length % 8 != 0) {
                        length = bytes.length - (bytes.length % 8);
                    } else {
                        length = bytes.length;
                    }
                }
            }
            cipher.init(2, new SecretKeySpec(bytes, 0, length, C37811a.f139583c), new IvParameterSpec(Arrays.copyOfRange(bytes, 0, 16)));
            return new String(cipher.doFinal(Base64.decode(str, 0)));
        }
        return "";
    }

    public static String encrypt(String str, String str2) throws Exception {
        int length;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] bytes = str2.getBytes();
            if (bytes.length < 16) {
                bytes = new byte[16];
                Arrays.fill(bytes, (byte) 1);
                System.arraycopy(bytes, 0, str2.getBytes(), 0, str2.length());
                length = 16;
            } else {
                length = 32;
                if (bytes.length <= 32) {
                    if (bytes.length % 8 != 0) {
                        length = bytes.length - (bytes.length % 8);
                    } else {
                        length = bytes.length;
                    }
                }
            }
            cipher.init(1, new SecretKeySpec(bytes, 0, length, C37811a.f139583c), new IvParameterSpec(Arrays.copyOfRange(bytes, 0, 16)));
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
        }
        return "";
    }
}
