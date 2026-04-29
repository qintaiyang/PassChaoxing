package com.chaoxing.mobile.webapp.p260ui.toolbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebActionView extends FrameLayout {

    /* renamed from: a */
    public ActionView f86144a;

    /* renamed from: b */
    public AppCompatImageView f86145b;

    /* renamed from: c */
    public int f86146c;

    /* renamed from: d */
    public int f86147d;

    /* renamed from: e */
    public int f86148e;

    /* renamed from: f */
    public int f86149f;

    /* renamed from: g */
    public int f86150g;

    /* renamed from: h */
    public int f86151h;

    /* renamed from: i */
    public int f86152i;

    /* renamed from: j */
    public int f86153j;

    /* renamed from: k */
    public int f86154k;

    /* renamed from: l */
    public int f86155l;

    public WebActionView(@NonNull Context context) {
        this(context, null);
    }

    public void setActionIcon(@DrawableRes int icon) {
        m93638e().setActionIcon(icon);
    }

    public void setActionText(@StringRes int resId) {
        m93638e().setActionText(resId);
    }

    public WebActionView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public AppCompatImageView m93634a() {
        return this.f86145b;
    }

    /* renamed from: b */
    public final void m93635b(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8207R.styleable.WebActionView);
        if (typedArrayObtainStyledAttributes != null) {
            this.f86146c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_width, -2);
            this.f86147d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_height, -2);
            this.f86148e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_margin_start, 0);
            this.f86149f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_margin_top, 0);
            this.f86150g = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_margin_end, 0);
            this.f86151h = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_margin_bottom, 0);
            this.f86152i = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_padding_start, 0);
            this.f86153j = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_padding_start, 0);
            this.f86154k = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_padding_start, 0);
            this.f86155l = typedArrayObtainStyledAttributes.getDimensionPixelSize(C8207R.styleable.WebActionView_net_image_padding_start, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: e */
    public ActionView m93638e() {
        return this.f86144a;
    }

    public void setActionIcon(Drawable drawable) {
        m93638e().setActionIcon(drawable);
    }

    public void setActionText(String text) {
        m93638e().setActionText(text);
    }

    public WebActionView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m93635b(context, attrs);
        m93636c();
    }

    /* renamed from: c */
    public final void m93636c() {
        View.inflate(getContext(), C8207R.layout.view_web_toolbar_action, this);
        this.f86144a = (ActionView) findViewById(C8207R.id.web_toolbar_text);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(C8207R.id.web_toolbar_net_image);
        this.f86145b = appCompatImageView;
        appCompatImageView.setPadding(this.f86152i, this.f86153j, this.f86154k, this.f86155l);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f86145b.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = this.f86146c;
        layoutParams.height = this.f86147d;
        layoutParams.leftMargin = this.f86148e;
        layoutParams.topMargin = this.f86149f;
        layoutParams.rightMargin = this.f86150g;
        layoutParams.bottomMargin = this.f86151h;
        setLayoutParams(layoutParams);
    }

    /* renamed from: d */
    public boolean m93637d() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }
}
