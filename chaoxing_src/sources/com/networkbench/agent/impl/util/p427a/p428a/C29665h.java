package com.networkbench.agent.impl.util.p427a.p428a;

import java.io.IOException;
import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPrivateKey;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29665h extends BCECPrivateKey {

    /* renamed from: a */
    private transient DERBitString f112069a;

    /* renamed from: b */
    private boolean f112070b;

    public void setPointFormat(String str) {
        this.f112070b = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public C29665h(BCECPrivateKey bCECPrivateKey, BCECPublicKey bCECPublicKey) {
        super(bCECPrivateKey.getAlgorithm(), bCECPrivateKey);
        this.f112069a = m119339a(new C29666i(bCECPublicKey.getAlgorithm(), bCECPublicKey));
        this.f112070b = false;
    }

    /* renamed from: a */
    private DERBitString m119339a(C29666i c29666i) {
        try {
            return SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(c29666i.getEncoded())).getPublicKeyData();
        } catch (IOException unused) {
            return null;
        }
    }

    public byte[] getEncoded() {
        int orderBitLength;
        ECPrivateKey eCPrivateKey;
        ECParameterSpec params = getParams();
        ProviderConfiguration providerConfiguration = BouncyCastleProvider.CONFIGURATION;
        ASN1ObjectIdentifier aSN1ObjectIdentifier = C29666i.f112071a;
        if (params == null) {
            orderBitLength = ECUtil.getOrderBitLength(providerConfiguration, (BigInteger) null, getS());
        } else {
            orderBitLength = ECUtil.getOrderBitLength(providerConfiguration, params.getOrder(), getS());
        }
        if (this.f112069a != null) {
            eCPrivateKey = new ECPrivateKey(orderBitLength, getS(), this.f112069a, aSN1ObjectIdentifier);
        } else {
            eCPrivateKey = new ECPrivateKey(orderBitLength, getS(), aSN1ObjectIdentifier);
        }
        try {
            return new PrivateKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, aSN1ObjectIdentifier), eCPrivateKey).getEncoded("DER");
        } catch (IOException unused) {
            return null;
        }
    }
}
