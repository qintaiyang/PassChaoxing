package com.p434rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import d00.C32349f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29921g extends AbstractC29915a<ValueAnimator> {

    /* renamed from: h */
    public static final String f113422h = "ANIMATION_COORDINATE";

    /* renamed from: i */
    public static final String f113423i = "ANIMATION_COORDINATE_REVERSE";

    /* renamed from: j */
    public static final int f113424j = -1;

    /* renamed from: e */
    public int f113425e;

    /* renamed from: f */
    public int f113426f;

    /* renamed from: g */
    public C32349f f113427g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.g$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29921g.this.m121077j(valueAnimator);
        }
    }

    /* renamed from: i */
    private boolean m121076i(int i11, int i12) {
        return (this.f113425e == i11 && this.f113426f == i12) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m121077j(@NonNull ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE")).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue(f113423i)).intValue();
        this.f113427g.m131825c(iIntValue);
        this.f113427g.m131826d(iIntValue2);
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113427g);
        }
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    @NonNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ValueAnimator mo121038a() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new a());
        return valueAnimator;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C29921g mo121085m(float f11) {
        T t11 = this.f113389c;
        if (t11 != 0) {
            long j11 = (long) (f11 * this.f113387a);
            if (((ValueAnimator) t11).getValues() != null && ((ValueAnimator) this.f113389c).getValues().length > 0) {
                ((ValueAnimator) this.f113389c).setCurrentPlayTime(j11);
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: l */
    public C29921g m121081l(int i11, int i12) {
        if (this.f113389c != 0 && m121076i(i11, i12)) {
            this.f113425e = i11;
            this.f113426f = i12;
            ((ValueAnimator) this.f113389c).setValues(m121079h("ANIMATION_COORDINATE", i11, i12), m121079h(f113423i, i12, i11));
        }
        return this;
    }

    public C29921g(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113425e = -1;
        this.f113426f = -1;
        this.f113427g = new C32349f();
    }

    /* renamed from: h */
    public final PropertyValuesHolder m121079h(String str, int i11, int i12) {
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i11, i12);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }
}
