package com.chaoxing.mobile.office.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WorkShiftSwitchView extends View {

    /* renamed from: k */
    public static final int f74388k = 30;

    /* renamed from: l */
    public static final int f74389l = 5;

    /* renamed from: m */
    public static final float f74390m = 10.0f;

    /* renamed from: n */
    public static final int f74391n = Color.parseColor("#202020");

    /* renamed from: o */
    public static final int f74392o = Color.parseColor("#898989");

    /* renamed from: p */
    public static final int f74393p = 12;

    /* renamed from: a */
    public String[] f74394a;

    /* renamed from: b */
    public float f74395b;

    /* renamed from: c */
    public float f74396c;

    /* renamed from: d */
    public float f74397d;

    /* renamed from: e */
    public RectF f74398e;

    /* renamed from: f */
    public int f74399f;

    /* renamed from: g */
    public float f74400g;

    /* renamed from: h */
    public boolean f74401h;

    /* renamed from: i */
    public ValueAnimator f74402i;

    /* renamed from: j */
    public InterfaceC20181b f74403j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.WorkShiftSwitchView$a */
    public class C20180a extends AnimatorListenerAdapter {
        public C20180a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation, boolean isReverse) {
            super.onAnimationEnd(animation, isReverse);
            if (WorkShiftSwitchView.this.f74403j != null) {
                WorkShiftSwitchView.this.f74403j.m80018a(WorkShiftSwitchView.this.f74399f + 1);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation, boolean isReverse) {
            super.onAnimationStart(animation, isReverse);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.WorkShiftSwitchView$b */
    public interface InterfaceC20181b {
        /* renamed from: a */
        void m80018a(int workShiftIndex);
    }

    public WorkShiftSwitchView(Context context) {
        super(context);
        this.f74394a = new String[]{"班次1", "班次2"};
        m80015i();
    }

    /* renamed from: d */
    public final Paint m80010d() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(this.f74397d * 0.5f);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    /* renamed from: f */
    public final void m80012f(Canvas canvas) {
        float f11 = this.f74397d * 5.0f;
        Paint paintM80010d = m80010d();
        paintM80010d.setColor(-1);
        float length = (this.f74395b - (f11 * 2.0f)) / this.f74394a.length;
        float f12 = this.f74397d;
        float f13 = 30.0f * f12;
        float f14 = f12 * 10.0f;
        float f15 = this.f74401h ? this.f74400g : f11;
        RectF rectF = this.f74398e;
        if (rectF == null) {
            this.f74398e = new RectF(f15, f11, f15 + length, f13 + f11);
        } else {
            rectF.set(f15, f11, f15 + length, f13 + f11);
        }
        canvas.drawRoundRect(this.f74398e, f14, f14, paintM80010d);
        paintM80010d.reset();
        int i11 = 0;
        while (true) {
            String[] strArr = this.f74394a;
            if (i11 >= strArr.length) {
                return;
            }
            Object[] objArrM80014h = m80014h(strArr[i11], this.f74399f == i11 ? f74391n : f74392o);
            Rect rect = (Rect) objArrM80014h[0];
            canvas.drawText(this.f74394a[i11], (i11 * length) + ((length - rect.width()) / 2.0f) + f11, ((getHeight() - rect.height()) / 2.0f) + rect.height(), (Paint) objArrM80014h[1]);
            i11++;
        }
    }

    /* renamed from: g */
    public final Object[] m80013g(float clickX, float clickY) {
        float f11 = this.f74397d;
        float f12 = 5.0f * f11;
        float length = (this.f74395b - (2.0f * f12)) / this.f74394a.length;
        float f13 = f11 * 30.0f;
        for (int i11 = 0; i11 < this.f74394a.length; i11++) {
            float f14 = (i11 * length) + f12;
            RectF rectF = new RectF(f14, f12, f14 + length, f13 + f12);
            if (rectF.contains(clickX, clickY)) {
                return new Object[]{rectF, Integer.valueOf(i11)};
            }
        }
        return null;
    }

    public int getWorkShiftIndex() {
        return this.f74399f;
    }

    /* renamed from: j */
    public void m80016j() {
        ValueAnimator valueAnimator = this.f74402i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f74402i = null;
        }
        this.f74399f = 1;
        this.f74401h = false;
    }

    /* renamed from: k */
    public final void m80017k(RectF clickRectF) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f74398e.left, clickRectF.left);
        this.f74402i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f74402i.setInterpolator(new DecelerateInterpolator());
        this.f74402i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.mobile.office.widget.c1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WorkShiftSwitchView.m80007a(this.f74433a, valueAnimator);
            }
        });
        this.f74402i.addListener(new C20180a());
        this.f74402i.start();
    }

    public void setOnWorkShiftSwitchChangeListener(InterfaceC20181b onWorkShiftSwitchChangeListener) {
        this.f74403j = onWorkShiftSwitchChangeListener;
    }

    public void setText(int scheduleSize) {
        this.f74394a = new String[scheduleSize];
        int i11 = 0;
        while (i11 < scheduleSize) {
            String[] strArr = this.f74394a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("班次");
            int i12 = i11 + 1;
            sb2.append(i12);
            strArr[i11] = sb2.toString();
            i11 = i12;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m80007a(WorkShiftSwitchView workShiftSwitchView, ValueAnimator valueAnimator) {
        workShiftSwitchView.getClass();
        workShiftSwitchView.f74400g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        workShiftSwitchView.postInvalidate();
    }

    /* renamed from: e */
    public final void m80011e(Canvas canvas) {
        Paint paintM80010d = m80010d();
        paintM80010d.setColor(Color.parseColor("#F5F5F5"));
        RectF rectF = new RectF(0.0f, 0.0f, this.f74395b, this.f74396c);
        float f11 = this.f74397d * 10.0f;
        canvas.drawRoundRect(rectF, f11, f11, paintM80010d);
    }

    /* renamed from: h */
    public final Object[] m80014h(String text, int color) {
        Paint paintM80010d = m80010d();
        paintM80010d.setColor(color);
        paintM80010d.setTextSize(this.f74397d * 12.0f);
        Rect rect = new Rect();
        paintM80010d.getTextBounds(text, 0, text.length(), rect);
        return new Object[]{rect, paintM80010d};
    }

    /* renamed from: i */
    public final void m80015i() {
        this.f74397d = getResources().getDisplayMetrics().density;
        this.f74395b = r0.widthPixels;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m80016j();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m80011e(canvas);
        m80012f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f74396c = h11;
        this.f74395b = w11;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Object[] objArrM80013g;
        int action = event.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && (objArrM80013g = m80013g(event.getRawX(), event.getY())) != null) {
                RectF rectF = (RectF) objArrM80013g[0];
                this.f74399f = ((Integer) objArrM80013g[1]).intValue();
                if (rectF != null) {
                    m80017k(rectF);
                }
            }
        } else {
            this.f74401h = true;
        }
        return true;
    }

    public WorkShiftSwitchView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f74394a = new String[]{"班次1", "班次2"};
        m80015i();
    }

    public WorkShiftSwitchView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f74394a = new String[]{"班次1", "班次2"};
        m80015i();
    }
}
