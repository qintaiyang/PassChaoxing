package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29121k {

    /* renamed from: a */
    private static List<NBSRunnableInspect> f109811a = new CopyOnWriteArrayList();

    /* renamed from: b */
    private static final int f109812b = 5000;

    /* renamed from: a */
    public static void m116854a(NBSRunnableInspect nBSRunnableInspect) {
        NBSRunnableInspect nBSRunnableInspectRemove;
        if (nBSRunnableInspect != null) {
            if (f109811a.size() > 5000 && (nBSRunnableInspectRemove = f109811a.remove(0)) != null) {
                nBSRunnableInspectRemove.releaseHandler();
            }
            f109811a.add(nBSRunnableInspect);
        }
    }

    /* renamed from: b */
    public static void m116855b(NBSRunnableInspect nBSRunnableInspect) {
        if (nBSRunnableInspect == null || !f109811a.contains(nBSRunnableInspect)) {
            return;
        }
        f109811a.remove(nBSRunnableInspect);
    }

    /* renamed from: a */
    public static void m116853a() {
        ArrayList arrayList = new ArrayList();
        for (NBSRunnableInspect nBSRunnableInspect : f109811a) {
            if (nBSRunnableInspect.isOverTime()) {
                nBSRunnableInspect.releaseHandler();
                arrayList.add(nBSRunnableInspect);
            }
        }
        f109811a.removeAll(arrayList);
    }
}
