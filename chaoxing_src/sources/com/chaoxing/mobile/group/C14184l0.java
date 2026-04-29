package com.chaoxing.mobile.group;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14184l0 extends Scroller {

    /* renamed from: a */
    public int f48962a;

    public C14184l0(Context context) {
        super(context);
        this.f48962a = 0;
    }

    @Override // android.widget.Scroller
    public void startScroll(int startX, int startY, int dx2, int dy2, int duration) {
        super.startScroll(startX, startY, dx2, dy2, this.f48962a);
    }

    /* renamed from: a */
    public void m54793a(ViewPager viewPager) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(viewPager, this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m54794b(int duration) {
        this.f48962a = duration;
    }

    @Override // android.widget.Scroller
    public void startScroll(int startX, int startY, int dx2, int dy2) {
        super.startScroll(startX, startY, dx2, dy2, this.f48962a);
    }

    public C14184l0(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.f48962a = 0;
    }

    @SuppressLint({"NewApi"})
    public C14184l0(Context context, Interpolator interpolator, boolean flywheel) {
        super(context, interpolator, flywheel);
        this.f48962a = 0;
    }
}
