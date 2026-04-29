package com.networkbench.agent.impl.util.p427a.p428a;

import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p427a.C29656a;
import com.networkbench.agent.impl.util.p427a.C29672f;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.CertPath;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECParameterSpec;
import org.bouncycastle.jce.spec.ECPublicKeySpec;
import org.bouncycastle.operator.InputDecryptorProvider;
import org.bouncycastle.pkcs.PKCS12PfxPdu;
import org.bouncycastle.pkcs.PKCS12SafeBagFactory;
import org.bouncycastle.pkcs.PKCS8EncryptedPrivateKeyInfo;
import org.bouncycastle.pkcs.jcajce.JcePKCSPBEInputDecryptorProviderBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29662e {
    /* renamed from: a */
    public static BCECPublicKey m119327a(X509Certificate x509Certificate) {
        ECPublicKey publicKey = x509Certificate.getPublicKey();
        return new BCECPublicKey(publicKey.getAlgorithm(), new ECPublicKeySpec(publicKey.getQ(), new ECParameterSpec(C29672f.f112097a, C29672f.f112105i, C29672f.f112101e, C29672f.f112102f)), BouncyCastleProvider.CONFIGURATION);
    }

    /* renamed from: b */
    public static CertPath m119331b(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            CertPath certPathM119330b = m119330b(fileInputStream);
            fileInputStream.close();
            return certPathM119330b;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static BCECPrivateKey m119334c(byte[] bArr, String str) throws Exception {
        InputDecryptorProvider inputDecryptorProviderBuild = new JcePKCSPBEInputDecryptorProviderBuilder().setProvider("BC").build(str.toCharArray());
        ContentInfo[] contentInfos = new PKCS12PfxPdu(bArr).getContentInfos();
        if (contentInfos.length != 2) {
            throw new Exception("Only support one pair ContentInfo");
        }
        for (int i11 = 0; i11 != contentInfos.length; i11++) {
            if (!contentInfos[i11].getContentType().equals(PKCSObjectIdentifiers.encryptedData)) {
                return C29656a.m119298a(((PKCS8EncryptedPrivateKeyInfo) new PKCS12SafeBagFactory(contentInfos[i11]).getSafeBags()[0].getBagValue()).decryptPrivateKeyInfo(inputDecryptorProviderBuild).getEncoded());
            }
        }
        throw new Exception("Not found Private Key in this pfx");
    }

    /* renamed from: b */
    public static CertPath m119332b(byte[] bArr) throws CertificateException, NoSuchProviderException {
        return m119330b(new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public static boolean m119328a(BCECPublicKey bCECPublicKey, X509Certificate x509Certificate) {
        try {
            Security.removeProvider("BC");
            Security.addProvider(new BouncyCastleProvider());
            x509Certificate.verify((PublicKey) bCECPublicKey, "BC");
            return true;
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("error verifyCertificate", th2);
            return false;
        }
    }

    /* renamed from: b */
    public static CertPath m119330b(InputStream inputStream) throws CertificateException, NoSuchProviderException {
        return CertificateFactory.getInstance(C27341e.f103031b, "BC").generateCertPath(inputStream, "PKCS7");
    }

    /* renamed from: b */
    public static BCECPublicKey m119333b(byte[] bArr, String str) throws Exception {
        return m119327a(m119326a(bArr, str));
    }

    /* renamed from: a */
    public static X509Certificate m119324a(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            X509Certificate x509CertificateM119323a = m119323a(fileInputStream);
            fileInputStream.close();
            return x509CertificateM119323a;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static X509Certificate m119325a(byte[] bArr) throws CertificateException, NoSuchProviderException {
        return m119323a(new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public static X509Certificate m119323a(InputStream inputStream) throws CertificateException, NoSuchProviderException {
        return (X509Certificate) CertificateFactory.getInstance(C27341e.f103031b, "BC").generateCertificate(inputStream);
    }

    /* renamed from: a */
    public static byte[] m119329a(CertPath certPath) throws CertificateEncodingException {
        return certPath.getEncoded("PKCS7");
    }

    /* renamed from: a */
    public static CertPath m119322a(List<X509Certificate> list) throws CertificateException, NoSuchProviderException {
        return CertificateFactory.getInstance(C27341e.f103031b, "BC").generateCertPath(list);
    }

    /* renamed from: a */
    public static X509Certificate m119326a(byte[] bArr, String str) throws Exception {
        InputDecryptorProvider inputDecryptorProviderBuild = new JcePKCSPBEInputDecryptorProviderBuilder().setProvider("BC").build(str.toCharArray());
        ContentInfo[] contentInfos = new PKCS12PfxPdu(bArr).getContentInfos();
        if (contentInfos.length == 2) {
            for (int i11 = 0; i11 != contentInfos.length; i11++) {
                if (contentInfos[i11].getContentType().equals(PKCSObjectIdentifiers.encryptedData)) {
                    return m119325a(((X509CertificateHolder) new PKCS12SafeBagFactory(contentInfos[i11], inputDecryptorProviderBuild).getSafeBags()[0].getBagValue()).getEncoded());
                }
            }
            throw new Exception("Not found X509Certificate in this pfx");
        }
        throw new Exception("Only support one pair ContentInfo");
    }
}
