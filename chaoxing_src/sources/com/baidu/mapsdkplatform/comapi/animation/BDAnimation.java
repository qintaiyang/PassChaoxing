package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BDAnimation {
    public abstract void addAnimationListener(Animator animator);

    public abstract void cancelAnimation();

    public abstract void setAnimation(Marker marker, Animation animation);

    public abstract void setAnimationListener(Animation.AnimationListener animationListener);

    public abstract void setAnimatorSetMode(int i11);

    public abstract void setDuration(long j11);

    public abstract void setInterpolator(Interpolator interpolator);

    public abstract void setRepeatCount(int i11);

    public abstract void setRepeatMode(int i11);

    public abstract void setTypeEvaluator(TypeEvaluator typeEvaluator);

    public abstract void startAnimation();
}
