package p669j0;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC35003f<T> extends C35007j<T> {

    /* renamed from: d */
    public final T f132457d;

    /* renamed from: e */
    public final T f132458e;

    /* renamed from: f */
    public final Interpolator f132459f;

    public AbstractC35003f(T t11, T t12) {
        this(t11, t12, new LinearInterpolator());
    }

    /* renamed from: e */
    public abstract T mo139006e(T t11, T t12, float f11);

    public AbstractC35003f(T t11, T t12, Interpolator interpolator) {
        this.f132457d = t11;
        this.f132458e = t12;
        this.f132459f = interpolator;
    }

    @Override // p669j0.C35007j
    /* renamed from: a */
    public T mo47a(C34999b<T> c34999b) {
        return mo139006e(this.f132457d, this.f132458e, this.f132459f.getInterpolation(c34999b.m139002e()));
    }
}
