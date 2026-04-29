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
public final class C3206a {

    /* renamed from: a */
    public static final String f5639a = "NTeRQWvye18AkPd6G";

    /* renamed from: b */
    public static final String f5640b = "wmHzgD4lOj5o4241";

    /* renamed from: c */
    public static volatile C3206a f5641c;

    /* renamed from: d */
    public static volatile boolean f5642d;

    /* renamed from: e */
    public static ILogger f5643e;

    /* renamed from: h */
    public synchronized void m6401h() {
        C3207b.m6414m();
        f5642d = false;
    }

    @Deprecated
    /* renamed from: i */
    public static synchronized void m6387i() {
        C3207b.m6415n();
    }

    /* renamed from: j */
    public static C3206a m6388j() {
        if (!f5642d) {
            throw new InitException("ARouter::Init::Invoke init(context) first!");
        }
        if (f5641c == null) {
            synchronized (C3206a.class) {
                try {
                    if (f5641c == null) {
                        f5641c = new C3206a();
                    }
                } finally {
                }
            }
        }
        return f5641c;
    }

    /* renamed from: k */
    public static void m6389k(Application application) {
        if (f5642d) {
            return;
        }
        ILogger iLogger = C3207b.f5644a;
        f5643e = iLogger;
        iLogger.info("ARouter::", "ARouter init start.");
        f5642d = C3207b.m6417q(application);
        if (f5642d) {
            C3207b.m6410f();
        }
        C3207b.f5644a.info("ARouter::", "ARouter init over.");
    }

    /* renamed from: n */
    public static synchronized void m6391n() {
        C3207b.m6420t();
    }

    /* renamed from: q */
    public static synchronized void m6392q() {
        C3207b.m6421w();
    }

    /* renamed from: r */
    public static synchronized void m6393r() {
        C3207b.m6422x();
    }

    /* renamed from: s */
    public static synchronized void m6394s() {
        C3207b.m6423y();
    }

    /* renamed from: t */
    public static synchronized void m6395t(ThreadPoolExecutor threadPoolExecutor) {
        C3207b.m6405A(threadPoolExecutor);
    }

    @Deprecated
    /* renamed from: b */
    public static void m6384b() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C3207b.m6411g();
    }

    @Deprecated
    /* renamed from: f */
    public static boolean m6385f() {
        return C3207b.m6412k();
    }

    /* renamed from: g */
    public static boolean m6386g() {
        return C3207b.m6413l();
    }

    /* renamed from: m */
    public static boolean m6390m() {
        return C3207b.m6419s();
    }

    /* renamed from: u */
    public static void m6396u(ILogger iLogger) {
        C3207b.m6406B(iLogger);
    }

    /* renamed from: a */
    public boolean m6397a(IRouteGroup iRouteGroup) {
        return C3207b.m6416p().m6426e(iRouteGroup);
    }

    /* renamed from: c */
    public Postcard m6398c(Uri uri) {
        return C3207b.m6416p().m6427h(uri);
    }

    /* renamed from: d */
    public Postcard m6399d(String str) {
        return C3207b.m6416p().m6428i(str);
    }

    @Deprecated
    /* renamed from: e */
    public Postcard m6400e(String str, String str2) {
        return C3207b.m6416p().m6429j(str, str2, Boolean.FALSE);
    }

    /* renamed from: l */
    public void m6402l(Object obj) {
        C3207b.m6418r(obj);
    }

    /* renamed from: o */
    public Object m6403o(Context context, Postcard postcard, int i9, NavigationCallback navigationCallback) {
        return C3207b.m6416p().m6431u(context, postcard, i9, navigationCallback);
    }

    /* renamed from: p */
    public <T> T m6404p(Class<? extends T> cls) {
        return (T) C3207b.m6416p().m6432v(cls);
    }
}
