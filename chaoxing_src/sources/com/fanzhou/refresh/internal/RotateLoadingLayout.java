package com.fanzhou.refresh.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RotateLoadingLayout extends LoadingLayout {

    /* renamed from: s */
    public static final int f98997s = 1200;

    /* renamed from: n */
    public final Animation f98998n;

    /* renamed from: o */
    public final Matrix f98999o;

    /* renamed from: p */
    public float f99000p;

    /* renamed from: q */
    public float f99001q;

    /* renamed from: r */
    public final boolean f99002r;

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: b */
    public void mo105701b(Drawable imageDrawable) {
        if (imageDrawable != null) {
            this.f99000p = imageDrawable.getIntrinsicWidth() / 2.0f;
            this.f99001q = imageDrawable.getIntrinsicHeight() / 2.0f;
        }
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: d */
    public void mo105702d(float scaleOfLayout) {
        this.f98999o.setRotate(this.f99002r ? scaleOfLayout * 90.0f : Math.max(0.0f, Math.min(180.0f, (scaleOfLayout * 360.0f) - 180.0f)), this.f99000p, this.f99001q);
        this.f98985b.setImageMatrix(this.f98999o);
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    public int getDefaultDrawableResId() {
        return C25727R.drawable.default_ptr_rotate;
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: h */
    public void mo105704h() {
        this.f98985b.startAnimation(this.f98998n);
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: l */
    public void mo105706l() {
        this.f98985b.clearAnimation();
        m105719n();
    }

    /* renamed from: n */
    public final void m105719n() {
        Matrix matrix = this.f98999o;
        if (matrix != null) {
            matrix.reset();
            this.f98985b.setImageMatrix(this.f98999o);
        }
    }

    public RotateLoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation scrollDirection, TypedArray attrs) {
        super(context, mode, scrollDirection, attrs);
        this.f99002r = attrs.getBoolean(C25727R.styleable.PullToRefresh_ptrRotateDrawableWhilePulling, true);
        this.f98985b.setScaleType(ImageView.ScaleType.MATRIX);
        Matrix matrix = new Matrix();
        this.f98999o = matrix;
        this.f98985b.setImageMatrix(matrix);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 720.0f, 1, 0.5f, 1, 0.5f);
        this.f98998n = rotateAnimation;
        rotateAnimation.setInterpolator(LoadingLayout.f98983m);
        rotateAnimation.setDuration(1200L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: f */
    public void mo105703f() {
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: j */
    public void mo105705j() {
    }
}
