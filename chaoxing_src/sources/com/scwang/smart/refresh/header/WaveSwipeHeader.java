package com.scwang.smart.refresh.header;

import a20.C0057a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.header.waveswipe.WaveView;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WaveSwipeHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: i */
    public static final float f114281i = 0.8f;

    /* renamed from: d */
    public WaveView f114282d;

    /* renamed from: e */
    public RefreshState f114283e;

    /* renamed from: f */
    public C0057a f114284f;

    /* renamed from: g */
    public ProgressAnimationImageView f114285g;

    /* renamed from: h */
    public float f114286h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ProgressAnimationImageView extends AppCompatImageView {

        /* renamed from: a */
        public Animation.AnimationListener f114287a;

        public ProgressAnimationImageView(Context context) {
            super(context);
            WaveSwipeHeader.this.f114284f = new C0057a(WaveSwipeHeader.this);
            if (WaveSwipeHeader.m121783b()) {
                WaveSwipeHeader.this.f114284f.m169m(0);
            }
            super.setImageDrawable(WaveSwipeHeader.this.f114284f);
        }

        public void setAnimationListener(Animation.AnimationListener animationListener) {
            this.f114287a = animationListener;
        }

        @Override // android.view.View
        public void onAnimationEnd() {
            super.onAnimationEnd();
            Animation.AnimationListener animationListener = this.f114287a;
            if (animationListener != null) {
                animationListener.onAnimationEnd(getAnimation());
            }
        }

        @Override // android.view.View
        public void onAnimationStart() {
            super.onAnimationStart();
            Animation.AnimationListener animationListener = this.f114287a;
            if (animationListener != null) {
                animationListener.onAnimationStart(getAnimation());
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SECOND' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class VERTICAL_DRAG_THRESHOLD {
        private static final /* synthetic */ VERTICAL_DRAG_THRESHOLD[] $VALUES;
        public static final VERTICAL_DRAG_THRESHOLD FIRST;
        public static final VERTICAL_DRAG_THRESHOLD SECOND;
        public static final VERTICAL_DRAG_THRESHOLD THIRD;
        final float val;

        static {
            VERTICAL_DRAG_THRESHOLD vertical_drag_threshold = new VERTICAL_DRAG_THRESHOLD("FIRST", 0, 0.1f);
            FIRST = vertical_drag_threshold;
            VERTICAL_DRAG_THRESHOLD vertical_drag_threshold2 = new VERTICAL_DRAG_THRESHOLD("SECOND", 1, vertical_drag_threshold.val + 0.16f);
            SECOND = vertical_drag_threshold2;
            VERTICAL_DRAG_THRESHOLD vertical_drag_threshold3 = new VERTICAL_DRAG_THRESHOLD("THIRD", 2, vertical_drag_threshold.val + 0.5f);
            THIRD = vertical_drag_threshold3;
            $VALUES = new VERTICAL_DRAG_THRESHOLD[]{vertical_drag_threshold, vertical_drag_threshold2, vertical_drag_threshold3};
        }

        public static VERTICAL_DRAG_THRESHOLD valueOf(String str) {
            return (VERTICAL_DRAG_THRESHOLD) Enum.valueOf(VERTICAL_DRAG_THRESHOLD.class, str);
        }

        public static VERTICAL_DRAG_THRESHOLD[] values() {
            return (VERTICAL_DRAG_THRESHOLD[]) $VALUES.clone();
        }

        private VERTICAL_DRAG_THRESHOLD(String str, int i11, float f11) {
            this.val = f11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.WaveSwipeHeader$a */
    public class C30108a implements ValueAnimator.AnimatorUpdateListener {
        public C30108a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveSwipeHeader waveSwipeHeader = WaveSwipeHeader.this;
            waveSwipeHeader.f114285g.setTranslationY(waveSwipeHeader.f114282d.getCurrentCircleCenterY() + (r0.getHeight() / 2.0f));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.WaveSwipeHeader$b */
    public class C30109b extends Animation {

        /* renamed from: a */
        public final /* synthetic */ View f114290a;

        public C30109b(View view) {
            this.f114290a = view;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            float f12 = 1.0f - f11;
            this.f114290a.setScaleX(f12);
            this.f114290a.setScaleY(f12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.WaveSwipeHeader$c */
    public class AnimationAnimationListenerC30110c implements Animation.AnimationListener {
        public AnimationAnimationListenerC30110c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            WaveSwipeHeader.this.f114284f.stop();
            WaveSwipeHeader.this.f114284f.setAlpha(255);
            WaveSwipeHeader.this.f114282d.m121810i();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public WaveSwipeHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114286h = 0.0f;
        this.f114282d.m121802a();
        this.f114284f.setAlpha(255);
        this.f114284f.start();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C30108a());
        valueAnimatorOfFloat.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        if (!z11) {
            if (this.f114286h == 0.0f || this.f114283e != RefreshState.None) {
                return;
            }
            this.f114284f.m167k(false);
            this.f114284f.m162f(0.0f);
            this.f114284f.m165i(0.0f, 0.0f);
            this.f114282d.m121812k(this.f114286h);
            this.f114286h = 0.0f;
            return;
        }
        if (this.f114283e == RefreshState.Refreshing) {
            return;
        }
        ProgressAnimationImageView progressAnimationImageView = this.f114285g;
        float fMax = (((float) Math.max(Math.min(1.0f, f11) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float f12 = f11 > 3.0f ? 2.0f : f11 > 1.0f ? f11 - 1.0f : 0.0f;
        float f13 = ((4.0f - f12) * f12) / 8.0f;
        if (f11 < 1.0f) {
            this.f114284f.m165i(0.0f, Math.min(0.8f, fMax * 0.8f));
            this.f114284f.m160d(Math.min(1.0f, fMax));
        }
        this.f114284f.m162f((((fMax * 0.4f) - 0.25f) + (f13 * 2.0f)) * 0.5f);
        progressAnimationImageView.setTranslationY(this.f114282d.getCurrentCircleCenterY());
        float fMin = (i11 * 1.0f) / Math.min(getMeasuredWidth(), getMeasuredHeight());
        float f14 = (fMin * (5.0f - (2.0f * fMin))) / 3.5f;
        float f15 = VERTICAL_DRAG_THRESHOLD.FIRST.val;
        float f16 = f14 - f15;
        float f17 = VERTICAL_DRAG_THRESHOLD.SECOND.val;
        float f18 = (f14 - f17) / 5.0f;
        this.f114286h = f14;
        if (f14 < f15) {
            this.f114282d.m121804c(f14);
        } else if (f14 < f17) {
            this.f114282d.m121803b(f14, f16);
        } else {
            this.f114282d.m121805d(f14, f16, f18);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f114282d.setWaveColor(iArr[0]);
            if (iArr.length > 1) {
                this.f114284f.m161e(iArr[1]);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.WaveSwipeHeader$d */
    public static /* synthetic */ class C30111d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114293a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114293a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114293a[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114293a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114293a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114293a[RefreshState.PullDownCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WaveSwipeHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114531b = C32953b.f126976h;
        WaveView waveView = new WaveView(context);
        this.f114282d = waveView;
        addView(waveView);
        ProgressAnimationImageView progressAnimationImageView = new ProgressAnimationImageView(context);
        this.f114285g = progressAnimationImageView;
        addView(progressAnimationImageView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.WaveSwipeHeader);
        int color = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.WaveSwipeHeader_srlPrimaryColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.WaveSwipeHeader_srlAccentColor, 0);
        color = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.WaveSwipeHeader_wshPrimaryColor) ? typedArrayObtainStyledAttributes.getColor(C30134R.styleable.WaveSwipeHeader_wshPrimaryColor, 0) : color;
        color2 = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.WaveSwipeHeader_wshAccentColor) ? typedArrayObtainStyledAttributes.getColor(C30134R.styleable.WaveSwipeHeader_wshAccentColor, 0) : color2;
        if (color != 0) {
            this.f114282d.setWaveColor(color);
        }
        if (color2 != 0) {
            this.f114284f.m161e(color2);
        } else {
            this.f114284f.m161e(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.WaveSwipeHeader_srlShadowRadius)) {
            this.f114282d.m121809h(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.WaveSwipeHeader_srlShadowRadius, 0), typedArrayObtainStyledAttributes.getColor(C30134R.styleable.WaveSwipeHeader_srlShadowColor, -16777216));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.WaveSwipeHeader_wshShadowRadius)) {
            this.f114282d.m121809h(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.WaveSwipeHeader_wshShadowRadius, 0), typedArrayObtainStyledAttributes.getColor(C30134R.styleable.WaveSwipeHeader_wshShadowColor, -16777216));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ProgressAnimationImageView progressAnimationImageView = this.f114285g;
        this.f114283e = refreshState2;
        int i11 = C30111d.f114293a[refreshState2.ordinal()];
        if (i11 == 4) {
            this.f114284f.m167k(true);
            progressAnimationImageView.setScaleX(1.0f);
            progressAnimationImageView.setScaleY(1.0f);
            this.f114284f.setAlpha(255);
            return;
        }
        if (i11 != 5) {
            return;
        }
        this.f114284f.m167k(false);
        this.f114284f.m162f(0.0f);
        this.f114284f.m165i(0.0f, 0.0f);
        this.f114282d.m121812k(this.f114286h);
        this.f114286h = 0.0f;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        ProgressAnimationImageView progressAnimationImageView = this.f114285g;
        C30109b c30109b = new C30109b(progressAnimationImageView);
        c30109b.setDuration(200L);
        this.f114285g.setAnimationListener(new AnimationAnimationListenerC30110c());
        progressAnimationImageView.clearAnimation();
        progressAnimationImageView.startAnimation(c30109b);
        return 0;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        WaveView waveView = this.f114282d;
        ProgressAnimationImageView progressAnimationImageView = this.f114285g;
        waveView.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = progressAnimationImageView.getMeasuredWidth();
        progressAnimationImageView.layout((measuredWidth - measuredWidth2) / 2, -progressAnimationImageView.getMeasuredHeight(), (measuredWidth + measuredWidth2) / 2, 0);
        if (isInEditMode()) {
            mo121674j(true, 0.99f, InterpolatorC35245b.m140257c(99.0f), InterpolatorC35245b.m140257c(100.0f), InterpolatorC35245b.m140257c(100.0f));
        }
    }

    public void setColorSchemeColors(int... iArr) {
        this.f114284f.m161e(iArr);
    }

    /* renamed from: b */
    public static boolean m121783b() {
        if (r0.widthPixels / Resources.getSystem().getDisplayMetrics().density >= 600.0f) {
            return true;
        }
        return false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        WaveView waveView = this.f114282d;
        ProgressAnimationImageView progressAnimationImageView = this.f114285g;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f114284f.getIntrinsicWidth(), 1073741824);
        progressAnimationImageView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        waveView.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12), 1073741824));
    }

    public void setColorSchemeColorIds(@IdRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr2[i11] = ContextCompat.getColor(context, iArr[1]);
        }
        this.f114284f.m161e(iArr2);
    }
}
