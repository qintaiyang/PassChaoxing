package anetwork.channel.entity;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.C2629n;
import anet.channel.fulltrace.C2642a;
import anet.channel.fulltrace.C2643b;
import anet.channel.statist.RequestMonitor;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2739g;
import anetwork.channel.stat.C2765b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import p796o.C38032b;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2762j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DefaultFinishEvent f2634a;

    /* renamed from: b */
    final /* synthetic */ InterfaceC2739g f2635b;

    /* renamed from: c */
    final /* synthetic */ C2759g f2636c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2762j(C2759g c2759g, DefaultFinishEvent defaultFinishEvent, InterfaceC2739g interfaceC2739g) {
        this.f2636c = c2759g;
        this.f2634a = defaultFinishEvent;
        this.f2635b = interfaceC2739g;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        DefaultFinishEvent defaultFinishEvent = this.f2634a;
        String strOptString = null;
        if (defaultFinishEvent != null) {
            defaultFinishEvent.setContext(null);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            RequestStatistic requestStatistic = this.f2634a.f2455rs;
            if (requestStatistic != null) {
                requestStatistic.rspCbStart = jCurrentTimeMillis;
                requestStatistic.lastProcessTime = jCurrentTimeMillis - requestStatistic.rspEnd;
                requestStatistic.oneWayTime = requestStatistic.retryCostTime + (jCurrentTimeMillis - requestStatistic.start);
                this.f2634a.getStatisticData().filledBy(requestStatistic);
            }
            this.f2635b.mo2689m(this.f2634a);
            if (requestStatistic != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                requestStatistic.rspCbEnd = jCurrentTimeMillis2;
                requestStatistic.callbackTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
                C2642a.m2455a().commitRequest(requestStatistic.traceId, requestStatistic);
            }
            if (this.f2636c.f2622c != null) {
                this.f2636c.f2622c.m2683s();
            }
            if (requestStatistic != null) {
                ALog.m2654e("anet.Repeater", "[traceId:" + requestStatistic.traceId + "]end, " + requestStatistic.toString(), this.f2636c.f2621b, new Object[0]);
                CopyOnWriteArrayList<String> bucketInfo = GlobalAppRuntimeInfo.getBucketInfo();
                if (bucketInfo != null) {
                    int size = bucketInfo.size();
                    for (int i11 = 0; i11 < size - 1; i11 += 2) {
                        requestStatistic.putExtra(bucketInfo.get(i11), bucketInfo.get(i11 + 1));
                    }
                }
                if (GlobalAppRuntimeInfo.isAppBackground()) {
                    requestStatistic.putExtra("restrictBg", Integer.valueOf(NetworkStatusHelper.getRestrictBackgroundStatus()));
                }
                C2643b sceneInfo = C2642a.m2455a().getSceneInfo();
                if (sceneInfo != null) {
                    ALog.m2655i("anet.Repeater", sceneInfo.toString(), this.f2636c.f2621b, new Object[0]);
                    long j11 = requestStatistic.start;
                    long j12 = sceneInfo.f2124c;
                    requestStatistic.sinceInitTime = j11 - j12;
                    int i12 = sceneInfo.f2122a;
                    requestStatistic.startType = i12;
                    if (i12 != 1) {
                        requestStatistic.sinceLastLaunchTime = j12 - sceneInfo.f2125d;
                    }
                    requestStatistic.deviceLevel = sceneInfo.f2126e;
                    requestStatistic.isFromExternal = sceneInfo.f2123b ? 1 : 0;
                    requestStatistic.speedBucket = sceneInfo.f2127f;
                    requestStatistic.abTestBucket = sceneInfo.f2128g;
                }
                requestStatistic.serializeTransferTime = requestStatistic.reqServiceTransmissionEnd - requestStatistic.netReqStart;
                requestStatistic.userInfo = this.f2636c.f2624e.m2807b(C40111a.f146199i);
                AppMonitor.getInstance().commitStat(requestStatistic);
                if (C38032b.m156691r(requestStatistic)) {
                    AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                }
                try {
                    String str = requestStatistic.f2272ip;
                    JSONObject jSONObject = requestStatistic.extra;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("firstIp");
                    }
                    if (C2708d.m2647b(str) || C2708d.m2647b(strOptString)) {
                        AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                    }
                } catch (Exception unused) {
                }
                C2765b.m2825a().mo2824b(this.f2636c.f2624e.m2817l(), this.f2634a.getStatisticData());
                C2629n.m2422a(requestStatistic);
            }
        } catch (Throwable unused2) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
