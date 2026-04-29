package anet.channel.request;

import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.request.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2661c implements Cancelable {
    public static final C2661c NULL = new C2661c(null, 0, null);

    /* renamed from: a */
    private final int f2224a;

    /* renamed from: b */
    private final SpdySession f2225b;

    /* renamed from: c */
    private final String f2226c;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        int i11;
        try {
            if (this.f2225b == null || (i11 = this.f2224a) == 0) {
                return;
            }
            ALog.m2655i("awcn.TnetCancelable", "cancel tnet request", this.f2226c, "streamId", Integer.valueOf(i11));
            this.f2225b.streamReset(this.f2224a, 5);
        } catch (SpdyErrorException e11) {
            ALog.m2653e("awcn.TnetCancelable", "request cancel failed.", this.f2226c, e11, Constants.KEY_ERROR_CODE, Integer.valueOf(e11.SpdyErrorGetCode()));
        }
    }

    public C2661c(SpdySession spdySession, int i11, String str) {
        this.f2225b = spdySession;
        this.f2224a = i11;
        this.f2226c = str;
    }
}
