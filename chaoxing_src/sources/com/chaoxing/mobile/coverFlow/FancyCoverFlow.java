package com.chaoxing.mobile.coverFlow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Transformation;
import android.widget.Gallery;
import android.widget.SpinnerAdapter;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FancyCoverFlow extends Gallery {

    /* renamed from: k */
    public static final int f41344k = Integer.MAX_VALUE;

    /* renamed from: l */
    public static final float f41345l = 0.0f;

    /* renamed from: m */
    public static final float f41346m = 0.5f;

    /* renamed from: n */
    public static final float f41347n = 1.0f;

    /* renamed from: a */
    public float f41348a;

    /* renamed from: b */
    public int f41349b;

    /* renamed from: c */
    public boolean f41350c;

    /* renamed from: d */
    public float f41351d;

    /* renamed from: e */
    public Camera f41352e;

    /* renamed from: f */
    public int f41353f;

    /* renamed from: g */
    public float f41354g;

    /* renamed from: h */
    public float f41355h;

    /* renamed from: i */
    public int f41356i;

    /* renamed from: j */
    public float f41357j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.coverFlow.FancyCoverFlow$a */
    public static class C12023a extends Gallery.LayoutParams {
        public C12023a(Context c11, AttributeSet attrs) {
            super(c11, attrs);
        }

        public C12023a(int w11, int h11) {
            super(w11, h11);
        }

        public C12023a(ViewGroup.LayoutParams source) {
            super(source);
        }
    }

    public FancyCoverFlow(Context context) {
        super(context);
        this.f41348a = 0.4f;
        this.f41349b = 20;
        this.f41350c = false;
        this.f41353f = 75;
        this.f41355h = 0.5f;
        m46345b(context);
    }

    public void setReflectionRatio(float reflectionRatio) {
        if (reflectionRatio <= 0.0f || reflectionRatio > 0.5f) {
            throw new IllegalArgumentException("reflectionRatio may only be in the interval (0, 0.5]");
        }
        this.f41348a = reflectionRatio;
        if (getAdapter() != null) {
            ((AbstractC12026a) getAdapter()).notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public final void m46345b(Context context) {
        this.f41352e = new Camera();
        setSpacing(context.getResources().getDimensionPixelSize(C8207R.dimen.cover_flow_space));
    }

    /* renamed from: c */
    public boolean m46346c() {
        return this.f41350c;
    }

    public int getActionDistance() {
        return this.f41356i;
    }

    @Override // android.widget.Gallery, android.view.ViewGroup
    public boolean getChildStaticTransformation(View child, Transformation t11) {
        C12027b c12027b = (C12027b) child;
        c12027b.invalidate();
        int width = getWidth() / 2;
        int width2 = c12027b.getWidth();
        int height = c12027b.getHeight();
        int left = c12027b.getLeft() + (width2 / 2);
        int i11 = this.f41356i;
        if (i11 == Integer.MAX_VALUE) {
            i11 = (int) ((r0 + width2) / 2.0f);
        }
        float fMin = Math.min(1.0f, Math.max(-1.0f, (1.0f / i11) * (left - width)));
        t11.clear();
        t11.setTransformationType(3);
        float f11 = this.f41351d;
        if (f11 != 1.0f) {
            t11.setAlpha(((f11 - 1.0f) * Math.abs(fMin)) + 1.0f);
        }
        float f12 = this.f41357j;
        if (f12 != 1.0f) {
            c12027b.m46361g(((f12 - 1.0f) * Math.abs(fMin)) + 1.0f);
        }
        Matrix matrix = t11.getMatrix();
        if (this.f41353f != 0) {
            this.f41352e.save();
            this.f41352e.rotateY((int) ((-fMin) * r10));
            this.f41352e.getMatrix(matrix);
            this.f41352e.restore();
        }
        float f13 = this.f41354g;
        if (f13 == 1.0f) {
            return true;
        }
        float fAbs = ((f13 - 1.0f) * Math.abs(fMin)) + 1.0f;
        float f14 = width2 / 2.0f;
        float f15 = height * this.f41355h;
        matrix.preTranslate(-f14, -f15);
        matrix.postScale(fAbs, fAbs);
        matrix.postTranslate(f14, f15);
        return true;
    }

    public int getMaxRotation() {
        return this.f41353f;
    }

    public int getReflectionGap() {
        return this.f41349b;
    }

    public float getReflectionRatio() {
        return this.f41348a;
    }

    public float getScaleDownGravity() {
        return this.f41355h;
    }

    public float getUnselectedAlpha() {
        return this.f41351d;
    }

    public float getUnselectedSaturation() {
        return this.f41357j;
    }

    public float getUnselectedScale() {
        return this.f41354g;
    }

    public void setActionDistance(int actionDistance) {
        this.f41356i = actionDistance;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter adapter) {
        if (adapter instanceof AbstractC12026a) {
            super.setAdapter(adapter);
            return;
        }
        throw new ClassCastException(FancyCoverFlow.class.getSimpleName() + " only works in conjunction with a " + AbstractC12026a.class.getSimpleName());
    }

    public void setMaxRotation(int maxRotation) {
        this.f41353f = maxRotation;
    }

    public void setReflectionEnabled(boolean reflectionEnabled) {
        this.f41350c = reflectionEnabled;
        if (getAdapter() != null) {
            ((AbstractC12026a) getAdapter()).notifyDataSetChanged();
        }
    }

    public void setReflectionGap(int reflectionGap) {
        this.f41349b = reflectionGap;
        if (getAdapter() != null) {
            ((AbstractC12026a) getAdapter()).notifyDataSetChanged();
        }
    }

    public void setScaleDownGravity(float scaleDownGravity) {
        this.f41355h = scaleDownGravity;
    }

    public void setUnselectedSaturation(float unselectedSaturation) {
        this.f41357j = unselectedSaturation;
    }

    public void setUnselectedScale(float unselectedScale) {
        this.f41354g = unselectedScale;
    }

    /* renamed from: a */
    public final void m46344a(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C8207R.styleable.FancyCoverFlow);
        this.f41356i = typedArrayObtainStyledAttributes.getInteger(C8207R.styleable.FancyCoverFlow_actionDistance, Integer.MAX_VALUE);
        this.f41355h = typedArrayObtainStyledAttributes.getFloat(C8207R.styleable.FancyCoverFlow_scaleDownGravity, 1.0f);
        this.f41353f = typedArrayObtainStyledAttributes.getInteger(C8207R.styleable.FancyCoverFlow_maxRotation, 45);
        this.f41351d = typedArrayObtainStyledAttributes.getFloat(C8207R.styleable.FancyCoverFlow_unselectedAlpha, 0.3f);
        this.f41357j = typedArrayObtainStyledAttributes.getFloat(C8207R.styleable.FancyCoverFlow_unselectedSaturation, 0.0f);
        this.f41354g = typedArrayObtainStyledAttributes.getFloat(C8207R.styleable.FancyCoverFlow_unselectedScale, 0.75f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public final boolean m46347d(MotionEvent e12, MotionEvent e22) {
        if (e22.getX() > e12.getX()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        int i11;
        if (m46347d(e12, e22)) {
            i11 = 21;
        } else {
            i11 = 22;
        }
        onKeyDown(i11, null);
        return true;
    }

    @Override // android.widget.Gallery
    public void setUnselectedAlpha(float unselectedAlpha) {
        super.setUnselectedAlpha(unselectedAlpha);
        this.f41351d = unselectedAlpha;
    }

    public FancyCoverFlow(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f41348a = 0.4f;
        this.f41349b = 20;
        this.f41350c = false;
        this.f41353f = 75;
        this.f41355h = 0.5f;
        m46345b(context);
        m46344a(attrs);
    }

    public FancyCoverFlow(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f41348a = 0.4f;
        this.f41349b = 20;
        this.f41350c = false;
        this.f41353f = 75;
        this.f41355h = 0.5f;
        m46345b(context);
        m46344a(attrs);
    }
}
