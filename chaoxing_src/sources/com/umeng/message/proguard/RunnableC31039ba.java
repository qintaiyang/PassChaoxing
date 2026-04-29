package com.umeng.message.proguard;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;
import com.umeng.message.inapp.InAppMessageManager;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.ba */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31039ba implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31040bb f119800a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31039ba(C31040bb c31040bb) {
        this.f119800a = c31040bb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            ArrayList arrayListM126635a = InAppMessageManager.getInstance(this.f119800a.f119803a).m126635a();
            int size = arrayListM126635a.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListM126635a.get(i11);
                i11++;
                C31029b0 c31029b0 = (C31029b0) obj;
                if (TextUtils.equals(C31040bb.m126674a(this.f119800a, c31029b0.f119771a, c31029b0.f119772b, c31029b0.f119773c, c31029b0.f119774d, c31029b0.f119775e, c31029b0.f119776f, c31029b0.f119777g, c31029b0.f119778h, c31029b0.f119779i).getString("success"), "ok")) {
                    InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119800a.f119803a);
                    inAppMessageManager.f119624a.getContentResolver().delete(AbstractC31303y6.m126905c(inAppMessageManager.f119624a), "MsgId=?", new String[]{c31029b0.f119771a});
                }
            }
        } catch (Exception e11) {
            UPLog.m126629w("UmengInAppMessageTracker", "sendInAppCacheLog error:" + e11.getMessage());
        } finally {
            C31040bb.f119801b = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
