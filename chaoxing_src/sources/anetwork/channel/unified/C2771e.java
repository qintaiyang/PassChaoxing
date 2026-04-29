package anetwork.channel.unified;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cookie.C2747a;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2771e implements RequestCb {

    /* renamed from: a */
    public final /* synthetic */ C2770d f2665a;

    public C2771e(C2770d c2770d) {
        this.f2665a = c2770d;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z11) {
        if (this.f2665a.f2661c.f2704d.get()) {
            return;
        }
        C2770d.m2831b(this.f2665a);
        if (this.f2665a.f2661c.f2702b != null) {
            this.f2665a.f2661c.f2702b.mo2802a(this.f2665a.f2663e, this.f2665a.f2662d, byteArray);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
        if (this.f2665a.f2661c.f2704d.getAndSet(true)) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.DegradeTask", "[onFinish]", this.f2665a.f2661c.f2703c, "code", Integer.valueOf(i11), "msg", str);
        }
        this.f2665a.f2661c.m2848a();
        requestStatistic.isDone.set(true);
        if (this.f2665a.f2661c.f2702b != null) {
            this.f2665a.f2661c.f2702b.mo2803b(new DefaultFinishEvent(i11, str, this.f2665a.f2664f));
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i11, Map<String, List<String>> map) {
        if (this.f2665a.f2661c.f2704d.get()) {
            return;
        }
        this.f2665a.f2661c.m2848a();
        C2747a.m2739l(this.f2665a.f2661c.f2701a.m2817l(), map);
        this.f2665a.f2662d = HttpHelper.parseContentLength(map);
        if (this.f2665a.f2661c.f2702b != null) {
            this.f2665a.f2661c.f2702b.onResponseCode(i11, map);
        }
    }
}
