package org.android.agoo.control;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import org.android.agoo.common.MsgDO;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38288c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AgooFactory f141237a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38288c(AgooFactory agooFactory) {
        this.f141237a = agooFactory;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList<MsgDO> arrayListM158055b = this.f141237a.messageService.m158055b();
        if (arrayListM158055b != null && arrayListM158055b.size() > 0) {
            ALog.m122467e("AgooFactory", "reportCacheMsg", "size", Integer.valueOf(arrayListM158055b.size()));
            Iterator<MsgDO> it = arrayListM158055b.iterator();
            while (it.hasNext()) {
                MsgDO next = it.next();
                if (next != null) {
                    next.isFromCache = true;
                    this.f141237a.notifyManager.report(next, null);
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
