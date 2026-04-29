package com.p434rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import d00.C32346c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29917c extends C29916b {

    /* renamed from: o */
    public static final String f113398o = "ANIMATION_RADIUS_REVERSE";

    /* renamed from: p */
    public static final String f113399p = "ANIMATION_RADIUS";

    /* renamed from: q */
    public static final String f113400q = "ANIMATION_STROKE_REVERSE";

    /* renamed from: r */
    public static final String f113401r = "ANIMATION_STROKE";

    /* renamed from: s */
    public static final int f113402s = 1;

    /* renamed from: l */
    public C32346c f113403l;

    /* renamed from: m */
    public int f113404m;

    /* renamed from: n */
    public int f113405n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.c$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29917c.this.m121058j(valueAnimator);
        }
    }

    @NonNull
    /* renamed from: o */
    public final PropertyValuesHolder m121060o(boolean z11) {
        int i11;
        String str;
        int i12 = 0;
        if (z11) {
            int i13 = this.f113404m;
            str = f113400q;
            i12 = i13;
            i11 = 0;
        } else {
            i11 = this.f113404m;
            str = f113401r;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i12, i11);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    @Override // com.p434rd.animation.type.C29916b, com.p434rd.animation.type.AbstractC29915a
    @NonNull
    /* renamed from: g */
    public ValueAnimator mo121038a() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new a());
        return valueAnimator;
    }

    /* renamed from: j */
    public final void m121058j(@NonNull ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue(C29916b.f113393k)).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue(C29916b.f113392j)).intValue();
        int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue(f113399p)).intValue();
        int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue(f113398o)).intValue();
        int iIntValue5 = ((Integer) valueAnimator.getAnimatedValue(f113401r)).intValue();
        int iIntValue6 = ((Integer) valueAnimator.getAnimatedValue(f113400q)).intValue();
        this.f113403l.m131801c(iIntValue);
        this.f113403l.m131802d(iIntValue2);
        this.f113403l.m131813i(iIntValue3);
        this.f113403l.m131814j(iIntValue4);
        this.f113403l.m131815k(iIntValue5);
        this.f113403l.m131816l(iIntValue6);
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113403l);
        }
    }

    @NonNull
    /* renamed from: n */
    public final PropertyValuesHolder m121059n(boolean z11) {
        int i11;
        int i12;
        String str;
        if (z11) {
            i12 = this.f113404m;
            i11 = i12 / 2;
            str = f113398o;
        } else {
            i11 = this.f113404m;
            i12 = i11 / 2;
            str = f113399p;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i11, i12);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    /* renamed from: p */
    public final boolean m121061p(int i11, int i12, int i13, int i14) {
        return (this.f113395f == i11 && this.f113396g == i12 && this.f113404m == i13 && this.f113405n == i14) ? false : true;
    }

    @NonNull
    /* renamed from: q */
    public C29917c m121062q(int i11, int i12, int i13, int i14) {
        if (this.f113389c != 0 && m121061p(i11, i12, i13, i14)) {
            this.f113395f = i11;
            this.f113396g = i12;
            this.f113404m = i13;
            this.f113405n = i14;
            ((ValueAnimator) this.f113389c).setValues(m121053h(false), m121053h(true), m121059n(false), m121059n(true), m121060o(false), m121060o(true));
        }
        return this;
    }

    public C29917c(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113403l = new C32346c();
    }
}
