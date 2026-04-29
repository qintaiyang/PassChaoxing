package com.toofifi.mobile.p456ui.activity;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import v20.DialogC40617a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC30656j implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ DialogC40617a f117272a;

    public ViewOnClickListenerC30656j(MainActivityNew mainActivityNew, DialogC40617a dialogC40617a) {
        this.f117272a = dialogC40617a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        this.f117272a.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }
}
