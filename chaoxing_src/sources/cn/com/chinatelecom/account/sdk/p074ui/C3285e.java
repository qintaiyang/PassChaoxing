package cn.com.chinatelecom.account.sdk.p074ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import cn.com.chinatelecom.account.sdk.C3263R;
import cn.com.chinatelecom.account.sdk.p074ui.C3284d;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3285e {

    /* renamed from: a */
    private static final int f4599a = C3263R.id.fake_status_bar_view;

    /* renamed from: a */
    public static int m6150a(Context context) {
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.e$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f4600a;

        static {
            int[] iArr = new int[C3284d.a.values().length];
            f4600a = iArr;
            try {
                iArr[C3284d.a.MIUI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4600a[C3284d.a.Flyme.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static void m6151a(Context context, int i11) {
        if (context instanceof Activity) {
            m6154a(((Activity) context).getWindow(), i11);
        }
    }

    /* renamed from: c */
    private static void m6158c(Window window, boolean z11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (window != null) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i11 = declaredField.getInt(null);
                int i12 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z11 ? i12 | i11 : (~i11) & i12);
                window.setAttributes(attributes);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m6152a(Context context, int i11, boolean z11) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (context instanceof Activity) {
            m6151a(context, i11);
            m6153a(context, z11);
        }
    }

    /* renamed from: b */
    private static void m6157b(Window window, boolean z11) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i11;
        try {
            Class<?> cls = window.getClass();
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i12 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class<?> cls3 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls3, cls3);
            if (z11) {
                i11 = i12;
            } else {
                i11 = 0;
            }
            method.invoke(window, Integer.valueOf(i11), Integer.valueOf(i12));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m6153a(Context context, boolean z11) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (context instanceof Activity) {
            m6156a(((Activity) context).getWindow(), z11);
        }
    }

    /* renamed from: a */
    public static void m6154a(Window window, int i11) {
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.clearFlags(134217728);
        window.getDecorView().setSystemUiVisibility(256);
        window.setStatusBarColor(i11);
    }

    /* renamed from: a */
    public static void m6155a(Window window, int i11, boolean z11) {
        Context context = window.getContext();
        window.addFlags(67108864);
        window.clearFlags(134217728);
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        View viewFindViewById = viewGroup.findViewById(R.id.content);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(0, z11 ? 0 : m6150a(context), 0, 0);
        }
        int i12 = f4599a;
        View viewFindViewById2 = viewGroup.findViewById(i12);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(i11);
            if (viewFindViewById2.getVisibility() == 8) {
                viewFindViewById2.setVisibility(0);
                return;
            }
            return;
        }
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, m6150a(context)));
        view.setBackgroundColor(i11);
        view.setId(i12);
        viewGroup.addView(view);
    }

    /* renamed from: a */
    private static void m6156a(Window window, boolean z11) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 23) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z11 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            return;
        }
        int i11 = AnonymousClass1.f4600a[C3284d.m6146a().ordinal()];
        if (i11 == 1) {
            m6157b(window, z11);
        } else {
            if (i11 != 2) {
                return;
            }
            m6158c(window, z11);
        }
    }
}
