package p242j0;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6045f<T> extends j<T> {

    /* renamed from: d */
    public final T f18776d;

    /* renamed from: e */
    public final T f18777e;

    /* renamed from: f */
    public final Interpolator f18778f;

    public AbstractC6045f(T t9, T t10) {
        this(t9, t10, new LinearInterpolator());
    }

    /* renamed from: e */
    public abstract T mo20355e(T t9, T t10, float f10);

    public AbstractC6045f(T t9, T t10, Interpolator interpolator) {
        this.f18776d = t9;
        this.f18777e = t10;
        this.f18778f = interpolator;
    }

    /* renamed from: a */
    public T mo20354a(C6041b<T> c6041b) {
        return mo20355e(this.f18776d, this.f18777e, this.f18778f.getInterpolation(c6041b.m20350e()));
    }
}
