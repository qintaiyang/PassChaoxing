package com.chaoxing.webkit.layer.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadWaitingView extends FrameLayout {

    /* renamed from: a */
    public ImageView f95630a;

    /* renamed from: b */
    public RotateAnimation f95631b;

    /* renamed from: c */
    public boolean f95632c;

    public UploadWaitingView(Context context) {
        this(context, null);
    }

    public UploadWaitingView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m102849a() {
        if (this.f95632c) {
            this.f95630a.clearAnimation();
        }
        setVisibility(8);
        this.f95632c = false;
    }

    /* renamed from: b */
    public final void m102850b() {
        setBackgroundColor(Color.parseColor("#26000000"));
        LayoutInflater.from(getContext()).inflate(C8207R.layout.webview_video_waiting, this);
        this.f95630a = (ImageView) findViewById(C8207R.id.iv_waiting);
    }

    /* renamed from: c */
    public void m102851c() {
        if (this.f95632c) {
            return;
        }
        if (this.f95631b == null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
            this.f95631b = rotateAnimation;
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.f95631b.setDuration(1000L);
            this.f95631b.setRepeatMode(1);
            this.f95631b.setRepeatCount(-1);
        }
        this.f95630a.startAnimation(this.f95631b);
        setVisibility(0);
        this.f95632c = true;
    }

    public UploadWaitingView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m102850b();
    }
}
