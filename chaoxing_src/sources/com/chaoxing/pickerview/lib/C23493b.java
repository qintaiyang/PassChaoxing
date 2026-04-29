package com.chaoxing.pickerview.lib;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.lib.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23493b extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a */
    public final WheelView f87176a;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        this.f87176a.m94423o(velocityY);
        return true;
    }

    public C23493b(WheelView loopview) {
        this.f87176a = loopview;
    }
}
