package com.huawei.hms.hmsscankit;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.util.Log;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.scankit.p319p.C27588b4;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27809y3;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27486g {

    /* renamed from: a */
    public static boolean f103436a = false;

    /* renamed from: b */
    public static boolean f103437b = false;

    /* renamed from: c */
    public static boolean f103438c = false;

    /* renamed from: d */
    static int f103439d = Integer.MIN_VALUE;

    /* renamed from: e */
    static int f103440e = Integer.MIN_VALUE;

    /* renamed from: f */
    private static volatile Context f103441f;

    /* renamed from: a */
    public static int m110594a(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getInt("huawei_module_scankit_local", Integer.MAX_VALUE);
        } catch (PackageManager.NameNotFoundException unused) {
            C27718o4.m111792b("exception", "NameNotFoundException");
            return Integer.MAX_VALUE;
        }
    }

    /* renamed from: c */
    public static IRemoteCreator m110597c(Context context) {
        Context contextM110599e;
        Preconditions.checkNotNull(context);
        try {
            contextM110599e = m110599e(context);
        } catch (ClassNotFoundException unused) {
            C27718o4.m111792b("exception", "ClassNotFoundException");
        } catch (IllegalAccessException unused2) {
            C27718o4.m111792b("exception", "IllegalAccessException");
        } catch (InstantiationException unused3) {
            C27718o4.m111792b("exception", "InstantiationException");
        } catch (NoSuchMethodException unused4) {
            C27718o4.m111792b("exception", "NoSuchMethodException");
        } catch (InvocationTargetException unused5) {
            C27718o4.m111792b("exception", "InvocationTargetException");
        }
        if (contextM110599e == null) {
            return null;
        }
        Object objNewInstance = contextM110599e.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
        if (objNewInstance instanceof IBinder) {
            return IRemoteCreator.Stub.asInterface((IBinder) objNewInstance);
        }
        return null;
    }

    /* renamed from: d */
    public static IRemoteCreator m110598d(Context context) throws IllegalAccessException, InstantiationException {
        Preconditions.checkNotNull(context);
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.huawei.hms.scankit.Creator").newInstance();
            if (objNewInstance instanceof IBinder) {
                return IRemoteCreator.Stub.asInterface((IBinder) objNewInstance);
            }
            return null;
        } catch (ClassNotFoundException unused) {
            C27718o4.m111792b("exception", "ClassNotFoundException");
            return null;
        } catch (IllegalAccessException unused2) {
            C27718o4.m111792b("exception", "IllegalAccessException");
            return null;
        } catch (InstantiationException unused3) {
            C27718o4.m111792b("exception", "InvocationTargetException");
            return null;
        }
    }

    /* renamed from: e */
    public static Context m110599e(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Log.i("ScankitSDK", "ScankitSDK Version: SCAN2.12.0.301");
        m110596b(context);
        if (f103441f != null && !m110595a()) {
            Log.i("ScankitSDK", "context has been inited");
            return f103441f;
        }
        try {
            C27588b4.f103914a = false;
            if (f103439d == Integer.MIN_VALUE) {
                f103439d = m110594a(context);
            }
            Context moduleContext = DynamicModule.load(context.getApplicationContext(), DynamicModule.PREFER_REMOTE, "huawei_module_scankit").getModuleContext();
            if (f103440e == Integer.MIN_VALUE) {
                f103440e = DynamicModule.getRemoteVersion(context.getApplicationContext(), "huawei_module_scankit");
            }
            if (f103439d >= 21200300) {
                f103438c = true;
            } else {
                f103438c = false;
            }
            String strM112419b = C27809y3.m112419b(context);
            C27718o4.m111794d("ScankitSDK", "local Version: " + f103439d + " remote Version: " + f103440e);
            if (!m110595a() && f103439d < f103440e && !strM112419b.equals("com.huawei.scanner")) {
                f103436a = true;
                C27588b4.f103914a = true;
                C27588b4.f103915b = String.valueOf(f103440e);
                Log.i("ScankitSDK", "use remote scankit " + f103440e);
                f103441f = moduleContext;
                return f103441f;
            }
            C27718o4.m111794d("ScankitSDK", "use local Version: " + f103439d);
            m110596b(context);
            f103436a = false;
            f103441f = null;
            return context;
        } catch (DynamicModule.LoadingException e11) {
            C27718o4.m111792b("ScankitSDK", "ClassNotFoundException exception " + e11.getMessage());
            m110596b(context);
            return context;
        } catch (ClassNotFoundException unused) {
            C27718o4.m111792b("ScankitSDK", "ClassNotFoundException exception");
            m110596b(context);
            return context;
        } catch (IllegalAccessException unused2) {
            C27718o4.m111792b("ScankitSDK", "IllegalAccessException exception");
            m110596b(context);
            return context;
        } catch (NoSuchMethodException unused3) {
            C27718o4.m111792b("ScankitSDK", "NoSuchMethodException exception");
            m110596b(context);
            return context;
        } catch (RuntimeException unused4) {
            C27718o4.m111792b("ScankitSDK", "other RuntimeException exception");
            m110596b(context);
            return context;
        } catch (InvocationTargetException unused5) {
            C27718o4.m111792b("ScankitSDK", "InvocationTargetException exception");
            m110596b(context);
            return context;
        } catch (Exception unused6) {
            C27718o4.m111792b("ScankitSDK", "Exception exception");
            m110596b(context);
            return context;
        } catch (Throwable unused7) {
            C27718o4.m111792b("ScankitSDK", "Throwable exception");
            m110596b(context);
            return context;
        }
    }

    /* renamed from: b */
    public static void m110596b(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        context.getClassLoader().loadClass("com.huawei.hms.feature.DynamicModuleInitializer").getDeclaredMethod("initializeModule", Context.class).invoke(null, context);
    }

    /* renamed from: a */
    public static boolean m110595a() {
        return f103438c && f103436a && f103437b;
    }
}
