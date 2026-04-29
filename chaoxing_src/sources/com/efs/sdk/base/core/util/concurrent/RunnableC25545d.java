package com.efs.sdk.base.core.util.concurrent;

import androidx.annotation.NonNull;
import com.efs.sdk.base.core.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.util.concurrent.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunnableC25545d<T> implements Runnable {

    /* renamed from: b */
    private InterfaceC25544c<T> f97282b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    private List<InterfaceC25543b<T>> f97281a = new ArrayList(5);

    /* renamed from: a */
    public final void m104399a(@NonNull List<InterfaceC25543b<T>> list) {
        this.f97281a.addAll(list);
    }

    public RunnableC25545d(@NonNull InterfaceC25544c<T> interfaceC25544c) {
        this.f97282b = interfaceC25544c;
    }

    /* renamed from: a */
    public final T m104398a() {
        T tMo104388a = null;
        try {
            Iterator<InterfaceC25543b<T>> it = this.f97281a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            tMo104388a = this.f97282b.mo104388a();
            Iterator<InterfaceC25543b<T>> it2 = this.f97281a.iterator();
            while (it2.hasNext()) {
                it2.next().mo104248a(this.f97282b, tMo104388a);
            }
            Iterator<InterfaceC25543b<T>> it3 = this.f97281a.iterator();
            while (it3.hasNext()) {
                it3.next().result(tMo104388a);
            }
            return tMo104388a;
        } catch (Throwable th2) {
            Log.m104369w("efs.util.concurrent", th2);
            Iterator<InterfaceC25543b<T>> it4 = this.f97281a.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
            return tMo104388a;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        m104398a();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
