package com.networkbench.agent.impl.p402g;

import android.content.Context;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29407c;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.g.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC29380c {
    String getModuleData();

    String getModuleName();

    void harvestRestart();

    void harvestStop();

    void initModule(Context context, InterfaceC29242e interfaceC29242e, C29407c c29407c, int i11);
}
