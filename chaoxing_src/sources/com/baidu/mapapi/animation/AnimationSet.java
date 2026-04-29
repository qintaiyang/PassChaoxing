package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapsdkplatform.comapi.animation.C4973b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AnimationSet extends Animation {
    public void addAnimation(Animation animation) {
        if (animation != null) {
            ((C4973b) this.bdAnimation).m14838a(animation);
        }
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void cancel() {
        this.bdAnimation.cancelAnimation();
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.bdAnimation.setAnimationListener(animationListener);
    }

    public void setAnimatorSetMode(int i11) {
        this.bdAnimation.setAnimatorSetMode(i11);
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setDuration(long j11) {
        this.bdAnimation.setDuration(j11);
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        this.bdAnimation.setInterpolator(interpolator);
    }

    public AnimationSet() {
        this.bdAnimation = new C4973b();
    }
}
