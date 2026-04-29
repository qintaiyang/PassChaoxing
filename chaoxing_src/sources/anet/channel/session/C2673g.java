package anet.channel.session;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.C2639b;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2673g implements RequestCb {

    /* renamed from: a */
    final /* synthetic */ RunnableC2672f f2264a;

    public C2673g(RunnableC2672f runnableC2672f) {
        this.f2264a = runnableC2672f;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z11) {
        this.f2264a.f2261b.onDataReceive(byteArray, z11);
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
        if (i11 <= 0 && i11 != -204) {
            this.f2264a.f2263d.handleCallbacks(2, new C2639b(2, 0, "Http connect fail"));
        }
        this.f2264a.f2261b.onFinish(i11, str, requestStatistic);
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i11, Map<String, List<String>> map) {
        ALog.m2655i("awcn.HttpSession", "", this.f2264a.f2260a.getSeq(), "httpStatusCode", Integer.valueOf(i11));
        ALog.m2655i("awcn.HttpSession", "", this.f2264a.f2260a.getSeq(), "response headers", map);
        this.f2264a.f2261b.onResponseCode(i11, map);
        this.f2264a.f2262c.serverRT = HttpHelper.parseServerRT(map);
        RunnableC2672f runnableC2672f = this.f2264a;
        runnableC2672f.f2263d.handleResponseCode(runnableC2672f.f2260a, i11);
        RunnableC2672f runnableC2672f2 = this.f2264a;
        runnableC2672f2.f2263d.handleResponseHeaders(runnableC2672f2.f2260a, map);
    }
}
