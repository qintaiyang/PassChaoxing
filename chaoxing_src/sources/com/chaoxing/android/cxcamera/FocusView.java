package com.chaoxing.android.cxcamera;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FocusView extends View {

    /* renamed from: a */
    public float f19032a;

    /* renamed from: b */
    public float f19033b;

    /* renamed from: c */
    public final Paint f19034c;

    /* renamed from: d */
    public final ValueAnimator f19035d;

    /* renamed from: e */
    public final ValueAnimator f19036e;

    /* renamed from: f */
    public boolean f19037f;

    /* renamed from: g */
    public final Runnable f19038g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxcamera.FocusView$a */
    public class RunnableC6187a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6187a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FocusView.this.m22357d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.FocusView$b */
    public class C6188b implements ValueAnimator.AnimatorUpdateListener {
        public C6188b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            FocusView.this.setScaleX(fFloatValue);
            FocusView.this.setScaleY(fFloatValue);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.FocusView$c */
    public class C6189c extends AnimatorListenerAdapter {
        public C6189c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (FocusView.this.f19037f) {
                FocusView focusView = FocusView.this;
                focusView.postDelayed(focusView.f19038g, C23470c.f86893b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.FocusView$d */
    public class C6190d implements ValueAnimator.AnimatorUpdateListener {
        public C6190d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            FocusView.this.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.FocusView$e */
    public class C6191e extends AnimatorListenerAdapter {
        public C6191e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FocusView.this.setAlpha(1.0f);
            FocusView.this.setVisibility(8);
        }
    }

    public FocusView(Context context) {
        this(context, null);
    }

    public FocusView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public void m22357d() {
        this.f19035d.cancel();
        removeCallbacks(this.f19038g);
        setScaleX(1.0f);
        setScaleY(1.0f);
        this.f19036e.setFloatValues(getAlpha(), 0.0f);
        this.f19036e.setDuration((long) (getAlpha() * 300.0f));
        this.f19036e.start();
    }

    /* renamed from: g */
    public void m22360g() {
        this.f19036e.cancel();
        removeCallbacks(this.f19038g);
        setAlpha(1.0f);
        setVisibility(0);
        this.f19037f = true;
        this.f19035d.start();
    }

    public FocusView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: c */
    public void m22356c() {
        if (m22358e()) {
            removeCallbacks(this.f19038g);
            this.f19037f = false;
        }
    }

    /* renamed from: e */
    public boolean m22358e() {
        if (getVisibility() == 0 && !this.f19036e.isRunning()) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public void m22359f(int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i12;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float f11 = this.f19032a;
            float f12 = width;
            float f13 = height;
            canvas.drawRect(f11, f11, f12 - f11, f13 - f11, this.f19034c);
            float f14 = this.f19032a;
            float f15 = f13 / 2.0f;
            canvas.drawLine(f14, f15, f14 + this.f19033b, f15, this.f19034c);
            float f16 = f12 / 2.0f;
            float f17 = this.f19032a;
            canvas.drawLine(f16, f17, f16, f17 + this.f19033b, this.f19034c);
            float f18 = this.f19032a;
            canvas.drawLine(f12 - f18, f15, (f12 - f18) - this.f19033b, f15, this.f19034c);
            float f19 = this.f19032a;
            canvas.drawLine(f16, f13 - f19, f16, (f13 - f19) - this.f19033b, this.f19034c);
        }
    }

    public FocusView(Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Paint paint = new Paint();
        this.f19034c = paint;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f19035d = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.f19036e = valueAnimator2;
        this.f19037f = true;
        this.f19038g = new RunnableC6187a();
        this.f19032a = TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics());
        this.f19033b = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f19032a);
        valueAnimator.setFloatValues(1.3f, 1.0f);
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new C6188b());
        valueAnimator.addListener(new C6189c());
        valueAnimator2.addUpdateListener(new C6190d());
        valueAnimator2.addListener(new C6191e());
    }
}
