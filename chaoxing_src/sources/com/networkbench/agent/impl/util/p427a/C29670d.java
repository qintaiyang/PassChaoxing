package com.networkbench.agent.impl.util.p427a;

import java.util.Arrays;
import org.bouncycastle.crypto.agreement.SM2KeyExchange;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithID;
import org.bouncycastle.crypto.params.SM2KeyExchangePrivateParameters;
import org.bouncycastle.crypto.params.SM2KeyExchangePublicParameters;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29670d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.util.a.d$a */
    public static class a {

        /* renamed from: a */
        private byte[] f112087a;

        /* renamed from: b */
        private byte[] f112088b;

        /* renamed from: c */
        private byte[] f112089c;

        /* renamed from: a */
        public byte[] m119358a() {
            return this.f112087a;
        }

        /* renamed from: b */
        public byte[] m119360b() {
            return this.f112088b;
        }

        /* renamed from: c */
        public byte[] m119362c() {
            return this.f112089c;
        }

        /* renamed from: a */
        public void m119357a(byte[] bArr) {
            this.f112087a = bArr;
        }

        /* renamed from: b */
        public void m119359b(byte[] bArr) {
            this.f112088b = bArr;
        }

        /* renamed from: c */
        public void m119361c(byte[] bArr) {
            this.f112089c = bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m119356a(boolean z11, int i11, ECPrivateKeyParameters eCPrivateKeyParameters, ECPrivateKeyParameters eCPrivateKeyParameters2, byte[] bArr, ECPublicKeyParameters eCPublicKeyParameters, ECPublicKeyParameters eCPublicKeyParameters2, byte[] bArr2) {
        SM2KeyExchange sM2KeyExchange = new SM2KeyExchange();
        sM2KeyExchange.init(new ParametersWithID(new SM2KeyExchangePrivateParameters(z11, eCPrivateKeyParameters, eCPrivateKeyParameters2), bArr));
        return sM2KeyExchange.calculateKey(i11, new ParametersWithID(new SM2KeyExchangePublicParameters(eCPublicKeyParameters, eCPublicKeyParameters2), bArr2));
    }

    /* renamed from: a */
    public static a m119354a(boolean z11, int i11, byte[] bArr, ECPrivateKeyParameters eCPrivateKeyParameters, ECPrivateKeyParameters eCPrivateKeyParameters2, byte[] bArr2, ECPublicKeyParameters eCPublicKeyParameters, ECPublicKeyParameters eCPublicKeyParameters2, byte[] bArr3) {
        SM2KeyExchange sM2KeyExchange = new SM2KeyExchange();
        sM2KeyExchange.init(new ParametersWithID(new SM2KeyExchangePrivateParameters(z11, eCPrivateKeyParameters, eCPrivateKeyParameters2), bArr2));
        byte[][] bArrCalculateKeyWithConfirmation = sM2KeyExchange.calculateKeyWithConfirmation(i11, bArr, new ParametersWithID(new SM2KeyExchangePublicParameters(eCPublicKeyParameters, eCPublicKeyParameters2), bArr3));
        a aVar = new a();
        aVar.m119357a(bArrCalculateKeyWithConfirmation[0]);
        if (z11) {
            aVar.m119361c(bArrCalculateKeyWithConfirmation[1]);
            return aVar;
        }
        aVar.m119359b(bArrCalculateKeyWithConfirmation[1]);
        aVar.m119361c(bArrCalculateKeyWithConfirmation[2]);
        return aVar;
    }

    /* renamed from: a */
    public static boolean m119355a(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }
}
