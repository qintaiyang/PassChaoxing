package com.toofifi.mobile.p456ui.activity;

import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnTouchListenerC30647c0 implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ ServerScreenNewActivity f117263a;

    public ViewOnTouchListenerC30647c0(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117263a = serverScreenNewActivity;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
        float rawX = motionEvent.getRawX();
        if (motionEvent.getActionMasked() == 0) {
            this.f117263a.f117103C1 = rawX;
            this.f117263a.f117105D1 = motionEvent.getX();
            ServerScreenNewActivity serverScreenNewActivity = this.f117263a;
            serverScreenNewActivity.f117111G1 = (RelativeLayout.LayoutParams) serverScreenNewActivity.f117116J.getLayoutParams();
        } else if (motionEvent.getActionMasked() == 2 && Math.abs(rawX - this.f117263a.f117103C1) > 15.0f) {
            if (rawX - this.f117263a.f117105D1 <= 100.0f || this.f117263a.f117163l1 - ((int) motionEvent.getRawX()) < 120) {
                return true;
            }
            ServerScreenNewActivity serverScreenNewActivity2 = this.f117263a;
            serverScreenNewActivity2.f117111G1.leftMargin = (int) (rawX - serverScreenNewActivity2.f117105D1);
            this.f117263a.f117116J.setLayoutParams(this.f117263a.f117111G1);
        } else if (motionEvent.getActionMasked() == 1 && Math.abs(rawX - this.f117263a.f117103C1) <= 15.0f) {
            ServerScreenNewActivity.m124367w6(this.f117263a);
        }
        return true;
    }
}
