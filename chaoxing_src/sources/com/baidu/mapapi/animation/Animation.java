package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapsdkplatform.comapi.animation.BDAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class Animation {

    /* renamed from: a */
    RepeatMode f12324a;

    /* renamed from: b */
    int f12325b;
    public BDAnimation bdAnimation;

    /* renamed from: c */
    long f12326c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface AnimationListener {
        void onAnimationCancel();

        void onAnimationEnd();

        void onAnimationRepeat();

        void onAnimationStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RepeatMode {
        RESTART,
        REVERSE
    }

    public abstract void cancel();

    public abstract void setAnimationListener(AnimationListener animationListener);

    public abstract void setDuration(long j11);

    public abstract void setInterpolator(Interpolator interpolator);

    public long getDuration() {
        return this.f12326c;
    }

    public int getRepeatCount() {
        return this.f12325b;
    }

    public RepeatMode getRepeatMode() {
        return this.f12324a;
    }
}
