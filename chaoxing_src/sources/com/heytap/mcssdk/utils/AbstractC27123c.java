package com.heytap.mcssdk.utils;

import android.util.Base64;
import com.chaoxing.mobile.chat.util.C10021j;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* renamed from: com.heytap.mcssdk.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27123c {
    /* renamed from: a */
    public static String m109171a(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(C10021j.f33519d);
        cipher.init(2, m109172a(str2));
        return new String(cipher.doFinal(Base64.decode(str, 0)), Charset.defaultCharset()).trim();
    }

    /* renamed from: a */
    private static Key m109172a(String str) {
        return SecretKeyFactory.getInstance(C10021j.f33519d).generateSecret(new DESKeySpec(Base64.decode(str, 0)));
    }
}
