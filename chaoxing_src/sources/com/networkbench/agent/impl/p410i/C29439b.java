package com.networkbench.agent.impl.p410i;

import com.networkbench.agent.impl.util.C29703n;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.i.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29439b {
    /* renamed from: a */
    public static String[] m118512a() throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        ECGenParameterSpec eCGenParameterSpec = new ECGenParameterSpec("sm2p256v1");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", (Provider) new BouncyCastleProvider());
        keyPairGenerator.initialize(eCGenParameterSpec);
        keyPairGenerator.initialize(eCGenParameterSpec, secureRandom);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        return new String[]{new String(C29703n.m119807a(keyPairGenerateKeyPair.getPublic().getEncoded())), new String(C29703n.m119807a(keyPairGenerateKeyPair.getPrivate().getEncoded()))};
    }

    /* renamed from: b */
    public static PrivateKey m118513b(String str) {
        try {
            return KeyFactory.getInstance("EC", (Provider) new BouncyCastleProvider()).generatePrivate(new PKCS8EncodedKeySpec(C29703n.m119808a(str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static PublicKey m118510a(String str) {
        try {
            return KeyFactory.getInstance("EC", (Provider) new BouncyCastleProvider()).generatePublic(new X509EncodedKeySpec(C29703n.m119808a(str)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static PublicKey m118511a(byte[] bArr) {
        try {
            return KeyFactory.getInstance("EC", (Provider) new BouncyCastleProvider()).generatePublic(new X509EncodedKeySpec(bArr));
        } catch (Throwable unused) {
            return null;
        }
    }
}
