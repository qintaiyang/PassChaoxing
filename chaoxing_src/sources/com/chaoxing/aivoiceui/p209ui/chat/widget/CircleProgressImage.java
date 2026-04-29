package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CircleProgressImage extends AppCompatImageView {

    /* renamed from: a */
    public Animation f18511a;

    public CircleProgressImage(@NonNull Context context) {
        this(context, null);
    }

    public CircleProgressImage(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgressImage(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        m21628a();
    }

    /* renamed from: a */
    private void m21628a() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C5947R.anim.cxai_anim_rotation);
        this.f18511a = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        clearAnimation();
        if (i11 == 0) {
            startAnimation(this.f18511a);
        }
    }
}
