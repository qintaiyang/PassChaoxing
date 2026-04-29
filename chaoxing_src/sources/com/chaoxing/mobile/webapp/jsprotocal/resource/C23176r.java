package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ml.C37768e;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RES_SUBSCRIPTION_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23176r extends AbstractC22898a {

    /* renamed from: k */
    public Handler f85562k;

    /* renamed from: l */
    public Context f85563l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.r$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$value;

        public a(final String val$value) {
            this.val$value = val$value;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23176r.this.m92959I(this.val$value);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.r$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$response;

        public b(final String val$response) {
            this.val$response = val$response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C23176r.this.f84537h != null && C23176r.this.f84537h.isAdded()) {
                C23176r c23176r = C23176r.this;
                c23176r.m91917r(c23176r.m91911l(), this.val$response);
                C6335d.m22919d().mo22952m(C23176r.this.m91911l() + " : " + this.val$response);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: J */
    public boolean m92960J(String cataId, String key) {
        if (C26117w.m106852d(cataId, "100000002")) {
            return C37768e.m155323q(this.f85563l).m155328k(AccountManager.m97946E().m97969F().getUid(), cataId, key, "");
        }
        return false;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        try {
            new Thread(new a(value)).start();
        } catch (OutOfMemoryError unused) {
            System.gc();
        }
    }

    public C23176r(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85562k = new Handler(Looper.getMainLooper());
        this.f85563l = activity.getApplicationContext();
    }

    /* renamed from: I */
    public void m92959I(String str) {
        if (C26117w.m106865q(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("status", m92960J(jSONObject.optString("cataid"), jSONObject.optString("key")) ? 1 : 0);
            this.f85562k.post(new b(jSONObject.toString()));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
