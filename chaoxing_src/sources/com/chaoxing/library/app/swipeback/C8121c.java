package com.chaoxing.library.app.swipeback;

import android.app.Activity;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.swipeback.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8121c {

    /* renamed from: a */
    public static final Stack<C8123e> f26421a = new Stack<>();

    /* renamed from: a */
    public static <T extends Activity & InterfaceC8120b> C8123e m31108a(T swipeBackActivity) {
        Iterator<C8123e> it = f26421a.iterator();
        while (it.hasNext()) {
            C8123e next = it.next();
            if (next.f26424c == swipeBackActivity) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static C8123e m31111d(C8123e page) {
        Stack<C8123e> stack = f26421a;
        int iIndexOf = stack.indexOf(page);
        if (iIndexOf > 0) {
            return stack.get(iIndexOf - 1);
        }
        return null;
    }

    /* renamed from: b */
    public static <T extends Activity & InterfaceC8120b> void m31109b(T swipeBackActivity) {
        C8123e c8123eM31108a = m31108a(swipeBackActivity);
        if (c8123eM31108a != null) {
            c8123eM31108a.m31124i();
            return;
        }
        throw new RuntimeException("You Should call SwipeBackHelper.onCreate(activity) first");
    }

    /* renamed from: c */
    public static <T extends Activity & InterfaceC8120b> C8123e m31110c(T swipeBackActivity) {
        C8123e c8123eM31108a = m31108a(swipeBackActivity);
        if (c8123eM31108a != null) {
            return c8123eM31108a;
        }
        throw new RuntimeException("You Should call SwipeBackHelper.onCreate(activity) first");
    }

    /* renamed from: e */
    public static <T extends Activity & InterfaceC8120b> void m31112e(T swipeBackActivity) {
        C8123e c8123eM31108a = m31108a(swipeBackActivity);
        if (c8123eM31108a == null) {
            c8123eM31108a = f26421a.push(new C8123e(swipeBackActivity));
        }
        c8123eM31108a.m31121f();
    }

    /* renamed from: f */
    public static <T extends Activity & InterfaceC8120b> void m31113f(T swipeBackActivity) {
        C8123e c8123eM31108a = m31108a(swipeBackActivity);
        if (c8123eM31108a != null) {
            f26421a.remove(c8123eM31108a);
            c8123eM31108a.f26424c = null;
            return;
        }
        throw new RuntimeException("You Should call SwipeBackHelper.onCreate(activity) first");
    }

    /* renamed from: g */
    public static <T extends Activity & InterfaceC8120b> void m31114g(T swipeBackActivity) {
        C8123e c8123eM31108a = m31108a(swipeBackActivity);
        if (c8123eM31108a != null) {
            c8123eM31108a.m31122g();
            return;
        }
        throw new RuntimeException("You Should call SwipeBackHelper.onCreate(activity) first");
    }
}
