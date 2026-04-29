package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnLongClickListenerC30666t implements View.OnLongClickListener {

    /* renamed from: a */
    public final /* synthetic */ RemoteControlActivity f117283a;

    public ViewOnLongClickListenerC30666t(RemoteControlActivity remoteControlActivity) {
        this.f117283a = remoteControlActivity;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        RemoteControlActivity remoteControlActivity;
        int i11;
        NBSActionInstrumentation.onLongClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C30454R.id.keycode_dpad_custom1) {
            remoteControlActivity = this.f117283a;
            i11 = 1;
        } else {
            if (id2 == C30454R.id.keycode_dpad_custom2) {
                remoteControlActivity = this.f117283a;
                i11 = 2;
            }
            RemoteControlActivity.m124298O5(this.f117283a);
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
        remoteControlActivity.f117034H = i11;
        ApplicationC0064a.m247b().f216a.m123789g0(C40428h.f147602n);
        RemoteControlActivity.m124298O5(this.f117283a);
        NBSActionInstrumentation.onLongClickEventExit();
        return false;
    }
}
