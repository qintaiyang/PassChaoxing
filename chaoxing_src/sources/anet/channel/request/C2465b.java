package anet.channel.request;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.request.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2465b implements Cancelable {
    public static final C2465b NULL = new C2465b(null, null);

    /* renamed from: a */
    private final Future<?> f1492a;

    /* renamed from: b */
    private final String f1493b;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        if (this.f1492a != null) {
            ALog.m1719i("awcn.FutureCancelable", "cancel request", this.f1493b, new Object[0]);
            this.f1492a.cancel(true);
        }
    }

    public C2465b(Future<?> future, String str) {
        this.f1492a = future;
        this.f1493b = str;
    }
}
