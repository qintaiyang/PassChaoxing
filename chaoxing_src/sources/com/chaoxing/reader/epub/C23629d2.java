package com.chaoxing.reader.epub;

import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.reader.util.C23881f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23629d2 {

    /* renamed from: a */
    public final Activity f87989a;

    /* renamed from: b */
    public final View f87990b;

    /* renamed from: c */
    public final View f87991c;

    /* renamed from: d */
    public f f87992d;

    /* renamed from: f */
    public ObjectAnimator f87994f;

    /* renamed from: h */
    public ObjectAnimator f87996h;

    /* renamed from: j */
    public ObjectAnimator f87998j;

    /* renamed from: l */
    public ObjectAnimator f88000l;

    /* renamed from: e */
    public final View.OnSystemUiVisibilityChangeListener f87993e = new a();

    /* renamed from: g */
    public final Animator.AnimatorListener f87995g = new b();

    /* renamed from: i */
    public Animator.AnimatorListener f87997i = new c();

    /* renamed from: k */
    public Animator.AnimatorListener f87999k = new d();

    /* renamed from: m */
    public Animator.AnimatorListener f88001m = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.d2$a */
    public class a implements View.OnSystemUiVisibilityChangeListener {
        public a() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int visibility) {
            C23629d2.this.f87990b.setVisibility(visibility);
            C23629d2.this.f87991c.setVisibility(visibility);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.d2$b */
    public class b extends C23625c2 {
        public b() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C23629d2.this.f87990b.setTranslationY(0.0f);
            C23629d2.this.f87990b.setVisibility(0);
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(C23629d2.this.f87993e);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            C23881f.m97066y(C23629d2.this.f87989a, true, C23629d2.this.f87992d != null ? C23629d2.this.f87992d.mo95482a() : false);
            C23629d2.this.f87990b.setVisibility(0);
            if (C23629d2.this.f87996h == null || !C23629d2.this.f87996h.isRunning()) {
                return;
            }
            C23629d2.this.f87996h.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.d2$c */
    public class c extends C23625c2 {
        public c() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C23629d2.this.f87990b.setVisibility(8);
            C23629d2.this.f87990b.setTranslationY(0.0f);
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(C23629d2.this.f87993e);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            C23881f.m97066y(C23629d2.this.f87989a, false, C23629d2.this.f87992d != null ? C23629d2.this.f87992d.mo95482a() : false);
            if (C23629d2.this.f87994f == null || !C23629d2.this.f87994f.isRunning()) {
                return;
            }
            C23629d2.this.f87994f.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.d2$d */
    public class d extends C23625c2 {
        public d() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C23629d2.this.f87991c.setTranslationY(0.0f);
            C23629d2.this.f87991c.setVisibility(0);
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(C23629d2.this.f87993e);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            C23881f.m97066y(C23629d2.this.f87989a, true, C23629d2.this.f87992d != null ? C23629d2.this.f87992d.mo95482a() : false);
            C23629d2.this.f87991c.setVisibility(0);
            if (C23629d2.this.f87991c instanceof BottomBar) {
                ((BottomBar) C23629d2.this.f87991c).m94936I();
            }
            if (C23629d2.this.f88000l == null || !C23629d2.this.f88000l.isRunning()) {
                return;
            }
            C23629d2.this.f88000l.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.d2$e */
    public class e extends C23625c2 {
        public e() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C23629d2.this.f87991c.setVisibility(8);
            C23629d2.this.f87991c.setTranslationY(0.0f);
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(C23629d2.this.f87993e);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C23629d2.this.f87989a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            C23881f.m97066y(C23629d2.this.f87989a, false, C23629d2.this.f87992d != null ? C23629d2.this.f87992d.mo95482a() : false);
            if (C23629d2.this.f87998j == null || !C23629d2.this.f87998j.isRunning()) {
                return;
            }
            C23629d2.this.f87998j.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.d2$f */
    public interface f {
        /* renamed from: a */
        boolean mo95482a();
    }

    /* renamed from: j */
    public void m95477j() {
        ObjectAnimator objectAnimator = this.f87994f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f87998j;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (this.f87990b.getVisibility() == 0) {
            if (this.f87996h == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f87990b, "translationY", 0.0f, -r0.getBottom());
                this.f87996h = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(this.f87989a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f87996h.addListener(this.f87997i);
            }
            if (!this.f87996h.isRunning()) {
                this.f87996h.start();
            }
        }
        if (this.f87991c.getVisibility() == 0) {
            if (this.f88000l == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f87991c, "translationY", 0.0f, ((ViewGroup) this.f87991c.getParent()).getHeight() - this.f87991c.getTop());
                this.f88000l = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(this.f87989a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f88000l.addListener(this.f88001m);
            }
            if (this.f88000l.isRunning()) {
                return;
            }
            this.f88000l.start();
        }
    }

    /* renamed from: k */
    public boolean m95478k() {
        return this.f87990b.getVisibility() == 0 && this.f87991c.getVisibility() == 0;
    }

    /* renamed from: l */
    public void m95479l(f nightModeCheckCallback) {
        this.f87992d = nightModeCheckCallback;
    }

    /* renamed from: m */
    public void m95480m() {
        ObjectAnimator objectAnimator = this.f87996h;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f88000l;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (this.f87990b.getVisibility() != 0) {
            if (this.f87994f == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f87990b, "translationY", -(this.f87990b.getTop() + this.f87990b.getHeight()), 0.0f);
                this.f87994f = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(this.f87989a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f87994f.addListener(this.f87995g);
            }
            if (!this.f87994f.isRunning()) {
                this.f87994f.start();
            }
        }
        if (this.f87991c.getVisibility() != 0) {
            if (this.f87998j == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f87991c, "translationY", ((ViewGroup) this.f87991c.getParent()).getHeight() - this.f87991c.getTop(), 0.0f);
                this.f87998j = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(this.f87989a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f87998j.addListener(this.f87999k);
            }
            if (this.f87998j.isRunning()) {
                return;
            }
            this.f87998j.start();
        }
    }

    /* renamed from: n */
    public void m95481n() {
        if (this.f87990b.getVisibility() == 0 || this.f87991c.getVisibility() == 0) {
            m95477j();
        } else {
            m95480m();
        }
    }

    public C23629d2(Activity activity, View toolbar, View bottomBar) {
        this.f87989a = activity;
        this.f87990b = toolbar;
        this.f87991c = bottomBar;
        bottomBar.setVisibility(8);
        toolbar.setVisibility(8);
    }
}
