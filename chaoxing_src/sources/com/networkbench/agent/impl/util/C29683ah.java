package com.networkbench.agent.impl.util;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29683ah {

    /* renamed from: a */
    private static boolean f112152a;

    /* renamed from: b */
    private static boolean f112153b = m119693b();

    /* renamed from: c */
    private static Method f112154c;

    /* renamed from: d */
    private static Class<?> f112155d;

    /* renamed from: e */
    private static SparseArray<String> f112156e;

    /* renamed from: a */
    public static boolean m119691a(Object obj) {
        return C29714y.m120088a(obj, "android.support.v7.view.menu.ListMenuItemView");
    }

    /* renamed from: b */
    public static boolean m119694b(Object obj) {
        return C29714y.m120088a(obj, "androidx.appcompat.view.menu.ListMenuItemView");
    }

    /* renamed from: c */
    public static boolean m119696c(Object obj) {
        return C29714y.m120088a(obj, "com.google.android.material.bottomnavigation.BottomNavigationItemView", "android.support.design.internal.NavigationMenuItemView");
    }

    /* renamed from: a */
    public static Object m119688a(View view) {
        try {
            return view.getClass().getMethod("getItemData", null).invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Object m119692b(View view) {
        try {
            Class<?> clsM120079a = C29714y.m120079a(new String[]{"android.support.design.widget.TabLayout$TabView", "com.google.android.material.tabs.TabLayout$TabView"});
            if (clsM120079a == null || !clsM120079a.isAssignableFrom(view.getClass())) {
                return null;
            }
            return C29714y.m120080a(clsM120079a, view, "mTab", "tab");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static int m119695c(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = view.getClass().getMethod("getCurrentItem", null).invoke(view, null);
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue();
            }
            return -1;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static boolean m119697d(Object obj) {
        return C29714y.m120088a(obj, "androidx.appcompat.view.menu.ActionMenuItem");
    }

    /* renamed from: e */
    public static boolean m119698e(Object obj) {
        return C29714y.m120088a(obj, "androidx.appcompat.widget.Toolbar", "android.support.v7.widget.Toolbar", "android.widget.Toolbar");
    }

    /* renamed from: f */
    public static boolean m119699f(Object obj) {
        return (obj instanceof WebView) || m119700g(obj) || m119706m(obj);
    }

    /* renamed from: g */
    public static boolean m119700g(Object obj) {
        return C29714y.m120088a(obj, "com.tencent.smtt.sdk.WebView");
    }

    /* renamed from: h */
    public static boolean m119701h(Object obj) {
        Class<?> cls;
        boolean zM120088a = C29714y.m120088a(obj, "android.support.v7.widget.RecyclerView", "androidx.recyclerview.widget.RecyclerView");
        return !zM120088a ? f112152a && obj != null && (cls = f112155d) != null && cls.isAssignableFrom(obj.getClass()) : zM120088a;
    }

    /* renamed from: i */
    private static boolean m119702i(Object obj) {
        return C29714y.m120088a(obj, "android.support.v4.widget.SwipeRefreshLayout", "androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
    }

    /* renamed from: j */
    private static boolean m119703j(Object obj) {
        return C29714y.m120088a(obj, "android.support.design.widget.NavigationView", "com.google.android.material.navigation.NavigationView");
    }

    /* renamed from: k */
    private static boolean m119704k(Object obj) {
        return C29714y.m120088a(obj, "android.support.v4.view.ViewPager");
    }

    /* renamed from: l */
    private static boolean m119705l(Object obj) {
        return C29714y.m120088a(obj, "androidx.viewpager.widget.ViewPager");
    }

    /* renamed from: m */
    private static boolean m119706m(Object obj) {
        return C29714y.m120088a(obj, "com.alipay.mobile.nebulauc.impl.UCWebView$WebViewEx");
    }

    /* renamed from: a */
    private static void m119690a(Class<?> cls, String str) {
        if (f112153b || f112152a || str == null || !str.contains("RecyclerView")) {
            return;
        }
        try {
            if (m119687a(cls) == null || f112154c == null) {
                return;
            }
            f112155d = cls;
            f112152a = true;
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private static boolean m119693b() throws ClassNotFoundException {
        try {
            try {
                Class.forName("android.support.v7.widget.RecyclerView");
                return true;
            } catch (ClassNotFoundException unused) {
                Class.forName("androidx.recyclerview.widget.RecyclerView");
                return true;
            }
        } catch (ClassNotFoundException unused2) {
            return false;
        }
    }

    /* renamed from: a */
    private static Class<?> m119687a(Class<?> cls) {
        while (cls != null && !cls.equals(ViewGroup.class)) {
            try {
                f112154c = cls.getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (f112154c == null) {
                try {
                    f112154c = cls.getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            if (f112154c != null) {
                return cls;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* renamed from: a */
    public static void m119689a() {
        SparseArray<String> sparseArray = f112156e;
        if (sparseArray != null) {
            sparseArray.clear();
        }
    }
}
