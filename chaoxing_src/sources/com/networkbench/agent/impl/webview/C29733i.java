package com.networkbench.agent.impl.webview;

import com.networkbench.agent.impl.harvest.ActionData;
import p864pu.C39135a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29733i extends AbstractC29736l {

    /* renamed from: f */
    private int f112531f;

    /* renamed from: a */
    public void m120290a(int i11) {
        this.f112531f = i11;
    }

    @Override // com.networkbench.agent.impl.webview.AbstractC29736l
    /* renamed from: a */
    public ActionData mo120275a() {
        ActionData actionData = new ActionData();
        actionData.setStatusCode(C39135a.f142297i);
        actionData.setErrorCode(C39135a.f142297i);
        return actionData;
    }

    public C29733i(String str) {
        super(str);
    }
}
