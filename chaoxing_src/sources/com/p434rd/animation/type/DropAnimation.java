package com.p434rd.animation.type;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.NonNull;
import b00.C2835b;
import d00.C32345b;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DropAnimation extends AbstractC29915a<AnimatorSet> {

    /* renamed from: e */
    public int f113377e;

    /* renamed from: f */
    public int f113378f;

    /* renamed from: g */
    public int f113379g;

    /* renamed from: h */
    public int f113380h;

    /* renamed from: i */
    public int f113381i;

    /* renamed from: j */
    public C32345b f113382j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimationType {
        Width,
        Height,
        Radius
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.DropAnimation$a */
    public class C29913a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ AnimationType f113383a;

        public C29913a(AnimationType animationType) {
            this.f113383a = animationType;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DropAnimation.this.m121045k(valueAnimator, this.f113383a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rd.animation.type.DropAnimation$b */
    public static /* synthetic */ class C29914b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113385a;

        static {
            int[] iArr = new int[AnimationType.values().length];
            f113385a = iArr;
            try {
                iArr[AnimationType.Width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113385a[AnimationType.Height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113385a[AnimationType.Radius.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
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

    /* renamed from: j */
    public final boolean m121044j(int i11, int i12, int i13, int i14, int i15) {
        return (this.f113377e == i11 && this.f113378f == i12 && this.f113379g == i13 && this.f113380h == i14 && this.f113381i == i15) ? false : true;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public DropAnimation mo121085m(float f11) {
        T t11 = this.f113389c;
        if (t11 != 0) {
            long j11 = (long) (f11 * this.f113387a);
            Iterator<Animator> it = ((AnimatorSet) t11).getChildAnimations().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                ValueAnimator valueAnimator = (ValueAnimator) it.next();
                long duration = valueAnimator.getDuration();
                long j12 = z11 ? j11 - duration : j11;
                if (j12 >= 0) {
                    if (j12 >= duration) {
                        j12 = duration;
                    }
                    if (valueAnimator.getValues() != null && valueAnimator.getValues().length > 0) {
                        valueAnimator.setCurrentPlayTime(j12);
                    }
                    if (!z11 && duration >= this.f113387a) {
                        z11 = true;
                    }
                }
            }
        }
        return this;
    }

    public DropAnimation(@NonNull C2835b.a aVar) {
        super(aVar);
        this.f113382j = new C32345b();
    }

    /* renamed from: h */
    public final ValueAnimator m121042h(int i11, int i12, long j11, AnimationType animationType) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i12);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j11);
        valueAnimatorOfInt.addUpdateListener(new C29913a(animationType));
        return valueAnimatorOfInt;
    }

    @Override // com.p434rd.animation.type.AbstractC29915a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public DropAnimation mo121084j(long j11) {
        super.mo121084j(j11);
        return this;
    }

    /* renamed from: k */
    public final void m121045k(@NonNull ValueAnimator valueAnimator, @NonNull AnimationType animationType) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i11 = C29914b.f113385a[animationType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    this.f113382j.m131807e(iIntValue);
                }
            } else {
                this.f113382j.m131806d(iIntValue);
            }
        } else {
            this.f113382j.m131808f(iIntValue);
        }
        C2835b.a aVar = this.f113388b;
        if (aVar != null) {
            aVar.mo3084a(this.f113382j);
        }
    }

    /* renamed from: m */
    public DropAnimation m121047m(int i11, int i12, int i13, int i14, int i15) {
        if (m121044j(i11, i12, i13, i14, i15)) {
            this.f113389c = mo121038a();
            this.f113377e = i11;
            this.f113378f = i12;
            this.f113379g = i13;
            this.f113380h = i14;
            this.f113381i = i15;
            int i16 = (int) (i15 / 1.5d);
            long j11 = this.f113387a;
            long j12 = j11 / 2;
            ValueAnimator valueAnimatorM121042h = m121042h(i11, i12, j11, AnimationType.Width);
            AnimationType animationType = AnimationType.Height;
            ValueAnimator valueAnimatorM121042h2 = m121042h(i13, i14, j12, animationType);
            AnimationType animationType2 = AnimationType.Radius;
            ValueAnimator valueAnimatorM121042h3 = m121042h(i15, i16, j12, animationType2);
            ((AnimatorSet) this.f113389c).play(valueAnimatorM121042h2).with(valueAnimatorM121042h3).with(valueAnimatorM121042h).before(m121042h(i14, i13, j12, animationType)).before(m121042h(i16, i15, j12, animationType2));
            return this;
        }
        return this;
    }
}
