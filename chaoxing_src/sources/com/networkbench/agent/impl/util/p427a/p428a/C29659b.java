package com.networkbench.agent.impl.util.p427a.p428a;

import com.networkbench.agent.impl.util.p427a.p428a.p429a.C29658a;
import java.security.PrivateKey;
import java.util.Map;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameBuilder;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DefaultDigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DefaultSignatureAlgorithmIdentifierFinder;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.jcajce.JcaPKCS10CertificationRequestBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29659b {
    /* renamed from: a */
    public static X500Name m119316a(Map<String, String> map) throws C29658a {
        if (map == null || map.size() == 0) {
            throw new C29658a("names can not be empty");
        }
        try {
            X500NameBuilder x500NameBuilder = new X500NameBuilder();
            BCStyle bCStyle = BCStyle.INSTANCE;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                x500NameBuilder.addRDN(bCStyle.attrNameToOID(entry.getKey()), entry.getValue());
            }
            return x500NameBuilder.build();
        } catch (Throwable th2) {
            throw new C29658a(th2.getMessage(), th2);
        }
    }

    /* renamed from: b */
    public static AlgorithmIdentifier m119319b(String str) {
        return new DefaultDigestAlgorithmIdentifierFinder().find(m119317a(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static PKCS10CertificationRequest m119318a(X500Name x500Name, C29666i c29666i, PrivateKey privateKey, String str) throws OperatorCreationException {
        return new JcaPKCS10CertificationRequestBuilder(x500Name, c29666i).build(new JcaContentSignerBuilder(str).setProvider("BC").build(privateKey));
    }

    /* renamed from: a */
    public static AlgorithmIdentifier m119317a(String str) {
        return new DefaultSignatureAlgorithmIdentifierFinder().find(str);
    }
}
