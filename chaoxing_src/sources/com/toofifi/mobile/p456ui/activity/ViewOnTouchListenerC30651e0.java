package com.toofifi.mobile.p456ui.activity;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnTouchListenerC30651e0 implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ ServerScreenNewActivity f117267a;

    public ViewOnTouchListenerC30651e0(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117267a = serverScreenNewActivity;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ServerScreenNewActivity.m124353b6(this.f117267a, motionEvent);
        return true;
    }
}
