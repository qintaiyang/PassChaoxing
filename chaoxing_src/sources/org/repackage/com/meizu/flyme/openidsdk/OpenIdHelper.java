package org.repackage.com.meizu.flyme.openidsdk;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OpenIdHelper {

    /* renamed from: a */
    private static final String f141370a = "OpenIdHelper";

    /* renamed from: b */
    private static Method f141371b;

    /* renamed from: a */
    public static String m158191a(Context context) {
        C38635b c38635bM158204a = C38635b.m158204a();
        return c38635bM158204a.m158211a(context.getApplicationContext(), c38635bM158204a.f141379a);
    }

    /* renamed from: a */
    public static void m158192a(boolean z11) {
        C38635b.m158204a();
        C38635b.m158206a(z11);
    }

    /* renamed from: a */
    public static final boolean m158193a() throws NoSuchMethodException, SecurityException {
        Context context = null;
        try {
            if (f141371b == null) {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null);
                f141371b = method;
                method.setAccessible(true);
            }
            context = (Context) f141371b.invoke(null, null);
        } catch (Exception e11) {
            Log.e(f141370a, "ActivityThread:currentApplication --> " + e11.toString());
        }
        if (context == null) {
            return false;
        }
        return C38635b.m158204a().m158212a(context, false);
    }

    /* renamed from: b */
    public static String m158194b(Context context) {
        C38635b c38635bM158204a = C38635b.m158204a();
        return c38635bM158204a.m158211a(context.getApplicationContext(), c38635bM158204a.f141380b);
    }

    /* renamed from: c */
    public static String m158195c(Context context) {
        C38635b c38635bM158204a = C38635b.m158204a();
        return c38635bM158204a.m158211a(context.getApplicationContext(), c38635bM158204a.f141382d);
    }

    /* renamed from: d */
    public static String m158196d(Context context) {
        C38635b c38635bM158204a = C38635b.m158204a();
        return c38635bM158204a.m158211a(context.getApplicationContext(), c38635bM158204a.f141381c);
    }
}
