package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cn.bingoogolapple.swipebacklayout.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2621b {

    /* renamed from: a */
    public Activity f2046a;

    /* renamed from: b */
    public b f2047b;

    /* renamed from: c */
    public BGASwipeBackLayout f2048c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.b$a */
    public class a implements BGASwipeBackLayout.InterfaceC2613e {
        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC2613e
        public void onPanelSlide(View view, float f2) {
            if (f2 < 0.03d) {
                C2620a.m1993b(C2621b.this.f2046a);
            }
            C2621b.this.f2047b.m2026a(f2);
        }

        public a() {
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC2613e
        public void onPanelClosed(View view) {
            C2621b.this.f2047b.m2029d();
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC2613e
        public void onPanelOpened(View view) {
            C2621b.this.f2047b.m2027b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.b$b */
    public interface b {
        /* renamed from: a */
        void m2026a(float f2);

        /* renamed from: b */
        void m2027b();

        /* renamed from: c */
        boolean m2028c();

        /* renamed from: d */
        void m2029d();
    }

    /* renamed from: f */
    public static void m2000f(Activity activity) {
        activity.overridePendingTransition(C2619R.anim.bga_sbl_activity_backward_enter, C2619R.anim.bga_sbl_activity_backward_exit);
    }

    /* renamed from: h */
    public static void m2001h(Activity activity) {
        activity.overridePendingTransition(C2619R.anim.bga_sbl_activity_forward_enter, C2619R.anim.bga_sbl_activity_forward_exit);
    }

    /* renamed from: j */
    public static void m2002j(Activity activity) {
        activity.overridePendingTransition(C2619R.anim.bga_sbl_activity_swipeback_enter, C2619R.anim.bga_sbl_activity_swipeback_exit);
    }

    /* renamed from: A */
    public C2621b m2004A(@FloatRange(from = 0.0d, m33to = 1.0d) float f2) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setSwipeBackThreshold(f2);
        }
        return this;
    }

    /* renamed from: B */
    public void m2005B() {
        C2620a.m1993b(this.f2046a);
        this.f2046a.finish();
        m2010i();
    }

    /* renamed from: c */
    public void m2006c() {
        C2620a.m1993b(this.f2046a);
        this.f2046a.finish();
        m2008e();
    }

    /* renamed from: d */
    public void m2007d(Class<?> cls) {
        C2620a.m1993b(this.f2046a);
        this.f2046a.startActivity(new Intent(this.f2046a, cls));
        this.f2046a.finish();
        m2008e();
    }

    /* renamed from: e */
    public void m2008e() {
        m2000f(this.f2046a);
    }

    /* renamed from: g */
    public void m2009g() {
        m2001h(this.f2046a);
    }

    /* renamed from: i */
    public void m2010i() {
        m2002j(this.f2046a);
    }

    /* renamed from: k */
    public void m2011k(Intent intent) {
        C2620a.m1993b(this.f2046a);
        this.f2046a.startActivity(intent);
        m2009g();
    }

    /* renamed from: l */
    public void m2012l(Intent intent, int i2) {
        C2620a.m1993b(this.f2046a);
        this.f2046a.startActivityForResult(intent, i2);
        m2009g();
    }

    /* renamed from: m */
    public void m2013m(Class<?> cls) {
        C2620a.m1993b(this.f2046a);
        this.f2046a.startActivity(new Intent(this.f2046a, cls));
        m2009g();
    }

    /* renamed from: n */
    public void m2014n(Class<?> cls, int i2) {
        m2012l(new Intent(this.f2046a, cls), i2);
    }

    /* renamed from: r */
    public final void m2017r() {
        if (this.f2047b.m2028c()) {
            BGASwipeBackLayout bGASwipeBackLayout = new BGASwipeBackLayout(this.f2046a);
            this.f2048c = bGASwipeBackLayout;
            bGASwipeBackLayout.m1968f(this.f2046a);
            this.f2048c.setPanelSlideListener(new a());
        }
    }

    /* renamed from: s */
    public boolean m2018s() {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            return bGASwipeBackLayout.m1982t();
        }
        return false;
    }

    /* renamed from: t */
    public C2621b m2019t(boolean z) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsNavigationBarOverlap(z);
        }
        return this;
    }

    /* renamed from: u */
    public C2621b m2020u(boolean z) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsNeedShowShadow(z);
        }
        return this;
    }

    /* renamed from: v */
    public C2621b m2021v(boolean z) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsOnlyTrackingLeftEdge(z);
        }
        return this;
    }

    /* renamed from: w */
    public C2621b m2022w(boolean z) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsShadowAlphaGradient(z);
        }
        return this;
    }

    /* renamed from: x */
    public C2621b m2023x(boolean z) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsWeChatStyle(z);
        }
        return this;
    }

    /* renamed from: y */
    public C2621b m2024y(@DrawableRes int i2) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setShadowResId(i2);
        }
        return this;
    }

    /* renamed from: z */
    public C2621b m2025z(boolean z) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2048c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setSwipeBackEnable(z);
        }
        return this;
    }

    public C2621b(Activity activity, b bVar) {
        this.f2046a = activity;
        this.f2047b = bVar;
        m2017r();
    }

    /* renamed from: q */
    public static void m2003q(Application application, List<Class<? extends View>> list) {
        C2622c.m2030a().m2032c(application, list);
    }

    /* renamed from: o */
    public void m2015o(Intent intent) {
        m2011k(intent);
        this.f2046a.finish();
    }

    /* renamed from: p */
    public void m2016p(Class<?> cls) {
        m2013m(cls);
        this.f2046a.finish();
    }
}
