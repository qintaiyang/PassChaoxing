package com.cmic.gen.sdk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoadingImageView extends ImageView {

    /* renamed from: a */
    private Animation f96205a;

    /* renamed from: b */
    private LinearInterpolator f96206b;

    public LoadingImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f96205a = null;
        this.f96206b = null;
        m103419a();
    }

    /* renamed from: a */
    public void m103419a() {
        this.f96205a = AnimationUtils.loadAnimation(getContext(), C25286c.m103439c(getContext(), "umcsdk_anim_loading"));
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        this.f96206b = linearInterpolator;
        this.f96205a.setInterpolator(linearInterpolator);
    }

    public LoadingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f96205a = null;
        this.f96206b = null;
        m103419a();
    }

    public LoadingImageView(Context context) {
        super(context);
        this.f96205a = null;
        this.f96206b = null;
        m103419a();
    }
}
