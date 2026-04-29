package com.huawei.secure.android.common.util;

import android.app.Activity;
import android.view.Window;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ScreenUtil {

    /* renamed from: a */
    private static final String f105459a = "ScreenUtil";

    /* renamed from: b */
    private static final int f105460b = 524288;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.secure.android.common.util.ScreenUtil$a */
    public static class C27885a implements PrivilegedAction {

        /* renamed from: a */
        Method f105461a;

        @Override // java.security.PrivilegedAction
        public Object run() throws SecurityException {
            Method method = this.f105461a;
            if (method == null) {
                return null;
            }
            method.setAccessible(true);
            return null;
        }

        public C27885a(Method method) {
            this.f105461a = method;
        }
    }

    /* renamed from: a */
    private static void m112861a(Activity activity, int i11) {
        if (activity == null || activity.isFinishing()) {
            LogsUtil.m112840e("", "activity is null");
        } else {
            activity.getWindow().addFlags(i11);
        }
    }

    /* renamed from: b */
    private static void m112862b(Activity activity, int i11) {
        if (activity == null || activity.isFinishing()) {
            LogsUtil.m112840e("", "activity is null");
        } else {
            activity.getWindow().clearFlags(i11);
        }
    }

    public static void disableScreenshots(Activity activity) {
        m112861a(activity, 8192);
    }

    public static void enableScreenshots(Activity activity) {
        m112862b(activity, 8192);
    }

    public static void hideOverlayWindows(Activity activity) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            Window window = activity.getWindow();
            Method declaredMethod = Class.forName("android.view.Window").getDeclaredMethod("addPrivateFlags", Integer.TYPE);
            AccessController.doPrivileged(new C27885a(declaredMethod));
            declaredMethod.invoke(window, 524288);
        } catch (ClassNotFoundException unused) {
            LogsUtil.m112840e(f105459a, "hideOverlayWindows ClassNotFoundException");
        } catch (IllegalAccessException unused2) {
            LogsUtil.m112840e(f105459a, "hideOverlayWindows IllegalAccessException");
        } catch (NoSuchMethodException unused3) {
            LogsUtil.m112840e(f105459a, "hideOverlayWindows NoSuchMethodException");
        } catch (InvocationTargetException unused4) {
            LogsUtil.m112840e(f105459a, "hideOverlayWindows InvocationTargetException");
        }
    }
}
