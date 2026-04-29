package anet.channel.request;

import anet.channel.util.ALog;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.request.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2466c implements Cancelable {
    public static final C2466c NULL = new C2466c(null, 0, null);

    /* renamed from: a */
    private final int f1494a;

    /* renamed from: b */
    private final SpdySession f1495b;

    /* renamed from: c */
    private final String f1496c;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        int i9;
        try {
            if (this.f1495b == null || (i9 = this.f1494a) == 0) {
                return;
            }
            ALog.m1719i("awcn.TnetCancelable", "cancel tnet request", this.f1496c, "streamId", Integer.valueOf(i9));
            this.f1495b.streamReset(this.f1494a, 5);
        } catch (SpdyErrorException e10) {
            ALog.m1717e("awcn.TnetCancelable", "request cancel failed.", this.f1496c, e10, "errorCode", Integer.valueOf(e10.SpdyErrorGetCode()));
        }
    }

    public C2466c(SpdySession spdySession, int i9, String str) {
        this.f1495b = spdySession;
        this.f1494a = i9;
        this.f1496c = str;
    }
}
