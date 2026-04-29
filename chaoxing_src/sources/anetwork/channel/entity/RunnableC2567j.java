package anetwork.channel.entity;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.C2434n;
import anet.channel.fulltrace.C2447a;
import anet.channel.fulltrace.C2448b;
import anet.channel.statist.RequestMonitor;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.C2513d;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2544g;
import anetwork.channel.stat.C2570b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import p291o.C6301b;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2567j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DefaultFinishEvent f1904a;

    /* renamed from: b */
    final /* synthetic */ InterfaceC2544g f1905b;

    /* renamed from: c */
    final /* synthetic */ C2564g f1906c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2567j(C2564g c2564g, DefaultFinishEvent defaultFinishEvent, InterfaceC2544g interfaceC2544g) {
        this.f1906c = c2564g;
        this.f1904a = defaultFinishEvent;
        this.f1905b = interfaceC2544g;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        DefaultFinishEvent defaultFinishEvent = this.f1904a;
        String strOptString = null;
        if (defaultFinishEvent != null) {
            defaultFinishEvent.setContext(null);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            RequestStatistic requestStatistic = this.f1904a.f1725rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbStart = jCurrentTimeMillis;
                requestStatistic.lastProcessTime = jCurrentTimeMillis - requestStatistic.rspEnd;
                requestStatistic.oneWayTime = requestStatistic.retryCostTime + (jCurrentTimeMillis - requestStatistic.start);
                this.f1904a.getStatisticData().filledBy(requestStatistic);
            }
            this.f1905b.mo1753m(this.f1904a);
            if (requestStatistic != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                requestStatistic.rspCbEnd = jCurrentTimeMillis2;
                requestStatistic.callbackTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
                C2447a.m1519a().commitRequest(requestStatistic.traceId, requestStatistic);
            }
            if (this.f1906c.f1892c != null) {
                this.f1906c.f1892c.m1747s();
            }
            if (requestStatistic != null) {
                ALog.m1718e("anet.Repeater", "[traceId:" + requestStatistic.traceId + "]end, " + requestStatistic.toString(), this.f1906c.f1891b, new Object[0]);
                CopyOnWriteArrayList<String> bucketInfo = GlobalAppRuntimeInfo.getBucketInfo();
                if (bucketInfo != null) {
                    int size = bucketInfo.size();
                    for (int i9 = 0; i9 < size - 1; i9 += 2) {
                        requestStatistic.putExtra(bucketInfo.get(i9), bucketInfo.get(i9 + 1));
                    }
                }
                if (GlobalAppRuntimeInfo.isAppBackground()) {
                    requestStatistic.putExtra("restrictBg", Integer.valueOf(NetworkStatusHelper.getRestrictBackgroundStatus()));
                }
                C2448b sceneInfo = C2447a.m1519a().getSceneInfo();
                if (sceneInfo != null) {
                    ALog.m1719i("anet.Repeater", sceneInfo.toString(), this.f1906c.f1891b, new Object[0]);
                    long j9 = requestStatistic.start;
                    long j10 = sceneInfo.f1394c;
                    requestStatistic.sinceInitTime = j9 - j10;
                    int i10 = sceneInfo.f1392a;
                    requestStatistic.startType = i10;
                    if (i10 != 1) {
                        requestStatistic.sinceLastLaunchTime = j10 - sceneInfo.f1395d;
                    }
                    requestStatistic.deviceLevel = sceneInfo.f1396e;
                    requestStatistic.isFromExternal = sceneInfo.f1393b ? 1 : 0;
                    requestStatistic.speedBucket = sceneInfo.f1397f;
                    requestStatistic.abTestBucket = sceneInfo.f1398g;
                }
                requestStatistic.serializeTransferTime = requestStatistic.reqServiceTransmissionEnd - requestStatistic.netReqStart;
                requestStatistic.userInfo = this.f1906c.f1894e.m1871b(C7227a.f22669i);
                AppMonitor.getInstance().commitStat(requestStatistic);
                if (C6301b.m21042r(requestStatistic)) {
                    AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                }
                try {
                    String str = requestStatistic.f1542ip;
                    JSONObject jSONObject = requestStatistic.extra;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("firstIp");
                    }
                    if (C2513d.m1711b(str) || C2513d.m1711b(strOptString)) {
                        AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                    }
                } catch (Exception unused) {
                }
                C2570b.m1889a().mo1888b(this.f1906c.f1894e.m1881l(), this.f1904a.getStatisticData());
                C2434n.m1486a(requestStatistic);
            }
        } catch (Throwable unused2) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
