package com.chaoxing.aivoiceui.p209ui.setting;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.p209ui.setting.AnimLinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AnimLinearLayout extends LinearLayout {

    /* renamed from: a */
    public ValueAnimator f18741a;

    /* renamed from: b */
    public int f18742b;

    public AnimLinearLayout(Context context) {
        this(context, null);
    }

    public AnimLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public void m21948d() {
        if (this.f18741a.isRunning()) {
            this.f18741a.cancel();
            m21947c();
        } else {
            this.f18741a.setIntValues(this.f18742b, 0);
            this.f18741a.start();
        }
    }

    /* renamed from: e */
    public final void m21949e() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f18741a = valueAnimator;
        valueAnimator.setDuration(200L);
        this.f18741a.setInterpolator(new LinearInterpolator());
        this.f18741a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q8.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AnimLinearLayout.m21945a(this.f142606a, valueAnimator2);
            }
        });
    }

    /* renamed from: g */
    public void m21951g() {
        if (this.f18741a.isRunning()) {
            this.f18741a.cancel();
            m21950f();
        } else {
            this.f18741a.setIntValues(0, this.f18742b);
            this.f18741a.start();
        }
    }

    public AnimLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21949e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m21945a(AnimLinearLayout animLinearLayout, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams = animLinearLayout.getLayoutParams();
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        animLinearLayout.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public static /* synthetic */ void m21946b(AnimLinearLayout animLinearLayout, boolean z11) {
        animLinearLayout.f18742b = animLinearLayout.getMeasuredHeight();
        if (!z11) {
            animLinearLayout.m21947c();
        }
    }

    /* renamed from: c */
    public final void m21947c() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = 0;
        setLayoutParams(layoutParams);
        setVisibility(0);
    }

    /* renamed from: f */
    public final void m21950f() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -2;
        setLayoutParams(layoutParams);
        setVisibility(0);
    }

    public void setup(final boolean z11) {
        m21950f();
        post(new Runnable() { // from class: q8.g
            @Override // java.lang.Runnable
            public final void run() {
                AnimLinearLayout.m21946b(this.f142607a, z11);
            }
        });
    }
}
