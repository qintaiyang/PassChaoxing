package com.scwang.smart.refresh.header;

import a20.C0057a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.header.waterdrop.WaterDropView;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import e20.InterfaceC32700d;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;
import w10.C41105c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WaterDropHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: i */
    public static final float f114272i = 0.8f;

    /* renamed from: d */
    public RefreshState f114273d;

    /* renamed from: e */
    public ImageView f114274e;

    /* renamed from: f */
    public WaterDropView f114275f;

    /* renamed from: g */
    public C41105c f114276g;

    /* renamed from: h */
    public C0057a f114277h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.WaterDropHeader$a */
    public class C30106a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f114278a;

        public C30106a(View view) {
            this.f114278a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f114278a.setVisibility(8);
            this.f114278a.setAlpha(1.0f);
        }
    }

    public WaterDropHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.f114275f.setIndicatorColor(iArr[0]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.WaterDropHeader$b */
    public static /* synthetic */ class C30107b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114280a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114280a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114280a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114280a[RefreshState.ReleaseToRefresh.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114280a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114280a[RefreshState.Refreshing.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114280a[RefreshState.RefreshFinish.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public WaterDropHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C32953b[] c32953bArr = C32953b.f126977i;
        int length = c32953bArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            C32953b c32953b = c32953bArr[i11];
            if (c32953b.f126980c) {
                this.f114531b = c32953b;
                break;
            }
            i11++;
        }
        WaterDropView waterDropView = new WaterDropView(context);
        this.f114275f = waterDropView;
        waterDropView.m121800d(0);
        addView(this.f114275f, -1, -1);
        C41105c c41105c = new C41105c();
        this.f114276g = c41105c;
        c41105c.setCallback(this);
        c41105c.setBounds(0, 0, InterpolatorC35245b.m140257c(20.0f), InterpolatorC35245b.m140257c(20.0f));
        this.f114274e = new ImageView(context);
        C0057a c0057a = new C0057a(this.f114274e);
        this.f114277h = c0057a;
        c0057a.m161e(-1, -16737844, -48060, -10053376, -5609780, -30720);
        this.f114274e.setImageDrawable(this.f114277h);
        addView(this.f114274e, InterpolatorC35245b.m140257c(30.0f), InterpolatorC35245b.m140257c(30.0f));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        ImageView imageView = this.f114274e;
        WaterDropView waterDropView = this.f114275f;
        this.f114276g.start();
        imageView.setVisibility(8);
        this.f114275f.m121797a().start();
        waterDropView.animate().setDuration(150L).alpha(0.0f).setListener(new C30106a(waterDropView));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        WaterDropView waterDropView = this.f114275f;
        ImageView imageView = this.f114274e;
        this.f114273d = refreshState2;
        int i11 = C30107b.f114280a[refreshState2.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            waterDropView.setVisibility(0);
            imageView.setVisibility(0);
        } else {
            if (i11 != 6) {
                return;
            }
            waterDropView.setVisibility(8);
            imageView.setVisibility(8);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f114276g.stop();
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        RefreshState refreshState;
        if (z11 || ((refreshState = this.f114273d) != RefreshState.Refreshing && refreshState != RefreshState.RefreshReleased)) {
            WaterDropView waterDropView = this.f114275f;
            waterDropView.m121801e(Math.max(i11, 0), i13 + i12);
            waterDropView.postInvalidate();
        }
        if (z11) {
            float f12 = i12;
            float fMax = (((float) Math.max(Math.min(1.0f, Math.abs((i11 * 1.0f) / f12)) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
            double dMax = Math.max(0.0f, Math.min(Math.abs(i11) - i12, f12 * 2.0f) / f12) / 4.0f;
            float fPow = (((0.4f * fMax) - 0.25f) + (((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f * 2.0f)) * 0.5f;
            this.f114277h.m167k(true);
            this.f114277h.m165i(0.0f, Math.min(0.8f, fMax * 0.8f));
            this.f114277h.m160d(Math.min(1.0f, fMax));
            this.f114277h.m162f(fPow);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ImageView imageView = this.f114274e;
        WaterDropView waterDropView = this.f114275f;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = waterDropView.getMeasuredWidth();
        int i15 = measuredWidth / 2;
        int i16 = measuredWidth2 / 2;
        int i17 = i15 - i16;
        waterDropView.layout(i17, 0, i17 + measuredWidth2, waterDropView.getMeasuredHeight());
        int measuredWidth3 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        int i18 = measuredWidth3 / 2;
        int i19 = i15 - i18;
        int bottom = i16 - i18;
        int i21 = (measuredWidth2 - measuredWidth3) / 2;
        if (bottom + measuredHeight > waterDropView.getBottom() - i21) {
            bottom = (waterDropView.getBottom() - i21) - measuredHeight;
        }
        imageView.layout(i19, bottom, measuredWidth3 + i19, measuredHeight + bottom);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        WaterDropView waterDropView = this.f114275f;
        C41105c c41105c = this.f114276g;
        if (this.f114273d == RefreshState.Refreshing) {
            canvas.save();
            canvas.translate((getWidth() / 2.0f) - (c41105c.getBounds().width() / 2.0f), (this.f114275f.getMaxCircleRadius() + waterDropView.getPaddingTop()) - (c41105c.getBounds().height() / 2.0f));
            c41105c.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidate();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        ImageView imageView = this.f114274e;
        WaterDropView waterDropView = this.f114275f;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        imageView.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
        waterDropView.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), Integer.MIN_VALUE), i12);
        super.setMeasuredDimension(View.resolveSize(Math.max(imageView.getMeasuredWidth(), waterDropView.getMeasuredWidth()), i11), View.resolveSize(Math.max(imageView.getMeasuredHeight(), waterDropView.getMeasuredHeight()), i12));
    }
}
