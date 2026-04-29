package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.C2443b;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2477g implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ RunnableC2476f f1534a;

    public C2477g(RunnableC2476f runnableC2476f) {
        this.f1534a = runnableC2476f;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
        this.f1534a.f1531b.onDataReceive(byteArray, z);
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i2, String str, RequestStatistic requestStatistic) {
        if (i2 <= 0 && i2 != -204) {
            this.f1534a.f1533d.handleCallbacks(2, new C2443b(2, 0, "Http connect fail"));
        }
        this.f1534a.f1531b.onFinish(i2, str, requestStatistic);
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i2, Map<String, List<String>> map) {
        ALog.m1719i("awcn.HttpSession", "", this.f1534a.f1530a.getSeq(), "httpStatusCode", Integer.valueOf(i2));
        ALog.m1719i("awcn.HttpSession", "", this.f1534a.f1530a.getSeq(), "response headers", map);
        this.f1534a.f1531b.onResponseCode(i2, map);
        this.f1534a.f1532c.serverRT = HttpHelper.parseServerRT(map);
        RunnableC2476f runnableC2476f = this.f1534a;
        runnableC2476f.f1533d.handleResponseCode(runnableC2476f.f1530a, i2);
        RunnableC2476f runnableC2476f2 = this.f1534a;
        runnableC2476f2.f1533d.handleResponseHeaders(runnableC2476f2.f1530a, map);
    }
}
