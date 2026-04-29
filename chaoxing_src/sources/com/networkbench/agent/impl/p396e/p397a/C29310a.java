package com.networkbench.agent.impl.p396e.p397a;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.ActionDatas;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.harvest.NetworkPerfMetrics;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.p396e.InterfaceC29309a;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.socket.C29645n;
import com.networkbench.agent.impl.socket.C29649r;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29310a extends C29313d {

    /* renamed from: a */
    private static final InterfaceC29242e f110722a = C29243f.m117462a();

    /* renamed from: b */
    private boolean f110723b;

    /* renamed from: b */
    private void m117973b(ActionData actionData, String str) {
        if (actionData.isOk2DnsFromThread()) {
            actionData.setTotalTime(C29649r.m119221b(str) + actionData.getTotalTime());
        }
        if (actionData.getTime_to_connect() <= 0) {
            actionData.setTime_to_connect(C29680ae.m119548a(str));
        }
        if (actionData.getTime_first_package() <= 0) {
            actionData.setTime_first_package(C29649r.m119218a().m119199c(str));
        }
        if (actionData.getRemainPkTime() <= 0) {
            actionData.setRemainPkTime(C29649r.m119218a().m119200d(str));
        }
    }

    @Override // com.networkbench.agent.impl.p396e.p397a.C29313d, com.networkbench.agent.impl.p396e.p397a.InterfaceC29312c
    /* renamed from: a */
    public void mo117975a(InterfaceC29309a interfaceC29309a) {
        C29316a c29316a = (C29316a) interfaceC29309a;
        ActionData actionDataM117974a = m117974a(c29316a);
        actionDataM117974a.setErrorInfo(c29316a.m117991d(), c29316a.m117992e());
        try {
            if (C29705p.m119822v().m119870aG()) {
                NetworkPerfMetrics networkPerfMetrics = new NetworkPerfMetrics();
                networkPerfMetrics.getActionDatas().add(actionDataM117974a);
                NBSAppAgent.debugLog(networkPerfMetrics.asJsonObject().toString(), "TingyunSDK_network");
            }
        } catch (Throwable th2) {
            C29245h.m117490q("addNetwork actionData debuglog has error :" + th2.getMessage());
        }
        if (Harvest.addHttpTransaction(actionDataM117974a) == -1) {
            C29680ae.m119551a(c29316a);
        }
    }

    public C29310a() {
        super(EnumC29327f.Network);
        this.f110723b = false;
    }

    /* renamed from: c */
    public boolean m117980c(ActionData actionData) {
        return actionData.isWebViewData();
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestAdapter, com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestFilter() {
        ActionDatas actionDatas = Harvest.getInstance().getHarvestData().getActionDatas();
        if (actionDatas != null) {
            ArrayList arrayList = new ArrayList();
            for (ActionData actionData : actionDatas.getActionDatas()) {
                if (C29709t.m120053e(actionData.getUrl())) {
                    arrayList.add(actionData);
                }
                if (C29709t.m120037a(actionData.getStatusCode(), actionData.getUrl())) {
                    actionData.setStatusCode(200);
                    actionData.setErrorCode(0);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                actionDatas.remove((ActionData) it.next());
            }
        }
    }

    /* renamed from: b */
    public void m117979b(ActionData actionData) {
        actionData.setTime_to_connect(C29680ae.m119556d(actionData.getAddressAllStr()));
        C29645n c29645nM119201e = C29649r.m119218a().m119201e(actionData.getAddressAllStr());
        if (c29645nM119201e != null) {
            actionData.setTime_first_package(c29645nM119201e.m119192a());
            actionData.setRemainPkTime(c29645nM119201e.m119194b());
        }
        String strM119559e = C29680ae.m119559e(actionData.getAddressAllStr());
        C29245h.m117493t("createActionFromHttpActionMeasurement  setInfoIfHttpClientLib : " + strM119559e);
        if (!TextUtils.isEmpty(strM119559e)) {
            actionData.setIP(strM119559e);
            return;
        }
        actionData.setIP(m117971a(actionData.getAddressAllStr()));
        C29245h.m117493t("createActionFromHttpActionMeasurement  setInfoIfHttpClientLib : " + actionData.getAddressAllStr());
    }

    /* renamed from: a */
    public ActionData m117974a(C29316a c29316a) {
        ActionData actionData = new ActionData();
        actionData.setSuuid(c29316a.m117990c().m116763H());
        actionData.setUrl(c29316a.m117993f());
        actionData.setStatusCode(c29316a.m117990c().m116808s());
        actionData.setErrorCode(c29316a.m117990c().m116809t());
        actionData.setTotalTime(c29316a.m117990c().m116758C());
        actionData.setCarrier("");
        actionData.setBytesReceived(c29316a.m117990c().m116813x());
        actionData.setBytesSent(c29316a.m117990c().m116812w());
        actionData.setConnectType(c29316a.m117990c().m116793g());
        actionData.setAppData(c29316a.m117990c().m116814y());
        actionData.setAppDataNew(c29316a.m117990c().m116815z());
        actionData.setTimestamp(Long.valueOf(c29316a.mo117970b()));
        actionData.setUrlParams(c29316a.m117990c().m116811v());
        actionData.setRequestMethod(c29316a.m117990c().m116806q());
        actionData.setHttpLibType(c29316a.m117990c().m116756A());
        actionData.setTime_to_connect(c29316a.m117990c().m116802m());
        actionData.setIP(c29316a.m117990c().m116801l());
        actionData.setTime_to_dns(c29316a.m117990c().m116800k());
        if (actionData.getUrl().toLowerCase().startsWith("https:")) {
            actionData.setTime_ssl_handshake(c29316a.m117990c().m116803n());
        }
        actionData.setTime_first_package(c29316a.m117990c().m116804o());
        actionData.setCdnVendorName(c29316a.m117990c().m116799j());
        actionData.setAppPhase(c29316a.m117990c().m116805p());
        actionData.setContentType(c29316a.m117990c().m116797i());
        actionData.setTimeToQueueTime(c29316a.m117990c().m116780c());
        actionData.setRemainPkTime(c29316a.m117990c().m116776b());
        actionData.requestHeaderParam = c29316a.m117990c().f109766b;
        actionData.responseHeaderParam = c29316a.m117990c().f109767c;
        actionData.setDataTag(c29316a.m117990c().m116790f());
        actionData.setOkhttp3(c29316a.m117990c().m116759D());
        actionData.setOk2DnsFromThread(c29316a.m117990c().m116760E());
        actionData.setAddressAllStr(c29316a.m117990c().m116761F());
        actionData.setSessionId(c29316a.m117990c().m116764I());
        actionData.setUserActionId(c29316a.m117990c().m116795h());
        C29245h.m117489p("requestHeaderParam : " + actionData.requestHeaderParam.size());
        C29245h.m117489p("responseHeaderParam : " + actionData.responseHeaderParam.size());
        if (!m117980c(actionData)) {
            m117976a(actionData);
        }
        if (c29316a.m117990c().m116762G()) {
            if (actionData.getTotalTime() <= 0) {
                actionData.setTotalTime(actionData.getAllTime());
            }
        } else {
            actionData.correctDataInfo();
        }
        actionData.setRequestBody(c29316a.m117990c().m116765J());
        actionData.setResponseBody(c29316a.m117990c().m116766K());
        return actionData;
    }

    /* renamed from: a */
    public void m117976a(ActionData actionData) {
        if (actionData == null || actionData.getUrl() == null) {
            return;
        }
        if (actionData.isOkhttp3()) {
            m117972a(actionData, C29706q.m119980a(actionData.getUrl()));
            return;
        }
        C29245h.m117495v("setOtherTimeInfo  not  okhttp3 !!! ");
        String strM119980a = C29706q.m119980a(actionData.getUrl());
        if (TextUtils.isEmpty(strM119980a)) {
            return;
        }
        if (actionData.getUrl().startsWith("https")) {
            actionData.setTime_ssl_handshake(C29649r.m119217a(strM119980a));
        } else {
            actionData.setTime_ssl_handshake(-1);
        }
        m117972a(actionData, strM119980a);
        if (actionData.getHttpLibType() == HttpLibType.OkHttp) {
            m117973b(actionData, strM119980a);
        } else {
            actionData.setTime_to_connect(C29680ae.m119548a(strM119980a));
            actionData.setTime_first_package(C29649r.m119218a().m119199c(strM119980a));
            actionData.setRemainPkTime(C29649r.m119218a().m119200d(strM119980a));
        }
        if (actionData.getHttpLibType() == HttpLibType.HttpClient) {
            m117979b(actionData);
        }
    }

    /* renamed from: a */
    private void m117972a(ActionData actionData, String str) {
        if (actionData.getStatusCode() != 901) {
            if (TextUtils.isEmpty(actionData.getIP())) {
                String strM119554c = C29680ae.m119554c(str);
                if (!TextUtils.isEmpty(strM119554c)) {
                    actionData.setIP(strM119554c);
                }
                if (TextUtils.isEmpty(actionData.getIP()) && actionData.getHttpLibType() == HttpLibType.OkHttp) {
                    Map<String, String> map = C29649r.f112018b;
                    actionData.setIP(map.get(str) != null ? map.get(str) : "");
                    return;
                }
                return;
            }
            return;
        }
        actionData.setIP("");
    }

    /* renamed from: a */
    private String m117971a(String str) {
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit.length <= 0) {
                return str;
            }
            String[] strArrSplit2 = strArrSplit[0].split("/");
            if (strArrSplit2.length > 0) {
                return strArrSplit2[1];
            }
            return strArrSplit[0];
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: a */
    public boolean m117978a() {
        return this.f110723b;
    }

    /* renamed from: a */
    public void m117977a(boolean z11) {
        this.f110723b = z11;
    }
}
