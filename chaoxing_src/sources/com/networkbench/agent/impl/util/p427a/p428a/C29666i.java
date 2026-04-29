package com.networkbench.agent.impl.util.p427a.p428a;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29666i extends BCECPublicKey {

    /* renamed from: a */
    public static final ASN1ObjectIdentifier f112071a = new ASN1ObjectIdentifier("1.2.156.10197.1.301");

    /* renamed from: b */
    private boolean f112072b;

    public C29666i(BCECPublicKey bCECPublicKey) {
        super(bCECPublicKey.getAlgorithm(), bCECPublicKey);
        this.f112072b = false;
    }

    public byte[] getEncoded() {
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, f112071a), ASN1OctetString.getInstance(new X9ECPoint(getQ(), this.f112072b).toASN1Primitive()).getOctets()));
    }

    public void setPointFormat(String str) {
        this.f112072b = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public C29666i(String str, BCECPublicKey bCECPublicKey) {
        super(str, bCECPublicKey);
        this.f112072b = false;
    }
}
