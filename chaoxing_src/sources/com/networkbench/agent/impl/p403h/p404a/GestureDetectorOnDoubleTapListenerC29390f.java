package com.networkbench.agent.impl.p403h.p404a;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GestureDetectorOnDoubleTapListenerC29390f implements GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {

    /* renamed from: b */
    private static final String f111038b = "NBSAgent.NBSGestureDetector";

    /* renamed from: a */
    C29392h f111039a;

    /* renamed from: c */
    private long f111040c;

    /* renamed from: d */
    private C29389e f111041d;

    /* renamed from: a */
    private void m118318a(C29392h c29392h) {
        this.f111041d.m118311a(c29392h);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        Logger.debug(f111038b, "onDoubleTap");
        C29392h c29392h = this.f111039a;
        if (c29392h == null) {
            return false;
        }
        c29392h.m118299a(EnumC29385a.DOUBLE_TAP);
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Logger.debug(f111038b, "onDoubleTapEvent");
        C29392h c29392h = this.f111039a;
        if (c29392h == null) {
            return false;
        }
        c29392h.m118299a(EnumC29385a.DOUBLE_TAP_EVENT);
        if (this.f111039a.m118320e().size() < 1) {
            this.f111039a.m118319a(motionEvent);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        Logger.debug(f111038b, "onDown");
        C29392h c29392h = this.f111039a;
        if (c29392h != null && !c29392h.f111022b) {
            c29392h.f111022b = true;
        }
        C29392h c29392h2 = new C29392h(EnumC29385a.DOWN, motionEvent, ScreenNameManager.getCurrentScreenName(), System.currentTimeMillis());
        this.f111039a = c29392h2;
        m118318a(c29392h2);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        Logger.debug(f111038b, "onFling");
        C29392h c29392h = this.f111039a;
        if (c29392h == null) {
            return false;
        }
        c29392h.m118319a(motionEvent2);
        this.f111039a.f111022b = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        Logger.debug(f111038b, "onLongPress");
        C29392h c29392h = this.f111039a;
        if (c29392h == null) {
            return;
        }
        c29392h.f111022b = true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        Logger.debug(f111038b, "onScroll");
        if (this.f111039a == null) {
            return false;
        }
        if (System.currentTimeMillis() - this.f111039a.m118297a() >= 300) {
            this.f111039a.f111022b = true;
            C29392h c29392h = new C29392h(EnumC29385a.SCROLL, motionEvent2, ScreenNameManager.getCurrentScreenName(), System.currentTimeMillis());
            this.f111039a = c29392h;
            m118318a(c29392h);
        } else {
            this.f111039a.m118319a(motionEvent2);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        Logger.debug(f111038b, "onShowPress");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Logger.debug(f111038b, "Don't deal with onSingleTapConfirmed");
        C29392h c29392h = this.f111039a;
        if (c29392h == null) {
            return false;
        }
        c29392h.f111022b = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Logger.debug(f111038b, "onSingleTapUp");
        return false;
    }

    public GestureDetectorOnDoubleTapListenerC29390f(C29389e c29389e) {
        this.f111041d = c29389e;
    }
}
