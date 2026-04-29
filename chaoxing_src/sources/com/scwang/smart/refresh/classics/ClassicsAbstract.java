package com.scwang.smart.refresh.classics;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32697a;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;
import w10.AbstractC41103a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract<?>> extends SimpleComponent implements InterfaceC32697a {

    /* renamed from: q */
    public static final int f113884q = C30134R.id.srl_classics_title;

    /* renamed from: r */
    public static final int f113885r = C30134R.id.srl_classics_arrow;

    /* renamed from: s */
    public static final int f113886s = C30134R.id.srl_classics_progress;

    /* renamed from: d */
    public TextView f113887d;

    /* renamed from: e */
    public ImageView f113888e;

    /* renamed from: f */
    public ImageView f113889f;

    /* renamed from: g */
    public InterfaceC32702f f113890g;

    /* renamed from: h */
    public AbstractC41103a f113891h;

    /* renamed from: i */
    public AbstractC41103a f113892i;

    /* renamed from: j */
    public boolean f113893j;

    /* renamed from: k */
    public boolean f113894k;

    /* renamed from: l */
    public int f113895l;

    /* renamed from: m */
    public int f113896m;

    /* renamed from: n */
    public int f113897n;

    /* renamed from: o */
    public int f113898o;

    /* renamed from: p */
    public int f113899p;

    /* renamed from: B */
    public T m121642B(Bitmap bitmap) {
        this.f113892i = null;
        this.f113889f.setImageBitmap(bitmap);
        return (T) m121648b();
    }

    /* renamed from: C */
    public T m121643C(Drawable drawable) {
        this.f113892i = null;
        this.f113889f.setImageDrawable(drawable);
        return (T) m121648b();
    }

    /* renamed from: D */
    public T m121644D(@DrawableRes int i11) {
        this.f113892i = null;
        this.f113889f.setImageResource(i11);
        return (T) m121648b();
    }

    /* renamed from: l */
    public T mo121653l(@ColorInt int i11) {
        this.f113893j = true;
        this.f113887d.setTextColor(i11);
        AbstractC41103a abstractC41103a = this.f113891h;
        if (abstractC41103a != null) {
            abstractC41103a.m166189a(i11);
            this.f113888e.invalidateDrawable(this.f113891h);
        }
        AbstractC41103a abstractC41103a2 = this.f113892i;
        if (abstractC41103a2 != null) {
            abstractC41103a2.m166189a(i11);
            this.f113889f.invalidateDrawable(this.f113892i);
        }
        return (T) m121648b();
    }

    /* renamed from: n */
    public T m121655n(Bitmap bitmap) {
        this.f113891h = null;
        this.f113888e.setImageBitmap(bitmap);
        return (T) m121648b();
    }

    /* renamed from: o */
    public T m121656o(Drawable drawable) {
        this.f113891h = null;
        this.f113888e.setImageDrawable(drawable);
        return (T) m121648b();
    }

    /* renamed from: p */
    public T m121657p(@DrawableRes int i11) {
        this.f113891h = null;
        this.f113888e.setImageResource(i11);
        return (T) m121648b();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f113894k) {
                m121667z(iArr[0]);
                this.f113894k = false;
            }
            if (this.f113893j) {
                return;
            }
            if (iArr.length > 1) {
                mo121653l(iArr[1]);
            }
            this.f113893j = false;
        }
    }

    /* renamed from: z */
    public T m121667z(@ColorInt int i11) {
        this.f113894k = true;
        this.f113895l = i11;
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121913n(this, i11);
        }
        return (T) m121648b();
    }

    /* renamed from: E */
    public T m121645E(C32953b c32953b) {
        this.f114531b = c32953b;
        return (T) m121648b();
    }

    /* renamed from: F */
    public T m121646F(float f11) {
        this.f113887d.setTextSize(f11);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return (T) m121648b();
    }

    /* renamed from: G */
    public T m121647G(int i11, float f11) {
        this.f113887d.setTextSize(i11, f11);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return (T) m121648b();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f113890g = interfaceC32702f;
        interfaceC32702f.mo121913n(this, this.f113895l);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        ImageView imageView = this.f113889f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.f113896m;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        ImageView imageView = this.f113889f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f113889f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f113899p == 0) {
            this.f113897n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f113898o = paddingBottom;
            if (this.f113897n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iM140257c = this.f113897n;
                if (iM140257c == 0) {
                    iM140257c = InterpolatorC35245b.m140257c(20.0f);
                }
                this.f113897n = iM140257c;
                int iM140257c2 = this.f113898o;
                if (iM140257c2 == 0) {
                    iM140257c2 = InterpolatorC35245b.m140257c(20.0f);
                }
                this.f113898o = iM140257c2;
                setPadding(paddingLeft, this.f113897n, paddingRight, iM140257c2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i12) == 1073741824) {
            int size = View.MeasureSpec.getSize(i12);
            int i13 = this.f113899p;
            if (size < i13) {
                int i14 = (size - i13) / 2;
                setPadding(getPaddingLeft(), i14, getPaddingRight(), i14);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f113897n, getPaddingRight(), this.f113898o);
        }
        super.onMeasure(i11, i12);
        if (this.f113899p == 0) {
            for (int i15 = 0; i15 < getChildCount(); i15++) {
                int measuredHeight = getChildAt(i15).getMeasuredHeight();
                if (this.f113899p < measuredHeight) {
                    this.f113899p = measuredHeight;
                }
            }
        }
    }

    /* renamed from: q */
    public T m121658q(float f11) {
        ImageView imageView = this.f113888e;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iM140257c = InterpolatorC35245b.m140257c(f11);
        layoutParams.width = iM140257c;
        layoutParams.height = iM140257c;
        imageView.setLayoutParams(layoutParams);
        return (T) m121648b();
    }

    /* renamed from: r */
    public T m121659r(int i11) {
        ViewGroup.LayoutParams layoutParams = this.f113888e.getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.f113888e.setLayoutParams(layoutParams);
        return (T) m121648b();
    }

    /* renamed from: s */
    public T m121660s(float f11) {
        ImageView imageView = this.f113888e;
        ImageView imageView2 = this.f113889f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
        int iM140257c = InterpolatorC35245b.m140257c(f11);
        marginLayoutParams2.rightMargin = iM140257c;
        marginLayoutParams.rightMargin = iM140257c;
        imageView.setLayoutParams(marginLayoutParams);
        imageView2.setLayoutParams(marginLayoutParams2);
        return (T) m121648b();
    }

    /* renamed from: t */
    public T m121661t(int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f113888e.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f113889f.getLayoutParams();
        marginLayoutParams2.rightMargin = i11;
        marginLayoutParams.rightMargin = i11;
        this.f113888e.setLayoutParams(marginLayoutParams);
        this.f113889f.setLayoutParams(marginLayoutParams2);
        return (T) m121648b();
    }

    /* renamed from: u */
    public T m121662u(float f11) {
        ImageView imageView = this.f113889f;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iM140257c = InterpolatorC35245b.m140257c(f11);
        layoutParams.width = iM140257c;
        layoutParams.height = iM140257c;
        imageView.setLayoutParams(layoutParams);
        return (T) m121648b();
    }

    /* renamed from: v */
    public T m121663v(int i11) {
        ViewGroup.LayoutParams layoutParams = this.f113889f.getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.f113889f.setLayoutParams(layoutParams);
        return (T) m121648b();
    }

    /* renamed from: w */
    public T m121664w(float f11) {
        ImageView imageView = this.f113888e;
        ImageView imageView2 = this.f113889f;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iM140257c = InterpolatorC35245b.m140257c(f11);
        layoutParams2.width = iM140257c;
        layoutParams.width = iM140257c;
        int iM140257c2 = InterpolatorC35245b.m140257c(f11);
        layoutParams2.height = iM140257c2;
        layoutParams.height = iM140257c2;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(layoutParams2);
        return (T) m121648b();
    }

    /* renamed from: x */
    public T m121665x(int i11) {
        ViewGroup.LayoutParams layoutParams = this.f113888e.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.f113889f.getLayoutParams();
        layoutParams2.width = i11;
        layoutParams.width = i11;
        layoutParams2.height = i11;
        layoutParams.height = i11;
        this.f113888e.setLayoutParams(layoutParams);
        this.f113889f.setLayoutParams(layoutParams2);
        return (T) m121648b();
    }

    /* renamed from: y */
    public T m121666y(int i11) {
        this.f113896m = i11;
        return (T) m121648b();
    }

    public ClassicsAbstract(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f113896m = 500;
        this.f113897n = 20;
        this.f113898o = 20;
        this.f113899p = 0;
        this.f114531b = C32953b.f126972d;
    }

    /* renamed from: A */
    public T m121641A(@ColorRes int i11) {
        m121667z(ContextCompat.getColor(getContext(), i11));
        return (T) m121648b();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        mo121652k(interfaceC32703g, i11, i12);
    }

    /* renamed from: m */
    public T m121654m(@ColorRes int i11) {
        mo121653l(ContextCompat.getColor(getContext(), i11));
        return (T) m121648b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f113888e;
        ImageView imageView2 = this.f113889f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f113889f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public T m121648b() {
        return this;
    }
}
