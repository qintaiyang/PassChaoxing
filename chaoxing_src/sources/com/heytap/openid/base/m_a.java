package com.heytap.openid.base;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import java.util.List;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_a implements Runnable {
    public final /* synthetic */ Context m_a;
    public final /* synthetic */ List m_b;
    public final /* synthetic */ m_b m_c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.lang.Runnable
    public native void run();

    public m_a(m_b m_bVar, Context context, List list) {
        this.m_c = m_bVar;
        this.m_a = context;
        this.m_b = list;
    }
}
