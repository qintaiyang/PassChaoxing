package com.fanzhou.refresh.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.chaoxing.android.res.C6447R;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class IndicatorLayout extends FrameLayout implements Animation.AnimationListener {

    /* renamed from: f */
    public static final int f98975f = 150;

    /* renamed from: a */
    public Animation f98976a;

    /* renamed from: b */
    public Animation f98977b;

    /* renamed from: c */
    public ImageView f98978c;

    /* renamed from: d */
    public final Animation f98979d;

    /* renamed from: e */
    public final Animation f98980e;

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        setVisibility(0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.internal.IndicatorLayout$a */
    public static /* synthetic */ class C25878a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98981a;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f98981a = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98981a[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public void m105707a() {
        startAnimation(this.f98977b);
    }

    /* renamed from: c */
    public void m105709c() {
        this.f98978c.startAnimation(this.f98980e);
    }

    /* renamed from: d */
    public void m105710d() {
        this.f98978c.startAnimation(this.f98979d);
    }

    /* renamed from: e */
    public void m105711e() {
        this.f98978c.clearAnimation();
        startAnimation(this.f98976a);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation == this.f98977b) {
            this.f98978c.clearAnimation();
            setVisibility(8);
        } else if (animation == this.f98976a) {
            setVisibility(0);
        }
        clearAnimation();
    }

    public IndicatorLayout(Context context, PullToRefreshBase.Mode mode) throws Resources.NotFoundException {
        int i11;
        int i12;
        super(context);
        this.f98978c = new ImageView(context);
        this.f98978c.setImageDrawable(getResources().getDrawable(C25727R.drawable.icon_refresh));
        int dimensionPixelSize = getResources().getDimensionPixelSize(C25727R.dimen.indicator_internal_padding);
        this.f98978c.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        addView(this.f98978c);
        if (C25878a.f98981a[mode.ordinal()] != 1) {
            i11 = C6447R.anim.cx_slide_in_top;
            i12 = C6447R.anim.cx_slide_out_top;
            setBackgroundResource(C25727R.drawable.indicator_bg_top);
        } else {
            i11 = C25727R.anim.slide_in_bottom;
            int i13 = C25727R.anim.slide_out_bottom;
            setBackgroundResource(C25727R.drawable.indicator_bg_bottom);
            this.f98978c.setScaleType(ImageView.ScaleType.MATRIX);
            Matrix matrix = new Matrix();
            matrix.setRotate(180.0f, r0.getIntrinsicWidth() / 2.0f, r0.getIntrinsicHeight() / 2.0f);
            this.f98978c.setImageMatrix(matrix);
            i12 = i13;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i11);
        this.f98976a = animationLoadAnimation;
        animationLoadAnimation.setAnimationListener(this);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i12);
        this.f98977b = animationLoadAnimation2;
        animationLoadAnimation2.setAnimationListener(this);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f98979d = rotateAnimation;
        rotateAnimation.setInterpolator(linearInterpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f98980e = rotateAnimation2;
        rotateAnimation2.setInterpolator(linearInterpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
    }

    /* renamed from: b */
    public final boolean m105708b() {
        Animation animation = getAnimation();
        if (animation != null) {
            if (this.f98976a != animation) {
                return false;
            }
            return true;
        }
        if (getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }
}
