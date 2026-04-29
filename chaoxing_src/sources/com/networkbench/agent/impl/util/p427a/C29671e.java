package com.networkbench.agent.impl.util.p427a;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithID;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.DSAKCalculator;
import org.bouncycastle.crypto.signers.RandomDSAKCalculator;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECFieldElement;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.ec.FixedPointCombMultiplier;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.encoders.Hex;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29671e implements ECConstants {

    /* renamed from: a */
    private static final int f112090a = 32;

    /* renamed from: b */
    private final DSAKCalculator f112091b = new RandomDSAKCalculator();

    /* renamed from: c */
    private Digest f112092c = null;

    /* renamed from: d */
    private ECDomainParameters f112093d;

    /* renamed from: e */
    private ECPoint f112094e;

    /* renamed from: f */
    private ECKeyParameters f112095f;

    /* renamed from: g */
    private byte[] f112096g;

    /* renamed from: c */
    private byte[] m119366c() {
        byte[] bArr = new byte[this.f112092c.getDigestSize()];
        this.f112092c.doFinal(bArr, 0);
        m119368a();
        return bArr;
    }

    /* renamed from: a */
    public void m119369a(boolean z11, CipherParameters cipherParameters) throws RuntimeException {
        m119370a(z11, (Digest) new SM3Digest(), cipherParameters);
    }

    /* renamed from: b */
    public ECMultiplier m119376b() {
        return new FixedPointCombMultiplier();
    }

    /* renamed from: d */
    private byte[] m119367d(byte[] bArr) {
        this.f112092c.reset();
        m119364a(this.f112092c, bArr);
        m119363a(this.f112092c, this.f112093d.getCurve().getA());
        m119363a(this.f112092c, this.f112093d.getCurve().getB());
        m119363a(this.f112092c, this.f112093d.getG().getAffineXCoord());
        m119363a(this.f112092c, this.f112093d.getG().getAffineYCoord());
        m119363a(this.f112092c, this.f112094e.getAffineXCoord());
        m119363a(this.f112092c, this.f112094e.getAffineYCoord());
        byte[] bArr2 = new byte[this.f112092c.getDigestSize()];
        this.f112092c.doFinal(bArr2, 0);
        return bArr2;
    }

    /* renamed from: a */
    public void m119370a(boolean z11, Digest digest, CipherParameters cipherParameters) throws RuntimeException {
        if (digest.getDigestSize() != 32) {
            throw new RuntimeException("Digest size must be 32");
        }
        this.f112092c = digest;
        if (cipherParameters instanceof ParametersWithID) {
            ParametersWithID parametersWithID = (ParametersWithID) cipherParameters;
            CipherParameters parameters = parametersWithID.getParameters();
            this.f112096g = parametersWithID.getID();
            cipherParameters = parameters;
        } else {
            this.f112096g = Hex.decode("31323334353637383132333435363738");
        }
        if (!z11) {
            ECKeyParameters eCKeyParameters = (ECKeyParameters) cipherParameters;
            this.f112095f = eCKeyParameters;
            this.f112093d = eCKeyParameters.getParameters();
            this.f112094e = this.f112095f.getQ();
            return;
        }
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            ECKeyParameters parameters2 = parametersWithRandom.getParameters();
            this.f112095f = parameters2;
            ECDomainParameters parameters3 = parameters2.getParameters();
            this.f112093d = parameters3;
            this.f112091b.init(parameters3.getN(), parametersWithRandom.getRandom());
        } else {
            ECKeyParameters eCKeyParameters2 = (ECKeyParameters) cipherParameters;
            this.f112095f = eCKeyParameters2;
            ECDomainParameters parameters4 = eCKeyParameters2.getParameters();
            this.f112093d = parameters4;
            this.f112091b.init(parameters4.getN(), CryptoServicesRegistrar.getSecureRandom());
        }
        this.f112094e = m119376b().multiply(this.f112093d.getG(), this.f112095f.getD()).normalize();
    }

    /* renamed from: b */
    public BigInteger m119375b(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    /* renamed from: c */
    public BigInteger[] m119377c(byte[] bArr) throws IOException {
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(ASN1Primitive.fromByteArray(bArr));
        if (aSN1Sequence.size() != 2) {
            return null;
        }
        BigInteger value = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).getValue();
        BigInteger value2 = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(1)).getValue();
        if (Arrays.constantTimeAreEqual(m119372a(value, value2), bArr)) {
            return new BigInteger[]{value, value2};
        }
        return null;
    }

    /* renamed from: a */
    public byte[] m119374a(byte[] bArr, int i11, int i12) {
        byte[] bArrM119367d = m119367d(this.f112096g);
        this.f112092c.update(bArrM119367d, 0, bArrM119367d.length);
        this.f112092c.update(bArr, i11, i12);
        byte[] bArr2 = new byte[32];
        this.f112092c.doFinal(bArr2, 0);
        return bArr2;
    }

    /* renamed from: a */
    public boolean m119371a(byte[] bArr, byte[] bArr2) {
        try {
            BigInteger[] bigIntegerArrM119377c = m119377c(bArr2);
            if (bigIntegerArrM119377c != null) {
                return m119365a(bArr, bigIntegerArrM119377c[0], bigIntegerArrM119377c[1]);
            }
        } catch (IOException unused) {
        }
        return false;
    }

    /* renamed from: a */
    public void m119368a() {
        this.f112092c.reset();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.bouncycastle.crypto.CryptoException */
    /* renamed from: a */
    public byte[] m119373a(byte[] bArr) throws CryptoException {
        BigInteger n11 = this.f112093d.getN();
        BigInteger bigIntegerM119375b = m119375b(bArr);
        BigInteger d11 = this.f112095f.getD();
        ECMultiplier eCMultiplierM119376b = m119376b();
        while (true) {
            BigInteger bigIntegerNextK = this.f112091b.nextK();
            BigInteger bigIntegerMod = bigIntegerM119375b.add(eCMultiplierM119376b.multiply(this.f112093d.getG(), bigIntegerNextK).normalize().getAffineXCoord().toBigInteger()).mod(n11);
            if (!bigIntegerMod.equals(ZERO) && !bigIntegerMod.add(bigIntegerNextK).equals(n11)) {
                BigInteger bigIntegerMod2 = d11.add(ONE).modInverse(n11).multiply(bigIntegerNextK.subtract(bigIntegerMod.multiply(d11)).mod(n11)).mod(n11);
                if (!bigIntegerMod2.equals(ZERO)) {
                    try {
                        return m119372a(bigIntegerMod, bigIntegerMod2);
                    } catch (IOException e11) {
                        throw new CryptoException("unable to encode signature: " + e11.getMessage(), e11);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m119365a(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger n11 = this.f112093d.getN();
        if (bigInteger.compareTo(ONE) < 0 || bigInteger.compareTo(n11) >= 0 || bigInteger2.compareTo(ONE) < 0 || bigInteger2.compareTo(n11) >= 0) {
            return false;
        }
        BigInteger bigIntegerM119375b = m119375b(bArr);
        BigInteger bigIntegerMod = bigInteger.add(bigInteger2).mod(n11);
        if (bigIntegerMod.equals(ZERO)) {
            return false;
        }
        ECPoint eCPointNormalize = ECAlgorithms.sumOfTwoMultiplies(this.f112093d.getG(), bigInteger2, this.f112095f.getQ(), bigIntegerMod).normalize();
        if (eCPointNormalize.isInfinity()) {
            return false;
        }
        return bigIntegerM119375b.add(eCPointNormalize.getAffineXCoord().toBigInteger()).mod(n11).equals(bigInteger);
    }

    /* renamed from: a */
    private void m119364a(Digest digest, byte[] bArr) {
        int length = bArr.length * 8;
        digest.update((byte) ((length >> 8) & 255));
        digest.update((byte) (length & 255));
        digest.update(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    private void m119363a(Digest digest, ECFieldElement eCFieldElement) {
        byte[] encoded = eCFieldElement.getEncoded();
        digest.update(encoded, 0, encoded.length);
    }

    /* renamed from: a */
    public byte[] m119372a(BigInteger bigInteger, BigInteger bigInteger2) throws IOException {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(bigInteger));
        aSN1EncodableVector.add(new ASN1Integer(bigInteger2));
        return new DERSequence(aSN1EncodableVector).getEncoded("DER");
    }
}
