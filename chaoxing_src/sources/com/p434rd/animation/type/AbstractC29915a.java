package com.p434rd.animation.type;

import android.animation.Animator;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b00.C2835b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29915a<T extends Animator> {

    /* renamed from: d */
    public static final int f113386d = 350;

    /* renamed from: b */
    public C2835b.a f113388b;

    /* renamed from: a */
    public long f113387a = 350;

    /* renamed from: c */
    public T f113389c = (T) mo121038a();

    @NonNull
    /* renamed from: a */
    public abstract T mo121038a();

    /* renamed from: d */
    public abstract AbstractC29915a mo121085m(float f11);

    /* renamed from: b */
    public AbstractC29915a mo121084j(long j11) {
        this.f113387a = j11;
        T t11 = this.f113389c;
        if (t11 instanceof ValueAnimator) {
            t11.setDuration(j11);
        }
        return this;
    }

    /* renamed from: c */
    public void m121048c() {
        T t11 = this.f113389c;
        if (t11 == null || !t11.isStarted()) {
            return;
        }
        this.f113389c.end();
    }

    /* renamed from: e */
    public void m121049e() {
        T t11 = this.f113389c;
        if (t11 == null || t11.isRunning()) {
            return;
        }
        this.f113389c.start();
    }

    public AbstractC29915a(@Nullable C2835b.a aVar) {
        this.f113388b = aVar;
    }
}
