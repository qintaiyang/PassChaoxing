package com.tencent.open.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import com.tencent.open.log.SLog;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import p540e9.C32783f;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30413a {

    /* renamed from: a */
    private KeyStore f115786a;

    /* renamed from: b */
    private SharedPreferences f115787b;

    /* renamed from: a */
    private void m123179a(Context context) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Build.VERSION.SDK_INT=");
        int i11 = Build.VERSION.SDK_INT;
        sb2.append(i11);
        SLog.m123114d("KEYSTORE", sb2.toString());
        if (i11 >= 23) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
            keyPairGenerator.initialize(C32783f.m133276a("KEYSTORE_AES", 3).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("PKCS1Padding").build());
            keyPairGenerator.generateKeyPair();
        } else {
            KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 30);
            keyPairGenerator2.initialize(new KeyPairGeneratorSpec.Builder(context).setAlias("KEYSTORE_AES").setSubject(new X500Principal("CN=KEYSTORE_AES")).setSerialNumber(BigInteger.TEN).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build());
            keyPairGenerator2.generateKeyPair();
        }
    }

    /* renamed from: c */
    private void m123182c(String str) {
        this.f115787b.edit().putString("PREF_KEY_IV", str).apply();
    }

    /* renamed from: b */
    public String m123185b(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, m123181c(), new IvParameterSpec(m123180b()));
            return new String(cipher.doFinal(bArrDecode));
        } catch (Exception e11) {
            SLog.m123117e("KEYSTORE", "Exception", e11);
            return "";
        }
    }

    /* renamed from: c */
    private SecretKeySpec m123181c() throws Exception {
        String string = this.f115787b.getString("PREF_KEY_AES", "");
        PrivateKey privateKey = (PrivateKey) this.f115786a.getKey("KEYSTORE_AES", null);
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, privateKey);
        return new SecretKeySpec(cipher.doFinal(Base64.decode(string, 0)), "AES/GCM/NoPadding");
    }

    /* renamed from: d */
    private void m123183d(String str) {
        this.f115787b.edit().putString("PREF_KEY_AES", str).apply();
    }

    public C30413a(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            this.f115787b = context.getSharedPreferences("KEYSTORE_SETTING", 0);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f115786a = keyStore;
            keyStore.load(null);
            if (!this.f115786a.containsAlias("KEYSTORE_AES")) {
                m123182c("");
                m123179a(context);
                m123178a();
            }
        } catch (Exception e11) {
            SLog.m123115d("KEYSTORE", "Exception", e11);
        }
    }

    /* renamed from: b */
    private byte[] m123180b() {
        return Base64.decode(this.f115787b.getString("PREF_KEY_IV", ""), 0);
    }

    /* renamed from: a */
    public String m123184a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, m123181c(), new IvParameterSpec(m123180b()));
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
        } catch (Exception e11) {
            SLog.m123117e("KEYSTORE", "Exception", e11);
            return "";
        }
    }

    /* renamed from: a */
    private void m123178a() throws Exception {
        byte[] bArr = new byte[16];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(bArr);
        m123182c(Base64.encodeToString(secureRandom.generateSeed(12), 0));
        PublicKey publicKey = this.f115786a.getCertificate("KEYSTORE_AES").getPublicKey();
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        m123183d(Base64.encodeToString(cipher.doFinal(bArr), 0));
    }
}
