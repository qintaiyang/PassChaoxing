package com.toofifi.mobile.component.net;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.net.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnTouchListenerC30534g implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ UdpService f116326a;

    public ViewOnTouchListenerC30534g(UdpService udpService) {
        this.f116326a = udpService;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Log.d(UdpService.f116152k1, "--mTvWifiInfo onTouch -- ");
        float rawY = motionEvent.getRawY();
        if (motionEvent.getActionMasked() == 0) {
            this.f116326a.f116210e1 = rawY;
            this.f116326a.f116212f1 = motionEvent.getY();
        } else if (motionEvent.getActionMasked() == 2 && Math.abs(rawY - this.f116326a.f116210e1) > 15.0f) {
            if (rawY - this.f116326a.f116212f1 > 0.0f && this.f116326a.f116197Z0 - ((int) motionEvent.getRawY()) >= 300) {
                this.f116326a.f116208d1.y = (int) (rawY - this.f116326a.f116212f1);
                this.f116326a.f116200a1.updateViewLayout(this.f116326a.f116203b1, this.f116326a.f116208d1);
            } else {
                return false;
            }
        } else if (motionEvent.getActionMasked() == 1) {
            Math.abs(rawY - this.f116326a.f116210e1);
        }
        return false;
    }
}
