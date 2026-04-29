package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.view.View;
import android.widget.AdapterView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.ui.activity.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30662p implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ RemoteControlActivity f117279a;

    public C30662p(RemoteControlActivity remoteControlActivity) {
        this.f117279a = remoteControlActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        NBSActionInstrumentation.onItemClickEnter(view, i11);
        if (RemoteControlActivity.f117025j1 != null && this.f117279a.f117047T != null && this.f117279a.f117047T.getItem(i11) != null) {
            ApplicationC0064a.m247b().f216a.m123765P0(C40428h.f147602n, this.f117279a.f117047T.getItem(i11).pkgName);
        }
        NBSActionInstrumentation.onItemClickExit();
    }
}
