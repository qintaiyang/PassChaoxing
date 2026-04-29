package com.chaoxing.mobile.resource;

import android.content.Context;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.resource.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21227k extends MyAsyncTask<String, Void, Void> {

    /* renamed from: h */
    public Context f78029h;

    /* renamed from: i */
    public Map<String, String> f78030i;

    /* renamed from: v */
    public void m83811v(Map<String, String> pairs) {
        this.f78030i = pairs;
    }

    public C21227k(Context context) {
        this.f78029h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM83810u = m83810u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM83810u;
    }

    /* renamed from: u */
    public Void m83810u(String[] params) {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (params != null && params.length > 0) {
            str = params[0];
        } else {
            str = "";
        }
        if (!C26117w.m106867s(str) && C33960f.m137136l(this.f78029h)) {
            Map<String, String> map = this.f78030i;
            if (map != null) {
                C26107m.m106676i(str, map);
            } else {
                C26107m.m106675h(str);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
