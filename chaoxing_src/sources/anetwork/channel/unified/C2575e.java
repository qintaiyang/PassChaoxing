package anetwork.channel.unified;

import androidx.core.app.NotificationCompat;
import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cookie.C2551a;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2575e implements RequestCb {

    /* renamed from: a */
    public final /* synthetic */ C2574d f1935a;

    public C2575e(C2574d c2574d) {
        this.f1935a = c2574d;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
        if (this.f1935a.f1931c.f1974d.get()) {
            return;
        }
        C2574d.m1895b(this.f1935a);
        if (this.f1935a.f1931c.f1972b != null) {
            this.f1935a.f1931c.f1972b.mo1866a(this.f1935a.f1933e, this.f1935a.f1932d, byteArray);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i2, String str, RequestStatistic requestStatistic) {
        if (this.f1935a.f1931c.f1974d.getAndSet(true)) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.DegradeTask", "[onFinish]", this.f1935a.f1931c.f1973c, "code", Integer.valueOf(i2), NotificationCompat.CATEGORY_MESSAGE, str);
        }
        this.f1935a.f1931c.m1912a();
        requestStatistic.isDone.set(true);
        if (this.f1935a.f1931c.f1972b != null) {
            this.f1935a.f1931c.f1972b.mo1867b(new DefaultFinishEvent(i2, str, this.f1935a.f1934f));
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i2, Map<String, List<String>> map) {
        if (this.f1935a.f1931c.f1974d.get()) {
            return;
        }
        this.f1935a.f1931c.m1912a();
        C2551a.m1803l(this.f1935a.f1931c.f1971a.m1881l(), map);
        this.f1935a.f1932d = HttpHelper.parseContentLength(map);
        if (this.f1935a.f1931c.f1972b != null) {
            this.f1935a.f1931c.f1972b.onResponseCode(i2, map);
        }
    }
}
