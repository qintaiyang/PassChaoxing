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
public class SSFSecureX509SingleInstance {

    /* renamed from: a */
    private static final String f105311a = "SSFSecureX509SingleInstance";

    /* renamed from: b */
    private static volatile SecureX509TrustManager f105312b;

    @Deprecated
    public static void updateBks(InputStream inputStream) {
        String str = f105311a;
        C27880e.m112806c(str, "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && f105312b != null) {
            f105312b = new SecureX509TrustManager(inputStream, "", true);
            C27880e.m112803a(str, "updateBks: new SecureX509TrustManager cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            SSFCompatiableSystemCA.m112729a(f105312b);
            SASFCompatiableSystemCA.m112726a(f105312b);
        }
        C27880e.m112803a(str, "update bks cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        ContextUtil.setContext(context);
        if (f105312b == null) {
            synchronized (SSFSecureX509SingleInstance.class) {
                try {
                    if (f105312b == null) {
                        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
                        if (filesBksIS == null) {
                            C27880e.m112806c(f105311a, "get assets bks");
                            filesBksIS = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            C27880e.m112806c(f105311a, "get files bks");
                        }
                        f105312b = new SecureX509TrustManager(filesBksIS, "", true);
                    }
                } finally {
                }
            }
        }
        return f105312b;
    }

    private SSFSecureX509SingleInstance() {
    }

    public static void updateBks(InputStream inputStream, SecureRandom secureRandom) {
        String str = f105311a;
        C27880e.m112806c(str, "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && f105312b != null) {
            f105312b = new SecureX509TrustManager(inputStream, "", true);
            C27880e.m112803a(str, "updateBks: new SecureX509TrustManager cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            SSFCompatiableSystemCA.m112730a(f105312b, secureRandom);
            SASFCompatiableSystemCA.m112727a(f105312b, secureRandom);
        }
        C27880e.m112803a(str, "update bks cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }
}
