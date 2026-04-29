package com.fanzhou.refresh.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import aw.C2813b;
import aw.C2814c;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.InterfaceC25872a;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class LoadingLayout extends FrameLayout implements InterfaceC25872a {

    /* renamed from: l */
    public static final String f98982l = "PullToRefresh-LoadingLayout";

    /* renamed from: m */
    public static final Interpolator f98983m = new LinearInterpolator();

    /* renamed from: a */
    public FrameLayout f98984a;

    /* renamed from: b */
    public final ImageView f98985b;

    /* renamed from: c */
    public final ProgressBar f98986c;

    /* renamed from: d */
    public boolean f98987d;

    /* renamed from: e */
    public final TextView f98988e;

    /* renamed from: f */
    public final TextView f98989f;

    /* renamed from: g */
    public final PullToRefreshBase.Mode f98990g;

    /* renamed from: h */
    public final PullToRefreshBase.Orientation f98991h;

    /* renamed from: i */
    public CharSequence f98992i;

    /* renamed from: j */
    public CharSequence f98993j;

    /* renamed from: k */
    public CharSequence f98994k;

    /* renamed from: b */
    public abstract void mo105701b(Drawable imageDrawable);

    /* renamed from: d */
    public abstract void mo105702d(float scaleOfLayout);

    /* renamed from: f */
    public abstract void mo105703f();

    public abstract int getDefaultDrawableResId();

    /* renamed from: h */
    public abstract void mo105704h();

    /* renamed from: j */
    public abstract void mo105705j();

    /* renamed from: l */
    public abstract void mo105706l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.internal.LoadingLayout$a */
    public static /* synthetic */ class C25879a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98995a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f98996b;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f98996b = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98996b[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PullToRefreshBase.Orientation.values().length];
            f98995a = iArr2;
            try {
                iArr2[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f98995a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void setSubHeaderText(CharSequence label) {
        if (this.f98989f != null) {
            if (TextUtils.isEmpty(label)) {
                this.f98989f.setVisibility(8);
            } else {
                this.f98989f.setText(label);
                this.f98989f.setVisibility(0);
            }
        }
    }

    private void setSubTextAppearance(int value) {
        TextView textView = this.f98989f;
        if (textView != null) {
            textView.setTextAppearance(getContext(), value);
        }
    }

    private void setSubTextColor(ColorStateList color) {
        TextView textView = this.f98989f;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    private void setTextAppearance(int value) {
        TextView textView = this.f98988e;
        if (textView != null) {
            textView.setTextAppearance(getContext(), value);
        }
        TextView textView2 = this.f98989f;
        if (textView2 != null) {
            textView2.setTextAppearance(getContext(), value);
        }
    }

    private void setTextColor(ColorStateList color) {
        TextView textView = this.f98988e;
        if (textView != null) {
            textView.setTextColor(color);
        }
        TextView textView2 = this.f98989f;
        if (textView2 != null) {
            textView2.setTextColor(color);
        }
    }

    /* renamed from: a */
    public final void m105712a() {
        if (this.f98988e.getVisibility() == 0) {
            this.f98988e.setVisibility(4);
        }
        if (this.f98986c.getVisibility() == 0) {
            this.f98986c.setVisibility(4);
        }
        if (this.f98985b.getVisibility() == 0) {
            this.f98985b.setVisibility(4);
        }
        if (this.f98989f.getVisibility() == 0) {
            this.f98989f.setVisibility(4);
        }
    }

    /* renamed from: c */
    public final void m105713c(float scaleOfLayout) {
        if (this.f98987d) {
            return;
        }
        mo105702d(scaleOfLayout);
    }

    /* renamed from: e */
    public final void m105714e() {
        TextView textView = this.f98988e;
        if (textView != null) {
            textView.setText(this.f98992i);
        }
        mo105703f();
    }

    /* renamed from: g */
    public final void m105715g() {
        TextView textView = this.f98988e;
        if (textView != null) {
            textView.setText(this.f98993j);
        }
        if (this.f98987d) {
            ((AnimationDrawable) this.f98985b.getDrawable()).start();
        } else {
            mo105704h();
        }
        TextView textView2 = this.f98989f;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final int getContentSize() {
        return C25879a.f98995a[this.f98991h.ordinal()] != 1 ? this.f98984a.getHeight() : this.f98984a.getWidth();
    }

    /* renamed from: i */
    public final void m105716i() {
        TextView textView = this.f98988e;
        if (textView != null) {
            textView.setText(this.f98994k);
        }
        mo105705j();
    }

    /* renamed from: k */
    public final void m105717k() {
        TextView textView = this.f98988e;
        if (textView != null) {
            textView.setText(this.f98992i);
        }
        this.f98985b.setVisibility(0);
        if (this.f98987d) {
            ((AnimationDrawable) this.f98985b.getDrawable()).stop();
        } else {
            mo105706l();
        }
        TextView textView2 = this.f98989f;
        if (textView2 != null) {
            if (TextUtils.isEmpty(textView2.getText())) {
                this.f98989f.setVisibility(8);
            } else {
                this.f98989f.setVisibility(0);
            }
        }
    }

    /* renamed from: m */
    public final void m105718m() {
        if (4 == this.f98988e.getVisibility()) {
            this.f98988e.setVisibility(0);
        }
        if (4 == this.f98986c.getVisibility()) {
            this.f98986c.setVisibility(0);
        }
        if (4 == this.f98985b.getVisibility()) {
            this.f98985b.setVisibility(0);
        }
        if (4 == this.f98989f.getVisibility()) {
            this.f98989f.setVisibility(0);
        }
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public final void setLoadingDrawable(Drawable imageDrawable) {
        this.f98985b.setImageDrawable(imageDrawable);
        this.f98987d = imageDrawable instanceof AnimationDrawable;
        mo105701b(imageDrawable);
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setPullLabel(CharSequence pullLabel) {
        this.f98992i = pullLabel;
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setRefreshingLabel(CharSequence refreshingLabel) {
        this.f98993j = refreshingLabel;
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setReleaseLabel(CharSequence releaseLabel) {
        this.f98994k = releaseLabel;
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setTextTypeface(Typeface tf2) {
        this.f98988e.setTypeface(tf2);
    }

    public LoadingLayout(Context context, final PullToRefreshBase.Mode mode, final PullToRefreshBase.Orientation scrollDirection, TypedArray attrs) {
        int i11;
        Drawable drawable;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable2;
        int i12;
        super(context);
        this.f98990g = mode;
        this.f98991h = scrollDirection;
        if (C25879a.f98995a[scrollDirection.ordinal()] != 1) {
            LayoutInflater.from(context).inflate(C25727R.layout.pull_to_refresh_header_vertical, this);
        } else {
            LayoutInflater.from(context).inflate(C25727R.layout.pull_to_refresh_header_horizontal, this);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(C25727R.id.fl_inner);
        this.f98984a = frameLayout;
        this.f98988e = (TextView) frameLayout.findViewById(C25727R.id.pull_to_refresh_text);
        this.f98986c = (ProgressBar) this.f98984a.findViewById(C25727R.id.pull_to_refresh_progress);
        this.f98989f = (TextView) this.f98984a.findViewById(C25727R.id.pull_to_refresh_sub_text);
        this.f98985b = (ImageView) this.f98984a.findViewById(C25727R.id.pull_to_refresh_image);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f98984a.getLayoutParams();
        int[] iArr = C25879a.f98996b;
        if (iArr[mode.ordinal()] != 1) {
            if (scrollDirection == PullToRefreshBase.Orientation.VERTICAL) {
                i12 = 80;
            } else {
                i12 = 5;
            }
            layoutParams.gravity = i12;
            this.f98992i = context.getString(C25727R.string.pull_to_refresh_pull_label);
            this.f98993j = context.getString(C25727R.string.pull_to_refresh_refreshing_label);
            this.f98994k = context.getString(C25727R.string.pull_to_refresh_release_label);
        } else {
            if (scrollDirection == PullToRefreshBase.Orientation.VERTICAL) {
                i11 = 48;
            } else {
                i11 = 3;
            }
            layoutParams.gravity = i11;
            this.f98992i = context.getString(C25727R.string.pull_to_refresh_pull_label);
            this.f98993j = context.getString(C25727R.string.pull_to_refresh_refreshing_label);
            this.f98994k = context.getString(C25727R.string.pull_to_refresh_release_label);
        }
        if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrHeaderBackground) && (drawable2 = attrs.getDrawable(C25727R.styleable.PullToRefresh_ptrHeaderBackground)) != null) {
            C2814c.m2954b(this, drawable2);
        }
        if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrHeaderTextAppearance)) {
            TypedValue typedValue = new TypedValue();
            attrs.getValue(C25727R.styleable.PullToRefresh_ptrHeaderTextAppearance, typedValue);
            setTextAppearance(typedValue.data);
        }
        if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrSubHeaderTextAppearance)) {
            TypedValue typedValue2 = new TypedValue();
            attrs.getValue(C25727R.styleable.PullToRefresh_ptrSubHeaderTextAppearance, typedValue2);
            setSubTextAppearance(typedValue2.data);
        }
        if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrHeaderTextColor) && (colorStateList2 = attrs.getColorStateList(C25727R.styleable.PullToRefresh_ptrHeaderTextColor)) != null) {
            setTextColor(colorStateList2);
        }
        if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrHeaderSubTextColor) && (colorStateList = attrs.getColorStateList(C25727R.styleable.PullToRefresh_ptrHeaderSubTextColor)) != null) {
            setSubTextColor(colorStateList);
        }
        if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrDrawable)) {
            drawable = attrs.getDrawable(C25727R.styleable.PullToRefresh_ptrDrawable);
        } else {
            drawable = null;
        }
        if (iArr[mode.ordinal()] != 1) {
            if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrDrawableStart)) {
                drawable = attrs.getDrawable(C25727R.styleable.PullToRefresh_ptrDrawableStart);
            } else if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrDrawableTop)) {
                C2813b.m2952a("ptrDrawableTop", "ptrDrawableStart");
                drawable = attrs.getDrawable(C25727R.styleable.PullToRefresh_ptrDrawableTop);
            }
        } else if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrDrawableEnd)) {
            drawable = attrs.getDrawable(C25727R.styleable.PullToRefresh_ptrDrawableEnd);
        } else if (attrs.hasValue(C25727R.styleable.PullToRefresh_ptrDrawableBottom)) {
            C2813b.m2952a("ptrDrawableBottom", "ptrDrawableEnd");
            drawable = attrs.getDrawable(C25727R.styleable.PullToRefresh_ptrDrawableBottom);
        }
        setLoadingDrawable(drawable == null ? context.getResources().getDrawable(getDefaultDrawableResId()) : drawable);
        m105717k();
    }

    public final void setHeight(int height) {
        getLayoutParams().height = height;
        requestLayout();
    }

    @Override // com.fanzhou.refresh.InterfaceC25872a
    public void setLastUpdatedLabel(CharSequence label) {
        setSubHeaderText(label);
    }

    public final void setWidth(int width) {
        getLayoutParams().width = width;
        requestLayout();
    }
}
