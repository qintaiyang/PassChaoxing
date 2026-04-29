package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC29115e {
    /* renamed from: a */
    void mo116830a(long j11);

    /* renamed from: a */
    void mo116831a(NBSUnit nBSUnit);

    /* renamed from: a */
    void mo116832a(NBSUnit nBSUnit, NBSTransactionState nBSTransactionState);

    /* renamed from: a */
    void mo116833a(UUID uuid);

    /* renamed from: b */
    NBSTraceUnit mo116834b();

    /* renamed from: b */
    void mo116835b(NBSUnit nBSUnit);

    /* renamed from: b */
    boolean mo116836b(UUID uuid);

    /* renamed from: c */
    boolean mo116837c();
}
