package com.chaoxing.aivoiceui.p209ui.chat.widget;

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
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSearchTextLoading extends LinearLayout implements Animation.AnimationListener {

    /* renamed from: a */
    public ImageView f18501a;

    /* renamed from: b */
    public TextView f18502b;

    /* renamed from: c */
    public Animation f18503c;

    /* renamed from: d */
    public boolean f18504d;

    public AiSearchTextLoading(Context context) {
        this(context, null);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f18504d = true;
    }

    public AiSearchTextLoading(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m21619b() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f18503c = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f18503c.setRepeatMode(1);
        this.f18503c.setRepeatCount(-1);
        this.f18503c.setDuration(800L);
        this.f18503c.setAnimationListener(this);
    }

    /* renamed from: d */
    public final void m21621d() {
        if (this.f18504d) {
            this.f18501a.setImageResource(C5947R.drawable.cxai_ic_search_text_loading);
            this.f18501a.startAnimation(this.f18503c);
        }
    }

    public void setStep(int i11) {
        if (i11 == 0) {
            m21621d();
            this.f18502b.setText(C5947R.string.cxai_online_searching);
        } else if (i11 == 1) {
            m21621d();
            this.f18502b.setText(C5947R.string.cxai_resource_acquiring);
        } else {
            this.f18502b.setText(C5947R.string.cxai_search_completed);
            m21618a();
        }
    }

    public AiSearchTextLoading(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18504d = true;
        setOrientation(0);
        m21620c();
        m21619b();
    }

    /* renamed from: a */
    public final void m21618a() {
        clearAnimation();
        this.f18501a.setImageResource(C5947R.drawable.cxai_ic_search_text_loading_finish);
        this.f18504d = true;
    }

    /* renamed from: c */
    public final void m21620c() {
        View.inflate(getContext(), C5947R.layout.cxai_view_search_text_loading, this);
        this.f18501a = (ImageView) findViewById(C5947R.id.iv_loading);
        this.f18502b = (TextView) findViewById(C5947R.id.tv_desc);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m21618a();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
