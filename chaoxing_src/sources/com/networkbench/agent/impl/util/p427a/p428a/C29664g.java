package com.networkbench.agent.impl.util.p427a.p428a;

import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29664g {
    /* renamed from: a */
    public KeyStore m119338a(PrivateKey privateKey, X509Certificate[] x509CertificateArr, char[] cArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException {
        KeyStore keyStore = KeyStore.getInstance("PKCS12", "BC");
        keyStore.load(null, cArr);
        keyStore.setKeyEntry("User Key", privateKey, cArr, x509CertificateArr);
        return keyStore;
    }

    /* renamed from: a */
    public KeyStore m119337a(PrivateKey privateKey, X509Certificate x509Certificate, char[] cArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException {
        return m119338a(privateKey, new X509Certificate[]{x509Certificate}, cArr);
    }
}
