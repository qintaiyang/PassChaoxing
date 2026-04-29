package com.chaoxing.mobile;

import bw.C3029b;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C16350j extends MyAsyncTask<Void, Void, Void> {

    /* renamed from: h */
    public final long f58396h = 432000000;

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Void mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidM63138u = m63138u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidM63138u;
    }

    /* renamed from: u */
    public Void m63138u(Void... params) {
        File[] fileArrListFiles;
        NBSRunnableInstrumentation.preRunMethod(this);
        File file = new File(C3029b.m4691j().m4686e("icon").toString());
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (System.currentTimeMillis() - file2.lastModified() > 432000000) {
                    file2.delete();
                }
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
