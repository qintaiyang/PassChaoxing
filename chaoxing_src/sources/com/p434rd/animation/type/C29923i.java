package com.p434rd.animation.type;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import d00.C32351h;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rd.animation.type.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29923i extends AbstractC29915a<AnimatorSet> {

    /* renamed from: e */
    public int f113431e;

    /* renamed from: f */
    public int f113432f;

    /* renamed from: g */
    public int f113433g;

    /* renamed from: h */
    public boolean f113434h;

    /* renamed from: i */
    public int f113435i;

    /* renamed from: j */
    public int f113436j;

    /* renamed from: k */
    public C32351h f113437k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.i$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ C32351h f113438a;

        /* renamed from: b */
        public final /* synthetic */ boolean f113439b;

        public a(C32351h c32351h, boolean z11) {
            this.f113438a = c32351h;
            this.f113439b = z11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C29923i.this.m121095l(this.f113438a, valueAnimator, this.f113439b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.i$b */
    public class b {

        /* renamed from: a */
        public final int f113441a;

        /* renamed from: b */
        public final int f113442b;

        /* renamed from: c */
        public final int f113443c;

        /* renamed from: d */
        public final int f113444d;

        public b(int i11, int i12, int i13, int i14) {
            this.f113441a = i11;
            this.f113442b = i12;
            this.f113443c = i13;
            this.f113444d = i14;
        }
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    @NonNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AnimatorSet mo121038a() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    @NonNull
    /* renamed from: h */
    public b m121092h(boolean z11) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (z11) {
            int i15 = this.f113431e;
            int i16 = this.f113433g;
            i11 = i15 + i16;
            int i17 = this.f113432f;
            i12 = i17 + i16;
            i13 = i15 - i16;
            i14 = i17 - i16;
        } else {
            int i18 = this.f113431e;
            int i19 = this.f113433g;
            i11 = i18 - i19;
            int i21 = this.f113432f;
            i12 = i21 - i19;
            i13 = i18 + i19;
            i14 = i21 + i19;
        }
        return new b(i11, i12, i13, i14);
    }

    /* renamed from: k */
    public boolean m121094k(int i11, int i12, int i13, boolean z11) {
        return (this.f113431e == i11 && this.f113432f == i12 && this.f113433g == i13 && this.f113434h == z11) ? false : true;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: m */
    public C29923i mo121085m(float f11) {
        T t11 = this.f113389c;
        if (t11 != 0) {
            long j11 = (long) (f11 * this.f113387a);
            Iterator<Animator> it = ((AnimatorSet) t11).getChildAnimations().iterator();
            while (it.hasNext()) {
                ValueAnimator valueAnimator = (ValueAnimator) it.next();
                long duration = valueAnimator.getDuration();
                if (j11 <= duration) {
                    duration = j11;
                }
                valueAnimator.setCurrentPlayTime(duration);
                j11 -= duration;
            }
        }
        return this;
    }

    public C29923i(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113437k = new C32351h();
    }

    /* renamed from: i */
    public ValueAnimator m121093i(int i11, int i12, long j11, boolean z11, C32351h c32351h) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j11);
        valueAnimatorOfInt.addUpdateListener(new a(c32351h, z11));
        return valueAnimatorOfInt;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: j */
    public C29923i mo121084j(long j11) {
        super.mo121084j(j11);
        return this;
    }

    /* renamed from: l */
    public final void m121095l(@NonNull C32351h c32351h, @NonNull ValueAnimator valueAnimator, boolean z11) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (this.f113434h) {
            if (!z11) {
                c32351h.m131831c(iIntValue);
            } else {
                c32351h.m131832d(iIntValue);
            }
        } else if (!z11) {
            c32351h.m131832d(iIntValue);
        } else {
            c32351h.m131831c(iIntValue);
        }
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(c32351h);
        }
    }

    /* renamed from: n */
    public C29923i mo121086n(int i11, int i12, int i13, boolean z11) {
        if (m121094k(i11, i12, i13, z11)) {
            this.f113389c = mo121038a();
            this.f113431e = i11;
            this.f113432f = i12;
            this.f113433g = i13;
            this.f113434h = z11;
            int i14 = i11 - i13;
            this.f113435i = i14;
            this.f113436j = i11 + i13;
            this.f113437k.m131832d(i14);
            this.f113437k.m131831c(this.f113436j);
            b bVarM121092h = m121092h(z11);
            long j11 = this.f113387a / 2;
            ((AnimatorSet) this.f113389c).playSequentially(m121093i(bVarM121092h.f113441a, bVarM121092h.f113442b, j11, false, this.f113437k), m121093i(bVarM121092h.f113443c, bVarM121092h.f113444d, j11, true, this.f113437k));
            return this;
        }
        return this;
    }
}
