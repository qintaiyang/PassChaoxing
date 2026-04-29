package com.networkbench.agent.impl.p396e.p399c;

import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.EnumC29327f;
import com.networkbench.agent.impl.p396e.p398b.C29317b;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.e.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29320a extends C29322c {

    /* renamed from: a */
    private static final InterfaceC29242e f110764a = C29243f.m117462a();

    public C29320a() {
        super(EnumC29327f.HttpError);
    }

    /* renamed from: a */
    public void m118030a(NBSTransactionState nBSTransactionState, String str, Map<String, Object> map, String str2) {
        mo118032a(new C29317b(nBSTransactionState, str, map, str2));
    }
}
