package com.meizu.p333b;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.p333b.C28876b;
import com.meizu.p335c.C28881b;
import com.meizu.p343g.ExecutorC28931a;
import com.meizu.p348i0.C28955c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28875a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.b.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f108722a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context) {
            this.f108722a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28881b.m115463a(this.f108722a).m115470b("POST", null, C28875a.m115427a(this.f108722a).toString());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C28955c m115427a(Context context) {
        C28955c c28955c = new C28955c();
        C28876b c28876bM115428b = m115428b(context);
        Map<String, String> mapM115439b = c28876bM115428b.m115439b();
        Map<String, Object> mapM115438a = c28876bM115428b.m115438a();
        Map<String, Object> mapM115440c = c28876bM115428b.m115440c();
        if (mapM115439b.size() > 0) {
            c28955c.m115810a(AppIconSetting.DEFAULT_LARGE_ICON, mapM115439b);
        }
        if (mapM115438a.size() > 0) {
            c28955c.m115810a("ai", mapM115438a);
        }
        if (mapM115440c.size() > 0) {
            c28955c.m115810a("li", mapM115440c);
        }
        return c28955c;
    }

    /* renamed from: b */
    private static C28876b m115428b(Context context) {
        return new C28876b.b().m115443a(context).m115444a();
    }

    /* renamed from: c */
    public static void m115429c(Context context) {
        ExecutorC28931a.m115671a().execute(new a(context));
    }
}
