package com.networkbench.agent.impl.util.p427a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECParameterSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.FixedPointCombMultiplier;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemReader;
import org.bouncycastle.util.io.pem.PemWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29656a {

    /* renamed from: a */
    private static final String f112057a = "EC";

    /* renamed from: b */
    private static final String f112058b = "PUBLIC KEY";

    /* renamed from: c */
    private static final String f112059c = "EC PRIVATE KEY";

    /* renamed from: a */
    public static AsymmetricCipherKeyPair m119288a(ECDomainParameters eCDomainParameters, SecureRandom secureRandom) {
        ECKeyGenerationParameters eCKeyGenerationParameters = new ECKeyGenerationParameters(eCDomainParameters, secureRandom);
        ECKeyPairGenerator eCKeyPairGenerator = new ECKeyPairGenerator();
        eCKeyPairGenerator.init(eCKeyGenerationParameters);
        return eCKeyPairGenerator.generateKeyPair();
    }

    /* renamed from: b */
    public static KeyPair m119305b(ECDomainParameters eCDomainParameters, SecureRandom secureRandom) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(f112057a, "BC");
        keyPairGenerator.initialize((AlgorithmParameterSpec) new ECParameterSpec(eCDomainParameters.getCurve(), eCDomainParameters.getG(), eCDomainParameters.getN(), eCDomainParameters.getH()), secureRandom);
        return keyPairGenerator.generateKeyPair();
    }

    /* renamed from: c */
    public static byte[] m119309c(byte[] bArr) throws IOException {
        X962Parameters x962ParametersM119286a = m119286a(C29672f.f112110n, false);
        DEROctetString dEROctetString = new DEROctetString(bArr);
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(0L));
        aSN1EncodableVector.add(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962ParametersM119286a));
        aSN1EncodableVector.add(dEROctetString);
        return new DERSequence(aSN1EncodableVector).getEncoded("DER");
    }

    /* renamed from: d */
    public static BCECPrivateKey m119310d(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, NoSuchProviderException {
        return KeyFactory.getInstance(f112057a, "BC").generatePrivate(new PKCS8EncodedKeySpec(m119309c(bArr)));
    }

    /* renamed from: f */
    public static BCECPublicKey m119313f(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
        return KeyFactory.getInstance(f112057a, "BC").generatePublic(new X509EncodedKeySpec(bArr));
    }

    /* renamed from: g */
    public static String m119314g(byte[] bArr) throws IOException {
        return m119285a(f112058b, bArr);
    }

    /* renamed from: e */
    public static ECPrivateKeyParameters m119312e(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, NoSuchProviderException {
        return m119291a(m119310d(bArr));
    }

    /* renamed from: d */
    private static byte[] m119311d(String str) throws IOException {
        PemReader pemReader = new PemReader(new InputStreamReader(new ByteArrayInputStream(str.getBytes())));
        try {
            return pemReader.readPemObject().getContent();
        } finally {
            pemReader.close();
        }
    }

    /* renamed from: a */
    public static int m119284a(ECKeyParameters eCKeyParameters) {
        return m119283a(eCKeyParameters.getParameters());
    }

    /* renamed from: a */
    public static int m119283a(ECDomainParameters eCDomainParameters) {
        return (eCDomainParameters.getCurve().getFieldSize() + 7) / 8;
    }

    /* renamed from: b */
    public static String m119304b(byte[] bArr) throws IOException {
        return m119285a(f112059c, bArr);
    }

    /* renamed from: a */
    public static byte[] m119300a(int i11, byte[] bArr) {
        if (bArr.length == i11) {
            return bArr;
        }
        byte[] bArr2 = new byte[i11];
        if (bArr.length > i11) {
            System.arraycopy(bArr, bArr.length - i11, bArr2, 0, i11);
            return bArr2;
        }
        System.arraycopy(bArr, 0, bArr2, i11 - bArr.length, bArr.length);
        return bArr2;
    }

    /* renamed from: b */
    public static byte[] m119307b(ECPrivateKeyParameters eCPrivateKeyParameters, ECPublicKeyParameters eCPublicKeyParameters) throws IOException {
        return PrivateKeyInfo.getInstance(m119302a(eCPrivateKeyParameters, eCPublicKeyParameters)).parsePrivateKey().toASN1Primitive().getEncoded();
    }

    /* renamed from: c */
    public static X9ECParameters m119308c(String str) {
        try {
            if (str.charAt(0) >= '0' && str.charAt(0) <= '2') {
                return ECUtil.getNamedCurveByOid(new ASN1ObjectIdentifier(str));
            }
            if (str.indexOf(32) > 0) {
                return ECUtil.getNamedCurveByName(str.substring(str.indexOf(32) + 1));
            }
            return ECUtil.getNamedCurveByName(str);
        } catch (IllegalArgumentException unused) {
            return ECUtil.getNamedCurveByName(str);
        }
    }

    /* renamed from: a */
    public static ECPrivateKeyParameters m119289a(String str, ECDomainParameters eCDomainParameters) {
        return m119292a(ByteUtils.fromHexString(str), eCDomainParameters);
    }

    /* renamed from: b */
    public static byte[] m119306b(String str) throws IOException {
        return m119311d(str);
    }

    /* renamed from: a */
    public static ECPrivateKeyParameters m119292a(byte[] bArr, ECDomainParameters eCDomainParameters) {
        return m119290a(new BigInteger(1, bArr), eCDomainParameters);
    }

    /* renamed from: a */
    public static ECPrivateKeyParameters m119290a(BigInteger bigInteger, ECDomainParameters eCDomainParameters) {
        return new ECPrivateKeyParameters(bigInteger, eCDomainParameters);
    }

    /* renamed from: a */
    public static ECPublicKeyParameters m119295a(ECPrivateKeyParameters eCPrivateKeyParameters) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        return new ECPublicKeyParameters(new FixedPointCombMultiplier().multiply(parameters.getG(), eCPrivateKeyParameters.getD()), parameters);
    }

    /* renamed from: a */
    public static ECPublicKeyParameters m119294a(BigInteger bigInteger, BigInteger bigInteger2, ECCurve eCCurve, ECDomainParameters eCDomainParameters) {
        return m119297a(bigInteger.toByteArray(), bigInteger2.toByteArray(), eCCurve, eCDomainParameters);
    }

    /* renamed from: a */
    public static ECPublicKeyParameters m119293a(String str, String str2, ECCurve eCCurve, ECDomainParameters eCDomainParameters) {
        return m119297a(ByteUtils.fromHexString(str), ByteUtils.fromHexString(str2), eCCurve, eCDomainParameters);
    }

    /* renamed from: a */
    public static ECPublicKeyParameters m119297a(byte[] bArr, byte[] bArr2, ECCurve eCCurve, ECDomainParameters eCDomainParameters) {
        int iM119283a = m119283a(eCDomainParameters);
        byte[] bArrM119300a = m119300a(iM119283a, bArr);
        byte[] bArrM119300a2 = m119300a(iM119283a, bArr2);
        byte[] bArr3 = new byte[bArrM119300a.length + 1 + bArrM119300a2.length];
        bArr3[0] = 4;
        System.arraycopy(bArrM119300a, 0, bArr3, 1, bArrM119300a.length);
        System.arraycopy(bArrM119300a2, 0, bArr3, bArrM119300a.length + 1, bArrM119300a2.length);
        return new ECPublicKeyParameters(eCCurve.decodePoint(bArr3), eCDomainParameters);
    }

    /* renamed from: a */
    public static ECPrivateKeyParameters m119291a(BCECPrivateKey bCECPrivateKey) {
        ECParameterSpec parameters = bCECPrivateKey.getParameters();
        return new ECPrivateKeyParameters(bCECPrivateKey.getD(), new ECDomainParameters(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH()));
    }

    /* renamed from: a */
    public static ECPublicKeyParameters m119296a(BCECPublicKey bCECPublicKey) {
        ECParameterSpec parameters = bCECPublicKey.getParameters();
        return new ECPublicKeyParameters(bCECPublicKey.getQ(), new ECDomainParameters(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH()));
    }

    /* renamed from: a */
    public static BCECPublicKey m119299a(SubjectPublicKeyInfo subjectPublicKeyInfo) throws InvalidKeySpecException, NoSuchAlgorithmException, IOException, NoSuchProviderException {
        return m119313f(subjectPublicKeyInfo.toASN1Primitive().getEncoded("DER"));
    }

    /* renamed from: a */
    public static byte[] m119302a(ECPrivateKeyParameters eCPrivateKeyParameters, ECPublicKeyParameters eCPublicKeyParameters) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        ECParameterSpec eCParameterSpec = new ECParameterSpec(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH());
        return new BCECPrivateKey(f112057a, eCPrivateKeyParameters, eCPublicKeyParameters != null ? new BCECPublicKey(f112057a, eCPublicKeyParameters, eCParameterSpec, BouncyCastleProvider.CONFIGURATION) : null, eCParameterSpec, BouncyCastleProvider.CONFIGURATION).getEncoded();
    }

    /* renamed from: a */
    public static BCECPrivateKey m119298a(byte[] bArr) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
        return KeyFactory.getInstance(f112057a, "BC").generatePrivate(new PKCS8EncodedKeySpec(bArr));
    }

    /* renamed from: a */
    public static byte[] m119301a(String str) throws IOException {
        return m119311d(str);
    }

    /* renamed from: a */
    public static byte[] m119303a(ECPublicKeyParameters eCPublicKeyParameters) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        return new BCECPublicKey(f112057a, eCPublicKeyParameters, new ECParameterSpec(parameters.getCurve(), parameters.getG(), parameters.getN(), parameters.getH()), BouncyCastleProvider.CONFIGURATION).getEncoded();
    }

    /* renamed from: a */
    public static X9ECParameters m119287a(ECGenParameterSpec eCGenParameterSpec) {
        return m119308c(eCGenParameterSpec.getName());
    }

    /* renamed from: a */
    public static X962Parameters m119286a(java.security.spec.ECParameterSpec eCParameterSpec, boolean z11) {
        if (eCParameterSpec == null) {
            return new X962Parameters(DERNull.INSTANCE);
        }
        ECCurve eCCurveConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
        return new X962Parameters(new X9ECParameters(eCCurveConvertCurve, new X9ECPoint(EC5Util.convertPoint(eCCurveConvertCurve, eCParameterSpec.getGenerator()), z11), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
    }

    /* renamed from: a */
    private static String m119285a(String str, byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PemWriter pemWriter = new PemWriter(new OutputStreamWriter(byteArrayOutputStream));
        try {
            pemWriter.writeObject(new PemObject(str, bArr));
            pemWriter.close();
            return new String(byteArrayOutputStream.toByteArray());
        } catch (Throwable th2) {
            pemWriter.close();
            throw th2;
        }
    }
}
