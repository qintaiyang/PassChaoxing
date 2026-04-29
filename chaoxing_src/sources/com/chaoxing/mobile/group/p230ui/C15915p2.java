package com.chaoxing.mobile.group.p230ui;

import android.os.Handler;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15915p2 {

    /* renamed from: a */
    public Handler f56478a = new Handler();

    /* renamed from: b */
    public b f56479b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.p2$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$msgId;
        final /* synthetic */ String val$url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.p2$a$a, reason: collision with other inner class name */
        public class RunnableC42104a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42104a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C15915p2.this.f56479b.mo52239a(a.this.val$msgId);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$url, final int val$msgId) {
            this.val$url = val$url;
            this.val$msgId = val$msgId;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135959g = C33627c.m135959g(this.val$url);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106865q(strM135959g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (new JSONObject(strM135959g).optInt("result") == 1 && C15915p2.this.f56479b != null && C15915p2.this.f56478a != null) {
                C15915p2.this.f56478a.post(new RunnableC42104a());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.p2$b */
    public interface b {
        /* renamed from: a */
        void mo52239a(int msgId);
    }

    /* renamed from: d */
    public void m61434d(b onSendListener) {
        this.f56479b = onSendListener;
    }

    /* renamed from: c */
    public void m61433c(String uId, final int msgId) {
        new Thread(new a(C21883s.m86814Ob(uId, AccountManager.m97946E().m97969F().getPuid(), msgId), msgId)).start();
    }
}
