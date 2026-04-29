package f80;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import j80.C35089a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(11)
/* renamed from: f80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32991b {

    /* renamed from: b */
    public ValueAnimator f127106b;

    /* renamed from: c */
    public int f127107c;

    /* renamed from: a */
    public List<MagicIndicator> f127105a = new ArrayList();

    /* renamed from: d */
    public int f127108d = 150;

    /* renamed from: e */
    public Interpolator f127109e = new AccelerateDecelerateInterpolator();

    /* renamed from: f */
    public Animator.AnimatorListener f127110f = new a();

    /* renamed from: g */
    public ValueAnimator.AnimatorUpdateListener f127111g = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f80.b$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C32991b.this.m134073e(0);
            C32991b.this.f127106b = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f80.b$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i11 = (int) fFloatValue;
            float f11 = fFloatValue - i11;
            if (fFloatValue < 0.0f) {
                i11--;
                f11 += 1.0f;
            }
            C32991b.this.m134074f(i11, f11, 0);
        }
    }

    public C32991b() {
    }

    /* renamed from: i */
    public void m134076i(int i11) {
        m134077j(i11, true);
    }

    /* renamed from: h */
    public static C35089a m134071h(List<C35089a> list, int i11) {
        C35089a c35089a;
        if (i11 >= 0 && i11 <= list.size() - 1) {
            return list.get(i11);
        }
        C35089a c35089a2 = new C35089a();
        if (i11 < 0) {
            c35089a = list.get(0);
        } else {
            i11 = (i11 - list.size()) + 1;
            c35089a = list.get(list.size() - 1);
        }
        c35089a2.f132583a = c35089a.f132583a + (c35089a.m139155f() * i11);
        c35089a2.f132584b = c35089a.f132584b;
        c35089a2.f132585c = c35089a.f132585c + (c35089a.m139155f() * i11);
        c35089a2.f132586d = c35089a.f132586d;
        c35089a2.f132587e = c35089a.f132587e + (c35089a.m139155f() * i11);
        c35089a2.f132588f = c35089a.f132588f;
        c35089a2.f132589g = c35089a.f132589g + (i11 * c35089a.m139155f());
        c35089a2.f132590h = c35089a.f132590h;
        return c35089a2;
    }

    /* renamed from: d */
    public void m134072d(MagicIndicator magicIndicator) {
        this.f127105a.add(magicIndicator);
    }

    /* renamed from: e */
    public final void m134073e(int i11) {
        Iterator<MagicIndicator> it = this.f127105a.iterator();
        while (it.hasNext()) {
            it.next().m156236a(i11);
        }
    }

    /* renamed from: f */
    public final void m134074f(int i11, float f11, int i12) {
        Iterator<MagicIndicator> it = this.f127105a.iterator();
        while (it.hasNext()) {
            it.next().m156237b(i11, f11, i12);
        }
    }

    /* renamed from: g */
    public final void m134075g(int i11) {
        Iterator<MagicIndicator> it = this.f127105a.iterator();
        while (it.hasNext()) {
            it.next().m156238c(i11);
        }
    }

    /* renamed from: j */
    public void m134077j(int i11, boolean z11) {
        if (this.f127107c == i11) {
            return;
        }
        if (z11) {
            ValueAnimator valueAnimator = this.f127106b;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m134073e(2);
            }
            m134075g(i11);
            float fFloatValue = this.f127107c;
            ValueAnimator valueAnimator2 = this.f127106b;
            if (valueAnimator2 != null) {
                fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                this.f127106b.cancel();
                this.f127106b = null;
            }
            ValueAnimator valueAnimator3 = new ValueAnimator();
            this.f127106b = valueAnimator3;
            valueAnimator3.setFloatValues(fFloatValue, i11);
            this.f127106b.addUpdateListener(this.f127111g);
            this.f127106b.addListener(this.f127110f);
            this.f127106b.setInterpolator(this.f127109e);
            this.f127106b.setDuration(this.f127108d);
            this.f127106b.start();
        } else {
            m134075g(i11);
            ValueAnimator valueAnimator4 = this.f127106b;
            if (valueAnimator4 != null && valueAnimator4.isRunning()) {
                m134074f(this.f127107c, 0.0f, 0);
            }
            m134073e(0);
            m134074f(i11, 0.0f, 0);
        }
        this.f127107c = i11;
    }

    /* renamed from: k */
    public void m134078k(int i11) {
        this.f127108d = i11;
    }

    /* renamed from: l */
    public void m134079l(Interpolator interpolator) {
        if (interpolator == null) {
            this.f127109e = new AccelerateDecelerateInterpolator();
        } else {
            this.f127109e = interpolator;
        }
    }

    public C32991b(MagicIndicator magicIndicator) {
        this.f127105a.add(magicIndicator);
    }
}
