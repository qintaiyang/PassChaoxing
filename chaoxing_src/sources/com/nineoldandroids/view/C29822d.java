package com.nineoldandroids.view;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
import tz.AbstractC40389a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.nineoldandroids.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29822d extends AbstractC29820b {

    /* renamed from: c */
    public static final long f113016c = -1;

    /* renamed from: b */
    public final WeakReference<ViewPropertyAnimator> f113017b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.d$a */
    public class a implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40389a.a f113018a;

        public a(AbstractC40389a.a aVar) {
            this.f113018a = aVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f113018a.mo120738c(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f113018a.mo120736a(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.f113018a.mo120737b(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f113018a.mo120740e(null);
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: A */
    public AbstractC29820b mo120696A(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.xBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: B */
    public AbstractC29820b mo120697B(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.y(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: C */
    public AbstractC29820b mo120698C(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.yBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: a */
    public AbstractC29820b mo120699a(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.alpha(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: b */
    public AbstractC29820b mo120700b(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.alphaBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: d */
    public void mo120701d() {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: e */
    public long mo120702e() {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            return viewPropertyAnimator.getDuration();
        }
        return -1L;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: f */
    public long mo120703f() {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            return viewPropertyAnimator.getStartDelay();
        }
        return -1L;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: g */
    public AbstractC29820b mo120704g(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotation(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: h */
    public AbstractC29820b mo120705h(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: i */
    public AbstractC29820b mo120706i(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationX(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: j */
    public AbstractC29820b mo120707j(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationXBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: k */
    public AbstractC29820b mo120708k(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationY(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: l */
    public AbstractC29820b mo120709l(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.rotationYBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: m */
    public AbstractC29820b mo120710m(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleX(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: n */
    public AbstractC29820b mo120711n(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleXBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: o */
    public AbstractC29820b mo120712o(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleY(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: p */
    public AbstractC29820b mo120713p(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.scaleYBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: q */
    public AbstractC29820b mo120714q(long j11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setDuration(j11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: r */
    public AbstractC29820b mo120715r(Interpolator interpolator) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setInterpolator(interpolator);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: s */
    public AbstractC29820b mo120716s(AbstractC40389a.a aVar) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            if (aVar == null) {
                viewPropertyAnimator.setListener(null);
                return this;
            }
            viewPropertyAnimator.setListener(new a(aVar));
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: t */
    public AbstractC29820b mo120717t(long j11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setStartDelay(j11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: u */
    public void mo120718u() {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.start();
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: v */
    public AbstractC29820b mo120719v(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationX(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: w */
    public AbstractC29820b mo120720w(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationXBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: x */
    public AbstractC29820b mo120721x(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationY(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: y */
    public AbstractC29820b mo120722y(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.translationYBy(f11);
        }
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: z */
    public AbstractC29820b mo120723z(float f11) {
        ViewPropertyAnimator viewPropertyAnimator = this.f113017b.get();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.x(f11);
        }
        return this;
    }

    public C29822d(View view) {
        this.f113017b = new WeakReference<>(view.animate());
    }
}
