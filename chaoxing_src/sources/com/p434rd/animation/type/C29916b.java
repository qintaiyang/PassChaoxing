package com.p434rd.animation.type;

import android.animation.ArgbEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b00.C2835b;
import d00.C32344a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29916b extends AbstractC29915a<ValueAnimator> {

    /* renamed from: h */
    public static final String f113390h = "#33ffffff";

    /* renamed from: i */
    public static final String f113391i = "#ffffff";

    /* renamed from: j */
    public static final String f113392j = "ANIMATION_COLOR_REVERSE";

    /* renamed from: k */
    public static final String f113393k = "ANIMATION_COLOR";

    /* renamed from: e */
    public C32344a f113394e;

    /* renamed from: f */
    public int f113395f;

    /* renamed from: g */
    public int f113396g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.b$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29916b.this.m121051j(valueAnimator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m121051j(@NonNull ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue(f113393k)).intValue();
        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue(f113392j)).intValue();
        this.f113394e.m131801c(iIntValue);
        this.f113394e.m131802d(iIntValue2);
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113394e);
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
    public PropertyValuesHolder m121053h(boolean z11) {
        int i11;
        int i12;
        String str;
        if (z11) {
            i11 = this.f113396g;
            i12 = this.f113395f;
            str = f113392j;
        } else {
            i11 = this.f113395f;
            i12 = this.f113396g;
            str = f113393k;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i11, i12);
        propertyValuesHolderOfInt.setEvaluator(new ArgbEvaluator());
        return propertyValuesHolderOfInt;
    }

    /* renamed from: i */
    public final boolean m121054i(int i11, int i12) {
        return (this.f113395f == i11 && this.f113396g == i12) ? false : true;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C29916b mo121085m(float f11) {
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
    public C29916b m121056l(int i11, int i12) {
        if (this.f113389c != 0 && m121054i(i11, i12)) {
            this.f113395f = i11;
            this.f113396g = i12;
            ((ValueAnimator) this.f113389c).setValues(m121053h(false), m121053h(true));
        }
        return this;
    }

    public C29916b(@Nullable C2835b.a aVar) {
        super(aVar);
        this.f113394e = new C32344a();
    }
}
