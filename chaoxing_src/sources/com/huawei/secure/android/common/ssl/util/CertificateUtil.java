package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class CertificateUtil {

    /* renamed from: a */
    private static final String f105413a = "CertificateUtil";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.InputStream] */
    public static X509Certificate getHwCbgRootCA(Context context) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        X509Certificate x509Certificate = null;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance(C27883h.f105430e);
                inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                try {
                    inputStreamOpen.reset();
                    keyStore.load(inputStreamOpen, "".toCharArray());
                    x509Certificate = (X509Certificate) keyStore.getCertificate(C27883h.f105431f);
                    context = inputStreamOpen;
                } catch (IOException e11) {
                    e = e11;
                    C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                    AbstractC27879d.m112796a((InputStream) context);
                    return x509Certificate;
                } catch (RuntimeException e12) {
                    e = e12;
                    C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                    AbstractC27879d.m112796a((InputStream) context);
                    return x509Certificate;
                } catch (KeyStoreException e13) {
                    e = e13;
                    C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                    AbstractC27879d.m112796a((InputStream) context);
                    return x509Certificate;
                } catch (NoSuchAlgorithmException e14) {
                    e = e14;
                    C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                    AbstractC27879d.m112796a((InputStream) context);
                    return x509Certificate;
                } catch (CertificateException e15) {
                    e = e15;
                    C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                    AbstractC27879d.m112796a((InputStream) context);
                    return x509Certificate;
                }
            } catch (Throwable th2) {
                inputStream = context;
                th = th2;
                AbstractC27879d.m112796a(inputStream);
                throw th;
            }
        } catch (IOException e16) {
            e = e16;
            inputStreamOpen = null;
            C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) context);
            return x509Certificate;
        } catch (RuntimeException e17) {
            e = e17;
            inputStreamOpen = null;
            C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) context);
            return x509Certificate;
        } catch (KeyStoreException e18) {
            e = e18;
            inputStreamOpen = null;
            C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) context);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e19) {
            e = e19;
            inputStreamOpen = null;
            C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) context);
            return x509Certificate;
        } catch (CertificateException e21) {
            e = e21;
            inputStreamOpen = null;
            C27880e.m112805b(f105413a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) context);
            return x509Certificate;
        } catch (Throwable th3) {
            th = th3;
            AbstractC27879d.m112796a(inputStream);
            throw th;
        }
        AbstractC27879d.m112796a((InputStream) context);
        return x509Certificate;
    }

    private CertificateUtil() {
    }
}
