package com.fanzhou.refresh.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FlipLoadingLayout extends LoadingLayout {

    /* renamed from: p */
    public static final int f98971p = 150;

    /* renamed from: n */
    public final Animation f98972n;

    /* renamed from: o */
    public final Animation f98973o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.internal.FlipLoadingLayout$a */
    public static /* synthetic */ class C25877a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98974a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f98974a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98974a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private float getDrawableRotationAngle() {
        int i11 = C25877a.f98974a[this.f98990g.ordinal()];
        return i11 != 1 ? (i11 == 2 && this.f98991h == PullToRefreshBase.Orientation.HORIZONTAL) ? 270.0f : 0.0f : this.f98991h == PullToRefreshBase.Orientation.HORIZONTAL ? 90.0f : 180.0f;
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: b */
    public void mo105701b(Drawable imageDrawable) {
        if (imageDrawable != null) {
            int intrinsicHeight = imageDrawable.getIntrinsicHeight();
            int intrinsicWidth = imageDrawable.getIntrinsicWidth();
            ViewGroup.LayoutParams layoutParams = this.f98985b.getLayoutParams();
            int iMax = Math.max(intrinsicHeight, intrinsicWidth);
            layoutParams.height = iMax;
            layoutParams.width = iMax;
            this.f98985b.requestLayout();
            this.f98985b.setScaleType(ImageView.ScaleType.MATRIX);
            Matrix matrix = new Matrix();
            matrix.postTranslate((layoutParams.width - intrinsicWidth) / 2.0f, (layoutParams.height - intrinsicHeight) / 2.0f);
            matrix.postRotate(getDrawableRotationAngle(), layoutParams.width / 2.0f, layoutParams.height / 2.0f);
            this.f98985b.setImageMatrix(matrix);
        }
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: f */
    public void mo105703f() {
        if (this.f98972n == this.f98985b.getAnimation()) {
            this.f98985b.startAnimation(this.f98973o);
        }
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    public int getDefaultDrawableResId() {
        return C25727R.drawable.icon_refresh;
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: h */
    public void mo105704h() {
        this.f98985b.clearAnimation();
        this.f98985b.setVisibility(4);
        this.f98986c.setVisibility(0);
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: j */
    public void mo105705j() {
        this.f98985b.startAnimation(this.f98972n);
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: l */
    public void mo105706l() {
        this.f98985b.clearAnimation();
        this.f98986c.setVisibility(8);
        this.f98985b.setVisibility(0);
    }

    public FlipLoadingLayout(Context context, final PullToRefreshBase.Mode mode, final PullToRefreshBase.Orientation scrollDirection, TypedArray attrs) {
        int i11;
        super(context, mode, scrollDirection, attrs);
        if (mode == PullToRefreshBase.Mode.PULL_FROM_START) {
            i11 = -180;
        } else {
            i11 = 180;
        }
        float f11 = i11;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, f11, 1, 0.5f, 1, 0.5f);
        this.f98972n = rotateAnimation;
        Interpolator interpolator = LoadingLayout.f98983m;
        rotateAnimation.setInterpolator(interpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(f11, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f98973o = rotateAnimation2;
        rotateAnimation2.setInterpolator(interpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
    }

    @Override // com.fanzhou.refresh.internal.LoadingLayout
    /* renamed from: d */
    public void mo105702d(float scaleOfLayout) {
    }
}
