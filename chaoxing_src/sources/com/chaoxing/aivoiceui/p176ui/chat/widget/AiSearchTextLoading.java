package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSearchTextLoading extends LinearLayout implements Animation.AnimationListener {

    /* renamed from: a */
    public ImageView f16774a;

    /* renamed from: b */
    public TextView f16775b;

    /* renamed from: c */
    public Animation f16776c;

    /* renamed from: d */
    public boolean f16777d;

    public AiSearchTextLoading(Context context) {
        this(context, null);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f16777d = true;
    }

    public AiSearchTextLoading(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m18370b() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f16776c = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f16776c.setRepeatMode(1);
        this.f16776c.setRepeatCount(-1);
        this.f16776c.setDuration(800L);
        this.f16776c.setAnimationListener(this);
    }

    /* renamed from: d */
    public final void m18372d() {
        if (this.f16777d) {
            this.f16774a.setImageResource(C5421R.drawable.cxai_ic_search_text_loading);
            this.f16774a.startAnimation(this.f16776c);
        }
    }

    public void setStep(int i9) {
        if (i9 == 0) {
            m18372d();
            this.f16775b.setText(C5421R.string.cxai_online_searching);
        } else if (i9 == 1) {
            m18372d();
            this.f16775b.setText(C5421R.string.cxai_resource_acquiring);
        } else {
            this.f16775b.setText(C5421R.string.cxai_search_completed);
            m18369a();
        }
    }

    public AiSearchTextLoading(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16777d = true;
        setOrientation(0);
        m18371c();
        m18370b();
    }

    /* renamed from: a */
    public final void m18369a() {
        clearAnimation();
        this.f16774a.setImageResource(C5421R.drawable.cxai_ic_search_text_loading_finish);
        this.f16777d = true;
    }

    /* renamed from: c */
    public final void m18371c() {
        View.inflate(getContext(), C5421R.layout.cxai_view_search_text_loading, this);
        this.f16774a = (ImageView) findViewById(C5421R.id.iv_loading);
        this.f16775b = (TextView) findViewById(C5421R.id.tv_desc);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m18369a();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
