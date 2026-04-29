package com.umeng.message.proguard;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.q5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31214q5 extends FrameLayout {

    /* renamed from: a */
    public AbstractC31213q4 f120181a;

    /* renamed from: b */
    public Boolean f120182b;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f120181a != null) {
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.f120181a.f120173d = motionEvent.getX();
                this.f120181a.f120175f = motionEvent.getY();
                this.f120181a.f120177h = motionEvent.getRawX();
                this.f120181a.f120178i = motionEvent.getRawY();
            } else if (action == 1) {
                this.f120181a.f120174e = motionEvent.getX();
                this.f120181a.f120176g = motionEvent.getY();
                this.f120181a.f120179j = motionEvent.getRawX();
                this.f120181a.f120180k = motionEvent.getRawY();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public AbstractC31213q4 getOnStatusListener() {
        return this.f120181a;
    }

    public void setOnStatusListener(AbstractC31213q4 abstractC31213q4) {
        Boolean bool;
        this.f120181a = abstractC31213q4;
        if (abstractC31213q4 == null || (bool = this.f120182b) == null) {
            return;
        }
        if (bool.booleanValue()) {
            abstractC31213q4.mo126704b();
            abstractC31213q4.m126797a(true);
        } else {
            abstractC31213q4.m126797a(false);
            abstractC31213q4.mo126705c();
        }
    }

    public C31214q5(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f120182b = Boolean.TRUE;
        AbstractC31213q4 abstractC31213q4 = this.f120181a;
        if (abstractC31213q4 != null) {
            abstractC31213q4.mo126704b();
            abstractC31213q4.m126797a(true);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC31213q4 abstractC31213q4 = this.f120181a;
        if (abstractC31213q4 != null) {
            abstractC31213q4.mo126794a(configuration);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC31213q4 abstractC31213q4;
        super.onDetachedFromWindow();
        if (this.f120182b.booleanValue() && (abstractC31213q4 = this.f120181a) != null) {
            abstractC31213q4.m126797a(false);
            abstractC31213q4.mo126705c();
        }
        this.f120182b = Boolean.FALSE;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i11) {
        boolean z11;
        super.onVisibilityChanged(view, i11);
        AbstractC31213q4 abstractC31213q4 = this.f120181a;
        if (abstractC31213q4 != null) {
            if (hasWindowFocus() && i11 == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            abstractC31213q4.m126797a(z11);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z11) {
        boolean z12;
        super.onWindowFocusChanged(z11);
        AbstractC31213q4 abstractC31213q4 = this.f120181a;
        if (abstractC31213q4 != null) {
            if (z11 && getVisibility() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            abstractC31213q4.m126797a(z12);
            if (z11) {
                abstractC31213q4.mo126707e();
            } else {
                abstractC31213q4.mo126706d();
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i11) {
        boolean z11;
        super.onWindowVisibilityChanged(i11);
        AbstractC31213q4 abstractC31213q4 = this.f120181a;
        if (abstractC31213q4 != null) {
            if (hasWindowFocus() && i11 == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            abstractC31213q4.m126797a(z11);
        }
    }
}
