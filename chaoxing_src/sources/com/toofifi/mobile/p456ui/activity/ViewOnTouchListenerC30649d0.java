package com.toofifi.mobile.p456ui.activity;

import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnTouchListenerC30649d0 implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ ServerScreenNewActivity f117265a;

    public ViewOnTouchListenerC30649d0(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117265a = serverScreenNewActivity;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
        float rawY = motionEvent.getRawY();
        if (motionEvent.getActionMasked() == 0) {
            this.f117265a.f117107E1 = rawY;
            this.f117265a.f117109F1 = motionEvent.getY();
            ServerScreenNewActivity serverScreenNewActivity = this.f117265a;
            serverScreenNewActivity.f117113H1 = (RelativeLayout.LayoutParams) serverScreenNewActivity.f117112H.getLayoutParams();
        } else if (motionEvent.getActionMasked() == 2 && Math.abs(rawY - this.f117265a.f117107E1) > 10.0f) {
            if (rawY - this.f117265a.f117109F1 <= 20.0f || this.f117265a.f117164m1 - ((int) motionEvent.getRawY()) < 160) {
                return true;
            }
            ServerScreenNewActivity serverScreenNewActivity2 = this.f117265a;
            serverScreenNewActivity2.f117113H1.topMargin = (int) (rawY - serverScreenNewActivity2.f117109F1);
            this.f117265a.f117112H.setLayoutParams(this.f117265a.f117113H1);
        } else if (motionEvent.getActionMasked() == 1 && Math.abs(rawY - this.f117265a.f117107E1) <= 8.0f) {
            C30685a.m124438h("ServerScreenNewActivity", "clicked close button , call stopSelf");
            this.f117265a.m124358k6(true);
        }
        return true;
    }
}
