package com.networkbench.agent.impl.webview;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.AbstractC29736l;
import java.io.InputStream;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29732h extends AbstractC29736l implements AbstractC29736l.a {

    /* renamed from: f */
    private String f112522f;

    /* renamed from: g */
    private Map<String, String> f112523g;

    /* renamed from: h */
    private boolean f112524h;

    /* renamed from: i */
    private InputStream f112525i;

    /* renamed from: j */
    private String f112526j;

    /* renamed from: k */
    private String f112527k;

    /* renamed from: l */
    private String f112528l;

    /* renamed from: m */
    private Map<String, String> f112529m;

    /* renamed from: n */
    private int f112530n;

    /* renamed from: a */
    public void m120282a(String str) {
        this.f112522f = str;
    }

    /* renamed from: b */
    public void m120286b(String str) {
        this.f112526j = str;
    }

    /* renamed from: a */
    public void m120283a(Map<String, String> map) {
        this.f112523g = map;
    }

    /* renamed from: b */
    public void m120287b(Map<String, String> map) {
        this.f112529m = map;
    }

    /* renamed from: c */
    public void m120288c(String str) {
        this.f112527k = str;
    }

    /* renamed from: d */
    public void m120289d(String str) {
        this.f112528l = str;
    }

    public C29732h(String str) {
        super(str);
    }

    /* renamed from: a */
    public void m120284a(boolean z11) {
        this.f112524h = z11;
    }

    @Override // com.networkbench.agent.impl.webview.AbstractC29736l.a
    /* renamed from: b */
    public Map<String, String> mo120285b() {
        return this.f112529m;
    }

    /* renamed from: a */
    public void m120281a(InputStream inputStream) {
        this.f112525i = inputStream;
    }

    /* renamed from: a */
    public void m120280a(int i11) {
        this.f112530n = i11;
    }

    @Override // com.networkbench.agent.impl.webview.AbstractC29736l
    /* renamed from: a */
    public ActionData mo120275a() {
        ActionData actionData = new ActionData();
        actionData.setRequestMethod(NBSTransactionStateUtil.setRequestMethod(this.f112522f));
        actionData.setStatusCode(this.f112530n);
        actionData.setErrorCode(this.f112530n);
        if (this.f112529m != null && NBSAgent.getImpl() != null && NBSAgent.getImpl().m119275m() != null && Harvest.isCdn_enabled()) {
            C29705p.f112214B.mo117454a("begin to get cdn header name");
            String cdnHeaderName = NBSAgent.getImpl().m119275m().getCdnHeaderName();
            if (cdnHeaderName != null) {
                for (String str : this.f112529m.keySet()) {
                    if (cdnHeaderName.equalsIgnoreCase(str)) {
                        actionData.setCdnVendorName(this.f112529m.get(str) == null ? "" : this.f112529m.get(str));
                    }
                }
            }
        }
        m120313a(this);
        return actionData;
    }
}
