package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29112b implements InterfaceC29113c {

    /* renamed from: a */
    private static final String f109800a = "NBSAgent.ClipNetwork";

    /* renamed from: b */
    private ThreadLocal<Object> f109801b = new ThreadLocal<>();

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29113c
    /* renamed from: a */
    public boolean mo116829a(NBSUnit nBSUnit, NBSUnit nBSUnit2) {
        if (nBSUnit.unitType != EnumC29308q.UNIT_TYPE_FOR_NETWORK) {
            return false;
        }
        if (this.f109801b.get() != null) {
            Logger.warning(f109800a, "local exit network unit exceed root exitTime, clip this network");
            return true;
        }
        if (nBSUnit.exitTimestamp > nBSUnit2.exitTimestamp) {
            this.f109801b.set(new Object());
            Logger.debug(f109800a, "tag local thread has over root exitTime network");
        }
        return false;
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29113c
    /* renamed from: a */
    public boolean mo116828a(NBSUnit nBSUnit) {
        if (nBSUnit.unitType == EnumC29308q.UNIT_TYPE_FOR_NETWORK || this.f109801b.get() == null) {
            return false;
        }
        Logger.warning(f109800a, "local exit network unit exceed root exitTime, clip behind normal unit");
        return true;
    }
}
