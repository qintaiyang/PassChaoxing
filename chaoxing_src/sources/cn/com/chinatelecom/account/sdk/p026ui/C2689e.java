package cn.com.chinatelecom.account.sdk.p026ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.com.chinatelecom.account.sdk.C2667R;
import cn.com.chinatelecom.account.sdk.p026ui.C2688d;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2689e {

    /* renamed from: a */
    private static final int f2656a = C2667R.id.fake_status_bar_view;

    /* renamed from: a */
    public static int m2554a(Context context) {
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", DispatchConstants.ANDROID);
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.e$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f2657a;

        static {
            int[] iArr = new int[C2688d.a.values().length];
            f2657a = iArr;
            try {
                iArr[C2688d.a.MIUI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2657a[C2688d.a.Flyme.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static void m2555a(Context context, int i2) {
        if (context instanceof Activity) {
            m2558a(((Activity) context).getWindow(), i2);
        }
    }

    /* renamed from: c */
    private static void m2562c(Window window, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i2 = declaredField.getInt(null);
                int i3 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z ? i3 | i2 : (~i2) & i3);
                window.setAttributes(attributes);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m2556a(Context context, int i2, boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (context instanceof Activity) {
            m2555a(context, i2);
            m2557a(context, z);
        }
    }

    /* renamed from: b */
    private static void m2561b(Window window, boolean z) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i2;
        try {
            Class<?> cls = window.getClass();
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i3 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls3, cls3);
            if (z) {
                i2 = i3;
            } else {
                i2 = 0;
            }
            method.invoke(window, Integer.valueOf(i2), Integer.valueOf(i3));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m2557a(Context context, boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (context instanceof Activity) {
            m2560a(((Activity) context).getWindow(), z);
        }
    }

    /* renamed from: a */
    public static void m2558a(Window window, int i2) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        window.clearFlags(134217728);
        window.getDecorView().setSystemUiVisibility(256);
        window.setStatusBarColor(i2);
    }

    /* renamed from: a */
    public static void m2559a(Window window, int i2, boolean z) {
        Context context = window.getContext();
        window.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        window.clearFlags(134217728);
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        View viewFindViewById = viewGroup.findViewById(R.id.content);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(0, z ? 0 : m2554a(context), 0, 0);
        }
        int i3 = f2656a;
        View viewFindViewById2 = viewGroup.findViewById(i3);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(i2);
            if (viewFindViewById2.getVisibility() == 8) {
                viewFindViewById2.setVisibility(0);
                return;
            }
            return;
        }
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, m2554a(context)));
        view.setBackgroundColor(i2);
        view.setId(i3);
        viewGroup.addView(view);
    }

    /* renamed from: a */
    private static void m2560a(Window window, boolean z) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            return;
        }
        int i2 = AnonymousClass1.f2657a[C2688d.m2550a().ordinal()];
        if (i2 == 1) {
            m2561b(window, z);
        } else {
            if (i2 != 2) {
                return;
            }
            m2562c(window, z);
        }
    }
}
