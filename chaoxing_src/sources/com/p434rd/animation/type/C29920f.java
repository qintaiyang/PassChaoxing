package com.p434rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import d00.C32348e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29920f extends AbstractC29915a<ValueAnimator> {

    /* renamed from: h */
    public static final String f113416h = "ANIMATION_COORDINATE";

    /* renamed from: i */
    public static final int f113417i = -1;

    /* renamed from: e */
    public C32348e f113418e;

    /* renamed from: f */
    public int f113419f;

    /* renamed from: g */
    public int f113420g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.f$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29920f.this.m121070j(valueAnimator);
        }
    }

    /* renamed from: i */
    private boolean m121069i(int i11, int i12) {
        return (this.f113419f == i11 && this.f113420g == i12) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m121070j(@NonNull ValueAnimator valueAnimator) {
        this.f113418e.m131822b(((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE")).intValue());
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113418e);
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

    /* renamed from: h */
    public final PropertyValuesHolder m121072h() {
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("ANIMATION_COORDINATE", this.f113419f, this.f113420g);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C29920f mo121085m(float f11) {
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
    public C29920f m121074l(int i11, int i12) {
        if (this.f113389c != 0 && m121069i(i11, i12)) {
            this.f113419f = i11;
            this.f113420g = i12;
            ((ValueAnimator) this.f113389c).setValues(m121072h());
        }
        return this;
    }

    public C29920f(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113419f = -1;
        this.f113420g = -1;
        this.f113418e = new C32348e();
    }
}
