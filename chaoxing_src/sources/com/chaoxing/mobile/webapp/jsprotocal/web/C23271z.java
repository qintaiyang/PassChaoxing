package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.webapp.InterfaceC23283p;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WEB_LIFECYCLE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23271z extends AbstractC22898a {

    /* renamed from: n */
    public static final int f85837n = 10;

    /* renamed from: o */
    public static final int f85838o = 11;

    /* renamed from: p */
    public static final int f85839p = 20;

    /* renamed from: k */
    public int f85840k;

    /* renamed from: l */
    public final Handler f85841l;

    /* renamed from: m */
    public InterfaceC8103d f85842m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.z$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", 1);
                C23271z c23271z = C23271z.this;
                c23271z.m91917r(c23271z.f84532c, jSONObject.toString());
                Log.d("cx-log-exam:::", jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.z$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", 20);
                C23271z c23271z = C23271z.this;
                c23271z.m91917r(c23271z.f84532c, jSONObject.toString());
                Log.d("cx-log-exam:::", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.z$c */
    public class c extends C8115p {
        public c() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (C23271z.this.f85840k == 1) {
                try {
                    C23271z.this.f85841l.removeCallbacksAndMessages(null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", 11);
                    C23271z c23271z = C23271z.this;
                    c23271z.m91917r(c23271z.f84532c, jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (C23271z.this.f85840k == 1) {
                try {
                    C23271z.this.f85841l.removeCallbacksAndMessages(null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", 10);
                    C23271z c23271z = C23271z.this;
                    c23271z.m91917r(c23271z.f84532c, jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.z$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", 0);
                C23271z c23271z = C23271z.this;
                c23271z.m91917r(c23271z.f84532c, jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.z$e */
    public class e implements InterfaceC23283p {
        public e() {
        }

        public /* synthetic */ e(C23271z c23271z, a aVar) {
            this();
        }

        @Override // com.chaoxing.mobile.webapp.InterfaceC23283p
        /* renamed from: a */
        public void mo93236a() {
            try {
                if (C23271z.this.f85840k == 1) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", 2);
                        C23271z c23271z = C23271z.this;
                        c23271z.m91917r(c23271z.f84532c, jSONObject.toString());
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                C8104e.m30969l().m30988v(C23271z.this.f85842m);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        if (this.f85840k == 1) {
            this.f85841l.postDelayed(new d(), 1000L);
        }
    }

    @Subscribe
    public void onChanged(C23247c0 o11) {
        if (o11 == null || o11.m93147a()) {
            return;
        }
        this.f85841l.postDelayed(new b(), 1000L);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: p */
    public void mo91915p() {
        if (this.f85840k == 1) {
            this.f85841l.postDelayed(new a(), 1000L);
        }
    }

    public C23271z(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85840k = 0;
        this.f85841l = new Handler(Looper.getMainLooper());
        this.f85842m = new c();
        if (activity instanceof WebAppViewerActivity) {
            ((WebAppViewerActivity) activity).m93457n5().m93316b(new e(this, null));
        }
        C8104e.m30969l().m30971d(this.f85842m);
        EventBus.getDefault().register(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            this.f85840k = new JSONObject(value).optInt("enabled");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
