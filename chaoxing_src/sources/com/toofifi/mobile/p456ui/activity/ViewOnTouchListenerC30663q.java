package com.toofifi.mobile.p456ui.activity;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnTouchListenerC30663q implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ RemoteControlActivity f117280a;

    public ViewOnTouchListenerC30663q(RemoteControlActivity remoteControlActivity) {
        this.f117280a = remoteControlActivity;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException, IOException {
        if (motionEvent.getActionMasked() == 0) {
            this.f117280a.f117029C0 = true;
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.f117280a.f117029C0 = false;
        }
        this.f117280a.f117063c0 = 0;
        RemoteControlActivity.m124299P5(this.f117280a, motionEvent);
        RemoteControlActivity.m124305X5(this.f117280a, motionEvent);
        return true;
    }
}
