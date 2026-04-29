package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout;
import com.baidu.mapapi.map.WeightedLatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cn.bingoogolapple.swipebacklayout.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2704b {

    /* renamed from: a */
    public Activity f2288a;

    /* renamed from: b */
    public b f2289b;

    /* renamed from: c */
    public BGASwipeBackLayout f2290c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.b$a */
    public class a implements BGASwipeBackLayout.InterfaceC2696e {
        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC2696e
        public void onPanelSlide(View view, float f10) {
            if (f10 < 0.03d) {
                C2703a.m2298b(C2704b.this.f2288a);
            }
            C2704b.this.f2289b.m2331a(f10);
        }

        public a() {
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC2696e
        public void onPanelClosed(View view) {
            C2704b.this.f2289b.m2334d();
        }

        @Override // cn.bingoogolapple.swipebacklayout.BGASwipeBackLayout.InterfaceC2696e
        public void onPanelOpened(View view) {
            C2704b.this.f2289b.m2332b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cn.bingoogolapple.swipebacklayout.b$b */
    public interface b {
        /* renamed from: a */
        void m2331a(float f10);

        /* renamed from: b */
        void m2332b();

        /* renamed from: c */
        boolean m2333c();

        /* renamed from: d */
        void m2334d();
    }

    /* renamed from: f */
    public static void m2305f(Activity activity) {
        activity.overridePendingTransition(C2702R.anim.bga_sbl_activity_backward_enter, C2702R.anim.bga_sbl_activity_backward_exit);
    }

    /* renamed from: h */
    public static void m2306h(Activity activity) {
        activity.overridePendingTransition(C2702R.anim.bga_sbl_activity_forward_enter, C2702R.anim.bga_sbl_activity_forward_exit);
    }

    /* renamed from: j */
    public static void m2307j(Activity activity) {
        activity.overridePendingTransition(C2702R.anim.bga_sbl_activity_swipeback_enter, C2702R.anim.bga_sbl_activity_swipeback_exit);
    }

    /* renamed from: A */
    public C2704b m2309A(@FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setSwipeBackThreshold(f10);
        }
        return this;
    }

    /* renamed from: B */
    public void m2310B() {
        C2703a.m2298b(this.f2288a);
        this.f2288a.finish();
        m2315i();
    }

    /* renamed from: c */
    public void m2311c() {
        C2703a.m2298b(this.f2288a);
        this.f2288a.finish();
        m2313e();
    }

    /* renamed from: d */
    public void m2312d(Class<?> cls) {
        C2703a.m2298b(this.f2288a);
        this.f2288a.startActivity(new Intent(this.f2288a, cls));
        this.f2288a.finish();
        m2313e();
    }

    /* renamed from: e */
    public void m2313e() {
        m2305f(this.f2288a);
    }

    /* renamed from: g */
    public void m2314g() {
        m2306h(this.f2288a);
    }

    /* renamed from: i */
    public void m2315i() {
        m2307j(this.f2288a);
    }

    /* renamed from: k */
    public void m2316k(Intent intent) {
        C2703a.m2298b(this.f2288a);
        this.f2288a.startActivity(intent);
        m2314g();
    }

    /* renamed from: l */
    public void m2317l(Intent intent, int i9) {
        C2703a.m2298b(this.f2288a);
        this.f2288a.startActivityForResult(intent, i9);
        m2314g();
    }

    /* renamed from: m */
    public void m2318m(Class<?> cls) {
        C2703a.m2298b(this.f2288a);
        this.f2288a.startActivity(new Intent(this.f2288a, cls));
        m2314g();
    }

    /* renamed from: n */
    public void m2319n(Class<?> cls, int i9) {
        m2317l(new Intent(this.f2288a, cls), i9);
    }

    /* renamed from: r */
    public final void m2322r() {
        if (this.f2289b.m2333c()) {
            BGASwipeBackLayout bGASwipeBackLayout = new BGASwipeBackLayout(this.f2288a);
            this.f2290c = bGASwipeBackLayout;
            bGASwipeBackLayout.m2273f(this.f2288a);
            this.f2290c.setPanelSlideListener(new a());
        }
    }

    /* renamed from: s */
    public boolean m2323s() {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            return bGASwipeBackLayout.m2287t();
        }
        return false;
    }

    /* renamed from: t */
    public C2704b m2324t(boolean z9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsNavigationBarOverlap(z9);
        }
        return this;
    }

    /* renamed from: u */
    public C2704b m2325u(boolean z9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsNeedShowShadow(z9);
        }
        return this;
    }

    /* renamed from: v */
    public C2704b m2326v(boolean z9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsOnlyTrackingLeftEdge(z9);
        }
        return this;
    }

    /* renamed from: w */
    public C2704b m2327w(boolean z9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsShadowAlphaGradient(z9);
        }
        return this;
    }

    /* renamed from: x */
    public C2704b m2328x(boolean z9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setIsWeChatStyle(z9);
        }
        return this;
    }

    /* renamed from: y */
    public C2704b m2329y(@DrawableRes int i9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setShadowResId(i9);
        }
        return this;
    }

    /* renamed from: z */
    public C2704b m2330z(boolean z9) {
        BGASwipeBackLayout bGASwipeBackLayout = this.f2290c;
        if (bGASwipeBackLayout != null) {
            bGASwipeBackLayout.setSwipeBackEnable(z9);
        }
        return this;
    }

    public C2704b(Activity activity, b bVar) {
        this.f2288a = activity;
        this.f2289b = bVar;
        m2322r();
    }

    /* renamed from: q */
    public static void m2308q(Application application, List<Class<? extends View>> list) {
        C2705c.m2335a().m2337c(application, list);
    }

    /* renamed from: o */
    public void m2320o(Intent intent) {
        m2316k(intent);
        this.f2288a.finish();
    }

    /* renamed from: p */
    public void m2321p(Class<?> cls) {
        m2318m(cls);
        this.f2288a.finish();
    }
}
