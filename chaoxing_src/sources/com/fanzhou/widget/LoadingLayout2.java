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
public class LoadingLayout2 extends FrameLayout {

    /* renamed from: j */
    public static final int f100365j = 150;

    /* renamed from: a */
    public final ImageView f100366a;

    /* renamed from: b */
    public final ProgressBar f100367b;

    /* renamed from: c */
    public final TextView f100368c;

    /* renamed from: d */
    public String f100369d;

    /* renamed from: e */
    public String f100370e;

    /* renamed from: f */
    public String f100371f;

    /* renamed from: g */
    public int f100372g;

    /* renamed from: h */
    public final Animation f100373h;

    /* renamed from: i */
    public final Animation f100374i;

    /* renamed from: b */
    public void m107032b() {
        this.f100368c.setText(this.f100369d);
        this.f100366a.clearAnimation();
        this.f100366a.startAnimation(this.f100374i);
    }

    /* renamed from: c */
    public void m107033c() {
        this.f100368c.setText(this.f100370e);
        this.f100366a.clearAnimation();
        this.f100366a.setVisibility(4);
        this.f100367b.setVisibility(0);
    }

    /* renamed from: d */
    public void m107034d() {
        this.f100368c.setText(this.f100371f);
        this.f100366a.clearAnimation();
        this.f100366a.startAnimation(this.f100373h);
    }

    /* renamed from: e */
    public void m107035e() {
        this.f100368c.setText(this.f100369d);
        this.f100366a.setVisibility(0);
        this.f100367b.setVisibility(8);
    }

    public int getHeadContentHeight() {
        return this.f100372g;
    }

    public void setPullLabel(String pullLabel) {
        this.f100369d = pullLabel;
    }

    public void setRefreshingLabel(String refreshingLabel) {
        this.f100370e = refreshingLabel;
    }

    public void setReleaseLabel(String releaseLabel) {
        this.f100371f = releaseLabel;
    }

    public void setTextColor(int color) {
        this.f100368c.setTextColor(color);
    }

    public LoadingLayout2(Context context, final int mode, String releaseLabel, String pullLabel, String refreshingLabel) {
        super(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C25727R.layout.pull_to_refresh_header1, this);
        this.f100368c = (TextView) viewGroup.findViewById(C25727R.id.head_tipsTextView);
        ImageView imageView = (ImageView) viewGroup.findViewById(C25727R.id.head_arrowImageView);
        this.f100366a = imageView;
        this.f100367b = (ProgressBar) viewGroup.findViewById(C25727R.id.head_progressBar);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f100373h = rotateAnimation;
        rotateAnimation.setInterpolator(linearInterpolator);
        rotateAnimation.setDuration(150L);
        rotateAnimation.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f100374i = rotateAnimation2;
        rotateAnimation2.setInterpolator(linearInterpolator);
        rotateAnimation2.setDuration(150L);
        rotateAnimation2.setFillAfter(true);
        m107031a(this);
        this.f100372g = getMeasuredHeight();
        this.f100371f = releaseLabel;
        this.f100369d = pullLabel;
        this.f100370e = refreshingLabel;
        if (mode != 2) {
            imageView.setImageResource(C25727R.drawable.icon_refresh);
        } else {
            imageView.setImageResource(C25727R.drawable.icon_refresh);
        }
    }

    /* renamed from: a */
    public final void m107031a(View child) {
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
