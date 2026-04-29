package com.chaoxing.android.cxcamera;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ShutterView extends View {

    /* renamed from: a */
    public float f19050a;

    /* renamed from: b */
    public float f19051b;

    /* renamed from: c */
    public final Paint f19052c;

    /* renamed from: d */
    public final Paint f19053d;

    /* renamed from: e */
    public float f19054e;

    /* renamed from: f */
    public float f19055f;

    /* renamed from: g */
    public float f19056g;

    /* renamed from: h */
    public float f19057h;

    /* renamed from: i */
    public ValueAnimator f19058i;

    /* renamed from: j */
    public long f19059j;

    /* renamed from: k */
    public VideoTakeMode f19060k;

    /* renamed from: l */
    public InterfaceC6222u f19061l;

    /* renamed from: m */
    public boolean f19062m;

    /* renamed from: n */
    public boolean f19063n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.ShutterView$a */
    public class C6195a implements ValueAnimator.AnimatorUpdateListener {
        public C6195a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            ShutterView.this.f19054e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ShutterView.this.invalidate();
        }
    }

    public ShutterView(@NonNull Context context) {
        this(context, null);
    }

    public ShutterView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public final float m22367c() {
        return (this.f19050a + this.f19051b) * 2.0f;
    }

    /* renamed from: e */
    public boolean m22369e() {
        return this.f19063n;
    }

    public InterfaceC6222u getOnTakeVideoPressUpListener() {
        return this.f19061l;
    }

    public VideoTakeMode getVideoTakeMode() {
        return this.f19060k;
    }

    public void setOnTakeVideoPressUpListener(InterfaceC6222u interfaceC6222u) {
        this.f19061l = interfaceC6222u;
    }

    public void setTakingVideo(boolean z11) {
        if (z11 != this.f19063n) {
            this.f19063n = z11;
            if (!z11) {
                this.f19058i.cancel();
                this.f19062m = false;
                this.f19058i.setFloatValues(this.f19054e, 1.0f);
                this.f19058i.setDuration(Math.min((long) ((Math.abs(1.0f - this.f19054e) * this.f19059j) / (1.0f - this.f19055f)), 300L));
                this.f19058i.setInterpolator(new DecelerateInterpolator());
                this.f19058i.start();
                return;
            }
            if (this.f19060k != VideoTakeMode.PRESS) {
                this.f19058i.cancel();
                this.f19062m = false;
                int width = getWidth();
                int height = getHeight();
                float fM22366b = (m22366b(width, height) + this.f19051b) / m22368d(width, height);
                float f11 = this.f19054e;
                float f12 = this.f19057h;
                if (f11 == f12) {
                    f11 += 0.01f;
                }
                this.f19058i.setFloatValues(f11, fM22366b, f12);
                this.f19058i.setDuration(Math.min((long) ((((fM22366b - f11) + (fM22366b - this.f19057h)) * this.f19059j) / (1.0f - this.f19055f)), 600L));
                this.f19058i.setInterpolator(new AccelerateDecelerateInterpolator());
                this.f19058i.start();
                return;
            }
            this.f19058i.cancel();
            this.f19062m = false;
            int width2 = getWidth();
            int height2 = getHeight();
            float fM22366b2 = (m22366b(width2, height2) + this.f19051b) / m22368d(width2, height2);
            float f13 = this.f19054e;
            float f14 = this.f19056g;
            if (f13 == f14) {
                f13 += 0.01f;
            }
            ValueAnimator valueAnimator = this.f19058i;
            float f15 = this.f19055f;
            valueAnimator.setFloatValues(f13, fM22366b2, f15, f14, f15);
            this.f19058i.setDuration(600L);
            this.f19058i.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f19058i.start();
        }
    }

    public void setVideoTakeMode(@NonNull VideoTakeMode videoTakeMode) {
        this.f19060k = videoTakeMode;
    }

    public ShutterView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: b */
    public final float m22366b(int i11, int i12) {
        return (Math.min(i11, i12) / 2.0f) - this.f19050a;
    }

    /* renamed from: d */
    public final float m22368d(int i11, int i12) {
        return ((Math.min(i11, i12) / 2.0f) - this.f19050a) - this.f19051b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float f11 = width;
        if (f11 > m22367c()) {
            float f12 = height;
            if (f12 > m22367c()) {
                float f13 = f11 / 2.0f;
                float f14 = f12 / 2.0f;
                canvas.drawCircle(f13, f14, m22366b(width, height), this.f19052c);
                if (this.f19063n) {
                    this.f19053d.setColor(SupportMenu.CATEGORY_MASK);
                    if (this.f19060k == VideoTakeMode.PRESS) {
                        canvas.drawCircle(f13, f14, m22368d(width, height) * this.f19054e, this.f19053d);
                        return;
                    } else {
                        if (this.f19054e <= this.f19057h) {
                            float fM22368d = m22368d(width, height) * this.f19054e;
                            float f15 = fM22368d / 4.0f;
                            canvas.drawRoundRect(f13 - fM22368d, f14 - fM22368d, f13 + fM22368d, f14 + fM22368d, f15, f15, this.f19053d);
                            return;
                        }
                        canvas.drawCircle(f13, f14, m22368d(width, height) * this.f19054e, this.f19053d);
                        return;
                    }
                }
                this.f19053d.setColor(-1);
                canvas.drawCircle(f13, f14, m22368d(width, height) * this.f19054e, this.f19053d);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC6222u interfaceC6222u;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (this.f19062m) {
                    this.f19062m = false;
                    this.f19058i.cancel();
                    float f11 = this.f19054e;
                    float f12 = 1.0f - f11;
                    if (f12 > 0.0f) {
                        this.f19058i.setFloatValues(f11, 1.0f);
                        this.f19058i.setDuration((long) ((f12 * this.f19059j) / (1.0f - this.f19055f)));
                        this.f19058i.setInterpolator(new AccelerateInterpolator());
                        this.f19058i.start();
                    }
                }
                if (m22369e() && this.f19060k == VideoTakeMode.PRESS && (interfaceC6222u = this.f19061l) != null) {
                    interfaceC6222u.mo22304a();
                }
            }
        } else if (!this.f19063n) {
            this.f19058i.cancel();
            float f13 = this.f19054e;
            float f14 = this.f19055f;
            float f15 = f13 - f14;
            if (f15 > 0.0f) {
                this.f19062m = true;
                this.f19058i.setFloatValues(f13, f14);
                this.f19058i.setDuration((long) ((f15 * this.f19059j) / (1.0f - this.f19055f)));
                this.f19058i.setInterpolator(new AccelerateInterpolator());
                this.f19058i.start();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public ShutterView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f19054e = 1.0f;
        this.f19055f = 0.85f;
        this.f19056g = 0.95f;
        this.f19057h = 0.4f;
        this.f19059j = 200L;
        this.f19060k = VideoTakeMode.PRESS;
        this.f19050a = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        this.f19051b = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        Paint paint = new Paint();
        this.f19052c = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f19050a);
        Paint paint2 = new Paint();
        this.f19053d = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setStrokeWidth(0.0f);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f19058i = valueAnimator;
        valueAnimator.addUpdateListener(new C6195a());
    }
}
