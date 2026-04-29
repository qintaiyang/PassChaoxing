package com.networkbench.agent.impl.data.p395d;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GestureDetectorOnGestureListenerC29278e implements GestureDetector.OnGestureListener {

    /* renamed from: a */
    private static final String f110546a = "NBSAgent.NBSGestureForFeature";

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        Logger.debug(f110546a, "onDown reset feature data Info");
        C29274a c29274a = new C29274a();
        C29258h.f110430b = c29274a;
        c29274a.m117733a("onDown_Action");
        C29258h.f110430b.m117737c("");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
