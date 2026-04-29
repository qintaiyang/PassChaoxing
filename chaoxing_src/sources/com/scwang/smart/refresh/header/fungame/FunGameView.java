package com.scwang.smart.refresh.header.fungame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class FunGameView extends FunGameBase {

    /* renamed from: J */
    public static final int f114335J = 0;

    /* renamed from: K */
    public static final int f114336K = 1;

    /* renamed from: L */
    public static final int f114337L = 2;

    /* renamed from: M */
    public static final int f114338M = 3;

    /* renamed from: N */
    public static final int f114339N = 4;

    /* renamed from: O */
    public static final float f114340O = 0.161f;

    /* renamed from: A */
    public Paint f114341A;

    /* renamed from: B */
    public float f114342B;

    /* renamed from: C */
    public int f114343C;

    /* renamed from: D */
    public int f114344D;

    /* renamed from: E */
    public int f114345E;

    /* renamed from: F */
    public int f114346F;

    /* renamed from: G */
    public int f114347G;

    /* renamed from: H */
    public int f114348H;

    /* renamed from: I */
    public int f114349I;

    /* renamed from: n */
    public float f114350n;

    /* renamed from: o */
    public View f114351o;

    /* renamed from: p */
    public TextView f114352p;

    /* renamed from: q */
    public TextView f114353q;

    /* renamed from: r */
    public String f114354r;

    /* renamed from: s */
    public String f114355s;

    /* renamed from: t */
    public String f114356t;

    /* renamed from: u */
    public int f114357u;

    /* renamed from: v */
    public String f114358v;

    /* renamed from: w */
    public String f114359w;

    /* renamed from: x */
    public String f114360x;

    /* renamed from: y */
    public String f114361y;

    /* renamed from: z */
    public Paint f114362z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.fungame.FunGameView$a */
    public class C30112a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f114363a;

        /* renamed from: b */
        public final /* synthetic */ View f114364b;

        /* renamed from: c */
        public final /* synthetic */ View f114365c;

        public C30112a(View view, View view2, View view3) {
            this.f114363a = view;
            this.f114364b = view2;
            this.f114365c = view3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f114363a.setVisibility(8);
            this.f114364b.setVisibility(8);
            this.f114365c.setVisibility(8);
            FunGameView.this.m121794r(1);
        }
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameBase
    /* renamed from: b */
    public void mo121788b(float f11, int i11, int i12, int i13) {
        float fMax = Math.max(i11, 0);
        float f12 = (this.f114326e - (this.f114350n * 2.0f)) - this.f114343C;
        if (fMax > f12) {
            fMax = f12;
        }
        this.f114342B = fMax;
        postInvalidate();
    }

    /* renamed from: p */
    public abstract void mo121727p(Canvas canvas, int i11, int i12);

    /* renamed from: s */
    public void m121795s(Canvas canvas, String str, int i11, int i12) {
        canvas.drawText(str, (i11 - this.f114341A.measureText(str)) * 0.5f, (i12 * 0.5f) - ((this.f114341A.ascent() + this.f114341A.descent()) * 0.5f), this.f114341A);
    }

    /* renamed from: t */
    public abstract void mo121728t();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.fungame.FunGameView$b */
    public static /* synthetic */ class C30113b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114367a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114367a = iArr;
            try {
                iArr[RefreshState.PullDownToRefresh.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114367a[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameBase, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        if (this.f114326e != i11 && !isInEditMode()) {
            TextView textView = this.f114352p;
            TextView textView2 = this.f114353q;
            this.f114357u = (int) (i11 * 0.5f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) textView2.getLayoutParams();
            int i13 = this.f114357u;
            layoutParams2.height = i13;
            layoutParams.height = i13;
            layoutParams2.topMargin = i11 - i13;
            textView.setLayoutParams(layoutParams);
            textView2.setLayoutParams(layoutParams2);
        }
        super.mo121650d(interfaceC32702f, i11, i12);
        m121794r(0);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameBase, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        if (this.f114331j) {
            m121794r(z11 ? 3 : 4);
        } else {
            m121794r(0);
            TextView textView = this.f114352p;
            TextView textView2 = this.f114353q;
            View view = this.f114351o;
            textView.setTranslationY(textView.getTranslationY() + this.f114357u);
            textView2.setTranslationY(textView2.getTranslationY() - this.f114357u);
            view.setAlpha(1.0f);
            textView.setVisibility(0);
            textView2.setVisibility(0);
            view.setVisibility(0);
        }
        return super.mo121651i(interfaceC32703g, z11);
    }

    /* renamed from: n */
    public TextView m121791n(Context context, String str, int i11, int i12) {
        TextView textView = new TextView(context);
        textView.setTextColor(-16777216);
        textView.setGravity(i12 | 1);
        textView.setTextSize(0, i11);
        textView.setText(str);
        textView.setBackgroundColor(-1);
        return textView;
    }

    /* renamed from: o */
    public void m121792o(Canvas canvas, int i11, int i12) {
        this.f114362z.setColor(this.f114348H);
        float f11 = i11;
        float f12 = i12;
        canvas.drawRect(0.0f, 0.0f, f11, f12, this.f114362z);
        this.f114362z.setColor(this.f114349I);
        canvas.drawLine(0.0f, 0.0f, f11, 0.0f, this.f114362z);
        float f13 = this.f114350n;
        canvas.drawLine(0.0f, f12 - f13, f11, f12 - f13, this.f114362z);
    }

    /* renamed from: q */
    public void m121793q(Canvas canvas, int i11, int i12) {
        int i13 = this.f114344D;
        if (i13 == 0 || i13 == 1) {
            this.f114341A.setTextSize(InterpolatorC35245b.m140257c(25.0f));
            m121795s(canvas, this.f114359w, i11, i12);
            return;
        }
        if (i13 == 2) {
            this.f114341A.setTextSize(InterpolatorC35245b.m140257c(25.0f));
            m121795s(canvas, this.f114358v, i11, i12);
        } else if (i13 == 3) {
            this.f114341A.setTextSize(InterpolatorC35245b.m140257c(20.0f));
            m121795s(canvas, this.f114360x, i11, i12);
        } else {
            if (i13 != 4) {
                return;
            }
            this.f114341A.setTextSize(InterpolatorC35245b.m140257c(20.0f));
            m121795s(canvas, this.f114361y, i11, i12);
        }
    }

    /* renamed from: r */
    public void m121794r(int i11) {
        this.f114344D = i11;
        if (i11 == 0) {
            mo121728t();
        }
        postInvalidate();
    }

    public FunGameView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f114350n = 1.0f;
        this.f114344D = 0;
        this.f114349I = -10461088;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.FunGameView);
        this.f114354r = getResources().getString(C30134R.string.fgh_mask_bottom);
        this.f114355s = getResources().getString(C30134R.string.fgh_mask_top_pull);
        this.f114356t = getResources().getString(C30134R.string.fgh_mask_top_release);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlMaskTextTop)) {
            String string = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlMaskTextTop);
            this.f114356t = string;
            this.f114355s = string;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlMaskTextTopPull)) {
            this.f114355s = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlMaskTextTopPull);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlMaskTextTopRelease)) {
            this.f114356t = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlMaskTextTopRelease);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlMaskTextBottom)) {
            this.f114354r = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlMaskTextBottom);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghMaskTextTop)) {
            String string2 = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghMaskTextTop);
            this.f114356t = string2;
            this.f114355s = string2;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghMaskTextTopPull)) {
            this.f114355s = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghMaskTextTopPull);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghMaskTextTopRelease)) {
            this.f114356t = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghMaskTextTopRelease);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghMaskTextBottom)) {
            this.f114354r = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghMaskTextBottom);
        }
        int iApplyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        int i12 = (iApplyDimension * 14) / 16;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.FunGameView_srlMaskTextSizeTop, iApplyDimension);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.FunGameView_srlMaskTextSizeBottom, i12);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.FunGameView_fghMaskTextSizeTop, dimensionPixelSize);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.FunGameView_fghMaskTextSizeBottom, dimensionPixelSize2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.f114351o = relativeLayout2;
        relativeLayout2.setBackgroundColor(-12961222);
        this.f114352p = m121791n(context, this.f114355s, dimensionPixelSize3, 80);
        this.f114353q = m121791n(context, this.f114354r, dimensionPixelSize4, 48);
        if (!isInEditMode()) {
            int iM140257c = InterpolatorC35245b.m140257c(100.0f);
            ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, iM140257c);
            addView(this.f114351o, layoutParams);
            addView(relativeLayout, layoutParams);
            this.f114357u = (int) (iM140257c * 0.5f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.f114357u);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, this.f114357u);
            layoutParams3.topMargin = iM140257c - this.f114357u;
            relativeLayout.addView(this.f114352p, layoutParams2);
            relativeLayout.addView(this.f114353q, layoutParams3);
        }
        this.f114350n = Math.max(1, InterpolatorC35245b.m140257c(0.5f));
        Paint paint = new Paint(1);
        this.f114362z = paint;
        paint.setStrokeWidth(this.f114350n);
        this.f114342B = this.f114350n;
        TextPaint textPaint = new TextPaint(1);
        this.f114341A = textPaint;
        textPaint.setColor(-4078910);
        this.f114358v = context.getString(C30134R.string.fgh_text_game_over);
        this.f114359w = context.getString(C30134R.string.fgh_text_loading);
        this.f114360x = context.getString(C30134R.string.fgh_text_loading_finish);
        this.f114361y = context.getString(C30134R.string.fgh_text_loading_failed);
        this.f114348H = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_srlBackColor, 0);
        this.f114345E = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_srlLeftColor, -16777216);
        this.f114347G = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_srlMiddleColor, -16777216);
        this.f114346F = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_srlRightColor, -5921371);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghBackColor)) {
            this.f114348H = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_fghBackColor, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghLeftColor)) {
            this.f114345E = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_fghLeftColor, -16777216);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghMiddleColor)) {
            this.f114347G = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_fghMiddleColor, -16777216);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghRightColor)) {
            this.f114346F = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.FunGameView_fghRightColor, -5921371);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlTextGameOver)) {
            this.f114358v = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlTextGameOver);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlTextLoading)) {
            this.f114359w = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlTextLoading);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlTextLoadingFinished)) {
            this.f114360x = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlTextLoadingFinished);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_srlTextLoadingFailed)) {
            this.f114361y = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_srlTextLoadingFailed);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghTextGameOver)) {
            this.f114358v = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghTextGameOver);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghTextLoading)) {
            this.f114359w = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghTextLoading);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghTextLoadingFinished)) {
            this.f114360x = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghTextLoadingFinished);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.FunGameView_fghTextLoadingFailed)) {
            this.f114361y = typedArrayObtainStyledAttributes.getString(C30134R.styleable.FunGameView_fghTextLoadingFailed);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i11 = this.f114326e;
        m121792o(canvas, width, i11);
        m121793q(canvas, width, i11);
        mo121727p(canvas, width, i11);
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameBase, com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.mo121672h(interfaceC32703g, refreshState, refreshState2);
        int i11 = C30113b.f114367a[refreshState2.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            this.f114352p.setText(this.f114356t);
            return;
        }
        this.f114352p.setText(this.f114355s);
    }

    @Override // com.scwang.smart.refresh.header.fungame.FunGameBase, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        super.mo121652k(interfaceC32703g, i11, i12);
        TextView textView = this.f114352p;
        View view = this.f114351o;
        TextView textView2 = this.f114353q;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(textView, "translationY", textView.getTranslationY(), -this.f114357u)).with(ObjectAnimator.ofFloat(textView2, "translationY", textView2.getTranslationY(), this.f114357u)).with(ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f));
        animatorSet.addListener(new C30112a(textView, textView2, view));
        animatorSet.setDuration(800L);
        animatorSet.setStartDelay(200L);
        animatorSet.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        super.setPrimaryColors(iArr);
        if (iArr.length > 0) {
            this.f114352p.setTextColor(iArr[0]);
            this.f114353q.setTextColor(iArr[0]);
            int i11 = iArr[0];
            this.f114348H = i11;
            this.f114349I = i11;
            if (i11 == 0 || i11 == -1) {
                this.f114349I = -10461088;
            }
            if (iArr.length > 1) {
                TextView textView = this.f114352p;
                TextView textView2 = this.f114353q;
                this.f114351o.setBackgroundColor(iArr[1]);
                textView.setBackgroundColor(iArr[1]);
                textView2.setBackgroundColor(iArr[1]);
                int i12 = iArr[1];
                this.f114347G = i12;
                this.f114345E = ColorUtils.setAlphaComponent(i12, 225);
                this.f114346F = ColorUtils.setAlphaComponent(iArr[1], 200);
                this.f114341A.setColor(ColorUtils.setAlphaComponent(iArr[1], 150));
            }
        }
    }
}
