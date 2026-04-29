package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExtListViewHeader extends LinearLayout {

    /* renamed from: i */
    public static final int f86281i = 0;

    /* renamed from: j */
    public static final int f86282j = 1;

    /* renamed from: k */
    public static final int f86283k = 2;

    /* renamed from: a */
    public LinearLayout f86284a;

    /* renamed from: b */
    public ImageView f86285b;

    /* renamed from: c */
    public ProgressBar f86286c;

    /* renamed from: d */
    public TextView f86287d;

    /* renamed from: e */
    public int f86288e;

    /* renamed from: f */
    public Animation f86289f;

    /* renamed from: g */
    public Animation f86290g;

    /* renamed from: h */
    public final int f86291h;

    public ExtListViewHeader(Context context) {
        super(context);
        this.f86288e = 0;
        this.f86291h = 180;
        m93753a(context);
    }

    /* renamed from: a */
    public final void m93753a(Context context) {
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C8207R.layout.extlistview_header, (ViewGroup) null);
        this.f86284a = linearLayout;
        addView(linearLayout, layoutParams);
        setGravity(80);
        this.f86285b = (ImageView) findViewById(C8207R.id.xlistview_header_arrow);
        this.f86287d = (TextView) findViewById(C8207R.id.xlistview_header_hint_textview);
        this.f86286c = (ProgressBar) findViewById(C8207R.id.xlistview_header_progressbar);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f86289f = rotateAnimation;
        rotateAnimation.setDuration(180L);
        this.f86289f.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f86290g = rotateAnimation2;
        rotateAnimation2.setDuration(180L);
        this.f86290g.setFillAfter(true);
    }

    public int getVisiableHeight() {
        return this.f86284a.getHeight();
    }

    public void setState(int state) {
        if (state == this.f86288e) {
            return;
        }
        if (state == 2) {
            this.f86285b.clearAnimation();
            this.f86285b.setVisibility(4);
            this.f86286c.setVisibility(0);
        } else {
            this.f86285b.setVisibility(0);
            this.f86286c.setVisibility(4);
        }
        if (state == 0) {
            if (this.f86288e == 1) {
                this.f86285b.startAnimation(this.f86290g);
            }
            if (this.f86288e == 2) {
                this.f86285b.clearAnimation();
            }
            this.f86287d.setText(C8207R.string.extlistview_header_hint_normal);
        } else if (state != 1) {
            if (state == 2) {
                this.f86287d.setText(C8207R.string.extlistview_header_hint_loading);
            }
        } else if (this.f86288e != 1) {
            this.f86285b.clearAnimation();
            this.f86285b.startAnimation(this.f86289f);
            this.f86287d.setText(C8207R.string.extlistview_header_hint_ready);
        }
        this.f86288e = state;
    }

    public void setVisiableHeight(int height) {
        if (height < 0) {
            height = 0;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f86284a.getLayoutParams();
        layoutParams.height = height;
        this.f86284a.setLayoutParams(layoutParams);
    }

    public ExtListViewHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86288e = 0;
        this.f86291h = 180;
        m93753a(context);
    }
}
