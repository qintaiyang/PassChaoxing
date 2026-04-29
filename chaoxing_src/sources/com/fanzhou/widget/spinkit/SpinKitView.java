package com.fanzhou.widget.spinkit;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.fanzhou.C25727R;
import mw.C37819a;
import pw.AbstractC39145f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpinKitView extends ProgressBar {

    /* renamed from: a */
    public Style f100736a;

    /* renamed from: b */
    public int f100737b;

    /* renamed from: c */
    public AbstractC39145f f100738c;

    public SpinKitView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable d11) {
        if (!(d11 instanceof AbstractC39145f)) {
            throw new IllegalArgumentException("this d must be instanceof Sprite");
        }
        setIndeterminateDrawable((AbstractC39145f) d11);
    }

    public SpinKitView(Context context, AttributeSet attrs) {
        this(context, attrs, C25727R.attr.SpinKitViewStyle);
    }

    /* renamed from: a */
    public final void m107270a() {
        setIndeterminateDrawable(C37819a.m155582a(this.f100736a));
    }

    @Override // android.widget.ProgressBar
    public AbstractC39145f getIndeterminateDrawable() {
        return this.f100738c;
    }

    public void setColor(int color) {
        this.f100737b = color;
        AbstractC39145f abstractC39145f = this.f100738c;
        if (abstractC39145f != null) {
            abstractC39145f.mo159368v(color);
        }
        invalidate();
    }

    public SpinKitView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, C25727R.style.SpinKitView);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int screenState) {
        AbstractC39145f abstractC39145f;
        super.onScreenStateChanged(screenState);
        if (screenState == 0 && (abstractC39145f = this.f100738c) != null) {
            abstractC39145f.stop();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        if (hasWindowFocus && this.f100738c != null && getVisibility() == 0) {
            this.f100738c.start();
        }
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable who) {
        super.unscheduleDrawable(who);
        if (who instanceof AbstractC39145f) {
            ((AbstractC39145f) who).stop();
        }
    }

    @TargetApi(21)
    public SpinKitView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.SpinKitView, defStyleAttr, defStyleRes);
        this.f100736a = Style.values()[typedArrayObtainStyledAttributes.getInt(C25727R.styleable.SpinKitView_SpinKit_Style, 0)];
        this.f100737b = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.SpinKitView_SpinKit_Color, -1);
        typedArrayObtainStyledAttributes.recycle();
        m107270a();
        setIndeterminate(true);
    }

    public void setIndeterminateDrawable(AbstractC39145f d11) {
        super.setIndeterminateDrawable((Drawable) d11);
        this.f100738c = d11;
        if (d11.mo159367d() == 0) {
            this.f100738c.mo159368v(this.f100737b);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.f100738c.start();
        }
    }
}
