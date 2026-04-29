package com.networkbench.agent.impl.util.p427a;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.SM2Engine;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithID;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.SM2Signer;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.ec.custom.gm.SM2P256V1Curve;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29672f extends C29668b {

    /* renamed from: a */
    public static final SM2P256V1Curve f112097a;

    /* renamed from: b */
    public static final BigInteger f112098b;

    /* renamed from: c */
    public static final BigInteger f112099c;

    /* renamed from: d */
    public static final BigInteger f112100d;

    /* renamed from: e */
    public static final BigInteger f112101e;

    /* renamed from: f */
    public static final BigInteger f112102f;

    /* renamed from: g */
    public static final BigInteger f112103g;

    /* renamed from: h */
    public static final BigInteger f112104h;

    /* renamed from: i */
    public static final ECPoint f112105i;

    /* renamed from: j */
    public static final ECDomainParameters f112106j;

    /* renamed from: k */
    public static final int f112107k;

    /* renamed from: l */
    public static final EllipticCurve f112108l;

    /* renamed from: m */
    public static final java.security.spec.ECPoint f112109m;

    /* renamed from: n */
    public static final ECParameterSpec f112110n;

    /* renamed from: o */
    public static final int f112111o = 32;

    /* renamed from: a */
    public static AsymmetricCipherKeyPair m119382a() {
        return C29656a.m119288a(f112106j, new SecureRandom());
    }

    /* renamed from: b */
    public static KeyPair m119400b() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return C29656a.m119305b(f112106j, new SecureRandom());
    }

    /* renamed from: c */
    public static byte[] m119408c(byte[] bArr) throws Exception {
        return m119407c(SM2Engine.Mode.C1C3C2, bArr);
    }

    /* renamed from: f */
    private static byte[] m119411f(byte[] bArr) {
        int length = bArr.length;
        int i11 = f112107k;
        if (length == i11) {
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

    static {
        SM2P256V1Curve sM2P256V1Curve = new SM2P256V1Curve();
        f112097a = sM2P256V1Curve;
        BigInteger q11 = sM2P256V1Curve.getQ();
        f112098b = q11;
        BigInteger bigInteger = sM2P256V1Curve.getA().toBigInteger();
        f112099c = bigInteger;
        BigInteger bigInteger2 = sM2P256V1Curve.getB().toBigInteger();
        f112100d = bigInteger2;
        BigInteger order = sM2P256V1Curve.getOrder();
        f112101e = order;
        BigInteger cofactor = sM2P256V1Curve.getCofactor();
        f112102f = cofactor;
        BigInteger bigInteger3 = new BigInteger("32C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7", 16);
        f112103g = bigInteger3;
        BigInteger bigInteger4 = new BigInteger("BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0", 16);
        f112104h = bigInteger4;
        ECPoint eCPointCreatePoint = sM2P256V1Curve.createPoint(bigInteger3, bigInteger4);
        f112105i = eCPointCreatePoint;
        ECDomainParameters eCDomainParameters = new ECDomainParameters(sM2P256V1Curve, eCPointCreatePoint, order, cofactor);
        f112106j = eCDomainParameters;
        f112107k = C29656a.m119283a(eCDomainParameters);
        EllipticCurve ellipticCurve = new EllipticCurve(new ECFieldFp(q11), bigInteger, bigInteger2);
        f112108l = ellipticCurve;
        java.security.spec.ECPoint eCPoint = new java.security.spec.ECPoint(eCPointCreatePoint.getAffineXCoord().toBigInteger(), eCPointCreatePoint.getAffineYCoord().toBigInteger());
        f112109m = eCPoint;
        f112110n = new ECParameterSpec(ellipticCurve, eCPoint, order, cofactor.intValue());
    }

    /* renamed from: c */
    public static byte[] m119407c(SM2Engine.Mode mode, byte[] bArr) throws Exception {
        byte[] octets;
        byte[] octets2;
        ASN1Sequence dERSequence = DERSequence.getInstance(bArr);
        byte[] byteArray = dERSequence.getObjectAt(0).getValue().toByteArray();
        byte[] byteArray2 = dERSequence.getObjectAt(1).getValue().toByteArray();
        byte[] bArrM119411f = m119411f(byteArray);
        byte[] bArrM119411f2 = m119411f(byteArray2);
        if (mode == SM2Engine.Mode.C1C2C3) {
            octets = dERSequence.getObjectAt(2).getOctets();
            octets2 = dERSequence.getObjectAt(3).getOctets();
        } else {
            if (mode != SM2Engine.Mode.C1C3C2) {
                throw new Exception("Unsupported mode:" + mode);
            }
            byte[] octets3 = dERSequence.getObjectAt(2).getOctets();
            octets = dERSequence.getObjectAt(3).getOctets();
            octets2 = octets3;
        }
        byte[] bArr2 = new byte[bArrM119411f.length + 1 + bArrM119411f2.length + octets.length + octets2.length];
        bArr2[0] = 4;
        System.arraycopy(bArrM119411f, 0, bArr2, 1, bArrM119411f.length);
        int length = 1 + bArrM119411f.length;
        System.arraycopy(bArrM119411f2, 0, bArr2, length, bArrM119411f2.length);
        int length2 = length + bArrM119411f2.length;
        if (mode == SM2Engine.Mode.C1C2C3) {
            System.arraycopy(octets, 0, bArr2, length2, octets.length);
            System.arraycopy(octets2, 0, bArr2, length2 + octets.length, octets2.length);
            return bArr2;
        }
        if (mode == SM2Engine.Mode.C1C3C2) {
            System.arraycopy(octets2, 0, bArr2, length2, octets2.length);
            System.arraycopy(octets, 0, bArr2, length2 + octets2.length, octets.length);
        }
        return bArr2;
    }

    /* renamed from: e */
    public static byte[] m119410e(byte[] bArr) throws IOException {
        BigInteger bigInteger = new BigInteger(1, m119399a(bArr, 0, 32));
        BigInteger bigInteger2 = new BigInteger(1, m119399a(bArr, 32, 32));
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(bigInteger));
        aSN1EncodableVector.add(new ASN1Integer(bigInteger2));
        return new DERSequence(aSN1EncodableVector).getEncoded("DER");
    }

    /* renamed from: a */
    public static byte[] m119394a(BCECPrivateKey bCECPrivateKey) {
        return m119411f(bCECPrivateKey.getD().toByteArray());
    }

    /* renamed from: b */
    public static byte[] m119406b(byte[] bArr) throws Exception {
        return m119402b(SM2Engine.Mode.C1C3C2, C29656a.m119283a(f112106j), 32, bArr);
    }

    /* renamed from: d */
    public static byte[] m119409d(byte[] bArr) {
        ASN1Sequence dERSequence = DERSequence.getInstance(bArr);
        byte[] byteArray = dERSequence.getObjectAt(0).getValue().toByteArray();
        byte[] byteArray2 = dERSequence.getObjectAt(1).getValue().toByteArray();
        byte[] bArrM119411f = m119411f(byteArray);
        byte[] bArrM119411f2 = m119411f(byteArray2);
        byte[] bArr2 = new byte[bArrM119411f.length + bArrM119411f2.length];
        System.arraycopy(bArrM119411f, 0, bArr2, 0, bArrM119411f.length);
        System.arraycopy(bArrM119411f2, 0, bArr2, bArrM119411f.length, bArrM119411f2.length);
        return bArr2;
    }

    /* renamed from: a */
    public static byte[] m119397a(BCECPublicKey bCECPublicKey) {
        byte[] encoded = bCECPublicKey.getQ().getEncoded(false);
        int i11 = f112107k * 2;
        byte[] bArr = new byte[i11];
        System.arraycopy(encoded, 1, bArr, 0, i11);
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m119403b(SM2Engine.Mode mode, byte[] bArr) throws Exception {
        return m119402b(mode, C29656a.m119283a(f112106j), 32, bArr);
    }

    /* renamed from: a */
    public static byte[] m119398a(BCECPublicKey bCECPublicKey, byte[] bArr) throws InvalidCipherTextException {
        return m119388a(SM2Engine.Mode.C1C3C2, C29656a.m119296a(bCECPublicKey), bArr);
    }

    /* renamed from: b */
    public static byte[] m119401b(int i11, int i12, byte[] bArr) throws Exception {
        return m119402b(SM2Engine.Mode.C1C3C2, i11, i12, bArr);
    }

    /* renamed from: b */
    public static byte[] m119402b(SM2Engine.Mode mode, int i11, int i12, byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[i11];
        byte[] bArr3 = new byte[i11];
        int length = (((bArr.length - i11) - i11) - 1) - i12;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[i12];
        System.arraycopy(bArr, 1, bArr2, 0, i11);
        int i13 = i11 + 1;
        System.arraycopy(bArr, i13, bArr3, 0, i11);
        int i14 = i13 + i11;
        if (mode == SM2Engine.Mode.C1C2C3) {
            System.arraycopy(bArr, i14, bArr4, 0, length);
            System.arraycopy(bArr, i14 + length, bArr5, 0, i12);
        } else if (mode == SM2Engine.Mode.C1C3C2) {
            System.arraycopy(bArr, i14, bArr5, 0, i12);
            System.arraycopy(bArr, i14 + i12, bArr4, 0, length);
        } else {
            throw new Exception("Unsupported mode:" + mode);
        }
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[4];
        aSN1EncodableArr[0] = new ASN1Integer(new BigInteger(1, bArr2));
        aSN1EncodableArr[1] = new ASN1Integer(new BigInteger(1, bArr3));
        if (mode == SM2Engine.Mode.C1C2C3) {
            aSN1EncodableArr[2] = new DEROctetString(bArr4);
            aSN1EncodableArr[3] = new DEROctetString(bArr5);
        } else if (mode == SM2Engine.Mode.C1C3C2) {
            aSN1EncodableArr[2] = new DEROctetString(bArr5);
            aSN1EncodableArr[3] = new DEROctetString(bArr4);
        }
        return new DERSequence(aSN1EncodableArr).getEncoded("DER");
    }

    /* renamed from: a */
    public static byte[] m119390a(SM2Engine.Mode mode, BCECPublicKey bCECPublicKey, byte[] bArr) throws InvalidCipherTextException {
        return m119388a(mode, C29656a.m119296a(bCECPublicKey), bArr);
    }

    /* renamed from: a */
    public static byte[] m119393a(ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        return m119388a(SM2Engine.Mode.C1C3C2, eCPublicKeyParameters, bArr);
    }

    /* renamed from: a */
    public static byte[] m119388a(SM2Engine.Mode mode, ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        SM2Engine sM2Engine = new SM2Engine(mode);
        sM2Engine.init(true, new ParametersWithRandom(eCPublicKeyParameters, new SecureRandom()));
        return sM2Engine.processBlock(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static byte[] m119395a(BCECPrivateKey bCECPrivateKey, byte[] bArr) throws InvalidCipherTextException {
        return m119387a(SM2Engine.Mode.C1C3C2, C29656a.m119291a(bCECPrivateKey), bArr);
    }

    /* renamed from: a */
    public static byte[] m119389a(SM2Engine.Mode mode, BCECPrivateKey bCECPrivateKey, byte[] bArr) throws InvalidCipherTextException {
        return m119387a(mode, C29656a.m119291a(bCECPrivateKey), bArr);
    }

    /* renamed from: a */
    public static byte[] m119391a(ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        return m119387a(SM2Engine.Mode.C1C3C2, eCPrivateKeyParameters, bArr);
    }

    /* renamed from: a */
    public static byte[] m119387a(SM2Engine.Mode mode, ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr) throws InvalidCipherTextException {
        SM2Engine sM2Engine = new SM2Engine(mode);
        sM2Engine.init(false, eCPrivateKeyParameters);
        return sM2Engine.processBlock(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static C29669c m119381a(byte[] bArr) throws Exception {
        return m119379a(SM2Engine.Mode.C1C3C2, C29656a.m119283a(f112106j), 32, bArr);
    }

    /* renamed from: a */
    public static C29669c m119380a(SM2Engine.Mode mode, byte[] bArr) throws Exception {
        return m119379a(mode, C29656a.m119283a(f112106j), 32, bArr);
    }

    /* renamed from: a */
    public static C29669c m119378a(int i11, int i12, byte[] bArr) throws Exception {
        return m119379a(SM2Engine.Mode.C1C3C2, i11, i12, bArr);
    }

    /* renamed from: a */
    public static C29669c m119379a(SM2Engine.Mode mode, int i11, int i12, byte[] bArr) throws Exception {
        int i13 = (i11 * 2) + 1;
        byte[] bArr2 = new byte[i13];
        int length = (bArr.length - i13) - i12;
        byte[] bArr3 = new byte[length];
        byte[] bArr4 = new byte[i12];
        System.arraycopy(bArr, 0, bArr2, 0, i13);
        if (mode == SM2Engine.Mode.C1C2C3) {
            System.arraycopy(bArr, i13, bArr3, 0, length);
            System.arraycopy(bArr, i13 + length, bArr4, 0, i12);
        } else if (mode == SM2Engine.Mode.C1C3C2) {
            System.arraycopy(bArr, i13, bArr4, 0, i12);
            System.arraycopy(bArr, i13 + i12, bArr3, 0, length);
        } else {
            throw new Exception("Unsupported mode:" + mode);
        }
        C29669c c29669c = new C29669c();
        c29669c.m119346a(bArr2);
        c29669c.m119348b(bArr3);
        c29669c.m119350c(bArr4);
        c29669c.m119352d(bArr);
        return c29669c;
    }

    /* renamed from: b */
    public static byte[] m119405b(BCECPrivateKey bCECPrivateKey, byte[] bArr) throws CryptoException {
        return m119392a(C29656a.m119291a(bCECPrivateKey), (byte[]) null, bArr);
    }

    /* renamed from: b */
    public static byte[] m119404b(ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr) throws CryptoException {
        return m119392a(eCPrivateKeyParameters, (byte[]) null, bArr);
    }

    /* renamed from: a */
    public static byte[] m119396a(BCECPrivateKey bCECPrivateKey, byte[] bArr, byte[] bArr2) throws CryptoException {
        return m119392a(C29656a.m119291a(bCECPrivateKey), bArr, bArr2);
    }

    /* renamed from: a */
    public static byte[] m119392a(ECPrivateKeyParameters eCPrivateKeyParameters, byte[] bArr, byte[] bArr2) throws CryptoException {
        SM2Signer sM2Signer = new SM2Signer();
        CipherParameters parametersWithRandom = new ParametersWithRandom(eCPrivateKeyParameters, new SecureRandom());
        if (bArr != null) {
            parametersWithRandom = new ParametersWithID(parametersWithRandom, bArr);
        }
        sM2Signer.init(true, parametersWithRandom);
        sM2Signer.update(bArr2, 0, bArr2.length);
        return sM2Signer.generateSignature();
    }

    /* renamed from: a */
    public static boolean m119385a(BCECPublicKey bCECPublicKey, byte[] bArr, byte[] bArr2) {
        return m119384a(C29656a.m119296a(bCECPublicKey), (byte[]) null, bArr, bArr2);
    }

    /* renamed from: a */
    public static boolean m119383a(ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr, byte[] bArr2) {
        return m119384a(eCPublicKeyParameters, (byte[]) null, bArr, bArr2);
    }

    /* renamed from: a */
    public static boolean m119386a(BCECPublicKey bCECPublicKey, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return m119384a(C29656a.m119296a(bCECPublicKey), bArr, bArr2, bArr3);
    }

    /* renamed from: a */
    public static boolean m119384a(ECPublicKeyParameters eCPublicKeyParameters, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        SM2Signer sM2Signer = new SM2Signer();
        if (bArr != null) {
            eCPublicKeyParameters = new ParametersWithID(eCPublicKeyParameters, bArr);
        }
        sM2Signer.init(false, eCPublicKeyParameters);
        sM2Signer.update(bArr2, 0, bArr2.length);
        return sM2Signer.verifySignature(bArr3);
    }

    /* renamed from: a */
    private static byte[] m119399a(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return bArr2;
    }
}
