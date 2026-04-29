package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29300i {

    /* renamed from: a */
    private static final String f110687a = "NBSAgent.CustomAppLaunch";

    /* renamed from: b */
    private C29298g f110688b;

    /* renamed from: a */
    public void m117937a(long j11) {
        if (this.f110688b != null) {
            Logger.debug(f110687a, "customAppLaunchEnd invoked");
            this.f110688b.m117933a(j11);
            C29111b.f109797a.m116826a(this.f110688b);
        }
    }

    public C29300i(C29298g c29298g) {
        this.f110688b = c29298g;
    }
}
