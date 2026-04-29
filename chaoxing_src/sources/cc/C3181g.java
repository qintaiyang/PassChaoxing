package cc;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cc.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3181g {

    /* renamed from: a */
    public View f3866a;

    /* renamed from: b */
    public View f3867b;

    /* renamed from: c */
    public ObjectAnimator f3868c;

    /* renamed from: d */
    public ObjectAnimator f3869d;

    /* renamed from: e */
    public ObjectAnimator f3870e;

    /* renamed from: f */
    public ObjectAnimator f3871f;

    /* renamed from: g */
    public final Animator.AnimatorListener f3872g = new a();

    /* renamed from: h */
    public final Animator.AnimatorListener f3873h = new b();

    /* renamed from: i */
    public final Animator.AnimatorListener f3874i = new c();

    /* renamed from: j */
    public final Animator.AnimatorListener f3875j = new d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.g$a */
    public class a extends e {
        public a() {
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3181g.this.f3866a.setTranslationY(0.0f);
            C3181g.this.f3866a.setVisibility(0);
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3181g.this.f3866a.setVisibility(0);
            if (C3181g.this.f3870e == null || !C3181g.this.f3870e.isRunning()) {
                return;
            }
            C3181g.this.f3870e.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.g$b */
    public class b extends e {
        public b() {
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3181g.this.f3866a.setVisibility(8);
            C3181g.this.f3866a.setTranslationY(0.0f);
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C3181g.this.f3868c == null || !C3181g.this.f3868c.isRunning()) {
                return;
            }
            C3181g.this.f3868c.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.g$c */
    public class c extends e {
        public c() {
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3181g.this.f3867b.setTranslationY(0.0f);
            C3181g.this.f3867b.setVisibility(0);
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3181g.this.f3867b.setVisibility(0);
            if (C3181g.this.f3871f == null || !C3181g.this.f3871f.isRunning()) {
                return;
            }
            C3181g.this.f3871f.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.g$d */
    public class d extends e {
        public d() {
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3181g.this.f3867b.setVisibility(8);
            C3181g.this.f3867b.setTranslationY(0.0f);
        }

        @Override // cc.C3181g.e, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C3181g.this.f3869d == null || !C3181g.this.f3869d.isRunning()) {
                return;
            }
            C3181g.this.f3869d.cancel();
        }
    }

    /* renamed from: g */
    public void m5461g() {
        ObjectAnimator objectAnimator = this.f3868c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f3869d;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (this.f3866a.getVisibility() == 0) {
            if (this.f3870e == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f3866a, "translationY", 0.0f, -r0.getBottom());
                this.f3870e = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(100L);
                this.f3870e.addListener(this.f3873h);
            }
            if (!this.f3870e.isRunning()) {
                this.f3870e.start();
            }
        }
        if (this.f3867b.getVisibility() == 0) {
            if (this.f3871f == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f3867b, "translationY", 0.0f, ((ViewGroup) this.f3867b.getParent()).getHeight() - this.f3867b.getTop());
                this.f3871f = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(200L);
                this.f3871f.addListener(this.f3875j);
            }
            if (this.f3871f.isRunning()) {
                return;
            }
            this.f3871f.start();
        }
    }

    /* renamed from: h */
    public void m5462h() {
        ObjectAnimator objectAnimator = this.f3870e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f3871f;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (this.f3866a.getVisibility() != 0) {
            if (this.f3868c == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f3866a, "translationY", -(this.f3866a.getTop() + this.f3866a.getHeight()), 0.0f);
                this.f3868c = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(100L);
                this.f3868c.addListener(this.f3872g);
            }
            if (!this.f3868c.isRunning()) {
                this.f3868c.start();
            }
        }
        if (this.f3867b.getVisibility() != 0) {
            if (this.f3869d == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f3867b, "translationY", ((ViewGroup) this.f3867b.getParent()).getHeight() - this.f3867b.getTop(), 0.0f);
                this.f3869d = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(200L);
                this.f3869d.addListener(this.f3874i);
            }
            if (this.f3869d.isRunning()) {
                return;
            }
            this.f3869d.start();
        }
    }

    /* renamed from: i */
    public void m5463i() {
        if (this.f3866a.getVisibility() == 0 || this.f3867b.getVisibility() == 0) {
            m5461g();
        } else {
            m5462h();
        }
    }

    public C3181g(View view, View view2) {
        this.f3866a = view;
        this.f3867b = view2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cc.g$e */
    public static class e implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
