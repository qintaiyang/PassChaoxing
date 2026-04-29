package anetwork.channel.unified;

import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cookie.C2552a;
import java.util.List;
import java.util.Map;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2576e implements RequestCb {

    /* renamed from: a */
    public final /* synthetic */ C2575d f1935a;

    public C2576e(C2575d c2575d) {
        this.f1935a = c2575d;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z9) {
        if (this.f1935a.f1931c.f1974d.get()) {
            return;
        }
        C2575d.m1895b(this.f1935a);
        if (this.f1935a.f1931c.f1972b != null) {
            this.f1935a.f1931c.f1972b.mo1866a(this.f1935a.f1933e, this.f1935a.f1932d, byteArray);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i9, String str, RequestStatistic requestStatistic) {
        if (this.f1935a.f1931c.f1974d.getAndSet(true)) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.DegradeTask", "[onFinish]", this.f1935a.f1931c.f1973c, TombstoneParser.f24050v, Integer.valueOf(i9), "msg", str);
        }
        this.f1935a.f1931c.m1912a();
        requestStatistic.isDone.set(true);
        if (this.f1935a.f1931c.f1972b != null) {
            this.f1935a.f1931c.f1972b.mo1867b(new DefaultFinishEvent(i9, str, this.f1935a.f1934f));
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i9, Map<String, List<String>> map) {
        if (this.f1935a.f1931c.f1974d.get()) {
            return;
        }
        this.f1935a.f1931c.m1912a();
        C2552a.m1803l(this.f1935a.f1931c.f1971a.m1881l(), map);
        this.f1935a.f1932d = HttpHelper.parseContentLength(map);
        if (this.f1935a.f1931c.f1972b != null) {
            this.f1935a.f1931c.f1972b.onResponseCode(i9, map);
        }
    }
}
