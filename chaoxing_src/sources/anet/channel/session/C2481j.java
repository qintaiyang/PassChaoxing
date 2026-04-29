package anet.channel.session;

import anet.channel.Session;
import anet.channel.security.ISecurity;
import anet.channel.util.ALog;
import org.android.spdy.AccsSSLCallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2481j implements AccsSSLCallback {

    /* renamed from: a */
    final /* synthetic */ TnetSpdySession f1537a;

    public C2481j(TnetSpdySession tnetSpdySession) {
        this.f1537a = tnetSpdySession;
    }

    public byte[] getSSLPublicKey(int i9, byte[] bArr) {
        byte[] bArrDecrypt;
        try {
            TnetSpdySession tnetSpdySession = this.f1537a;
            bArrDecrypt = tnetSpdySession.f1509G.decrypt(((Session) tnetSpdySession).f1223a, ISecurity.CIPHER_ALGORITHM_AES128, "tnet_pksg_key", bArr);
            if (bArrDecrypt != null) {
                try {
                    if (ALog.isPrintLog(2)) {
                        ALog.m1719i("getSSLPublicKey", null, "decrypt", new String(bArrDecrypt));
                        return bArrDecrypt;
                    }
                } catch (Throwable th) {
                    th = th;
                    ALog.m1717e("awcn.TnetSpdySession", "getSSLPublicKey", null, th, new Object[0]);
                    return bArrDecrypt;
                }
            }
            return bArrDecrypt;
        } catch (Throwable th2) {
            th = th2;
            bArrDecrypt = null;
        }
    }
}
