package p806o9;

import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.chaoxing.library.app.C8104e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38117c {

    /* renamed from: a */
    public final AppCompatActivity f140716a;

    /* renamed from: b */
    public C38119e f140717b;

    /* renamed from: c */
    public C38115a f140718c;

    /* renamed from: a */
    public final int m156880a(int color) {
        return (color == 0 || Integer.compare(color ^ Integer.MIN_VALUE, 16777216 ^ Integer.MIN_VALUE) >= 0) ? color : color | (-16777216);
    }

    @NonNull
    /* renamed from: b */
    public C38115a m156881b() {
        return this.f140718c.m156869a().m156874e();
    }

    @NonNull
    /* renamed from: c */
    public C38119e m156882c() {
        return this.f140717b.m156895a().m156899d();
    }

    /* renamed from: d */
    public void m156883d() {
        Window window = this.f140716a.getWindow();
        WindowCompat.getInsetsController(window, window.getDecorView()).hide(WindowInsetsCompat.Type.navigationBars());
        this.f140717b = this.f140717b.m156895a().m156901f(8).m156899d();
    }

    /* renamed from: e */
    public void m156884e() {
        Window window = this.f140716a.getWindow();
        WindowCompat.getInsetsController(window, window.getDecorView()).hide(WindowInsetsCompat.Type.statusBars());
        this.f140717b = this.f140717b.m156895a().m156902g(8).m156899d();
    }

    /* renamed from: f */
    public void m156885f(boolean decorFitsSystemWindows) {
        Window window = this.f140716a.getWindow();
        if (decorFitsSystemWindows) {
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 0;
                window.setAttributes(attributes);
            }
            WindowCompat.setDecorFitsSystemWindows(window, true);
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes2 = window.getAttributes();
                attributes2.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes2);
            }
            WindowCompat.setDecorFitsSystemWindows(window, false);
        }
        this.f140717b = this.f140717b.m156895a().m156900e(decorFitsSystemWindows).m156899d();
    }

    /* renamed from: g */
    public void m156886g(boolean lightNavigationBar) {
        Window window = this.f140716a.getWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightNavigationBars(lightNavigationBar);
        } else if (i11 >= 23) {
            if (lightNavigationBar) {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 16);
            } else {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-17));
            }
        }
        this.f140718c = this.f140718c.m156869a().m156875f(lightNavigationBar).m156874e();
    }

    /* renamed from: h */
    public void m156887h(boolean lightStatusBar) {
        Window window = this.f140716a.getWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightStatusBars(lightStatusBar);
        } else if (i11 >= 23) {
            if (lightStatusBar) {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
            } else {
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-8193));
            }
        }
        this.f140718c = this.f140718c.m156869a().m156876g(lightStatusBar).m156874e();
    }

    /* renamed from: k */
    public void m156890k(@NonNull C38115a appearance) {
        int iM156880a = m156880a(appearance.f140708a);
        if (C8104e.m30969l().m30986t()) {
            iM156880a = ColorUtils.compositeColors(C8104e.m30969l().m30982p(), iM156880a);
        }
        m156889j(iM156880a);
        m156888i(m156880a(appearance.f140709b));
        m156887h(appearance.f140710c);
        m156886g(appearance.f140711d);
    }

    /* renamed from: l */
    public void m156891l(@NonNull C38119e attrs) {
        m156885f(attrs.f140719a);
        if (attrs.f140720b == 0) {
            m156893n();
        } else {
            m156884e();
        }
        if (attrs.f140721c == 0) {
            m156892m();
        } else {
            m156883d();
        }
    }

    /* renamed from: m */
    public void m156892m() {
        Window window = this.f140716a.getWindow();
        WindowCompat.getInsetsController(window, window.getDecorView()).show(WindowInsetsCompat.Type.navigationBars());
        this.f140717b = this.f140717b.m156895a().m156901f(0).m156899d();
    }

    /* renamed from: n */
    public void m156893n() {
        Window window = this.f140716a.getWindow();
        WindowCompat.getInsetsController(window, window.getDecorView()).show(WindowInsetsCompat.Type.statusBars());
        this.f140717b = this.f140717b.m156895a().m156902g(0).m156899d();
    }

    public C38117c(@NonNull AppCompatActivity activity, @NonNull C38119e windowAttrs, @NonNull C38115a systemBarAppearance) {
        this.f140716a = activity;
        this.f140717b = windowAttrs;
        this.f140718c = systemBarAppearance;
        m156891l(windowAttrs);
        m156890k(systemBarAppearance);
    }

    /* renamed from: i */
    public void m156888i(int navigationBarColor) {
        int iM156880a = m156880a(navigationBarColor);
        Window window = this.f140716a.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setNavigationBarColor(iM156880a);
        this.f140718c = this.f140718c.m156869a().m156877h(iM156880a).m156874e();
    }

    /* renamed from: j */
    public void m156889j(int statusBarColor) {
        int iM156880a = m156880a(statusBarColor);
        if (C8104e.m30969l().m30986t()) {
            iM156880a = ColorUtils.compositeColors(C8104e.m30969l().m30982p(), iM156880a);
        }
        Window window = this.f140716a.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(iM156880a);
        this.f140718c = this.f140718c.m156869a().m156878i(iM156880a).m156874e();
    }
}
