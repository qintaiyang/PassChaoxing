package com.networkbench.agent.impl.floatbtnmanager;

import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC29344a implements View.OnClickListener {

    /* renamed from: a */
    private FloatingViewItem f110883a;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            this.f110883a.mo118074a();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public ViewOnClickListenerC29344a(FloatingViewItem floatingViewItem) {
        this.f110883a = floatingViewItem;
    }
}
