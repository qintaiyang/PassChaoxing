package com.fanzhou.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LoadingLayout extends FrameLayout {

    /* renamed from: j */
    public static final int f100355j = 150;

    /* renamed from: a */
    public final ImageView f100356a;

    /* renamed from: b */
    public final ProgressBar f100357b;

    /* renamed from: c */
    public final TextView f100358c;

    /* renamed from: d */
    public String f100359d;

    /* renamed from: e */
    public String f100360e;

    /* renamed from: f */
    public String f100361f;

    /* renamed from: g */
    public int f100362g;

    /* renamed from: h */
    public final Animation f100363h;

    /* renamed from: i */
    public final Animation f100364i;

    /* renamed from: b */
    public void m107027b() {
        this.f100358c.setText(this.f100359d);
        this.f100356a.clearAnimation();
        this.f100356a.startAnimation(this.f100364i);
    }

    /* renamed from: c */
    public void m107028c() {
        this.f100358c.setText(this.f100360e);
        this.f100356a.clearAnimation();
        this.f100356a.setVisibility(4);
        this.f100357b.setVisibility(0);
    }

    /* renamed from: d */
    public void m107029d() {
        this.f100358c.setText(this.f100361f);
        this.f100356a.clearAnimation();
        this.f100356a.startAnimation(this.f100363h);
    }

    /* renamed from: e */
    public void m107030e() {
        this.f100358c.setText(this.f100359d);
        this.f100356a.setVisibility(0);
        this.f100357b.setVisibility(8);
    }

    public int getHeadContentHeight() {
        return this.f100362g;
    }

    public void setPullLabel(String pullLabel) {
        this.f100359d = pullLabel;
    }

    public void setRefreshingLabel(String refreshingLabel) {
        this.f100360e = refreshingLabel;
    }

    public void setReleaseLabel(String releaseLabel) {
        this.f100361f = releaseLabel;
    }

    public void setTextColor(int color) {
        this.f100358c.setTextColor(color);
    }

    public LoadingLayout(Context context, final int mode, String releaseLabel, String pullLabel, String refreshingLabel) {
        super(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C25727R.layout.pull_to_refresh_header2, this);
        this.f100358c = (TextView) viewGroup.findViewById(C25727R.id.pull_to_refresh_text);
        ImageView imageView = (ImageView) viewGroup.findViewById(C25727R.id.pull_to_refresh_image);
        this.f100356a = imageView;
        this.f100357b = (ProgressBar) viewGroup.findViewById(C25727R.id.pull_to_refresh_progress);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f100363h = rotateAnimation;
        rotateAnimation.setInterpolator(linearInterpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f100364i = rotateAnimation2;
        rotateAnimation2.setInterpolator(linearInterpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
        m107026a(this);
        this.f100362g = getMeasuredHeight();
        this.f100361f = releaseLabel;
        this.f100359d = pullLabel;
        this.f100360e = refreshingLabel;
        if (mode != 2) {
            imageView.setImageResource(C25727R.drawable.icon_refresh);
        } else {
            imageView.setImageResource(C25727R.drawable.icon_refresh);
        }
    }

    /* renamed from: a */
    public final void m107026a(View child) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        child.measure(childMeasureSpec, iMakeMeasureSpec);
    }
}
