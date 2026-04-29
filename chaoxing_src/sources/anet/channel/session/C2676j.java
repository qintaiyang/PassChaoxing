package anet.channel.session;

import anet.channel.Session;
import anet.channel.security.ISecurity;
import anet.channel.util.ALog;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.SpdyProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2676j implements AccsSSLCallback {

    /* renamed from: a */
    final /* synthetic */ TnetSpdySession f2267a;

    public C2676j(TnetSpdySession tnetSpdySession) {
        this.f2267a = tnetSpdySession;
    }

    @Override // org.android.spdy.AccsSSLCallback
    public byte[] getSSLPublicKey(int i11, byte[] bArr) {
        byte[] bArrDecrypt;
        try {
            TnetSpdySession tnetSpdySession = this.f2267a;
            bArrDecrypt = tnetSpdySession.f2239G.decrypt(((Session) tnetSpdySession).f1953a, ISecurity.CIPHER_ALGORITHM_AES128, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
            if (bArrDecrypt != null) {
                try {
                    if (ALog.isPrintLog(2)) {
                        ALog.m2655i("getSSLPublicKey", null, "decrypt", new String(bArrDecrypt));
                        return bArrDecrypt;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ALog.m2653e("awcn.TnetSpdySession", "getSSLPublicKey", null, th, new Object[0]);
                    return bArrDecrypt;
                }
            }
            return bArrDecrypt;
        } catch (Throwable th3) {
            th = th3;
            bArrDecrypt = null;
        }
    }
}
