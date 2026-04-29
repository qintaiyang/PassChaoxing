package com.huawei.secure.android.common.ssl;

import android.annotation.SuppressLint;
import android.content.Context;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecureX509SingleInstance {

    /* renamed from: a */
    private static final String f105351a = "SecureX509SingleInstance";

    /* renamed from: b */
    private static volatile SecureX509TrustManager f105352b;

    @Deprecated
    public static void updateBks(InputStream inputStream) {
        String str = f105351a;
        C27880e.m112806c(str, "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && f105352b != null) {
            f105352b = new SecureX509TrustManager(inputStream, "");
            SecureSSLSocketFactory.m112735a(f105352b);
            SecureApacheSSLSocketFactory.m112732a(f105352b);
        }
        C27880e.m112806c(str, "SecureX509TrustManager update bks cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    private SecureX509SingleInstance() {
    }

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        InputStream inputStreamOpen;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (context != null) {
            ContextUtil.setContext(context);
            if (f105352b == null) {
                synchronized (SecureX509SingleInstance.class) {
                    if (f105352b == null) {
                        try {
                            inputStreamOpen = BksUtil.getFilesBksIS(context);
                        } catch (RuntimeException unused) {
                            C27880e.m112805b(f105351a, "get files bks error");
                            inputStreamOpen = null;
                        }
                        if (inputStreamOpen == null) {
                            C27880e.m112806c(f105351a, "get assets bks");
                            inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            C27880e.m112806c(f105351a, "get files bks");
                        }
                        f105352b = new SecureX509TrustManager(inputStreamOpen, "");
                    }
                }
            }
            C27880e.m112803a(f105351a, "SecureX509TrustManager getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            return f105352b;
        }
        throw new NullPointerException("context is null");
    }

    public static void updateBks(InputStream inputStream, SecureRandom secureRandom) {
        String str = f105351a;
        C27880e.m112806c(str, "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && f105352b != null) {
            f105352b = new SecureX509TrustManager(inputStream, "");
            SecureSSLSocketFactory.m112736a(f105352b, secureRandom);
            SecureApacheSSLSocketFactory.m112733a(f105352b, secureRandom);
        }
        C27880e.m112806c(str, "SecureX509TrustManager update bks cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }
}
