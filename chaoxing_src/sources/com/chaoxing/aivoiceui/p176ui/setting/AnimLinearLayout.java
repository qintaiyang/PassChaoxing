package com.chaoxing.aivoiceui.p176ui.setting;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.p176ui.setting.AnimLinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AnimLinearLayout extends LinearLayout {

    /* renamed from: a */
    public ValueAnimator f17014a;

    /* renamed from: b */
    public int f17015b;

    public AnimLinearLayout(Context context) {
        this(context, null);
    }

    public AnimLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public void m18706d() {
        if (this.f17014a.isRunning()) {
            this.f17014a.cancel();
            m18705c();
        } else {
            this.f17014a.setIntValues(this.f17015b, 0);
            this.f17014a.start();
        }
    }

    /* renamed from: e */
    public final void m18707e() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f17014a = valueAnimator;
        valueAnimator.setDuration(200L);
        this.f17014a.setInterpolator(new LinearInterpolator());
        this.f17014a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q8.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AnimLinearLayout.m18703a(this.f20254a, valueAnimator2);
            }
        });
    }

    /* renamed from: g */
    public void m18709g() {
        if (this.f17014a.isRunning()) {
            this.f17014a.cancel();
            m18708f();
        } else {
            this.f17014a.setIntValues(0, this.f17015b);
            this.f17014a.start();
        }
    }

    public AnimLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18707e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m18703a(AnimLinearLayout animLinearLayout, ValueAnimator valueAnimator) {
        ViewGroup.LayoutParams layoutParams = animLinearLayout.getLayoutParams();
        layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        animLinearLayout.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public static /* synthetic */ void m18704b(AnimLinearLayout animLinearLayout, boolean z9) {
        animLinearLayout.f17015b = animLinearLayout.getMeasuredHeight();
        if (!z9) {
            animLinearLayout.m18705c();
        }
    }

    /* renamed from: c */
    public final void m18705c() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = 0;
        setLayoutParams(layoutParams);
        setVisibility(0);
    }

    /* renamed from: f */
    public final void m18708f() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -2;
        setLayoutParams(layoutParams);
        setVisibility(0);
    }

    public void setup(final boolean z9) {
        m18708f();
        post(new Runnable() { // from class: q8.g
            @Override // java.lang.Runnable
            public final void run() {
                AnimLinearLayout.m18704b(this.f20255a, z9);
            }
        });
    }
}
