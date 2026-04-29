package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.C21249s;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ml.C37771h;
import ml.C37773j;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_UPDATE_RESOURCE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23159a0 extends AbstractC22898a {

    /* renamed from: k */
    public Handler f85535k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.a0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Resource val$resource;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.a0$a$a, reason: collision with other inner class name */
        public class RunnableC42165a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42165a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21249s.m83936c().m83938e();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Context val$appContext, final Resource val$resource) {
            this.val$appContext = val$appContext;
            this.val$resource = val$resource;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37773j.m155402w(this.val$appContext).m155425z(this.val$resource);
            ResourceLog resourceLogM155390t = C37771h.m155367z(this.val$appContext).m155390t(AccountManager.m97946E().m97969F().getUid(), this.val$resource.getCataid(), this.val$resource.getKey());
            if (resourceLogM155390t != null) {
                resourceLogM155390t.setResourceJson(C41243d.m166798a().m107913D(C37773j.m155402w(this.val$appContext).m155420t(AccountManager.m97946E().m97969F().getUid(), this.val$resource.getCataid(), this.val$resource.getKey())));
                C37771h.m155367z(this.val$appContext).m155371D(resourceLogM155390t);
            }
            C23159a0.this.f85535k.post(new RunnableC42165a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C23159a0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85535k = new Handler(Looper.getMainLooper());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            if (!C26117w.m106865q(value)) {
                Resource resourceM83997d = C21267t.m83997d(new JSONObject(value));
                resourceM83997d.setOwner(AccountManager.m97946E().m97969F().getUid());
                resourceM83997d.setUnitId(AccountManager.m97946E().m97969F().getFid());
                if (C26117w.m106852d(resourceM83997d.getCataid(), "100000002")) {
                    C21097f.m83252H().m83271K(this.f84530a, m91910k());
                } else {
                    new Thread(new a(this.f84530a.getApplicationContext(), resourceM83997d)).start();
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
