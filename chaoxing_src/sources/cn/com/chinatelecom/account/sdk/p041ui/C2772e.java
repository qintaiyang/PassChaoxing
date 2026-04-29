package cn.com.chinatelecom.account.sdk.p041ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import cn.com.chinatelecom.account.sdk.C2750R;
import cn.com.chinatelecom.account.sdk.p041ui.C2771d;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2772e {

    /* renamed from: a */
    private static final int f2898a = C2750R.id.fake_status_bar_view;

    /* renamed from: a */
    public static int m2859a(Context context) {
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.e$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f2899a;

        static {
            int[] iArr = new int[C2771d.a.values().length];
            f2899a = iArr;
            try {
                iArr[C2771d.a.MIUI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2899a[C2771d.a.Flyme.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static void m2860a(Context context, int i9) {
        if (context instanceof Activity) {
            m2863a(((Activity) context).getWindow(), i9);
        }
    }

    /* renamed from: c */
    private static void m2867c(Window window, boolean z9) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i9 = declaredField.getInt(null);
                int i10 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z9 ? i10 | i9 : (~i9) & i10);
                window.setAttributes(attributes);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m2861a(Context context, int i9, boolean z9) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (context instanceof Activity) {
            m2860a(context, i9);
            m2862a(context, z9);
        }
    }

    /* renamed from: b */
    private static void m2866b(Window window, boolean z9) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i9;
        try {
            Class<?> cls = window.getClass();
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i10 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls3, cls3);
            if (z9) {
                i9 = i10;
            } else {
                i9 = 0;
            }
            method.invoke(window, Integer.valueOf(i9), Integer.valueOf(i10));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m2862a(Context context, boolean z9) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (context instanceof Activity) {
            m2865a(((Activity) context).getWindow(), z9);
        }
    }

    /* renamed from: a */
    public static void m2863a(Window window, int i9) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.clearFlags(134217728);
        window.getDecorView().setSystemUiVisibility(256);
        window.setStatusBarColor(i9);
    }

    /* renamed from: a */
    public static void m2864a(Window window, int i9, boolean z9) {
        Context context = window.getContext();
        window.addFlags(67108864);
        window.clearFlags(134217728);
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        View viewFindViewById = viewGroup.findViewById(R.id.content);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(0, z9 ? 0 : m2859a(context), 0, 0);
        }
        int i10 = f2898a;
        View viewFindViewById2 = viewGroup.findViewById(i10);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(i9);
            if (viewFindViewById2.getVisibility() == 8) {
                viewFindViewById2.setVisibility(0);
                return;
            }
            return;
        }
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, m2859a(context)));
        view.setBackgroundColor(i9);
        view.setId(i10);
        viewGroup.addView(view);
    }

    /* renamed from: a */
    private static void m2865a(Window window, boolean z9) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z9 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            return;
        }
        int i9 = AnonymousClass1.f2899a[C2771d.m2855a().ordinal()];
        if (i9 == 1) {
            m2866b(window, z9);
        } else {
            if (i9 != 2) {
                return;
            }
            m2867c(window, z9);
        }
    }
}
