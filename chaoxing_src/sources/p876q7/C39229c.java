package p876q7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.C5659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39229c implements InterfaceC39233g {

    /* renamed from: l */
    public static final long f142546l = 200;

    /* renamed from: a */
    public final C39232f f142547a;

    /* renamed from: b */
    public final Context f142548b;

    /* renamed from: c */
    public final InterfaceC39235i f142549c;

    /* renamed from: d */
    public final InterfaceC39236j f142550d;

    /* renamed from: e */
    public final InterfaceC39237k f142551e;

    /* renamed from: f */
    public boolean f142552f;

    /* renamed from: g */
    public boolean f142553g;

    /* renamed from: h */
    public boolean f142554h = true;

    /* renamed from: i */
    public b f142555i;

    /* renamed from: j */
    public ValueAnimator f142556j;

    /* renamed from: k */
    public ValueAnimator f142557k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.c$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C39229c.this.f142551e.mo21140c();
            ((View) C39229c.this.f142551e).setTranslationY(0.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q7.c$b */
    public interface b {
        /* renamed from: A4 */
        void mo20626A4(boolean z11);

        /* renamed from: h0 */
        void mo20671h0(boolean z11);

        /* renamed from: r8 */
        void mo20688r8();
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: d */
    public void mo21743d(boolean z11) {
        this.f142552f = false;
        if (this.f142554h) {
            boolean z12 = this.f142553g;
            if (!z12) {
                m159641l();
            } else {
                this.f142549c.mo21110h0(z12);
                m159644o();
            }
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: e */
    public void mo21744e(int i11, boolean z11) {
        this.f142552f = true;
        this.f142553g = false;
        if (this.f142554h) {
            int iM159642m = m159642m();
            if (!z11) {
                this.f142550d.mo21137a(iM159642m);
            }
            this.f142551e.mo21142e(iM159642m);
            this.f142551e.mo21141d();
            this.f142549c.mo21108b();
            m159645p();
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: a */
    public void mo159635a() {
        if (this.f142552f) {
            this.f142550d.mo21137a(m159642m());
        }
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: c */
    public void mo159637c(int i11) {
        if (this.f142554h && this.f142552f) {
            if (((View) this.f142550d).getMeasuredHeight() != m159642m()) {
                this.f142550d.mo21137a(-i11);
                m159646q();
            }
        }
    }

    /* renamed from: i */
    public final void m159638i() {
        final int measuredHeight = ((View) this.f142551e).getMeasuredHeight();
        if (this.f142557k == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f142557k = valueAnimator;
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            this.f142557k.setDuration(200L);
            this.f142557k.addListener(new a());
        }
        if (this.f142557k.isRunning()) {
            return;
        }
        this.f142557k.removeAllUpdateListeners();
        this.f142557k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q7.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C39229c.m159633g(this.f142542a, measuredHeight, valueAnimator2);
            }
        });
        this.f142557k.setIntValues(measuredHeight, 0);
        this.f142557k.start();
    }

    /* renamed from: j */
    public final void m159639j(final int i11) {
        if (this.f142556j == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f142556j = valueAnimator;
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            this.f142556j.setDuration(200L);
        }
        if (this.f142556j.isRunning()) {
            return;
        }
        this.f142556j.removeAllUpdateListeners();
        this.f142556j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q7.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C39229c.m159632f(this.f142544a, i11, valueAnimator2);
            }
        });
        this.f142556j.setIntValues(0, i11);
        this.f142556j.start();
    }

    /* renamed from: k */
    public void m159640k() {
        if (this.f142552f) {
            this.f142549c.mo21109c();
        }
        m159641l();
    }

    /* renamed from: l */
    public void m159641l() {
        if (this.f142552f || !this.f142553g) {
            this.f142551e.mo21140c();
            this.f142550d.close();
        } else {
            m159638i();
        }
        this.f142553g = false;
        this.f142549c.mo21110h0(false);
        this.f142551e.mo21141d();
        m159644o();
    }

    /* renamed from: m */
    public final int m159642m() {
        int iM159663g = this.f142547a.m159663g();
        return iM159663g <= 0 ? (int) C5659d.m18810a(this.f142548b, 280.0f) : iM159663g;
    }

    /* renamed from: n */
    public boolean m159643n() {
        return (this.f142552f || this.f142553g) ? false : true;
    }

    /* renamed from: o */
    public final void m159644o() {
        b bVar = this.f142555i;
        if (bVar != null) {
            bVar.mo20671h0(this.f142553g);
        }
    }

    /* renamed from: p */
    public final void m159645p() {
        b bVar = this.f142555i;
        if (bVar != null) {
            bVar.mo20626A4(this.f142553g);
        }
    }

    /* renamed from: q */
    public final void m159646q() {
        b bVar = this.f142555i;
        if (bVar != null) {
            bVar.mo20688r8();
        }
    }

    /* renamed from: s */
    public void m159648s() {
        this.f142547a.m159667l();
    }

    /* renamed from: t */
    public void m159649t(boolean z11) {
        this.f142554h = z11;
        this.f142547a.m159668n(z11);
    }

    /* renamed from: u */
    public void m159650u(b bVar) {
        this.f142555i = bVar;
    }

    public C39229c(@NonNull View view, @NonNull InterfaceC39235i interfaceC39235i, @NonNull InterfaceC39236j interfaceC39236j, @NonNull InterfaceC39237k interfaceC39237k) {
        Context context = view.getContext();
        this.f142548b = context;
        this.f142549c = interfaceC39235i;
        this.f142550d = interfaceC39236j;
        this.f142551e = interfaceC39237k;
        C39232f c39232f = new C39232f(context, view);
        this.f142547a = c39232f;
        c39232f.m159669o(this);
    }

    /* renamed from: f */
    public static /* synthetic */ void m159632f(C39229c c39229c, int i11, ValueAnimator valueAnimator) {
        c39229c.getClass();
        c39229c.f142550d.mo21137a(((Integer) valueAnimator.getAnimatedValue()).intValue());
        c39229c.m159646q();
        ((View) c39229c.f142551e).setTranslationY(i11 - r3);
    }

    /* renamed from: g */
    public static /* synthetic */ void m159633g(C39229c c39229c, int i11, ValueAnimator valueAnimator) {
        c39229c.getClass();
        c39229c.f142550d.mo21137a(((Integer) valueAnimator.getAnimatedValue()).intValue());
        ((View) c39229c.f142551e).setTranslationY(i11 - r3);
    }

    /* renamed from: r */
    public void m159647r(View view, boolean z11) {
        int iM159642m = m159642m();
        if (!z11) {
            view.measure(0, 0);
            iM159642m = view.getMeasuredHeight();
        }
        this.f142551e.mo21139b(view, iM159642m);
        if (!this.f142552f && !this.f142553g) {
            m159639j(iM159642m);
        } else {
            this.f142550d.mo21137a(iM159642m);
            ((View) this.f142551e).setTranslationY(0.0f);
        }
        this.f142553g = true;
        if (this.f142552f) {
            this.f142549c.mo21109c();
        }
        m159645p();
    }

    @Override // p876q7.InterfaceC39233g
    /* renamed from: b */
    public void mo159636b() {
    }
}
