package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.C29286g;
import com.networkbench.agent.impl.data.p392a.C29259i;
import com.networkbench.agent.impl.data.p394c.C29271c;
import com.networkbench.agent.impl.data.p395d.C29280g;
import com.networkbench.agent.impl.data.type.C29299h;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29405a;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p377b.C29141k;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.SpanDatas;
import com.networkbench.agent.impl.socket.C29648q;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.p432b.C29722b;
import com.networkbench.agent.impl.webview.p432b.C29726f;
import com.networkbench.com.google.gson.JsonArray;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestData extends HarvestableArray {
    private C29405a batchDataCommonData;
    private double harvestTimeDelta;
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static C29299h appStartDatas = new C29299h();
    private static C29280g pageDatas = new C29280g();
    public static C29280g successPageDatas = new C29280g();
    private static C29271c pluginData = new C29271c();
    public static CopyOnWriteArrayList<String> customEvents = new CopyOnWriteArrayList<>();
    private static SpanDatas spanDatas = new SpanDatas();
    public Vector<C29141k> blockInfos = new Vector<>();
    private NetworkPerfMetrics networkPerfMetrics = new NetworkPerfMetrics();
    private C29726f webviewPerfMetricsV2 = new C29726f();
    private C29259i nbsEventActions = new C29259i();

    public static C29299h getAppStartDatas() {
        return appStartDatas;
    }

    public static String getCustomEvents() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = customEvents.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
        }
        return sb2.toString();
    }

    public static C29271c getPluginData() {
        return pluginData;
    }

    public static SpanDatas getSpanDatas() {
        return spanDatas;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        return new JsonArray();
    }

    public ActionDatas getActionDatas() {
        return this.networkPerfMetrics.getActionDatas();
    }

    public C29405a getBatchDataCommonData() {
        this.batchDataCommonData.m118351a(C29705p.m119822v(), NBSAgent.getDeviceInformation());
        return this.batchDataCommonData;
    }

    public C29286g getHttpErrors() {
        return this.networkPerfMetrics.getErrorDatas();
    }

    public C29722b getJsErrors() {
        return this.webviewPerfMetricsV2.m120269c();
    }

    public C29259i getNbsEventActions() {
        return this.nbsEventActions;
    }

    public NetworkPerfMetrics getNetworkPerfMetrics() {
        return this.networkPerfMetrics;
    }

    public C29280g getPageDatas() {
        return pageDatas;
    }

    public C29648q getSocketDatas() {
        return this.networkPerfMetrics.getSocketdatas();
    }

    public C29726f getWebViewPerfMetrics() {
        return this.webviewPerfMetricsV2;
    }

    public C29722b getWebViewTransactions() {
        return this.webviewPerfMetricsV2.m120268b();
    }

    public void reset() {
        this.networkPerfMetrics.reset();
        this.webviewPerfMetricsV2.m120267a();
    }

    public void setPageDatas(C29280g c29280g) {
        pageDatas = c29280g;
    }

    public void setPluginData(C29271c c29271c) {
        pluginData = c29271c;
    }

    public HarvestData() {
        C29405a c29405a = new C29405a();
        this.batchDataCommonData = c29405a;
        c29405a.m118351a(C29705p.m119822v(), NBSAgent.getDeviceInformation());
    }
}
