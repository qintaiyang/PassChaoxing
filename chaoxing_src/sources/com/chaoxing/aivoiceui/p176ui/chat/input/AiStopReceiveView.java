package com.chaoxing.aivoiceui.p176ui.chat.input;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiStopReceiveView extends FrameLayout {

    /* renamed from: a */
    public Animation f16381a;

    /* renamed from: b */
    public ImageView f16382b;

    /* renamed from: c */
    public InterfaceC5517a f16383c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.input.AiStopReceiveView$a */
    public interface InterfaceC5517a {
        /* renamed from: a */
        void m17877a(int i9);
    }

    public AiStopReceiveView(Context context) {
        this(context, null);
    }

    public AiStopReceiveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m17876b() throws Resources.NotFoundException {
        if (this.f16381a == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C5421R.anim.cxai_anim_rotation);
            this.f16381a = animationLoadAnimation;
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
        }
        this.f16382b.startAnimation(this.f16381a);
    }

    public void setCallback(InterfaceC5517a interfaceC5517a) {
        this.f16383c = interfaceC5517a;
    }

    public AiStopReceiveView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17875a();
    }

    /* renamed from: a */
    public final void m17875a() {
        this.f16382b = (ImageView) View.inflate(getContext(), C5421R.layout.cxai_view_stop_receive, this).findViewById(C5421R.id.iv_image_loading);
    }

    @Override // android.view.View
    public void setVisibility(int i9) throws Resources.NotFoundException {
        int visibility = getVisibility();
        super.setVisibility(i9);
        this.f16382b.clearAnimation();
        if (i9 == 0) {
            m17876b();
        }
        InterfaceC5517a interfaceC5517a = this.f16383c;
        if (interfaceC5517a != null && visibility != i9) {
            interfaceC5517a.m17877a(i9);
        }
    }
}
