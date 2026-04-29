package de;

import android.app.Application;
import android.content.res.Resources;
import androidx.core.os.ConfigurationCompat;
import de.C32519c;
import ee.InterfaceC32806a;
import ie.C33960f;
import ie.C33967m;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32522f {

    /* renamed from: a */
    public static final String f125867a = "_app_network";

    /* renamed from: b */
    public static final String f125868b = "accept_language";

    /* renamed from: c */
    public static Application f125869c;

    /* renamed from: d */
    public static C32519c f125870d;

    /* renamed from: j */
    public static void m132403j(String acceptLanguage) {
        m132404k(acceptLanguage, false);
    }

    /* renamed from: b */
    public static C32519c m132395b() {
        C32519c c32519c = f125870d;
        return c32519c != null ? c32519c : m132398e();
    }

    /* renamed from: e */
    public static C32519c m132398e() {
        return new C32519c.b().m132393f(m132399f()).m132389b(m132397d()).m132391d(new C32520d()).m132390c(new C32517a()).m132388a();
    }

    /* renamed from: f */
    public static String m132399f() {
        return System.getProperty("http.agent");
    }

    /* renamed from: k */
    public static void m132404k(String acceptLanguage, boolean persistence) {
        if (f125869c == null || !C33960f.m137137m(acceptLanguage) || Objects.equals(m132395b().m132382f(), acceptLanguage)) {
            return;
        }
        if (persistence) {
            C33967m.m137187A(f125869c, f125867a, f125868b, acceptLanguage);
        }
        String strM137208o = C33967m.m137208o(f125869c, f125867a, f125868b, null);
        if (persistence || C33960f.m137127c(strM137208o)) {
            f125870d = m132395b().m132387k().m132389b(acceptLanguage).m132388a();
        }
    }

    /* renamed from: m */
    public static void m132406m(Application application, C32519c configuration) {
        f125869c = application;
        f125870d = configuration;
    }

    /* renamed from: a */
    public static String m132394a() {
        return m132395b().m132382f();
    }

    /* renamed from: c */
    public static InterfaceC32806a m132396c() {
        return m132395b().m132383g();
    }

    /* renamed from: d */
    public static String m132397d() {
        return ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0).toString();
    }

    /* renamed from: g */
    public static AbstractC32521e m132400g() {
        return m132395b().m132384h();
    }

    /* renamed from: h */
    public static String m132401h() {
        return m132395b().m132385i();
    }

    /* renamed from: i */
    public static boolean m132402i() {
        return m132395b().m132386j();
    }

    /* renamed from: l */
    public static void m132405l(String userAgent) {
        f125870d = m132395b().m132387k().m132393f(userAgent).m132388a();
    }
}
