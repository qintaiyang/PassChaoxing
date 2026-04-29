package anetwork.channel.entity;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.C2433n;
import anet.channel.fulltrace.C2446a;
import anet.channel.fulltrace.C2447b;
import anet.channel.statist.RequestMonitor;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.utils.C2512d;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.InterfaceC2543g;
import anetwork.channel.stat.C2569b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import p052o.C2896b;
import p057t.C2905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.entity.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2566j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ DefaultFinishEvent f1904a;

    /* renamed from: b */
    final /* synthetic */ InterfaceC2543g f1905b;

    /* renamed from: c */
    final /* synthetic */ C2563g f1906c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2566j(C2563g c2563g, DefaultFinishEvent defaultFinishEvent, InterfaceC2543g interfaceC2543g) {
        this.f1906c = c2563g;
        this.f1904a = defaultFinishEvent;
        this.f1905b = interfaceC2543g;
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
                C2446a.m1519a().commitRequest(requestStatistic.traceId, requestStatistic);
            }
            if (this.f1906c.f1892c != null) {
                this.f1906c.f1892c.m1747s();
            }
            if (requestStatistic != null) {
                ALog.m1718e("anet.Repeater", "[traceId:" + requestStatistic.traceId + "]end, " + requestStatistic.toString(), this.f1906c.f1891b, new Object[0]);
                CopyOnWriteArrayList<String> bucketInfo = GlobalAppRuntimeInfo.getBucketInfo();
                if (bucketInfo != null) {
                    int size = bucketInfo.size();
                    for (int i2 = 0; i2 < size - 1; i2 += 2) {
                        requestStatistic.putExtra(bucketInfo.get(i2), bucketInfo.get(i2 + 1));
                    }
                }
                if (GlobalAppRuntimeInfo.isAppBackground()) {
                    requestStatistic.putExtra("restrictBg", Integer.valueOf(NetworkStatusHelper.getRestrictBackgroundStatus()));
                }
                C2447b sceneInfo = C2446a.m1519a().getSceneInfo();
                if (sceneInfo != null) {
                    ALog.m1719i("anet.Repeater", sceneInfo.toString(), this.f1906c.f1891b, new Object[0]);
                    long j2 = requestStatistic.start;
                    long j3 = sceneInfo.f1394c;
                    requestStatistic.sinceInitTime = j2 - j3;
                    int i3 = sceneInfo.f1392a;
                    requestStatistic.startType = i3;
                    if (i3 != 1) {
                        requestStatistic.sinceLastLaunchTime = j3 - sceneInfo.f1395d;
                    }
                    requestStatistic.deviceLevel = sceneInfo.f1396e;
                    requestStatistic.isFromExternal = sceneInfo.f1393b ? 1 : 0;
                    requestStatistic.speedBucket = sceneInfo.f1397f;
                    requestStatistic.abTestBucket = sceneInfo.f1398g;
                }
                requestStatistic.serializeTransferTime = requestStatistic.reqServiceTransmissionEnd - requestStatistic.netReqStart;
                requestStatistic.userInfo = this.f1906c.f1894e.m1871b(C2905a.f3880i);
                AppMonitor.getInstance().commitStat(requestStatistic);
                if (C2896b.m4208r(requestStatistic)) {
                    AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                }
                try {
                    String str = requestStatistic.f1542ip;
                    JSONObject jSONObject = requestStatistic.extra;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("firstIp");
                    }
                    if (C2512d.m1711b(str) || C2512d.m1711b(strOptString)) {
                        AppMonitor.getInstance().commitStat(new RequestMonitor(requestStatistic));
                    }
                } catch (Exception unused) {
                }
                C2569b.m1889a().mo1888b(this.f1906c.f1894e.m1881l(), this.f1904a.getStatisticData());
                C2433n.m1486a(requestStatistic);
            }
        } catch (Throwable unused2) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
