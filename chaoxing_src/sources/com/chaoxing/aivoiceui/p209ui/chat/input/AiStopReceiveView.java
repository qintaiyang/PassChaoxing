package com.chaoxing.aivoiceui.p209ui.chat.input;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiStopReceiveView extends FrameLayout {

    /* renamed from: a */
    public Animation f18108a;

    /* renamed from: b */
    public ImageView f18109b;

    /* renamed from: c */
    public InterfaceC6043a f18110c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.input.AiStopReceiveView$a */
    public interface InterfaceC6043a {
        /* renamed from: a */
        void m21128a(int i11);
    }

    public AiStopReceiveView(Context context) {
        this(context, null);
    }

    public AiStopReceiveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m21127b() throws Resources.NotFoundException {
        if (this.f18108a == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C5947R.anim.cxai_anim_rotation);
            this.f18108a = animationLoadAnimation;
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
        }
        this.f18109b.startAnimation(this.f18108a);
    }

    public void setCallback(InterfaceC6043a interfaceC6043a) {
        this.f18110c = interfaceC6043a;
    }

    public AiStopReceiveView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21126a();
    }

    /* renamed from: a */
    public final void m21126a() {
        this.f18109b = (ImageView) View.inflate(getContext(), C5947R.layout.cxai_view_stop_receive, this).findViewById(C5947R.id.iv_image_loading);
    }

    @Override // android.view.View
    public void setVisibility(int i11) throws Resources.NotFoundException {
        int visibility = getVisibility();
        super.setVisibility(i11);
        this.f18109b.clearAnimation();
        if (i11 == 0) {
            m21127b();
        }
        InterfaceC6043a interfaceC6043a = this.f18110c;
        if (interfaceC6043a != null && visibility != i11) {
            interfaceC6043a.m21128a(i11);
        }
    }
}
