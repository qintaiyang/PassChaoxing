package com.scwang.smart.refresh.header;

import a20.C0057a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MaterialHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: q */
    public static final int f114139q = 0;

    /* renamed from: r */
    public static final int f114140r = 1;

    /* renamed from: s */
    public static final int f114141s = -328966;

    /* renamed from: t */
    public static final float f114142t = 0.8f;

    /* renamed from: u */
    @VisibleForTesting
    public static final int f114143u = 40;

    /* renamed from: v */
    @VisibleForTesting
    public static final int f114144v = 56;

    /* renamed from: d */
    public boolean f114145d;

    /* renamed from: e */
    public int f114146e;

    /* renamed from: f */
    public ImageView f114147f;

    /* renamed from: g */
    public InterfaceC32702f f114148g;

    /* renamed from: h */
    public C0057a f114149h;

    /* renamed from: i */
    public int f114150i;

    /* renamed from: j */
    public int f114151j;

    /* renamed from: k */
    public int f114152k;

    /* renamed from: l */
    public Path f114153l;

    /* renamed from: m */
    public Paint f114154m;

    /* renamed from: n */
    public RefreshState f114155n;

    /* renamed from: o */
    public boolean f114156o;

    /* renamed from: p */
    public boolean f114157p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.MaterialHeader$a */
    public class C30097a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f114158a;

        /* renamed from: b */
        public final /* synthetic */ boolean f114159b;

        public C30097a(View view, boolean z11) {
            this.f114158a = view;
            this.f114159b = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f114158a.animate().setListener(null);
            MaterialHeader.this.f114149h.start();
            MaterialHeader.this.f114148g.mo121907h(animator, this.f114159b);
        }
    }

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f114154m.setColor(iArr[0]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.MaterialHeader$b */
    public static /* synthetic */ class C30098b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114161a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114161a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114161a[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114161a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114161a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114156o = false;
        this.f114157p = true;
        this.f114531b = C32953b.f126976h;
        setMinimumHeight(InterpolatorC35245b.m140257c(100.0f));
        C0057a c0057a = new C0057a(this);
        this.f114149h = c0057a;
        c0057a.m161e(-16737844, -48060, -10053376, -5609780, -30720);
        CircleImageView circleImageView = new CircleImageView(context, f114141s);
        this.f114147f = circleImageView;
        circleImageView.setImageDrawable(this.f114149h);
        this.f114147f.setAlpha(0.0f);
        addView(this.f114147f);
        this.f114146e = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.f114153l = new Path();
        Paint paint = new Paint();
        this.f114154m = paint;
        paint.setAntiAlias(true);
        this.f114154m.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.MaterialHeader);
        this.f114156o = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.MaterialHeader_srlShowBezierWave, this.f114156o);
        this.f114157p = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.MaterialHeader_srlScrollableWhenRefreshing, this.f114157p);
        this.f114154m.setColor(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.MaterialHeader_srlPrimaryColor, -15614977));
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.MaterialHeader_srlShadowRadius)) {
            this.f114154m.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.MaterialHeader_srlShadowRadius, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(C30134R.styleable.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        this.f114156o = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.MaterialHeader_mhShowBezierWave, this.f114156o);
        this.f114157p = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.MaterialHeader_mhScrollableWhenRefreshing, this.f114157p);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.MaterialHeader_mhPrimaryColor)) {
            this.f114154m.setColor(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.MaterialHeader_mhPrimaryColor, -15614977));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.MaterialHeader_mhShadowRadius)) {
            this.f114154m.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.MaterialHeader_mhShadowRadius, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(C30134R.styleable.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public MaterialHeader m121740b(@ColorInt int... iArr) {
        this.f114149h.m161e(iArr);
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        if (!this.f114156o) {
            interfaceC32702f.mo121912m(this, false);
        }
        if (isInEditMode()) {
            int i13 = i11 / 2;
            this.f114151j = i13;
            this.f114150i = i13;
        }
        this.f114148g = interfaceC32702f;
        this.f114152k = i11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f114156o) {
            this.f114153l.reset();
            this.f114153l.lineTo(0.0f, this.f114151j);
            this.f114153l.quadTo(getMeasuredWidth() / 2.0f, this.f114151j + (this.f114150i * 1.9f), getMeasuredWidth(), this.f114151j);
            this.f114153l.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.f114153l, this.f114154m);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: f */
    public boolean mo121741f(int i11, float f11, boolean z11) {
        if (this.f114156o) {
            return false;
        }
        ImageView imageView = this.f114147f;
        imageView.setAlpha(1.0f);
        imageView.setScaleX(0.0f);
        imageView.setScaleY(0.0f);
        imageView.setTranslationY((this.f114152k / 2.0f) + (this.f114146e / 2.0f));
        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(i11).setListener(new C30097a(imageView, z11));
        return true;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f114147f;
        this.f114155n = refreshState2;
        if (C30098b.f114161a[refreshState2.ordinal()] != 4) {
            return;
        }
        this.f114145d = false;
        imageView.setVisibility(0);
        imageView.setTranslationY(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        ImageView imageView = this.f114147f;
        this.f114149h.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.f114145d = true;
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        RefreshState refreshState = this.f114155n;
        RefreshState refreshState2 = RefreshState.Refreshing;
        if (refreshState == refreshState2) {
            return;
        }
        if (this.f114156o) {
            this.f114151j = Math.min(i11, i12);
            this.f114150i = Math.max(0, i11 - i12);
            postInvalidate();
        }
        if (z11 || !(this.f114149h.isRunning() || this.f114145d)) {
            if (this.f114155n != refreshState2) {
                float f12 = i12;
                float fMax = (((float) Math.max(Math.min(1.0f, Math.abs((i11 * 1.0f) / f12)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                double dMax = Math.max(0.0f, Math.min(Math.abs(i11) - i12, f12 * 2.0f) / f12) / 4.0f;
                float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                this.f114149h.m167k(true);
                this.f114149h.m165i(0.0f, Math.min(0.8f, fMax * 0.8f));
                this.f114149h.m160d(Math.min(1.0f, fMax));
                this.f114149h.m162f((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
            }
            ImageView imageView = this.f114147f;
            float f13 = i11;
            imageView.setTranslationY(Math.min(f13, (f13 / 2.0f) + (this.f114146e / 2.0f)));
            imageView.setAlpha(Math.min(1.0f, (f13 * 4.0f) / this.f114146e));
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114149h.start();
    }

    /* renamed from: m */
    public MaterialHeader m121743m(@ColorInt int i11) {
        this.f114147f.setBackgroundColor(i11);
        return this;
    }

    /* renamed from: o */
    public MaterialHeader m121745o(boolean z11) {
        this.f114157p = z11;
        return this;
    }

    /* renamed from: p */
    public MaterialHeader m121746p(boolean z11) {
        this.f114156o = z11;
        return this;
    }

    /* renamed from: q */
    public MaterialHeader m121747q(int i11) {
        if (i11 != 0 && i11 != 1) {
            return this;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i11 == 0) {
            this.f114146e = (int) (displayMetrics.density * 56.0f);
        } else {
            this.f114146e = (int) (displayMetrics.density * 40.0f);
        }
        this.f114147f.setImageDrawable(null);
        this.f114149h.m169m(i11);
        this.f114147f.setImageDrawable(this.f114149h);
        return this;
    }

    /* renamed from: l */
    public MaterialHeader m121742l(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr2[i11] = ContextCompat.getColor(context, iArr[i11]);
        }
        return m121740b(iArr2);
    }

    /* renamed from: n */
    public MaterialHeader m121744n(@ColorRes int i11) {
        m121743m(ContextCompat.getColor(getContext(), i11));
        return this;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        if (getChildCount() == 0) {
            return;
        }
        ImageView imageView = this.f114147f;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        if (isInEditMode() && (i15 = this.f114151j) > 0) {
            int i16 = i15 - (measuredHeight / 2);
            int i17 = measuredWidth / 2;
            int i18 = measuredWidth2 / 2;
            imageView.layout(i17 - i18, i16, i17 + i18, measuredHeight + i16);
            this.f114149h.m167k(true);
            this.f114149h.m165i(0.0f, 0.8f);
            this.f114149h.m160d(1.0f);
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
            return;
        }
        int i19 = measuredWidth / 2;
        int i21 = measuredWidth2 / 2;
        imageView.layout(i19 - i21, -measuredHeight, i19 + i21, 0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        this.f114147f.measure(View.MeasureSpec.makeMeasureSpec(this.f114146e, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f114146e, 1073741824));
    }
}
