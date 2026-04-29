package com.chaoxing.libencrypt;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.chat.util.C10021j;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Encrypt {
    public static final int KEY_TYPE_1 = 1;

    public static native String desDecrypt(int i11, String str);

    public static byte[] desDecrypt(String str, byte[] bArr) throws Exception {
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(C10021j.f33519d).generateSecret(new DESKeySpec(str.getBytes("UTF-8")));
        Cipher cipher = Cipher.getInstance(C10021j.f33519d);
        cipher.init(2, secretKeyGenerateSecret);
        return cipher.doFinal(bArr);
    }

    public static native void native_init(Context context);

    static {
        System.loadLibrary("encrypt");
    }

    public static String desDecryptStr(String str, String str2) {
        try {
            return new String(desDecrypt(str, hexStringToBytes(str2)));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static byte[] hexStringToBytes(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i11 = 0; i11 < str.length(); i11 += 2) {
            bArr[i11 / 2] = (byte) Integer.parseInt("" + str.charAt(i11) + str.charAt(i11 + 1), 16);
        }
        return bArr;
    }
}
