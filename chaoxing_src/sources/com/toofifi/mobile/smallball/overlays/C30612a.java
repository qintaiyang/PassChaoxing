package com.toofifi.mobile.smallball.overlays;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.WindowManager;
import com.toofifi.mobile.smallball.overlays.FloatingActionButton;
import z20.InterfaceC41844a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.smallball.overlays.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30612a {

    /* renamed from: a */
    public InterfaceC41844a f116885a;

    /* renamed from: b */
    public int f116886b;

    /* renamed from: c */
    public int f116887c;

    /* renamed from: d */
    public int f116888d;

    /* renamed from: e */
    public int f116889e;

    /* renamed from: f */
    public int f116890f;

    /* renamed from: g */
    public int f116891g;

    /* renamed from: h */
    public int f116892h;

    /* renamed from: i */
    public float f116893i;

    /* renamed from: j */
    public float f116894j;

    /* renamed from: k */
    public FloatingActionButton f116895k;

    /* renamed from: l */
    public int f116896l = 0;

    /* renamed from: m */
    public int f116897m = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.overlays.a$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ WindowManager.LayoutParams f116898a;

        public a(WindowManager.LayoutParams layoutParams) {
            this.f116898a = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C30612a.this.f116896l = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.f116898a.width = C30612a.this.f116896l > 0 ? C30612a.this.f116896l : C30612a.this.f116887c;
            this.f116898a.height = C30612a.this.f116897m > 0 ? C30612a.this.f116897m : C30612a.this.f116889e;
            C30612a.this.f116895k.getWindowManager().updateViewLayout(C30612a.this.f116895k, this.f116898a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.overlays.a$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ WindowManager.LayoutParams f116900a;

        public b(WindowManager.LayoutParams layoutParams) {
            this.f116900a = layoutParams;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C30612a.this.f116897m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            this.f116900a.width = C30612a.this.f116896l > 0 ? C30612a.this.f116896l : C30612a.this.f116887c;
            this.f116900a.height = C30612a.this.f116897m > 0 ? C30612a.this.f116897m : C30612a.this.f116889e;
            C30612a.this.f116895k.getWindowManager().updateViewLayout(C30612a.this.f116895k, this.f116900a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.smallball.overlays.a$c */
    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C30612a.this.f116885a != null) {
                C30612a.this.f116885a.mo124200a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: e */
    public void m124223e() throws Resources.NotFoundException {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f116887c, this.f116888d);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.f116889e, this.f116890f);
        this.f116895k.m124203b(this.f116888d, this.f116890f);
        WindowManager.LayoutParams layoutParamsM124208a = FloatingActionButton.C30611a.m124208a(this.f116895k.getContext());
        layoutParamsM124208a.x = this.f116895k.getParamX();
        layoutParamsM124208a.y = this.f116895k.getParamY();
        valueAnimatorOfInt.addUpdateListener(new a(layoutParamsM124208a));
        valueAnimatorOfInt2.addUpdateListener(new b(layoutParamsM124208a));
        GradientDrawable gradientDrawable = (GradientDrawable) this.f116895k.getContentView().getBackground();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, "color", this.f116891g, this.f116892h);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(gradientDrawable, "cornerRadius", this.f116893i, this.f116894j);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(this.f116886b);
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, objectAnimatorOfInt, objectAnimatorOfFloat);
        animatorSet.addListener(new c());
        animatorSet.start();
    }

    /* renamed from: f */
    public void m124224f(float f11) {
        this.f116893i = f11;
    }

    /* renamed from: g */
    public void m124225g(int i11) {
        this.f116886b = i11;
    }

    /* renamed from: h */
    public void m124226h(InterfaceC41844a interfaceC41844a) {
        this.f116885a = interfaceC41844a;
    }

    /* renamed from: k */
    public void m124227k(float f11) {
        this.f116894j = f11;
    }

    /* renamed from: l */
    public void m124228l(int i11) {
        this.f116891g = i11;
    }

    /* renamed from: n */
    public void m124229n(int i11) {
        this.f116887c = i11;
    }

    /* renamed from: p */
    public void m124230p(int i11) {
        this.f116892h = i11;
    }

    /* renamed from: q */
    public void m124231q(int i11) {
        this.f116888d = i11;
    }

    /* renamed from: r */
    public void m124232r(int i11) {
        this.f116889e = i11;
    }

    /* renamed from: s */
    public void m124233s(int i11) {
        this.f116890f = i11;
    }

    public C30612a(FloatingActionButton floatingActionButton) {
        this.f116895k = floatingActionButton;
    }
}
