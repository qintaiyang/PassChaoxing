package com.baidu.platform.comapi.map.p158d0;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.map.p158d0.C4669a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4672d {

    /* renamed from: a */
    private VelocityTracker f13310a;

    /* renamed from: b */
    public final int f13311b;

    /* renamed from: c */
    public final int f13312c;

    /* renamed from: a */
    public void m13114a() {
        VelocityTracker velocityTracker = this.f13310a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f13310a = null;
        }
    }

    /* renamed from: c */
    public Pair<C4669a.d, C4669a.d> m13117c() {
        VelocityTracker velocityTracker = this.f13310a;
        if (velocityTracker == null) {
            return new Pair<>(new C4669a.d(0.0d, 0.0d), new C4669a.d(0.0d, 0.0d));
        }
        velocityTracker.computeCurrentVelocity(1000, this.f13311b);
        return new Pair<>(new C4669a.d(this.f13310a.getXVelocity(0), this.f13310a.getYVelocity(0)), new C4669a.d(this.f13310a.getXVelocity(1), this.f13310a.getYVelocity(1)));
    }

    public C4672d() {
        if (JNIInitializer.getCachedContext() == null) {
            this.f13312c = ViewConfiguration.getMinimumFlingVelocity();
            this.f13311b = ViewConfiguration.getMaximumFlingVelocity();
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(JNIInitializer.getCachedContext());
        if (viewConfiguration == null) {
            this.f13312c = ViewConfiguration.getMinimumFlingVelocity();
            this.f13311b = ViewConfiguration.getMaximumFlingVelocity();
        } else {
            this.f13312c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f13311b = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    /* renamed from: b */
    public void m13116b() {
        this.f13310a = VelocityTracker.obtain();
    }

    /* renamed from: a */
    public void m13115a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f13310a;
        if (velocityTracker == null) {
            this.f13310a = VelocityTracker.obtain();
        } else {
            velocityTracker.addMovement(motionEvent);
        }
    }
}
