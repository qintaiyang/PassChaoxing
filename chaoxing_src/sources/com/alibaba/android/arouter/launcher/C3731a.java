package com.alibaba.android.arouter.launcher;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.launcher.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3731a {

    /* renamed from: a */
    public static final String f7366a = "NTeRQWvye18AkPd6G";

    /* renamed from: b */
    public static final String f7367b = "wmHzgD4lOj5o4241";

    /* renamed from: c */
    public static volatile C3731a f7368c;

    /* renamed from: d */
    public static volatile boolean f7369d;

    /* renamed from: e */
    public static ILogger f7370e;

    /* renamed from: h */
    public synchronized void m9689h() {
        C3732b.m9702m();
        f7369d = false;
    }

    @Deprecated
    /* renamed from: i */
    public static synchronized void m9675i() {
        C3732b.m9703n();
    }

    /* renamed from: j */
    public static C3731a m9676j() {
        if (!f7369d) {
            throw new InitException("ARouter::Init::Invoke init(context) first!");
        }
        if (f7368c == null) {
            synchronized (C3731a.class) {
                try {
                    if (f7368c == null) {
                        f7368c = new C3731a();
                    }
                } finally {
                }
            }
        }
        return f7368c;
    }

    /* renamed from: k */
    public static void m9677k(Application application) {
        if (f7369d) {
            return;
        }
        ILogger iLogger = C3732b.f7371a;
        f7370e = iLogger;
        iLogger.info("ARouter::", "ARouter init start.");
        f7369d = C3732b.m9705q(application);
        if (f7369d) {
            C3732b.m9698f();
        }
        C3732b.f7371a.info("ARouter::", "ARouter init over.");
    }

    /* renamed from: n */
    public static synchronized void m9679n() {
        C3732b.m9708t();
    }

    /* renamed from: q */
    public static synchronized void m9680q() {
        C3732b.m9709w();
    }

    /* renamed from: r */
    public static synchronized void m9681r() {
        C3732b.m9710x();
    }

    /* renamed from: s */
    public static synchronized void m9682s() {
        C3732b.m9711y();
    }

    /* renamed from: t */
    public static synchronized void m9683t(ThreadPoolExecutor threadPoolExecutor) {
        C3732b.m9693A(threadPoolExecutor);
    }

    @Deprecated
    /* renamed from: b */
    public static void m9672b() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C3732b.m9699g();
    }

    @Deprecated
    /* renamed from: f */
    public static boolean m9673f() {
        return C3732b.m9700k();
    }

    /* renamed from: g */
    public static boolean m9674g() {
        return C3732b.m9701l();
    }

    /* renamed from: m */
    public static boolean m9678m() {
        return C3732b.m9707s();
    }

    /* renamed from: u */
    public static void m9684u(ILogger iLogger) {
        C3732b.m9694B(iLogger);
    }

    /* renamed from: a */
    public boolean m9685a(IRouteGroup iRouteGroup) {
        return C3732b.m9704p().m9714e(iRouteGroup);
    }

    /* renamed from: c */
    public Postcard m9686c(Uri uri) {
        return C3732b.m9704p().m9715h(uri);
    }

    /* renamed from: d */
    public Postcard m9687d(String str) {
        return C3732b.m9704p().m9716i(str);
    }

    @Deprecated
    /* renamed from: e */
    public Postcard m9688e(String str, String str2) {
        return C3732b.m9704p().m9717j(str, str2, Boolean.FALSE);
    }

    /* renamed from: l */
    public void m9690l(Object obj) {
        C3732b.m9706r(obj);
    }

    /* renamed from: o */
    public Object m9691o(Context context, Postcard postcard, int i11, NavigationCallback navigationCallback) {
        return C3732b.m9704p().m9719u(context, postcard, i11, navigationCallback);
    }

    /* renamed from: p */
    public <T> T m9692p(Class<? extends T> cls) {
        return (T) C3732b.m9704p().m9720v(cls);
    }
}
