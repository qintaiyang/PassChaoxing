package com.chaoxing.mobile.study.account.cache;

import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import com.chaoxing.library.app.C8104e;
import ie.C33960f;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.mobile.study.account.cache.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22097e {

    /* renamed from: a */
    public static final String f81546a = "cx_login_alias";

    /* renamed from: a */
    public static synchronized String m88038a(String str) {
        if (C33960f.m137137m(str)) {
            try {
                KeyStore keyStoreM88040c = m88040c();
                if (keyStoreM88040c != null) {
                    KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStoreM88040c.getEntry(f81546a, null);
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher.init(2, privateKeyEntry.getPrivateKey());
                    byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 0));
                    return new String(bArrDoFinal, 0, bArrDoFinal.length, "UTF-8");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return "";
    }

    /* renamed from: b */
    public static synchronized String m88039b(String str) {
        try {
            if (C33960f.m137137m(str)) {
                try {
                    KeyStore keyStoreM88040c = m88040c();
                    if (keyStoreM88040c != null) {
                        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStoreM88040c.getEntry(f81546a, null);
                        Cipher cipher = Build.VERSION.SDK_INT >= 28 ? Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidOpenSSL") : Cipher.getInstance("RSA/ECB/PKCS1Padding");
                        cipher.init(1, privateKeyEntry.getCertificate().getPublicKey());
                        return Base64.encodeToString(cipher.doFinal(str.getBytes("UTF-8")), 0);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return "";
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public static synchronized KeyStore m88040c() {
        KeyStore keyStore;
        try {
            keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(f81546a)) {
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 100);
                KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(C8104e.m30969l().m30979m()).setAlias(f81546a).setSubject(new X500Principal("CN=cx_login_alias")).setSerialNumber(BigInteger.valueOf(1337L)).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
                keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
                keyPairGenerator.generateKeyPair();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
        return keyStore;
    }
}
