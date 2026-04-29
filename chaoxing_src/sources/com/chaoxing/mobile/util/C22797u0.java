package com.chaoxing.mobile.util;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22797u0 extends Animation {

    /* renamed from: f */
    public static final String f84217f = "u0";

    /* renamed from: a */
    public View f84218a = null;

    /* renamed from: b */
    public LinearLayout.LayoutParams f84219b = null;

    /* renamed from: c */
    public int f84220c = 0;

    /* renamed from: d */
    public int f84221d = 0;

    /* renamed from: e */
    public a f84222e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.u0$a */
    public interface a {
        /* renamed from: a */
        void mo80278a(int bottomMargin);
    }

    public C22797u0(View view) {
        m91481a(view, 500, false);
    }

    /* renamed from: a */
    public final void m91481a(View view, int duration, boolean isUp) {
        setDuration(duration);
        this.f84218a = view;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        this.f84219b = layoutParams;
        this.f84220c = layoutParams.bottomMargin;
        if (isUp) {
            this.f84221d = 0 - view.getHeight();
        } else {
            this.f84221d = 0;
        }
        C6335d.m22919d().mo22909i(f84217f, "mStart:" + this.f84220c + ", mEnd:" + this.f84221d);
        view.setVisibility(0);
    }

    /* renamed from: b */
    public a m91482b() {
        return this.f84222e;
    }

    /* renamed from: c */
    public void m91483c(a callback) {
        this.f84222e = callback;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float interpolatedTime, Transformation t11) {
        super.applyTransformation(interpolatedTime, t11);
        if (interpolatedTime < 1.0f) {
            this.f84219b.bottomMargin = this.f84220c + ((int) ((this.f84221d - r0) * interpolatedTime));
            this.f84218a.requestLayout();
        } else {
            this.f84219b.bottomMargin = this.f84221d;
            this.f84218a.requestLayout();
            if (this.f84221d != 0) {
                this.f84218a.setVisibility(8);
            }
        }
        a aVar = this.f84222e;
        if (aVar != null) {
            aVar.mo80278a(this.f84219b.bottomMargin);
        }
    }

    public C22797u0(View view, boolean isUp) {
        m91481a(view, 500, isUp);
    }

    public C22797u0(View view, int duration, boolean isUp) {
        m91481a(view, duration, isUp);
    }
}
