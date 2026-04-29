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
/* renamed from: com.huawei.secure.android.common.ssl.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27883h {

    /* renamed from: b */
    private static final String f105427b = "X509CertificateUtil";

    /* renamed from: c */
    public static final String f105428c = "hmsrootcas.bks";

    /* renamed from: d */
    public static final String f105429d = "";

    /* renamed from: e */
    public static final String f105430e = "bks";

    /* renamed from: f */
    public static final String f105431f = "052root";

    /* renamed from: g */
    private static final String f105432g = "hmsincas.bks";

    /* renamed from: h */
    private static final String f105433h = "huawei cbg application integration ca";

    /* renamed from: a */
    private Context f105434a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* renamed from: a */
    public X509Certificate m112821a(String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        KeyStore keyStore;
        InputStream inputStream = null;
        X509Certificate x509Certificate = null;
        try {
            try {
                keyStore = KeyStore.getInstance(f105430e);
                inputStreamOpen = this.f105434a.getAssets().open(str);
            } catch (Throwable th2) {
                th = th2;
                inputStream = str;
                AbstractC27879d.m112796a(inputStream);
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            inputStreamOpen = null;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (KeyStoreException e12) {
            e = e12;
            inputStreamOpen = null;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e13) {
            e = e13;
            inputStreamOpen = null;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (CertificateException e14) {
            e = e14;
            inputStreamOpen = null;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (Throwable th3) {
            th = th3;
            AbstractC27879d.m112796a(inputStream);
            throw th;
        }
        try {
            inputStreamOpen.reset();
            keyStore.load(inputStreamOpen, "".toCharArray());
            x509Certificate = (X509Certificate) keyStore.getCertificate(str2);
            str = inputStreamOpen;
        } catch (IOException e15) {
            e = e15;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (KeyStoreException e16) {
            e = e16;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e17) {
            e = e17;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        } catch (CertificateException e18) {
            e = e18;
            C27880e.m112805b(f105427b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC27879d.m112796a((InputStream) str);
            return x509Certificate;
        }
        AbstractC27879d.m112796a((InputStream) str);
        return x509Certificate;
    }

    /* renamed from: b */
    public X509Certificate m112822b() {
        return m112821a("hmsrootcas.bks", f105431f);
    }

    public C27883h(Context context) {
        this.f105434a = context;
    }

    /* renamed from: a */
    public X509Certificate m112820a() {
        return m112821a(f105432g, f105433h);
    }
}
