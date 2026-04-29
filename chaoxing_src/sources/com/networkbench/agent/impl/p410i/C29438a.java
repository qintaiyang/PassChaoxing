package com.networkbench.agent.impl.p410i;

import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.p427a.C29672f;
import com.networkbench.agent.impl.util.p427a.p428a.C29662e;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29438a {

    /* renamed from: b */
    private static final String f111213b = "-----BEGIN CERTIFICATE-----\nMIICQDCCAeWgAwIBAgIUEccQ1pQAHHi/b2ls8Z5y8QWCn+MwCgYIKoZIzj0EAwIw\ngZQxCzAJBgNVBAYTAkNOMRAwDgYDVQQIDAdCRUlKSU5HMREwDwYDVQQHDAhDSEFP\nWUFORzEiMCAGA1UECgwZQmVpamluZyBOZXR3b3JrQmVuY2ggSW5jLjEMMAoGA1UE\nCwwDREVWMQ0wCwYDVQQDDARBUkNIMR8wHQYJKoZIhvcNAQkBFhBhcmNoQHRpbmd5\ndW4uY29tMB4XDTIxMDcxNjA3NTUwNloXDTMxMDcxNDA3NTUwNlowgZQxCzAJBgNV\nBAYTAkNOMRAwDgYDVQQIDAdCRUlKSU5HMREwDwYDVQQHDAhDSEFPWUFORzEiMCAG\nA1UECgwZQmVpamluZyBOZXR3b3JrQmVuY2ggSW5jLjEMMAoGA1UECwwDREVWMQ0w\nCwYDVQQDDARBUkNIMR8wHQYJKoZIhvcNAQkBFhBhcmNoQHRpbmd5dW4uY29tMFkw\nEwYHKoZIzj0CAQYIKoEcz1UBgi0DQgAEhyEn2tgeg99EHANIEJood9CMqxn2sO1C\nfKviQFOqsY2xyHpKy803ZMpMrnGNzHVdhE5nYuiwhTCyrmEyAfXEnKMTMBEwDwYD\nVR0TAQH/BAUwAwEB/zAKBggqhkjOPQQDAgNJADBGAiEA9ynsJejokMdc7w/BI6Lx\nz55TSnloc1i6X1FMdfyK1p8CIQCYAsABkPu8Z4QsSTl/iiYH0oT8Kayot451Ot4e\nEf02xw==\n-----END CERTIFICATE-----\n";

    /* renamed from: d */
    private X509Certificate f111215d = m118507b(f111213b);

    /* renamed from: a */
    private static InterfaceC29242e f111212a = C29243f.m117462a();

    /* renamed from: c */
    private static C29438a f111214c = new C29438a();

    /* renamed from: a */
    public static C29438a m118502a() {
        return f111214c;
    }

    /* renamed from: b */
    public boolean m118508b() {
        X509Certificate x509Certificate = this.f111215d;
        if (x509Certificate != null) {
            return m118506a(x509Certificate);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m118505a(String str) {
        return m118506a(m118507b(str));
    }

    private C29438a() {
    }

    /* renamed from: c */
    private InputStream m118503c(String str) {
        if (!C29713x.m120074c(str)) {
            return new ByteArrayInputStream(C29703n.m119808a(str.replace("-----BEGIN CERTIFICATE-----\n", "").replace("-----END CERTIFICATE-----", "")));
        }
        throw new IllegalArgumentException("convertPemCert is error");
    }

    /* renamed from: a */
    public boolean m118506a(X509Certificate x509Certificate) throws CertificateNotYetValidException, CertificateExpiredException {
        if (x509Certificate == null) {
            return false;
        }
        try {
            x509Certificate.checkValidity();
            return true;
        } catch (CertificateExpiredException | CertificateNotYetValidException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public boolean m118509b(X509Certificate x509Certificate) {
        X509Certificate x509Certificate2 = this.f111215d;
        if (x509Certificate2 == null || x509Certificate == null) {
            return false;
        }
        return C29662e.m119328a(C29439b.m118511a(x509Certificate2.getPublicKey().getEncoded()), x509Certificate);
    }

    /* renamed from: a */
    public String m118504a(X509Certificate x509Certificate, String str) {
        try {
            f111212a.mo117454a("encryptString content is " + str);
            return ByteUtils.toHexString(C29672f.m119398a(C29439b.m118511a(x509Certificate.getPublicKey().getEncoded()), str.getBytes()));
        } catch (Throwable th2) {
            f111212a.mo117455a("encryptString error:", th2);
            return "";
        }
    }

    /* renamed from: b */
    public X509Certificate m118507b(String str) {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(C27341e.f103031b);
            InputStream inputStreamM118503c = m118503c(str);
            X509Certificate x509Certificate = (X509Certificate) certificateFactory.generateCertificate(inputStreamM118503c);
            inputStreamM118503c.close();
            return x509Certificate;
        } catch (CertificateException e11) {
            f111212a.mo117455a("getCertificate error:", e11);
            return null;
        } catch (Throwable th2) {
            f111212a.mo117455a("getCertificate ioException:", th2);
            return null;
        }
    }
}
