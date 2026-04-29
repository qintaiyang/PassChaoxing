package com.vivo.push.p485e;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.util.C31802u;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Calendar;
import javax.security.auth.x500.X500Principal;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31670c implements InterfaceC31668a {

    /* renamed from: a */
    private PrivateKey f121414a = null;

    /* renamed from: b */
    private PublicKey f121415b = null;

    /* renamed from: c */
    private KeyStore f121416c;

    /* renamed from: d */
    private X500Principal f121417d;

    /* renamed from: e */
    private Context f121418e;

    /* renamed from: a */
    private synchronized void m127786a(Context context) {
        try {
            m127787b();
            if (!m127789b("PushRsaKeyAlias")) {
                m127788b(context);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "init error" + e11.getMessage());
        }
    }

    /* renamed from: b */
    private void m127788b(Context context) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        try {
            if (context == null) {
                C31802u.m128151d("RsaSecurity", " generateRSAKeyPairSign context == null ");
                return;
            }
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 999);
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context.getApplicationContext()).setAlias("PushRsaKeyAlias").setSubject(this.f121417d).setSerialNumber(BigInteger.valueOf(1337L)).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a, "AndroidKeyStore");
            keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
            keyPairGenerator.generateKeyPair();
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "generateRSAKeyPairSign error" + e11.getMessage());
        }
    }

    /* renamed from: c */
    private PrivateKey m127790c(Context context) {
        PrivateKey privateKey;
        try {
            privateKey = this.f121414a;
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "getPrivateKeySigin error" + e11.getMessage());
        }
        if (privateKey != null) {
            return privateKey;
        }
        if (context == null) {
            C31802u.m128151d("RsaSecurity", " getPrivateKeySigin context == null ");
            return null;
        }
        KeyStore.Entry entryM127791d = m127791d(context);
        if (entryM127791d instanceof KeyStore.PrivateKeyEntry) {
            PrivateKey privateKey2 = ((KeyStore.PrivateKeyEntry) entryM127791d).getPrivateKey();
            this.f121414a = privateKey2;
            return privateKey2;
        }
        return null;
    }

    /* renamed from: d */
    private KeyStore.Entry m127791d(Context context) throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        try {
            if (context == null) {
                C31802u.m128151d("RsaSecurity", " getPrivateKeySigin context == null ");
                return null;
            }
            if (!m127789b("PushRsaKeyAlias")) {
                m127788b(context);
            }
            return this.f121416c.getEntry("PushRsaKeyAlias", null);
        } catch (Exception e11) {
            m127788b(context);
            KeyStore.Entry entry = this.f121416c.getEntry("PushRsaKeyAlias", null);
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "getPrivateKeySigin error" + e11.getMessage());
            return entry;
        }
    }

    public C31670c(Context context) {
        this.f121418e = context;
        m127786a(context);
    }

    @Override // com.vivo.push.p485e.InterfaceC31668a
    /* renamed from: a */
    public final String mo127781a(String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, UnsupportedEncodingException {
        try {
            if (TextUtils.isEmpty(str) || m127790c(this.f121418e) == null) {
                return null;
            }
            byte[] bytes = str.getBytes("UTF-8");
            PrivateKey privateKeyM127790c = m127790c(this.f121418e);
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initSign(privateKeyM127790c);
            signature.update(bytes);
            String strEncodeToString = Base64.encodeToString(signature.sign(), 2);
            C31802u.m128151d("RsaSecurity", str.hashCode() + " = " + strEncodeToString);
            return strEncodeToString;
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "signClientSDK error" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m127789b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (this.f121416c == null) {
                m127787b();
            }
            return this.f121416c.containsAlias(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "getPrivateKeySigin error" + e11.getMessage());
            return false;
        }
    }

    @Override // com.vivo.push.p485e.InterfaceC31668a
    /* renamed from: a */
    public final boolean mo127783a(byte[] bArr, PublicKey publicKey, byte[] bArr2) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "verifyClientSDK error" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    private void m127787b() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f121416c = keyStore;
            keyStore.load(null);
            this.f121417d = new X500Principal("CN=Push SDK, OU=VIVO, O=VIVO PUSH, C=CN");
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "initKeyStore error" + e11.getMessage());
        }
    }

    @Override // com.vivo.push.p485e.InterfaceC31668a
    /* renamed from: a */
    public final PublicKey mo127782a() {
        try {
            PublicKey publicKey = this.f121415b;
            if (publicKey != null) {
                return publicKey;
            }
            KeyStore.Entry entryM127791d = m127791d(this.f121418e);
            if (!(entryM127791d instanceof KeyStore.PrivateKeyEntry)) {
                return null;
            }
            PublicKey publicKey2 = ((KeyStore.PrivateKeyEntry) entryM127791d).getCertificate().getPublicKey();
            this.f121415b = publicKey2;
            return publicKey2;
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128134a("RsaSecurity", "getPublicKeySign error" + e11.getMessage());
            return null;
        }
    }
}
