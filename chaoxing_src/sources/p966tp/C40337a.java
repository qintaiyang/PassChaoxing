package p966tp;

import android.animation.Animator;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40337a {

    /* renamed from: f */
    public static final Interpolator f146952f = new LinearInterpolator();

    /* renamed from: a */
    public View f146953a;

    /* renamed from: b */
    public boolean f146954b;

    /* renamed from: c */
    public c f146955c;

    /* renamed from: d */
    public int f146956d = 1;

    /* renamed from: e */
    public b f146957e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tp.a$b */
    public interface b {
        /* renamed from: a */
        void mo93632a(int state);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tp.a$c */
    public class c implements Animator.AnimatorListener {

        /* renamed from: a */
        public boolean f146958a;

        public c() {
        }

        /* renamed from: a */
        public void m163787a(boolean isShow) {
            this.f146958a = isShow;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C40337a.this.f146954b = false;
            C40337a.this.m163782c(this.f146958a ? 1 : 0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C40337a.this.f146954b = false;
            C40337a.this.m163782c(this.f146958a ? 1 : 0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            C40337a.this.f146954b = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }
    }

    /* renamed from: c */
    public final void m163782c(int state) {
        if (state != this.f146956d) {
            this.f146956d = state;
            b bVar = this.f146957e;
            if (bVar != null) {
                bVar.mo93632a(state);
            }
        }
    }

    /* renamed from: d */
    public int m163783d() {
        return this.f146956d;
    }

    /* renamed from: e */
    public void m163784e(float dy2) {
        View view = this.f146953a;
        if (view == null || this.f146954b) {
            return;
        }
        float translationY = view.getTranslationY();
        if (dy2 < 0.0f) {
            if (translationY <= 0.0f) {
                float fMin = Math.min(0.0f, translationY - dy2);
                if (fMin != translationY) {
                    this.f146953a.setTranslationY(fMin);
                    m163782c(fMin <= ((float) (-this.f146953a.getMeasuredHeight())) ? 0 : 1);
                    return;
                }
                return;
            }
            return;
        }
        float f11 = -this.f146953a.getMeasuredHeight();
        if (translationY >= f11) {
            float fMax = Math.max(f11, translationY - dy2);
            if (fMax != translationY) {
                this.f146953a.setTranslationY(fMax);
                m163782c(fMax <= f11 ? 0 : 1);
            }
        }
    }

    /* renamed from: f */
    public void m163785f(b listener) {
        this.f146957e = listener;
    }

    /* renamed from: g */
    public void m163786g() {
        View view = this.f146953a;
        if (view == null || this.f146954b) {
            return;
        }
        float translationY = view.getTranslationY();
        int measuredHeight = this.f146953a.getMeasuredHeight();
        if (translationY < 0.0f) {
            float f11 = -measuredHeight;
            if (translationY > f11) {
                boolean z11 = Math.abs(translationY) < ((float) measuredHeight) / 2.0f;
                float f12 = z11 ? 0.0f : f11;
                if (this.f146955c == null) {
                    this.f146955c = new c();
                }
                this.f146955c.m163787a(z11);
                this.f146953a.animate().setInterpolator(f146952f).setDuration(300L).translationY(f12).setListener(this.f146955c).start();
            }
        }
    }

    public C40337a(View toolbar) {
        this.f146953a = toolbar;
    }
}
