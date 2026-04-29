package com.networkbench.agent.impl.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TabHost;
import com.networkbench.agent.impl.floatbtnmanager.C29355c;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29684ai {

    /* renamed from: a */
    private static Object f112157a = null;

    /* renamed from: b */
    private static Field f112158b = null;

    /* renamed from: c */
    private static Class f112159c = null;

    /* renamed from: d */
    private static Class f112160d = null;

    /* renamed from: e */
    private static Class<?> f112161e = null;

    /* renamed from: f */
    private static Method f112162f = null;

    /* renamed from: g */
    private static boolean f112163g = false;

    /* renamed from: h */
    private static boolean f112164h = false;

    /* renamed from: i */
    private static boolean f112165i = false;

    /* renamed from: j */
    private static final String f112166j = "/MainWindow";

    /* renamed from: k */
    private static final String f112167k = "/DialogWindow";

    /* renamed from: l */
    private static final String f112168l = "/PopupWindow";

    /* renamed from: m */
    private static final String f112169m = "/CustomWindow";

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0080 -> B:30:0x0080). Please report as a decompilation issue!!! */
    /* renamed from: a */
    public static void m119711a() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        if (f112163g) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            f112158b = cls.getDeclaredField("mViews");
            Field declaredField = cls.getDeclaredField("sDefaultWindowManager");
            f112158b.setAccessible(true);
            if (f112158b.getType() == ArrayList.class) {
                f112164h = true;
            } else if (f112158b.getType() == View[].class) {
                f112165i = true;
            }
            declaredField.setAccessible(true);
            f112157a = declaredField.get(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        try {
            f112161e = Class.forName("com.android.internal.view.menu.ListMenuItemView");
            f112162f = Class.forName("com.android.internal.view.menu.MenuView$ItemView").getDeclaredMethod("getItemData", null);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    f112159c = Class.forName("com.android.internal.policy.PhoneWindow$DecorView");
                } catch (ClassNotFoundException unused3) {
                    f112159c = Class.forName("com.android.internal.policy.DecorView");
                }
            } else {
                f112159c = Class.forName("com.android.internal.policy.impl.PhoneWindow$DecorView");
            }
        } catch (ClassNotFoundException unused4) {
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                f112160d = Class.forName("android.widget.PopupWindow$PopupDecorView");
            } else {
                f112160d = Class.forName("android.widget.PopupWindow$PopupViewContainer");
            }
        } catch (ClassNotFoundException unused5) {
        }
        f112163g = true;
    }

    /* renamed from: b */
    public static String m119715b() {
        return f112166j;
    }

    /* renamed from: c */
    private static View[] m119718c() {
        View[] viewArr = new View[0];
        Object obj = f112157a;
        View[] viewArr2 = null;
        decorView = null;
        View decorView = null;
        if (obj == null) {
            Activity activity = C29355c.m118140a().m118158d().get();
            if (activity != null) {
                Window window = activity.getWindow();
                if (window.isActive()) {
                    decorView = window.getDecorView();
                }
            }
            return activity != null ? new View[]{decorView} : viewArr;
        }
        try {
            if (f112164h) {
                viewArr2 = (View[]) ((ArrayList) f112158b.get(obj)).toArray(viewArr);
            } else if (f112165i) {
                viewArr2 = (View[]) f112158b.get(obj);
            }
            if (viewArr2 != null) {
                viewArr = viewArr2;
            }
        } catch (Exception unused) {
        }
        return m119714a(viewArr);
    }

    /* renamed from: b */
    public static boolean m119716b(View view) {
        String strM119720e = m119720e(view);
        return TextUtils.equals(f112167k, strM119720e) || TextUtils.equals(f112168l, strM119720e);
    }

    /* renamed from: d */
    private static String m119719d(View view) {
        if (view instanceof TabHost) {
            return (String) C29714y.m120083a(view, "getCurrentTabTag", new Object[0]);
        }
        return null;
    }

    /* renamed from: e */
    private static String m119720e(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof WindowManager.LayoutParams)) {
            int i11 = ((WindowManager.LayoutParams) layoutParams).type;
            if (i11 == 1) {
                return f112166j;
            }
            if (i11 < 99 && view.getClass() == f112159c) {
                return f112167k;
            }
            if (i11 < 1999 && view.getClass() == f112160d) {
                return f112168l;
            }
            if (i11 < 2999) {
                return f112169m;
            }
        }
        Class<?> cls = view.getClass();
        if (cls == f112159c) {
            return f112167k;
        }
        if (cls != f112160d) {
            return f112169m;
        }
        return f112168l;
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: c */
    private static Object m119717c(View view) throws IllegalAccessException, InvocationTargetException {
        if (view.getClass() == f112161e) {
            return f112162f.invoke(view, null);
        }
        if (C29683ah.m119694b((Object) view) || C29683ah.m119691a((Object) view) || C29683ah.m119696c((Object) view)) {
            return C29683ah.m119688a(view);
        }
        return null;
    }

    /* renamed from: a */
    private static View[] m119714a(View[] viewArr) {
        ArrayList arrayList = new ArrayList(viewArr.length);
        System.currentTimeMillis();
        for (View view : viewArr) {
            if (view != null) {
                arrayList.add(view);
            }
        }
        View[] viewArr2 = new View[arrayList.size()];
        arrayList.toArray(viewArr2);
        return viewArr2;
    }

    /* renamed from: a */
    public static boolean m119713a(Class cls) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        if (!f112163g) {
            m119711a();
        }
        return cls == f112159c || cls == f112160d;
    }

    /* renamed from: a */
    private static View m119708a(View view, MenuItem menuItem) throws IllegalAccessException, InvocationTargetException {
        View view2;
        if ((C29683ah.m119697d(menuItem) && menuItem.getItemId() == 16908332 && C29683ah.m119698e(view.getParent()) && (view instanceof ImageButton) && (view2 = (View) C29714y.m120084a(new String[]{"androidx.appcompat.widget.Toolbar", "android.support.v7.widget.Toolbar", "android.widget.Toolbar"}, view.getParent(), "mNavButtonView")) != null && view2 == view) || m119717c(view) == menuItem) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        int i11 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i11 >= viewGroup.getChildCount()) {
                return null;
            }
            View viewM119708a = m119708a(viewGroup.getChildAt(i11), menuItem);
            if (viewM119708a != null) {
                return viewM119708a;
            }
            i11++;
        }
    }

    /* renamed from: a */
    public static View m119707a(MenuItem menuItem) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        View viewM119708a;
        View viewM119708a2;
        if (menuItem == null) {
            return null;
        }
        m119711a();
        View[] viewArrM119718c = m119718c();
        try {
            for (View view : viewArrM119718c) {
                if (view.getClass() == f112160d && (viewM119708a2 = m119708a(view, menuItem)) != null) {
                    return viewM119708a2;
                }
            }
            for (View view2 : viewArrM119718c) {
                if (view2.getClass() != f112160d && (viewM119708a = m119708a(view2, menuItem)) != null) {
                    return viewM119708a;
                }
            }
        } catch (IllegalAccessException | InvocationTargetException | Exception unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static View m119710a(String str) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        View viewM119709a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        m119711a();
        for (View view : m119718c()) {
            try {
                if (view.getClass() != f112160d && (viewM119709a = m119709a(view, str)) != null) {
                    return viewM119709a;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static View m119709a(View view, String str) {
        int i11 = 0;
        if (TextUtils.equals(str, m119719d(view))) {
            return (View) C29714y.m120083a(view, "getCurrentTabView", new Object[0]);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i11 >= viewGroup.getChildCount()) {
                return null;
            }
            View viewM119709a = m119709a(viewGroup.getChildAt(i11), str);
            if (viewM119709a != null) {
                return viewM119709a;
            }
            i11++;
        }
    }

    /* renamed from: a */
    public static boolean m119712a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return (layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 1;
    }
}
