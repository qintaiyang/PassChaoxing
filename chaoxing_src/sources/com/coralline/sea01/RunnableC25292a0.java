package com.coralline.sea01;

import com.bangcle.everisk.core.CallBack;
import com.bangcle.everisk.core.OfflineCallBack;
import com.bangcle.everisk.core.OfflineType;
import com.bangcle.everisk.core.Type;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25292a0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Object f96300a;

    /* renamed from: b */
    public final /* synthetic */ Object f96301b;

    /* renamed from: c */
    public final /* synthetic */ JSONObject f96302c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25292a0(C25372z c25372z, Object obj, Object obj2, JSONObject jSONObject) {
        this.f96300a = obj;
        this.f96301b = obj2;
        this.f96302c = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Object obj = this.f96300a;
        if (obj instanceof OfflineCallBack) {
            ((OfflineCallBack) obj).onResult((OfflineType) this.f96301b, this.f96302c);
        } else {
            ((CallBack) obj).onResult((Type) this.f96301b, this.f96302c);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
