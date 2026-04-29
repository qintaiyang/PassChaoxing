package com.baidu.platform.comapi.map.p191d0;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.map.p191d0.C5195a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5198d {

    /* renamed from: a */
    private VelocityTracker f15037a;

    /* renamed from: b */
    public final int f15038b;

    /* renamed from: c */
    public final int f15039c;

    /* renamed from: a */
    public void m16395a() {
        VelocityTracker velocityTracker = this.f15037a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f15037a = null;
        }
    }

    /* renamed from: c */
    public Pair<C5195a.d, C5195a.d> m16398c() {
        VelocityTracker velocityTracker = this.f15037a;
        if (velocityTracker == null) {
            return new Pair<>(new C5195a.d(0.0d, 0.0d), new C5195a.d(0.0d, 0.0d));
        }
        velocityTracker.computeCurrentVelocity(1000, this.f15038b);
        return new Pair<>(new C5195a.d(this.f15037a.getXVelocity(0), this.f15037a.getYVelocity(0)), new C5195a.d(this.f15037a.getXVelocity(1), this.f15037a.getYVelocity(1)));
    }

    public C5198d() {
        if (JNIInitializer.getCachedContext() == null) {
            this.f15039c = ViewConfiguration.getMinimumFlingVelocity();
            this.f15038b = ViewConfiguration.getMaximumFlingVelocity();
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(JNIInitializer.getCachedContext());
        if (viewConfiguration == null) {
            this.f15039c = ViewConfiguration.getMinimumFlingVelocity();
            this.f15038b = ViewConfiguration.getMaximumFlingVelocity();
        } else {
            this.f15039c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f15038b = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    /* renamed from: b */
    public void m16397b() {
        this.f15037a = VelocityTracker.obtain();
    }

    /* renamed from: a */
    public void m16396a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f15037a;
        if (velocityTracker == null) {
            this.f15037a = VelocityTracker.obtain();
        } else {
            velocityTracker.addMovement(motionEvent);
        }
    }
}
