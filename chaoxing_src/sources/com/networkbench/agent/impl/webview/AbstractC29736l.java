package com.networkbench.agent.impl.webview;

import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29681af;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29736l {

    /* renamed from: g */
    private static InterfaceC29242e f112559g = C29243f.m117462a();

    /* renamed from: a */
    public String f112560a;

    /* renamed from: b */
    public String f112561b;

    /* renamed from: f */
    private a f112565f;

    /* renamed from: d */
    public boolean f112563d = false;

    /* renamed from: c */
    public boolean f112562c = true;

    /* renamed from: e */
    public String f112564e = C29258h.m117592a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.webview.l$a */
    public interface a {
        /* renamed from: b */
        Map<String, String> mo120285b();
    }

    /* renamed from: a */
    public abstract ActionData mo120275a();

    /* renamed from: a */
    public void m120313a(a aVar) {
        this.f112565f = aVar;
    }

    /* renamed from: a */
    public void m120312a(ActionData actionData, C29285f c29285f) {
        C29245h.m117476d(" WebErrorBase addActionAndError :" + actionData.getUrl());
        if (c29285f != null) {
            Harvest.addHttpError(actionData, c29285f);
        } else {
            Harvest.addHttpTransaction(actionData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0110  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.HashMap, java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m120314c() {
        String strM119912d = C29705p.m119822v().m119912d(System.currentTimeMillis());
        ActionData actionDataMo120275a = mo120275a();
        if (actionDataMo120275a != null) {
            actionDataMo120275a.setSuuid(strM119912d);
            actionDataMo120275a.setDataTag(C29705p.m119822v().m119922f());
            actionDataMo120275a.setUrl(C29682ag.m119617b(this.f112560a));
            actionDataMo120275a.setTotalTime(0);
            actionDataMo120275a.setCarrier("");
            actionDataMo120275a.setBytesReceived(0L);
            actionDataMo120275a.setBytesSent(0L);
            actionDataMo120275a.setAppData("");
            actionDataMo120275a.setTimestamp(Long.valueOf(System.currentTimeMillis()));
            C29285f c29285f = null;
            actionDataMo120275a.setUrlParams(null);
            if (this.f112562c) {
                actionDataMo120275a.setHttpLibType(HttpLibType.Webview);
            } else {
                actionDataMo120275a.setHttpLibType(HttpLibType.WebViewResource);
            }
            actionDataMo120275a.setTime_to_connect(-1);
            actionDataMo120275a.setTime_first_package(0);
            actionDataMo120275a.setTime_ssl_handshake(-1);
            actionDataMo120275a.setTime_to_dns(-1);
            actionDataMo120275a.setIP("");
            C29681af.m119573a(actionDataMo120275a);
            if (C29681af.m119574a(C29682ag.m119592a(actionDataMo120275a.getUrl()))) {
                return;
            }
            if (actionDataMo120275a.getStatusCode() >= 400 || actionDataMo120275a.getStatusCode() == -1) {
                try {
                    if (this.f112565f != null) {
                        ?? map = new HashMap();
                        try {
                            map.putAll(this.f112565f.mo120285b());
                            c29285f = map;
                        } catch (Throwable unused) {
                            c29285f = map;
                            f112559g.mo117461e("get response header error !");
                            C29285f c29285f2 = new C29285f(C29682ag.m119592a(actionDataMo120275a.getUrl()), "", C29682ag.m119680p(actionDataMo120275a.getUrl()), "", actionDataMo120275a.getStatusCode(), "", "", c29285f, "", actionDataMo120275a.getRequestMethod(), actionDataMo120275a.getCdnVendorName(), actionDataMo120275a.getHttpLibType(), actionDataMo120275a.getAppPhase(), this.f112564e, actionDataMo120275a.requestHeaderParam, actionDataMo120275a.responseHeaderParam, C29705p.m119822v().m119922f());
                            c29285f2.m117807c(strM119912d);
                            c29285f2.m117803a(C29705p.m119822v().m119922f());
                            c29285f = c29285f2;
                            if (!this.f112563d) {
                            }
                            f112559g.mo117454a("isForMainFrame  :" + this.f112562c);
                            if (this.f112562c) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                C29285f c29285f22 = new C29285f(C29682ag.m119592a(actionDataMo120275a.getUrl()), "", C29682ag.m119680p(actionDataMo120275a.getUrl()), "", actionDataMo120275a.getStatusCode(), "", "", c29285f, "", actionDataMo120275a.getRequestMethod(), actionDataMo120275a.getCdnVendorName(), actionDataMo120275a.getHttpLibType(), actionDataMo120275a.getAppPhase(), this.f112564e, actionDataMo120275a.requestHeaderParam, actionDataMo120275a.responseHeaderParam, C29705p.m119822v().m119922f());
                c29285f22.m117807c(strM119912d);
                c29285f22.m117803a(C29705p.m119822v().m119922f());
                c29285f = c29285f22;
            }
            if (!this.f112563d) {
                m120312a(actionDataMo120275a, c29285f);
            }
            f112559g.mo117454a("isForMainFrame  :" + this.f112562c);
            if (this.f112562c || this.f112563d) {
                return;
            }
            if (!C29705p.m119822v().m119844V() || JsPageUtil.isppdate) {
                Harvest.addPagePerfData(C29737m.m120316a(System.currentTimeMillis(), this.f112560a, UUID.randomUUID().toString(), -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, "", "", actionDataMo120275a.getStatusCode()));
            }
        }
    }

    public AbstractC29736l(String str) {
        this.f112560a = str;
    }
}
