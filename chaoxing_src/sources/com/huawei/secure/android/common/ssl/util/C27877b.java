package com.huawei.secure.android.common.ssl.util;

import android.net.http.SslCertificate;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import java.io.ByteArrayInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27877b {

    /* renamed from: a */
    private static final String f105415a = "b";

    /* renamed from: b */
    private static final int f105416b = 5;

    /* renamed from: a */
    public static X509Certificate m112776a(String str) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(str.getBytes()));
        } catch (CertificateException e11) {
            C27880e.m112805b(f105415a, "generateX509FromStr: CertificateException" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m112784b(X509Certificate[] x509CertificateArr) throws CertificateNotYetValidException, CertificateExpiredException {
        Date date = new Date();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            try {
                x509Certificate.checkValidity(date);
            } catch (CertificateExpiredException e11) {
                e = e11;
                C27880e.m112805b(f105415a, "verifyCertificateDate: exception : " + e.getMessage());
                return false;
            } catch (CertificateNotYetValidException e12) {
                e = e12;
                C27880e.m112805b(f105415a, "verifyCertificateDate: exception : " + e.getMessage());
                return false;
            } catch (Exception e13) {
                C27880e.m112805b(f105415a, "verifyCertificateDate : exception : " + e13.getMessage());
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m112781a(X509Certificate x509Certificate, X509Certificate[] x509CertificateArr, X509CRL x509crl, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        return !m112780a(x509Certificate, x509CertificateArr) && !m112783a(x509CertificateArr, x509crl) && m112778a(x509CertificateArr[x509CertificateArr.length - 1], str) && m112784b(x509CertificateArr);
    }

    /* renamed from: a */
    public static boolean m112783a(X509Certificate[] x509CertificateArr, X509CRL x509crl) {
        ArrayList arrayList = new ArrayList();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            arrayList.add(x509Certificate.getSerialNumber());
        }
        if (x509crl == null) {
            return true;
        }
        try {
            Set<? extends X509CRLEntry> revokedCertificates = x509crl.getRevokedCertificates();
            if (revokedCertificates == null || revokedCertificates.isEmpty()) {
                return true;
            }
            Iterator<? extends X509CRLEntry> it = revokedCertificates.iterator();
            while (it.hasNext()) {
                if (arrayList.contains(it.next().getSerialNumber())) {
                    C27880e.m112805b(f105415a, "verify: certificate revoked");
                    return false;
                }
            }
            return true;
        } catch (Exception e11) {
            C27880e.m112805b(f105415a, "verify: revoked verify exception : " + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m112778a(X509Certificate x509Certificate, String str) {
        if (str.equals(x509Certificate.getSubjectDN().getName())) {
            return true;
        }
        C27880e.m112805b(f105415a, "verify: subject name is error");
        return false;
    }

    /* renamed from: a */
    public static boolean m112779a(X509Certificate x509Certificate, X509Certificate x509Certificate2) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        try {
            x509Certificate2.verify(x509Certificate.getPublicKey());
            if (m112784b(new X509Certificate[]{x509Certificate, x509Certificate2})) {
                return true;
            }
            C27880e.m112805b(f105415a, "verify: date not right");
            return false;
        } catch (InvalidKeyException e11) {
            C27880e.m112805b(f105415a, "verify: publickey InvalidKeyException " + e11.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e12) {
            C27880e.m112805b(f105415a, "verify: publickey NoSuchAlgorithmException " + e12.getMessage());
            return false;
        } catch (NoSuchProviderException e13) {
            C27880e.m112805b(f105415a, "verify: publickey NoSuchProviderException " + e13.getMessage());
            return false;
        } catch (SignatureException e14) {
            C27880e.m112805b(f105415a, "verify: publickey SignatureException " + e14.getMessage());
            return false;
        } catch (CertificateException e15) {
            C27880e.m112805b(f105415a, "verify: publickey CertificateException " + e15.getMessage());
            return false;
        } catch (Exception e16) {
            C27880e.m112805b(f105415a, "verify: Exception " + e16.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m112780a(X509Certificate x509Certificate, X509Certificate[] x509CertificateArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        Principal principal = null;
        int i11 = 0;
        while (i11 < x509CertificateArr.length) {
            X509Certificate x509Certificate2 = x509CertificateArr[i11];
            Principal issuerDN = x509Certificate2.getIssuerDN();
            Principal subjectDN = x509Certificate2.getSubjectDN();
            if (principal != null) {
                if (issuerDN.equals(principal)) {
                    x509CertificateArr[i11].verify(x509CertificateArr[i11 - 1].getPublicKey());
                } else {
                    C27880e.m112805b(f105415a, "verify: principalIssuer not match");
                    return false;
                }
            }
            i11++;
            principal = subjectDN;
        }
        return m112779a(x509Certificate, x509CertificateArr[0]) && m112784b(x509CertificateArr) && m112777a(x509Certificate) && m112782a(x509CertificateArr);
    }

    /* renamed from: a */
    public static X509Certificate m112775a(SslCertificate sslCertificate) {
        byte[] byteArray = SslCertificate.saveState(sslCertificate).getByteArray("x509-certificate");
        if (byteArray == null) {
            return null;
        }
        try {
            return (X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(byteArray));
        } catch (CertificateException e11) {
            C27880e.m112804a(f105415a, "exception", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m112782a(X509Certificate[] x509CertificateArr) {
        for (int i11 = 0; i11 < x509CertificateArr.length - 1; i11++) {
            if (!m112777a(x509CertificateArr[i11])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m112777a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        return x509Certificate.getKeyUsage()[5];
    }
}
