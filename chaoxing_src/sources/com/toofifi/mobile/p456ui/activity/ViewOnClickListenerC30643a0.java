package com.toofifi.mobile.p456ui.activity;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import t20.C40135f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC30643a0 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C40135f f117253a;

    /* renamed from: b */
    public final /* synthetic */ ServerScreenNewActivity f117254b;

    public ViewOnClickListenerC30643a0(ServerScreenNewActivity serverScreenNewActivity, C40135f c40135f) {
        this.f117254b = serverScreenNewActivity;
        this.f117253a = c40135f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        this.f117254b.f117136S1.dismiss();
        this.f117254b.m124375j6(this.f117253a);
        NBSActionInstrumentation.onClickEventExit();
    }
}
