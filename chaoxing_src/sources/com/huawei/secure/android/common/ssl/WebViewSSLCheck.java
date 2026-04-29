package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import com.huawei.secure.android.common.ssl.WebViewSSLCheckThread;
import com.huawei.secure.android.common.ssl.util.C27877b;
import com.huawei.secure.android.common.ssl.util.C27880e;
import com.huawei.secure.android.common.ssl.util.C27883h;
import java.security.cert.X509Certificate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WebViewSSLCheck {

    /* renamed from: a */
    private static final String f105361a = "WebViewSSLCheck";

    public static void checkServerCertificateNew(SslErrorHandler sslErrorHandler, SslError sslError, Context context) {
        checkServerCertificateNew(sslErrorHandler, sslError, null, context, null);
    }

    public static void checkServerCertificateNew(SslErrorHandler sslErrorHandler, SslError sslError, String str, Context context, WebViewSSLCheckThread.Callback callback) {
        String str2 = f105361a;
        C27880e.m112806c(str2, " error type : " + sslError.getPrimaryError() + " , cn is : " + sslError.getCertificate().getIssuedTo().getCName());
        X509Certificate x509CertificateM112775a = C27877b.m112775a(sslError.getCertificate());
        X509Certificate x509CertificateM112820a = new C27883h(context).m112820a();
        C27880e.m112803a(str2, "checkServerCertificateNew: error certificate is : " + x509CertificateM112775a);
        if (C27877b.m112779a(x509CertificateM112820a, x509CertificateM112775a)) {
            C27880e.m112806c(str2, "checkServerCertificateNew: proceed");
            if (callback != null) {
                callback.onProceed(context, str);
                return;
            } else {
                sslErrorHandler.proceed();
                return;
            }
        }
        C27880e.m112805b(str2, "checkServerCertificateNew: cancel");
        if (callback != null) {
            callback.onCancel(context, str);
        } else {
            sslErrorHandler.cancel();
        }
    }

    public static boolean checkServerCertificateNew(X509Certificate x509Certificate, SslError sslError) {
        return C27877b.m112779a(x509Certificate, C27877b.m112775a(sslError.getCertificate()));
    }

    public static boolean checkServerCertificateNew(String str, SslError sslError) {
        return checkServerCertificateNew(C27877b.m112776a(str), sslError);
    }
}
