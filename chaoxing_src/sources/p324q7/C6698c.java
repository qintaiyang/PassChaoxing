package p324q7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.C5133d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6698c implements InterfaceC6702g {

    /* renamed from: l */
    public static final long f20222l = 200;

    /* renamed from: a */
    public final C6701f f20223a;

    /* renamed from: b */
    public final Context f20224b;

    /* renamed from: c */
    public final InterfaceC6704i f20225c;

    /* renamed from: d */
    public final InterfaceC6705j f20226d;

    /* renamed from: e */
    public final InterfaceC6706k f20227e;

    /* renamed from: f */
    public boolean f20228f;

    /* renamed from: g */
    public boolean f20229g;

    /* renamed from: h */
    public boolean f20230h = true;

    /* renamed from: i */
    public b f20231i;

    /* renamed from: j */
    public ValueAnimator f20232j;

    /* renamed from: k */
    public ValueAnimator f20233k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.c$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C6698c.this.f20227e.mo17889c();
            ((View) C6698c.this.f20227e).setTranslationY(0.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.c$b */
    public interface b {
        /* renamed from: A4 */
        void mo17367A4(boolean z9);

        /* renamed from: h0 */
        void mo17412h0(boolean z9);

        /* renamed from: r8 */
        void mo17429r8();
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: d */
    public void mo18495d(boolean z9) {
        this.f20228f = false;
        if (this.f20230h) {
            boolean z10 = this.f20229g;
            if (!z10) {
                m22091l();
            } else {
                this.f20225c.mo17859h0(z10);
                m22094o();
            }
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: e */
    public void mo18496e(int i9, boolean z9) {
        this.f20228f = true;
        this.f20229g = false;
        if (this.f20230h) {
            int iM22092m = m22092m();
            if (!z9) {
                this.f20226d.mo17886a(iM22092m);
            }
            this.f20227e.mo17891e(iM22092m);
            this.f20227e.mo17890d();
            this.f20225c.mo17857b();
            m22095p();
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: a */
    public void mo22085a() {
        if (this.f20228f) {
            this.f20226d.mo17886a(m22092m());
        }
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: c */
    public void mo22087c(int i9) {
        if (this.f20230h && this.f20228f) {
            if (((View) this.f20226d).getMeasuredHeight() != m22092m()) {
                this.f20226d.mo17886a(-i9);
                m22096q();
            }
        }
    }

    /* renamed from: i */
    public final void m22088i() {
        final int measuredHeight = ((View) this.f20227e).getMeasuredHeight();
        if (this.f20233k == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f20233k = valueAnimator;
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            this.f20233k.setDuration(200L);
            this.f20233k.addListener(new a());
        }
        if (this.f20233k.isRunning()) {
            return;
        }
        this.f20233k.removeAllUpdateListeners();
        this.f20233k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q7.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C6698c.m22083g(this.f20218a, measuredHeight, valueAnimator2);
            }
        });
        this.f20233k.setIntValues(measuredHeight, 0);
        this.f20233k.start();
    }

    /* renamed from: j */
    public final void m22089j(final int i9) {
        if (this.f20232j == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f20232j = valueAnimator;
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            this.f20232j.setDuration(200L);
        }
        if (this.f20232j.isRunning()) {
            return;
        }
        this.f20232j.removeAllUpdateListeners();
        this.f20232j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q7.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C6698c.m22082f(this.f20220a, i9, valueAnimator2);
            }
        });
        this.f20232j.setIntValues(0, i9);
        this.f20232j.start();
    }

    /* renamed from: k */
    public void m22090k() {
        if (this.f20228f) {
            this.f20225c.mo17858c();
        }
        m22091l();
    }

    /* renamed from: l */
    public void m22091l() {
        if (this.f20228f || !this.f20229g) {
            this.f20227e.mo17889c();
            this.f20226d.close();
        } else {
            m22088i();
        }
        this.f20229g = false;
        this.f20225c.mo17859h0(false);
        this.f20227e.mo17890d();
        m22094o();
    }

    /* renamed from: m */
    public final int m22092m() {
        int iM22113g = this.f20223a.m22113g();
        return iM22113g <= 0 ? (int) C5133d.m15540a(this.f20224b, 280.0f) : iM22113g;
    }

    /* renamed from: n */
    public boolean m22093n() {
        return (this.f20228f || this.f20229g) ? false : true;
    }

    /* renamed from: o */
    public final void m22094o() {
        b bVar = this.f20231i;
        if (bVar != null) {
            bVar.mo17412h0(this.f20229g);
        }
    }

    /* renamed from: p */
    public final void m22095p() {
        b bVar = this.f20231i;
        if (bVar != null) {
            bVar.mo17367A4(this.f20229g);
        }
    }

    /* renamed from: q */
    public final void m22096q() {
        b bVar = this.f20231i;
        if (bVar != null) {
            bVar.mo17429r8();
        }
    }

    /* renamed from: s */
    public void m22098s() {
        this.f20223a.m22117l();
    }

    /* renamed from: t */
    public void m22099t(boolean z9) {
        this.f20230h = z9;
        this.f20223a.m22118n(z9);
    }

    /* renamed from: u */
    public void m22100u(b bVar) {
        this.f20231i = bVar;
    }

    public C6698c(@NonNull View view, @NonNull InterfaceC6704i interfaceC6704i, @NonNull InterfaceC6705j interfaceC6705j, @NonNull InterfaceC6706k interfaceC6706k) {
        Context context = view.getContext();
        this.f20224b = context;
        this.f20225c = interfaceC6704i;
        this.f20226d = interfaceC6705j;
        this.f20227e = interfaceC6706k;
        C6701f c6701f = new C6701f(context, view);
        this.f20223a = c6701f;
        c6701f.m22119o(this);
    }

    /* renamed from: f */
    public static /* synthetic */ void m22082f(C6698c c6698c, int i9, ValueAnimator valueAnimator) {
        c6698c.getClass();
        c6698c.f20226d.mo17886a(((Integer) valueAnimator.getAnimatedValue()).intValue());
        c6698c.m22096q();
        ((View) c6698c.f20227e).setTranslationY(i9 - r3);
    }

    /* renamed from: g */
    public static /* synthetic */ void m22083g(C6698c c6698c, int i9, ValueAnimator valueAnimator) {
        c6698c.getClass();
        c6698c.f20226d.mo17886a(((Integer) valueAnimator.getAnimatedValue()).intValue());
        ((View) c6698c.f20227e).setTranslationY(i9 - r3);
    }

    /* renamed from: r */
    public void m22097r(View view, boolean z9) {
        int iM22092m = m22092m();
        if (!z9) {
            view.measure(0, 0);
            iM22092m = view.getMeasuredHeight();
        }
        this.f20227e.mo17888b(view, iM22092m);
        if (!this.f20228f && !this.f20229g) {
            m22089j(iM22092m);
        } else {
            this.f20226d.mo17886a(iM22092m);
            ((View) this.f20227e).setTranslationY(0.0f);
        }
        this.f20229g = true;
        if (this.f20228f) {
            this.f20225c.mo17858c();
        }
        m22095p();
    }

    @Override // p324q7.InterfaceC6702g
    /* renamed from: b */
    public void mo22086b() {
    }
}
