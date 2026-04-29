package com.huawei.secure.android.common.ssl.hostname;

import com.huawei.secure.android.common.ssl.util.AsyncTaskC27878c;
import com.huawei.secure.android.common.ssl.util.C27880e;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BrowserCompatHostnameVerifier implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) throws CertificateParsingException {
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            C27880e.m112806c("", "verify: certificate is : " + x509Certificate.getSubjectDN().getName());
            C27875b.m112754a(str, x509Certificate, false);
            AsyncTaskC27878c.m112785a();
            return true;
        } catch (SSLException e11) {
            C27880e.m112805b("", "SSLException : " + e11.getMessage());
            return false;
        }
    }
}
