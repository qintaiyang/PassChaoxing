package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapsdkplatform.comapi.animation.C4976e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SingleScaleAnimation extends Animation {

    /* renamed from: d */
    private ScaleType f12331d;

    /* renamed from: e */
    private float[] f12332e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScaleType {
        SCALE_X,
        SCALE_Y
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void cancel() {
        this.bdAnimation.cancelAnimation();
    }

    @Override // com.baidu.mapapi.animation.Animation
    public long getDuration() {
        return this.f12326c;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public int getRepeatCount() {
        return this.f12325b;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public Animation.RepeatMode getRepeatMode() {
        return this.f12324a;
    }

    public float[] getScale() {
        return this.f12332e;
    }

    public ScaleType getScaleType() {
        return this.f12331d;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.bdAnimation.setAnimationListener(animationListener);
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setDuration(long j11) {
        this.bdAnimation.setDuration(j11);
        this.f12326c = j11;
    }

    @Override // com.baidu.mapapi.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        this.bdAnimation.setInterpolator(interpolator);
    }

    public void setRepeatCount(int i11) {
        this.bdAnimation.setRepeatCount(i11);
        this.f12325b = i11;
    }

    public void setRepeatMode(Animation.RepeatMode repeatMode) {
        if (repeatMode == Animation.RepeatMode.RESTART) {
            this.bdAnimation.setRepeatMode(1);
        } else if (repeatMode == Animation.RepeatMode.REVERSE) {
            this.bdAnimation.setRepeatMode(2);
        }
        this.f12324a = repeatMode;
    }

    public SingleScaleAnimation(ScaleType scaleType, float... fArr) {
        if (fArr != null && fArr.length != 0) {
            if (scaleType == ScaleType.SCALE_X) {
                this.bdAnimation = new C4976e(1, fArr);
            } else if (scaleType == ScaleType.SCALE_Y) {
                this.bdAnimation = new C4976e(2, fArr);
            }
            this.f12331d = scaleType;
            this.f12332e = fArr;
            return;
        }
        throw new NullPointerException("BDMapSDKException: the scales is null");
    }
}
