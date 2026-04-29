package com.p434rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import d00.C32347d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29918d extends C29916b {

    /* renamed from: o */
    public static final float f113407o = 0.7f;

    /* renamed from: p */
    public static final float f113408p = 0.3f;

    /* renamed from: q */
    public static final float f113409q = 1.0f;

    /* renamed from: r */
    public static final String f113410r = "ANIMATION_SCALE_REVERSE";

    /* renamed from: s */
    public static final String f113411s = "ANIMATION_SCALE";

    /* renamed from: l */
    public int f113412l;

    /* renamed from: m */
    public float f113413m;

    /* renamed from: n */
    public C32347d f113414n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.d$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29918d.this.m121063j(valueAnimator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m121063j(@NonNull ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue(C29916b.f113393k)).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue(C29916b.f113392j)).intValue();
        int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue(f113411s)).intValue();
        int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue(f113410r)).intValue();
        this.f113414n.m131801c(iIntValue);
        this.f113414n.m131802d(iIntValue2);
        this.f113414n.m131819g(iIntValue3);
        this.f113414n.m131820h(iIntValue4);
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113414n);
        }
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

    @NonNull
    /* renamed from: n */
    public PropertyValuesHolder mo121065n(boolean z11) {
        int i11;
        int i12;
        String str;
        if (z11) {
            i12 = this.f113412l;
            i11 = (int) (i12 * this.f113413m);
            str = f113410r;
        } else {
            i11 = this.f113412l;
            i12 = (int) (i11 * this.f113413m);
            str = f113411s;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i12, i11);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    /* renamed from: o */
    public final boolean m121066o(int i11, int i12, int i13, float f11) {
        return (this.f113395f == i11 && this.f113396g == i12 && this.f113412l == i13 && this.f113413m == f11) ? false : true;
    }

    @NonNull
    /* renamed from: p */
    public C29918d m121067p(int i11, int i12, int i13, float f11) {
        if (this.f113389c != 0 && m121066o(i11, i12, i13, f11)) {
            this.f113395f = i11;
            this.f113396g = i12;
            this.f113412l = i13;
            this.f113413m = f11;
            ((ValueAnimator) this.f113389c).setValues(m121053h(false), m121053h(true), mo121065n(false), mo121065n(true));
        }
        return this;
    }

    public C29918d(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113414n = new C32347d();
    }
}
