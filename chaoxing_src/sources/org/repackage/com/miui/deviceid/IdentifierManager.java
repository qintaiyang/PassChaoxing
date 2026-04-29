package org.repackage.com.miui.deviceid;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class IdentifierManager {

    /* renamed from: a */
    private static final String f141391a = "IdentifierManager";

    /* renamed from: b */
    private static Object f141392b;

    /* renamed from: c */
    private static Class<?> f141393c;

    /* renamed from: d */
    private static Method f141394d;

    /* renamed from: e */
    private static Method f141395e;

    /* renamed from: f */
    private static Method f141396f;

    /* renamed from: g */
    private static Method f141397g;

    /* renamed from: a */
    public static boolean m158215a() {
        return (f141393c == null || f141392b == null) ? false : true;
    }

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f141393c = cls;
            f141392b = cls.newInstance();
            f141394d = f141393c.getMethod("getUDID", Context.class);
            f141395e = f141393c.getMethod("getOAID", Context.class);
            f141396f = f141393c.getMethod("getVAID", Context.class);
            f141397g = f141393c.getMethod("getAAID", Context.class);
        } catch (Exception e11) {
            Log.e(f141391a, "reflect exception!", e11);
        }
    }

    /* renamed from: a */
    public static String m158213a(Context context) {
        return m158214a(context, f141394d);
    }

    /* renamed from: b */
    public static String m158216b(Context context) {
        return m158214a(context, f141395e);
    }

    /* renamed from: c */
    public static String m158217c(Context context) {
        return m158214a(context, f141396f);
    }

    /* renamed from: d */
    public static String m158218d(Context context) {
        return m158214a(context, f141397g);
    }

    /* renamed from: a */
    private static String m158214a(Context context, Method method) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object obj = f141392b;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e11) {
            Log.e(f141391a, "invoke exception!", e11);
            return null;
        }
    }
}
