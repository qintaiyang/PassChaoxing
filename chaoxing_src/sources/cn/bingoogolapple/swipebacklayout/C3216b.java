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
public class C3216b {

    /* renamed from: a */
    public Activity f3987a;

    /* renamed from: b */
    public b f3988b;

    /* renamed from: c */
    public BGASwipeBackLayout f3989c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.b$a */
    public class a implements BGASwipeBackLayout.InterfaceC3208e {
        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3208e
        public void onPanelSlide(View view, float f11) {
            if (f11 < 0.03d) {
                C3215a.m5589b(C3216b.this.f3987a);
            }
            C3216b.this.f3988b.m5622a(f11);
        }

        public a() {
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3208e
        public void onPanelClosed(View view) {
            C3216b.this.f3988b.m5625d();
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC3208e
        public void onPanelOpened(View view) {
            C3216b.this.f3988b.m5623b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.b$b */
    public interface b {
        /* renamed from: a */
        void m5622a(float f11);

        /* renamed from: b */
        void m5623b();

        /* renamed from: c */
        boolean m5624c();

        /* renamed from: d */
        void m5625d();
    }

    /* renamed from: f */
    public static void m5596f(Activity activity) {
        activity.overridePendingTransition(C3214R.anim.bga_sbl_activity_backward_enter, C3214R.anim.bga_sbl_activity_backward_exit);
    }

    /* renamed from: h */
    public static void m5597h(Activity activity) {
        activity.overridePendingTransition(C3214R.anim.bga_sbl_activity_forward_enter, C3214R.anim.bga_sbl_activity_forward_exit);
    }

    /* renamed from: j */
    public static void m5598j(Activity activity) {
        activity.overridePendingTransition(C3214R.anim.bga_sbl_activity_swipeback_enter, C3214R.anim.bga_sbl_activity_swipeback_exit);
    }

    /* renamed from: A */
    public C3216b m5600A(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setSwipeBackThreshold(f11);
        }
        return this;
    }

    /* renamed from: B */
    public void m5601B() {
        C3215a.m5589b(this.f3987a);
        this.f3987a.finish();
        m5606i();
    }

    /* renamed from: c */
    public void m5602c() {
        C3215a.m5589b(this.f3987a);
        this.f3987a.finish();
        m5604e();
    }

    /* renamed from: d */
    public void m5603d(Class<?> cls) {
        C3215a.m5589b(this.f3987a);
        this.f3987a.startActivity(new Intent(this.f3987a, cls));
        this.f3987a.finish();
        m5604e();
    }

    /* renamed from: e */
    public void m5604e() {
        m5596f(this.f3987a);
    }

    /* renamed from: g */
    public void m5605g() {
        m5597h(this.f3987a);
    }

    /* renamed from: i */
    public void m5606i() {
        m5598j(this.f3987a);
    }

    /* renamed from: k */
    public void m5607k(Intent intent) {
        C3215a.m5589b(this.f3987a);
        this.f3987a.startActivity(intent);
        m5605g();
    }

    /* renamed from: l */
    public void m5608l(Intent intent, int i11) {
        C3215a.m5589b(this.f3987a);
        this.f3987a.startActivityForResult(intent, i11);
        m5605g();
    }

    /* renamed from: m */
    public void m5609m(Class<?> cls) {
        C3215a.m5589b(this.f3987a);
        this.f3987a.startActivity(new Intent(this.f3987a, cls));
        m5605g();
    }

    /* renamed from: n */
    public void m5610n(Class<?> cls, int i11) {
        m5608l(new Intent(this.f3987a, cls), i11);
    }

    /* renamed from: r */
    public final void m5613r() {
        if (this.f3988b.m5624c()) {
            BGASwipeBackLayout bGASwipeBackLayout = new BGASwipeBackLayout(this.f3987a);
            this.f3989c = bGASwipeBackLayout;
            bGASwipeBackLayout.m5564f(this.f3987a);
            this.f3989c.setPanelSlideListener(new a());
        }
    }

    /* renamed from: s */
    public boolean m5614s() {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            return bGASwipeBackLayout.m5578t();
        }
        return false;
    }

    /* renamed from: t */
    public C3216b m5615t(boolean z11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsNavigationBarOverlap(z11);
        }
        return this;
    }

    /* renamed from: u */
    public C3216b m5616u(boolean z11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsNeedShowShadow(z11);
        }
        return this;
    }

    /* renamed from: v */
    public C3216b m5617v(boolean z11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsOnlyTrackingLeftEdge(z11);
        }
        return this;
    }

    /* renamed from: w */
    public C3216b m5618w(boolean z11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsShadowAlphaGradient(z11);
        }
        return this;
    }

    /* renamed from: x */
    public C3216b m5619x(boolean z11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsWeChatStyle(z11);
        }
        return this;
    }

    /* renamed from: y */
    public C3216b m5620y(@DrawableRes int i11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setShadowResId(i11);
        }
        return this;
    }

    /* renamed from: z */
    public C3216b m5621z(boolean z11) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f3989c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setSwipeBackEnable(z11);
        }
        return this;
    }

    public C3216b(Activity activity, b bVar) {
        this.f3987a = activity;
        this.f3988b = bVar;
        m5613r();
    }

    /* renamed from: q */
    public static void m5599q(Application application, List<Class<? extends View>> list) {
        C3217c.m5626a().m5628c(application, list);
    }

    /* renamed from: o */
    public void m5611o(Intent intent) {
        m5607k(intent);
        this.f3987a.finish();
    }

    /* renamed from: p */
    public void m5612p(Class<?> cls) {
        m5609m(cls);
        this.f3987a.finish();
    }
}
