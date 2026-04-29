package anet.channel.request;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.request.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2660b implements Cancelable {
    public static final C2660b NULL = new C2660b(null, null);

    /* renamed from: a */
    private final Future<?> f2222a;

    /* renamed from: b */
    private final String f2223b;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        if (this.f2222a != null) {
            ALog.m2655i("awcn.FutureCancelable", "cancel request", this.f2223b, new Object[0]);
            this.f2222a.cancel(true);
        }
    }

    public C2660b(Future<?> future, String str) {
        this.f2222a = future;
        this.f2223b = str;
    }
}
