package com.p434rd.animation.type;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import com.p434rd.animation.type.C29923i;
import d00.C32350g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29922h extends C29923i {

    /* renamed from: l */
    public C32350g f113429l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.h$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29922h.this.m121083r(valueAnimator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m121083r(@NonNull ValueAnimator valueAnimator) {
        this.f113429l.m131828f(((Integer) valueAnimator.getAnimatedValue()).intValue());
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113429l);
        }
    }

    @Override // com.p434rd.animation.type.C29923i
    /* renamed from: n */
    public C29923i mo121086n(int i11, int i12, int i13, boolean z11) {
        if (m121094k(i11, i12, i13, z11)) {
            this.f113389c = mo121038a();
            this.f113431e = i11;
            this.f113432f = i12;
            this.f113433g = i13;
            this.f113434h = z11;
            int i14 = i13 * 2;
            int i15 = i11 - i13;
            this.f113435i = i15;
            this.f113436j = i11 + i13;
            this.f113429l.m131832d(i15);
            this.f113429l.m131831c(this.f113436j);
            this.f113429l.m131828f(i14);
            C29923i.b bVarM121092h = m121092h(z11);
            long j11 = this.f113387a;
            long j12 = (long) (j11 * 0.8d);
            long j13 = (long) (j11 * 0.2d);
            long j14 = (long) (j11 * 0.5d);
            long j15 = (long) (j11 * 0.5d);
            ValueAnimator valueAnimatorM121093i = m121093i(bVarM121092h.f113441a, bVarM121092h.f113442b, j12, false, this.f113429l);
            ValueAnimator valueAnimatorM121093i2 = m121093i(bVarM121092h.f113443c, bVarM121092h.f113444d, j12, true, this.f113429l);
            valueAnimatorM121093i2.setStartDelay(j13);
            ValueAnimator valueAnimatorM121087p = m121087p(i14, i13, j14);
            ValueAnimator valueAnimatorM121087p2 = m121087p(i13, i14, j14);
            valueAnimatorM121087p2.setStartDelay(j15);
            ((AnimatorSet) this.f113389c).playTogether(valueAnimatorM121093i, valueAnimatorM121093i2, valueAnimatorM121087p, valueAnimatorM121087p2);
        }
        return this;
    }

    @Override // com.p434rd.animation.type.C29923i
    /* renamed from: s, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C29922h mo121085m(float f11) {
        T t11 = this.f113389c;
        if (t11 != 0) {
            long j11 = (long) (f11 * this.f113387a);
            int size = ((AnimatorSet) t11).getChildAnimations().size();
            for (int i11 = 0; i11 < size; i11++) {
                ValueAnimator valueAnimator = (ValueAnimator) ((AnimatorSet) this.f113389c).getChildAnimations().get(i11);
                long startDelay = j11 - valueAnimator.getStartDelay();
                long duration = valueAnimator.getDuration();
                if (startDelay > duration) {
                    startDelay = duration;
                } else if (startDelay < 0) {
                    startDelay = 0;
                }
                if ((i11 != size - 1 || startDelay > 0) && valueAnimator.getValues() != null && valueAnimator.getValues().length > 0) {
                    valueAnimator.setCurrentPlayTime(startDelay);
                }
            }
        }
        return this;
    }

    public C29922h(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113429l = new C32350g();
    }

    /* renamed from: p */
    public final ValueAnimator m121087p(int i11, int i12, long j11) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j11);
        valueAnimatorOfInt.addUpdateListener(new a());
        return valueAnimatorOfInt;
    }

    @Override // com.p434rd.animation.type.C29923i
    /* renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C29922h mo121084j(long j11) {
        super.mo121084j(j11);
        return this;
    }
}
