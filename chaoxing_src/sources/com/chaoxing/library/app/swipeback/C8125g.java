package com.chaoxing.library.app.swipeback;

import android.app.Activity;
import android.app.ActivityOptions;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.swipeback.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8125g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.swipeback.g$b */
    public interface b {
        /* renamed from: a */
        void mo31097a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.swipeback.g$a */
    public static class a implements InvocationHandler {

        /* renamed from: a */
        public WeakReference<b> f26428a;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            try {
                if (!((Boolean) args[0]).booleanValue() || this.f26428a.get() == null) {
                    return null;
                }
                this.f26428a.get().mo31097a();
                return null;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }

        public a(WeakReference<b> weakListener) {
            this.f26428a = weakListener;
        }
    }

    /* renamed from: b */
    public static boolean m31136b(Activity activity, b listener) {
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(Activity.class.getClassLoader(), null, new a(new WeakReference(listener)));
            Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activity, objNewProxyInstance);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static void m31138d(Activity activity, b listener) {
        try {
            Class<?> cls = null;
            Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(activity, null);
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                if (cls2.getSimpleName().contains("TranslucentConversionListener")) {
                    cls = cls2;
                }
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(Activity.class.getClassLoader(), new Class[]{cls}, new a(new WeakReference(listener)));
            Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(activity, objNewProxyInstance, objInvoke);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static boolean m31135a(Activity activity, b listener) {
        m31136b(activity, listener);
        return false;
    }

    /* renamed from: c */
    public static void m31137c(Activity activity, b listener) {
        m31138d(activity, listener);
    }
}
