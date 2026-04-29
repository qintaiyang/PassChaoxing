package com.networkbench.agent.impl.util.p427a.p428a;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.x500.AttributeTypeAndValue;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.asn1.x500.style.IETFUtils;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.ExtendedKeyUsage;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.KeyPurposeId;
import org.bouncycastle.asn1.x509.KeyUsage;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509ExtensionUtils;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29667j {

    /* renamed from: a */
    public static final String f112073a = "SM3withSM2";

    /* renamed from: b */
    private long f112074b;

    /* renamed from: c */
    private X500Name f112075c;

    /* renamed from: d */
    private InterfaceC29657a f112076d;

    /* renamed from: e */
    private KeyPair f112077e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.util.a.a.j$a */
    public enum a {
        RootCA,
        SubCA,
        EndEntity
    }

    /* renamed from: a */
    public X509Certificate m119342a(byte[] bArr) throws Exception {
        return m119340a(a.RootCA, null, bArr, new KeyUsage(6), null);
    }

    /* renamed from: c */
    public X509Certificate m119345c(byte[] bArr) throws Exception {
        return m119343a(bArr, new KeyPurposeId[]{KeyPurposeId.id_kp_clientAuth, KeyPurposeId.id_kp_serverAuth});
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.util.a.a.j$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f112078a;

        static {
            int[] iArr = new int[a.values().length];
            f112078a = iArr;
            try {
                iArr[a.RootCA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112078a[a.SubCA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public X509Certificate m119344b(byte[] bArr) throws Exception {
        return m119340a(a.SubCA, 0, bArr, new KeyUsage(6), null);
    }

    public C29667j(KeyPair keyPair, long j11, X500Name x500Name, InterfaceC29657a interfaceC29657a) {
        this.f112077e = keyPair;
        this.f112074b = j11;
        this.f112075c = x500Name;
        this.f112076d = interfaceC29657a;
    }

    /* renamed from: a */
    public X509Certificate m119343a(byte[] bArr, KeyPurposeId[] keyPurposeIdArr) throws Exception {
        return m119340a(a.SubCA, null, bArr, new KeyUsage(InterfaceC32369r.f125216k1), keyPurposeIdArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private X509Certificate m119340a(a aVar, Integer num, byte[] bArr, KeyUsage keyUsage, KeyPurposeId[] keyPurposeIdArr) throws Exception {
        X500Name x500Name;
        X500Name x500Name2;
        boolean z11;
        X509v3CertificateBuilder x509v3CertificateBuilder;
        JcaX509ExtensionUtils jcaX509ExtensionUtils;
        BasicConstraints basicConstraints;
        if (aVar == a.EndEntity && keyUsage.hasUsages(4)) {
            throw new IllegalArgumentException("keyusage keyCertSign is not allowed in EndEntity Certificate");
        }
        PKCS10CertificationRequest pKCS10CertificationRequest = new PKCS10CertificationRequest(bArr);
        SubjectPublicKeyInfo subjectPublicKeyInfo = pKCS10CertificationRequest.getSubjectPublicKeyInfo();
        PrivateKey privateKey = this.f112077e.getPrivate();
        PublicKey publicKey = this.f112077e.getPublic();
        X500Name subject = pKCS10CertificationRequest.getSubject();
        RDN[] rDNs = subject.getRDNs();
        ArrayList arrayList = new ArrayList(rDNs.length);
        String strValueToString = null;
        String strValueToString2 = null;
        int i11 = 0;
        while (i11 < rDNs.length) {
            RDN rdn = rDNs[i11];
            AttributeTypeAndValue first = rdn.getFirst();
            ASN1ObjectIdentifier type = first.getType();
            X500Name x500Name3 = subject;
            if (BCStyle.EmailAddress.equals(type)) {
                strValueToString = IETFUtils.valueToString(first.getValue());
            } else {
                if (BCStyle.CN.equals(type)) {
                    strValueToString2 = IETFUtils.valueToString(first.getValue());
                }
                arrayList.add(rdn);
            }
            i11++;
            subject = x500Name3;
        }
        X500Name x500Name4 = subject;
        LinkedList linkedList = new LinkedList();
        if (strValueToString != null) {
            x500Name = new X500Name((RDN[]) arrayList.toArray(new RDN[0]));
            linkedList.add(new GeneralName(1, new DERIA5String(strValueToString, true)));
        } else {
            x500Name = x500Name4;
        }
        int i12 = AnonymousClass1.f112078a[aVar.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (this.f112075c.equals(x500Name)) {
                    x500Name2 = this.f112075c;
                    z11 = true;
                }
                BigInteger bigIntegerMo119315a = this.f112076d.mo119315a();
                Date date = new Date();
                x509v3CertificateBuilder = new X509v3CertificateBuilder(this.f112075c, bigIntegerMo119315a, date, new Date(date.getTime() + this.f112074b), x500Name2, subjectPublicKeyInfo);
                jcaX509ExtensionUtils = new JcaX509ExtensionUtils();
                x509v3CertificateBuilder.addExtension(Extension.subjectKeyIdentifier, false, jcaX509ExtensionUtils.createSubjectKeyIdentifier(subjectPublicKeyInfo));
                if (aVar != a.RootCA && !z11) {
                    x509v3CertificateBuilder.addExtension(Extension.authorityKeyIdentifier, false, jcaX509ExtensionUtils.createAuthorityKeyIdentifier(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded())));
                }
                if (aVar != a.EndEntity) {
                    basicConstraints = new BasicConstraints(false);
                } else {
                    basicConstraints = num == null ? new BasicConstraints(true) : new BasicConstraints(num.intValue());
                }
                x509v3CertificateBuilder.addExtension(Extension.basicConstraints, true, basicConstraints);
                x509v3CertificateBuilder.addExtension(Extension.keyUsage, true, keyUsage);
                if (keyPurposeIdArr != null) {
                    x509v3CertificateBuilder.addExtension(Extension.extendedKeyUsage, false, new ExtendedKeyUsage(keyPurposeIdArr));
                    int length = keyPurposeIdArr.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length) {
                            break;
                        }
                        if (!KeyPurposeId.id_kp_serverAuth.equals(keyPurposeIdArr[i13])) {
                            i13++;
                        } else if (strValueToString2 != null) {
                            linkedList.add(new GeneralName(2, new DERIA5String(strValueToString2, true)));
                        } else {
                            throw new IllegalArgumentException("commonName must not be null");
                        }
                    }
                }
                if (!linkedList.isEmpty()) {
                    x509v3CertificateBuilder.addExtension(Extension.subjectAlternativeName, false, new GeneralNames((GeneralName[]) linkedList.toArray(new GeneralName[0])));
                }
                X509Certificate certificate = new JcaX509CertificateConverter().setProvider("BC").getCertificate(x509v3CertificateBuilder.build(m119341a(publicKey).build(privateKey)));
                certificate.verify(publicKey);
                return certificate;
            }
            if (this.f112075c.equals(x500Name)) {
                throw new IllegalArgumentException("subject MUST not equals issuer for certLevel " + aVar);
            }
        } else if (this.f112075c.equals(x500Name)) {
            x500Name = this.f112075c;
        } else {
            throw new IllegalArgumentException("subject != issuer for certLevel " + a.RootCA);
        }
        x500Name2 = x500Name;
        z11 = false;
        BigInteger bigIntegerMo119315a2 = this.f112076d.mo119315a();
        Date date2 = new Date();
        x509v3CertificateBuilder = new X509v3CertificateBuilder(this.f112075c, bigIntegerMo119315a2, date2, new Date(date2.getTime() + this.f112074b), x500Name2, subjectPublicKeyInfo);
        jcaX509ExtensionUtils = new JcaX509ExtensionUtils();
        x509v3CertificateBuilder.addExtension(Extension.subjectKeyIdentifier, false, jcaX509ExtensionUtils.createSubjectKeyIdentifier(subjectPublicKeyInfo));
        if (aVar != a.RootCA) {
            x509v3CertificateBuilder.addExtension(Extension.authorityKeyIdentifier, false, jcaX509ExtensionUtils.createAuthorityKeyIdentifier(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded())));
        }
        if (aVar != a.EndEntity) {
        }
        x509v3CertificateBuilder.addExtension(Extension.basicConstraints, true, basicConstraints);
        x509v3CertificateBuilder.addExtension(Extension.keyUsage, true, keyUsage);
        if (keyPurposeIdArr != null) {
        }
        if (!linkedList.isEmpty()) {
        }
        X509Certificate certificate2 = new JcaX509CertificateConverter().setProvider("BC").getCertificate(x509v3CertificateBuilder.build(m119341a(publicKey).build(privateKey)));
        certificate2.verify(publicKey);
        return certificate2;
    }

    /* renamed from: a */
    private JcaContentSignerBuilder m119341a(PublicKey publicKey) throws Exception {
        if (publicKey.getAlgorithm().equals("EC")) {
            JcaContentSignerBuilder jcaContentSignerBuilder = new JcaContentSignerBuilder(f112073a);
            jcaContentSignerBuilder.setProvider("BC");
            return jcaContentSignerBuilder;
        }
        throw new Exception("Unsupported PublicKey Algorithm:" + publicKey.getAlgorithm());
    }
}
