package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.C2444b;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2478g implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ RunnableC2477f f1534a;

    public C2478g(RunnableC2477f runnableC2477f) {
        this.f1534a = runnableC2477f;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z9) {
        this.f1534a.f1531b.onDataReceive(byteArray, z9);
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i9, String str, RequestStatistic requestStatistic) {
        if (i9 <= 0 && i9 != -204) {
            this.f1534a.f1533d.handleCallbacks(2, new C2444b(2, 0, "Http connect fail"));
        }
        this.f1534a.f1531b.onFinish(i9, str, requestStatistic);
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i9, Map<String, List<String>> map) {
        ALog.m1719i("awcn.HttpSession", "", this.f1534a.f1530a.getSeq(), "httpStatusCode", Integer.valueOf(i9));
        ALog.m1719i("awcn.HttpSession", "", this.f1534a.f1530a.getSeq(), "response headers", map);
        this.f1534a.f1531b.onResponseCode(i9, map);
        this.f1534a.f1532c.serverRT = HttpHelper.parseServerRT(map);
        RunnableC2477f runnableC2477f = this.f1534a;
        runnableC2477f.f1533d.handleResponseCode(runnableC2477f.f1530a, i9);
        RunnableC2477f runnableC2477f2 = this.f1534a;
        runnableC2477f2.f1533d.handleResponseHeaders(runnableC2477f2.f1530a, map);
    }
}
