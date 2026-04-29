package gr;

import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.reader.epub.BottomBar;
import com.chaoxing.reader.epub.C23625c2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33391k {

    /* renamed from: a */
    public Activity f127996a;

    /* renamed from: b */
    public View f127997b;

    /* renamed from: c */
    public View f127998c;

    /* renamed from: d */
    public ObjectAnimator f127999d;

    /* renamed from: f */
    public ObjectAnimator f128001f;

    /* renamed from: h */
    public ObjectAnimator f128003h;

    /* renamed from: j */
    public ObjectAnimator f128005j;

    /* renamed from: e */
    public Animator.AnimatorListener f128000e = new a();

    /* renamed from: g */
    public Animator.AnimatorListener f128002g = new b();

    /* renamed from: i */
    public Animator.AnimatorListener f128004i = new c();

    /* renamed from: k */
    public Animator.AnimatorListener f128006k = new d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gr.k$a */
    public class a extends C23625c2 {
        public a() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C33391k.this.f127997b.setTranslationY(0.0f);
            C33391k.this.f127997b.setVisibility(0);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C33391k.this.f127996a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            C33391k.this.f127997b.setVisibility(0);
            if (C33391k.this.f128001f == null || !C33391k.this.f128001f.isRunning()) {
                return;
            }
            C33391k.this.f128001f.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gr.k$b */
    public class b extends C23625c2 {
        public b() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C33391k.this.f127997b.setVisibility(8);
            C33391k.this.f127997b.setTranslationY(0.0f);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C33391k.this.f127996a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            if (C33391k.this.f127999d == null || !C33391k.this.f127999d.isRunning()) {
                return;
            }
            C33391k.this.f127999d.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gr.k$c */
    public class c extends C23625c2 {
        public c() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C33391k.this.f127998c.setTranslationY(0.0f);
            C33391k.this.f127998c.setVisibility(0);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C33391k.this.f127996a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            C33391k.this.f127998c.setVisibility(0);
            if (C33391k.this.f127998c instanceof BottomBar) {
                ((BottomBar) C33391k.this.f127998c).m94936I();
            }
            if (C33391k.this.f128005j == null || !C33391k.this.f128005j.isRunning()) {
                return;
            }
            C33391k.this.f128005j.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gr.k$d */
    public class d extends C23625c2 {
        public d() {
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C33391k.this.f127998c.setVisibility(8);
            C33391k.this.f127998c.setTranslationY(0.0f);
        }

        @Override // com.chaoxing.reader.epub.C23625c2, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C33391k.this.f127996a.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(null);
            if (C33391k.this.f128003h == null || !C33391k.this.f128003h.isRunning()) {
                return;
            }
            C33391k.this.f128003h.cancel();
        }
    }

    /* renamed from: h */
    public void m135317h() {
        ObjectAnimator objectAnimator = this.f127999d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f128003h;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (this.f127997b.getVisibility() == 0) {
            if (this.f128001f == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f127997b, "translationY", 0.0f, -r0.getBottom());
                this.f128001f = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(this.f127996a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f128001f.addListener(this.f128002g);
            }
            if (!this.f128001f.isRunning()) {
                this.f128001f.start();
            }
        }
        if (this.f127998c.getVisibility() == 0) {
            if (this.f128005j == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f127998c, "translationY", 0.0f, ((ViewGroup) this.f127998c.getParent()).getHeight() - this.f127998c.getTop());
                this.f128005j = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(this.f127996a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f128005j.addListener(this.f128006k);
            }
            if (this.f128005j.isRunning()) {
                return;
            }
            this.f128005j.start();
        }
    }

    /* renamed from: i */
    public void m135318i() {
        ObjectAnimator objectAnimator = this.f128001f;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f128005j;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        if (this.f127997b.getVisibility() != 0) {
            if (this.f127999d == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f127997b, "translationY", -(this.f127997b.getTop() + this.f127997b.getHeight()), 0.0f);
                this.f127999d = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(this.f127996a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f127999d.addListener(this.f128000e);
            }
            if (!this.f127999d.isRunning()) {
                this.f127999d.start();
            }
        }
        if (this.f127998c.getVisibility() != 0) {
            if (this.f128003h == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f127998c, "translationY", ((ViewGroup) this.f127998c.getParent()).getHeight() - this.f127998c.getTop(), 0.0f);
                this.f128003h = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(this.f127996a.getResources().getInteger(R.integer.config_shortAnimTime));
                this.f128003h.addListener(this.f128004i);
            }
            if (this.f128003h.isRunning()) {
                return;
            }
            this.f128003h.start();
        }
    }

    /* renamed from: j */
    public void m135319j() {
        if (this.f127997b.getVisibility() == 0 || this.f127998c.getVisibility() == 0) {
            m135317h();
        } else {
            m135318i();
        }
    }

    public C33391k(Activity activity, View toolbar, View bottomBar) {
        this.f127996a = activity;
        this.f127997b = toolbar;
        this.f127998c = bottomBar;
    }
}
