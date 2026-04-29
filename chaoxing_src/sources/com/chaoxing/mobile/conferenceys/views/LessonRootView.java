package com.chaoxing.mobile.conferenceys.views;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonRootView extends FrameLayout {

    /* renamed from: e */
    public static final float f39037e = 3.0f;

    /* renamed from: f */
    public static final float f39038f = 1.0f;

    /* renamed from: a */
    public boolean f39039a;

    /* renamed from: b */
    public SurfaceView f39040b;

    /* renamed from: c */
    public Point f39041c;

    /* renamed from: d */
    public float f39042d;

    public LessonRootView(@NonNull Context context) {
        super(context);
        this.f39039a = false;
        this.f39041c = new Point();
    }

    /* renamed from: c */
    public final float m43932c(MotionEvent event) {
        try {
            float x11 = event.getX(0) - event.getX(1);
            float y11 = event.getY(0) - event.getY(1);
            return (float) Math.sqrt((x11 * x11) + (y11 * y11));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* renamed from: a */
    public void m43930a(SurfaceView surfaceView, ViewGroup.LayoutParams params) {
        this.f39040b = surfaceView;
        super.addView(surfaceView, params);
    }

    /* renamed from: b */
    public final Point m43931b(MotionEvent event) {
        Point point = new Point();
        if (!this.f39039a || event.getPointerCount() <= 1) {
            point.set((int) event.getX(), (int) event.getY());
        } else {
            point.set((int) ((event.getX(0) + event.getX(1)) / 2.0f), (int) ((event.getY(0) + event.getY(1)) / 2.0f));
        }
        point.offset(-this.f39040b.getLeft(), -this.f39040b.getTop());
        return point;
    }

    /* renamed from: d */
    public final void m43933d(float transX, float transY) {
        float width;
        float f11;
        float f12;
        float height;
        float f13;
        float f14;
        float width2 = this.f39040b.getWidth() * this.f39040b.getScaleX();
        float height2 = this.f39040b.getHeight() * this.f39040b.getScaleY();
        PointF pointF = new PointF(getWidth() / 2, getHeight() / 2);
        RectF rectF = new RectF();
        float f15 = width2 / 2.0f;
        float f16 = (pointF.x + transX) - f15;
        rectF.left = f16;
        float f17 = height2 / 2.0f;
        float f18 = (pointF.y + transY) - f17;
        rectF.top = f18;
        rectF.right = f16 + width2;
        rectF.bottom = f18 + height2;
        if (width2 <= getWidth()) {
            if (rectF.left < 0.0f) {
                f12 = pointF.x;
                transX = f15 - f12;
            } else if (rectF.right > getWidth()) {
                width = getWidth() - f15;
                f11 = pointF.x;
                transX = width - f11;
            }
        } else if (rectF.left > 0.0f) {
            f12 = pointF.x;
            transX = f15 - f12;
        } else if (rectF.right < getWidth()) {
            width = getWidth() - f15;
            f11 = pointF.x;
            transX = width - f11;
        }
        if (height2 <= getHeight()) {
            if (rectF.top < 0.0f) {
                f14 = pointF.y;
                transY = f17 - f14;
            } else if (rectF.bottom > getHeight()) {
                height = getHeight() - f17;
                f13 = pointF.y;
                transY = height - f13;
            }
        } else if (rectF.top > 0.0f) {
            f14 = pointF.y;
            transY = f17 - f14;
        } else if (rectF.bottom < getHeight()) {
            height = getHeight() - f17;
            f13 = pointF.y;
            transY = height - f13;
        }
        this.f39040b.setTranslationX(transX);
        this.f39040b.setTranslationY(transY);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f39040b == null) {
            return false;
        }
        int action = event.getAction() & 255;
        if (action == 0) {
            Point pointM43931b = m43931b(event);
            this.f39041c.set(pointM43931b.x, pointM43931b.y);
        } else if (action == 2) {
            Point pointM43931b2 = m43931b(event);
            Point point = this.f39041c;
            if (point.x == Integer.MIN_VALUE) {
                point.set(pointM43931b2.x, pointM43931b2.y);
                return true;
            }
            float translationX = this.f39040b.getTranslationX();
            float translationY = this.f39040b.getTranslationY();
            if (this.f39039a) {
                float fM43932c = m43932c(event);
                float scaleX = this.f39040b.getScaleX();
                float f11 = (fM43932c / this.f39042d) * scaleX;
                if (f11 > 3.0f) {
                    f11 = 3.0f;
                } else if (f11 < 1.0f) {
                    f11 = 1.0f;
                }
                this.f39040b.setScaleX(f11);
                this.f39040b.setScaleY(f11);
                Point point2 = this.f39041c;
                int i11 = point2.x;
                float f12 = f11 / scaleX;
                translationX = i11 - ((i11 - translationX) * f12);
                int i12 = point2.y;
                translationY = i12 - ((i12 - translationY) * f12);
                this.f39042d = fM43932c;
            }
            int i13 = pointM43931b2.x;
            Point point3 = this.f39041c;
            m43933d(translationX + (i13 - point3.x), translationY + (pointM43931b2.y - point3.y));
            this.f39041c.set(pointM43931b2.x, pointM43931b2.y);
        } else if (action == 5) {
            this.f39039a = true;
            this.f39042d = m43932c(event);
            Point pointM43931b3 = m43931b(event);
            this.f39041c.set(pointM43931b3.x, pointM43931b3.y);
        } else if (action == 6) {
            this.f39039a = false;
            this.f39042d = 0.0f;
            this.f39041c.set(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        return true;
    }

    public LessonRootView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f39039a = false;
        this.f39041c = new Point();
    }
}
