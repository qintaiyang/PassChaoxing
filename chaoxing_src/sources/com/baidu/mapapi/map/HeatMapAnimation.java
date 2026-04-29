package com.baidu.mapapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HeatMapAnimation {

    /* renamed from: a */
    private int f12699a;

    /* renamed from: b */
    private AnimationType f12700b;

    /* renamed from: c */
    private boolean f12701c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimationType {
        Linear,
        InQuad,
        OutQuad,
        InOutQuad,
        OutInQuad,
        InCubic,
        OutCubic,
        InOutCubic,
        OutInCubic,
        InQuart,
        OutQuart,
        InOutQuart,
        OutInQuart,
        InQuint,
        OutQuint,
        InOutQuint,
        OutInQuint,
        InSine,
        OutSine,
        InOutSine,
        OutInSine,
        InExpo,
        OutExpo,
        InOutExpo,
        OutInExpo,
        InCirc,
        OutCirc,
        InOutCirc,
        OutInCirc,
        InElastic,
        OutElastic,
        InOutElastic,
        OutInElastic,
        InBack,
        OutBack,
        InOutBack,
        OutInBack,
        InBounce,
        OutBounce,
        InOutBounce,
        OutInBounce,
        InCurve,
        OutCurve,
        SineCurve,
        CosineCurve
    }

    public int getAnimationType() {
        return this.f12700b.ordinal();
    }

    public int getDuration() {
        return this.f12699a;
    }

    public boolean getIsAnimation() {
        return this.f12701c;
    }

    public void setAnimation(boolean z11) {
        this.f12701c = z11;
    }

    public void setAnimationType(AnimationType animationType) {
        this.f12700b = animationType;
    }

    public void setDuration(int i11) {
        this.f12699a = i11;
    }

    public HeatMapAnimation(boolean z11, int i11, AnimationType animationType) {
        this.f12699a = 100;
        this.f12700b = AnimationType.Linear;
        if (i11 >= 0) {
            this.f12699a = i11;
        }
        this.f12700b = animationType;
        this.f12701c = z11;
    }
}
