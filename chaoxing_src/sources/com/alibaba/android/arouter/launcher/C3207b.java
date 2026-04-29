package com.alibaba.android.arouter.launcher;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.core.C3204c;
import com.alibaba.android.arouter.core.InstrumentationC3203b;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.utils.C3210c;
import com.alibaba.android.arouter.utils.C3213f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import p179d1.C5684o;
import p262l0.C6117b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.launcher.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3207b {

    /* renamed from: a */
    public static ILogger f5644a = new C3210c("ARouter::");

    /* renamed from: b */
    public static volatile boolean f5645b = false;

    /* renamed from: c */
    public static volatile boolean f5646c = false;

    /* renamed from: d */
    public static volatile boolean f5647d = false;

    /* renamed from: e */
    public static volatile C3207b f5648e = null;

    /* renamed from: f */
    public static volatile boolean f5649f = false;

    /* renamed from: g */
    public static volatile ThreadPoolExecutor f5650g = C6117b.m20498a();

    /* renamed from: h */
    public static Handler f5651h;

    /* renamed from: i */
    public static Context f5652i;

    /* renamed from: j */
    public static InterceptorService f5653j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.android.arouter.launcher.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Postcard val$postcard;

        public a(Postcard postcard) {
            this.val$postcard = postcard;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Toast.makeText(C3207b.f5652i, "There's no route matched!\n Path = [" + this.val$postcard.getPath() + "]\n Group = [" + this.val$postcard.getGroup() + "]", 1).show();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.launcher.b$b */
    public class b implements InterceptorCallback {

        /* renamed from: a */
        public final /* synthetic */ int f5654a;

        /* renamed from: b */
        public final /* synthetic */ NavigationCallback f5655b;

        /* renamed from: c */
        public final /* synthetic */ Postcard f5656c;

        public b(int i9, NavigationCallback navigationCallback, Postcard postcard) {
            this.f5654a = i9;
            this.f5655b = navigationCallback;
            this.f5656c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            C3207b.this.m6425a(postcard, this.f5654a, this.f5655b);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th) {
            NavigationCallback navigationCallback = this.f5655b;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f5656c);
            }
            C3207b.f5644a.info("ARouter::", "Navigation failed, termination by interceptor : " + th.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.android.arouter.launcher.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NavigationCallback val$callback;
        final /* synthetic */ Context val$currentContext;
        final /* synthetic */ Intent val$intent;
        final /* synthetic */ Postcard val$postcard;
        final /* synthetic */ int val$requestCode;

        public c(int i9, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.val$requestCode = i9;
            this.val$currentContext = context;
            this.val$intent = intent;
            this.val$postcard = postcard;
            this.val$callback = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3207b.this.m6424C(this.val$requestCode, this.val$currentContext, this.val$intent, this.val$postcard, this.val$callback);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: v */
    public <T> T m6432v(Class<? extends T> cls) {
        try {
            Postcard postcardM6372b = C3204c.m6372b(cls.getName());
            if (postcardM6372b == null) {
                postcardM6372b = C3204c.m6372b(cls.getSimpleName());
            }
            if (postcardM6372b == null) {
                return null;
            }
            postcardM6372b.setContext(f5652i);
            C3204c.m6373c(postcardM6372b);
            return (T) postcardM6372b.getProvider();
        } catch (NoRouteFoundException e10) {
            f5644a.warning("ARouter::", e10.getMessage());
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.launcher.b$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5658a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f5658a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5658a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5658a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5658a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5658a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5658a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5658a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: A */
    public static synchronized void m6405A(ThreadPoolExecutor threadPoolExecutor) {
        f5650g = threadPoolExecutor;
    }

    /* renamed from: B */
    public static void m6406B(ILogger iLogger) {
        if (iLogger != null) {
            f5644a = iLogger;
        }
    }

    @Deprecated
    /* renamed from: g */
    public static void m6411g() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Log.i("ARouter::", "ARouter start attachBaseContext");
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            declaredField.set(objInvoke, new InstrumentationC3203b());
            Log.i("ARouter::", "ARouter hook instrumentation success!");
        } catch (Exception e10) {
            Log.e("ARouter::", "ARouter hook instrumentation failed! [" + e10.getMessage() + "]");
        }
    }

    @Deprecated
    /* renamed from: k */
    public static boolean m6412k() {
        return f5647d;
    }

    /* renamed from: l */
    public static boolean m6413l() {
        return f5646c;
    }

    /* renamed from: m */
    public static synchronized void m6414m() {
        try {
            if (m6413l()) {
                f5649f = false;
                C3204c.m6382l();
                f5644a.info("ARouter::", "ARouter destroy success!");
            } else {
                f5644a.error("ARouter::", "Destroy can be used in debug mode only!");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    /* renamed from: n */
    public static synchronized void m6415n() {
        f5647d = true;
    }

    /* renamed from: p */
    public static C3207b m6416p() {
        if (!f5649f) {
            throw new InitException("ARouterCore::Init::Invoke init(context) first!");
        }
        if (f5648e == null) {
            synchronized (C3207b.class) {
                try {
                    if (f5648e == null) {
                        f5648e = new C3207b();
                    }
                } finally {
                }
            }
        }
        return f5648e;
    }

    /* renamed from: q */
    public static synchronized boolean m6417q(Application application) {
        f5652i = application;
        C3204c.m6374d(application, f5650g);
        f5644a.info("ARouter::", "ARouter init success!");
        f5649f = true;
        f5651h = new Handler(Looper.getMainLooper());
        return true;
    }

    /* renamed from: s */
    public static boolean m6419s() {
        return f5645b;
    }

    /* renamed from: t */
    public static synchronized void m6420t() {
        f5645b = true;
        f5644a.info("ARouter::", "ARouter monitorMode on");
    }

    /* renamed from: w */
    public static synchronized void m6421w() {
        f5646c = true;
        f5644a.info("ARouter::", "ARouter openDebug");
    }

    /* renamed from: x */
    public static synchronized void m6422x() {
        f5644a.showLog(true);
        f5644a.info("ARouter::", "ARouter openLog");
    }

    /* renamed from: y */
    public static synchronized void m6423y() {
        f5644a.showStackTrace(true);
        f5644a.info("ARouter::", "ARouter printStackTrace");
    }

    /* renamed from: C */
    public final void m6424C(int i9, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i9 < 0) {
            ContextCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity) context, intent, i9, postcard.getOptionsBundle());
        } else {
            f5644a.warning("ARouter::", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (-1 != postcard.getEnterAnim() && -1 != postcard.getExitAnim() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }

    /* renamed from: e */
    public boolean m6426e(IRouteGroup iRouteGroup) {
        if (iRouteGroup == null) {
            return false;
        }
        try {
            HashMap map = new HashMap();
            iRouteGroup.loadInto(map);
            String str = null;
            for (Map.Entry<String, RouteMeta> entry : map.entrySet()) {
                String strM6430o = m6430o(entry.getKey());
                RouteMeta value = entry.getValue();
                if (str == null) {
                    str = strM6430o;
                }
                if (str != null && str.equals(strM6430o) && str.equals(value.getGroup())) {
                }
                return false;
            }
            C3204c.m6371a(str, iRouteGroup);
            f5644a.info("ARouter::", "Add route group [" + str + "] finish, " + map.size() + " new route meta.");
            return true;
        } catch (Exception e10) {
            f5644a.error("ARouter::", "Add route group dynamic exception!", e10);
            return false;
        }
    }

    /* renamed from: h */
    public Postcard m6427h(Uri uri) {
        if (uri == null || C3213f.m6450d(uri.toString())) {
            throw new HandlerException("ARouter::Parameter invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) C3206a.m6388j().m6404p(PathReplaceService.class);
        if (pathReplaceService != null) {
            uri = pathReplaceService.forUri(uri);
        }
        return new Postcard(uri.getPath(), m6430o(uri.getPath()), uri, null);
    }

    /* renamed from: f */
    public static void m6410f() {
        f5653j = (InterceptorService) C3206a.m6388j().m6399d("/arouter/service/interceptor").navigation();
    }

    /* renamed from: r */
    public static void m6418r(Object obj) {
        AutowiredService autowiredService = (AutowiredService) C3206a.m6388j().m6399d("/arouter/service/autowired").navigation();
        if (autowiredService != null) {
            autowiredService.autowire(obj);
        }
    }

    /* renamed from: a */
    public final Object m6425a(Postcard postcard, int i9, NavigationCallback navigationCallback) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Context context = postcard.getContext();
        int i10 = d.f5658a[postcard.getType().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4 || i10 == 5) {
                    try {
                        Object objNewInstance = postcard.getDestination().getConstructor(null).newInstance(null);
                        if (objNewInstance instanceof Fragment) {
                            ((Fragment) objNewInstance).setArguments(postcard.getExtras());
                            return objNewInstance;
                        }
                        if (objNewInstance instanceof androidx.fragment.app.Fragment) {
                            ((androidx.fragment.app.Fragment) objNewInstance).setArguments(postcard.getExtras());
                        }
                        return objNewInstance;
                    } catch (Exception e10) {
                        f5644a.error("ARouter::", "Fetch fragment instance error, " + C3213f.m6447a(e10.getStackTrace()));
                    }
                }
                return null;
            }
            return postcard.getProvider();
        }
        Intent intent = new Intent(context, postcard.getDestination());
        intent.putExtras(postcard.getExtras());
        int flags = postcard.getFlags();
        if (flags != 0) {
            intent.setFlags(flags);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(C5684o.f17438p);
        }
        String action = postcard.getAction();
        if (!C3213f.m6450d(action)) {
            intent.setAction(action);
        }
        m6433z(new c(i9, context, intent, postcard, navigationCallback));
        return null;
    }

    /* renamed from: i */
    public Postcard m6428i(String str) {
        if (!C3213f.m6450d(str)) {
            PathReplaceService pathReplaceService = (PathReplaceService) C3206a.m6388j().m6404p(PathReplaceService.class);
            if (pathReplaceService != null) {
                str = pathReplaceService.forString(str);
            }
            return m6429j(str, m6430o(str), Boolean.TRUE);
        }
        throw new HandlerException("ARouter::Parameter is invalid!");
    }

    /* renamed from: j */
    public Postcard m6429j(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (!C3213f.m6450d(str) && !C3213f.m6450d(str2)) {
            if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) C3206a.m6388j().m6404p(PathReplaceService.class)) != null) {
                str = pathReplaceService.forString(str);
            }
            return new Postcard(str, str2);
        }
        throw new HandlerException("ARouter::Parameter is invalid!");
    }

    /* renamed from: o */
    public final String m6430o(String str) {
        if (!C3213f.m6450d(str) && str.startsWith("/")) {
            try {
                String strSubstring = str.substring(1, str.indexOf("/", 1));
                if (!C3213f.m6450d(strSubstring)) {
                    return strSubstring;
                }
                throw new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
            } catch (Exception e10) {
                f5644a.warning("ARouter::", "Failed to extract default group! " + e10.getMessage());
                return null;
            }
        }
        throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
    }

    /* renamed from: u */
    public Object m6431u(Context context, Postcard postcard, int i9, NavigationCallback navigationCallback) {
        Context context2;
        PretreatmentService pretreatmentService = (PretreatmentService) C3206a.m6388j().m6404p(PretreatmentService.class);
        if (pretreatmentService != null && !pretreatmentService.onPretreatment(context, postcard)) {
            return null;
        }
        if (context == null) {
            context2 = f5652i;
        } else {
            context2 = context;
        }
        postcard.setContext(context2);
        try {
            C3204c.m6373c(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (!postcard.isGreenChannel()) {
                f5653j.doInterceptions(postcard, new b(i9, navigationCallback, postcard));
                return null;
            }
            return m6425a(postcard, i9, navigationCallback);
        } catch (NoRouteFoundException e10) {
            f5644a.warning("ARouter::", e10.getMessage());
            if (m6413l()) {
                m6433z(new a(postcard));
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) C3206a.m6388j().m6404p(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    /* renamed from: z */
    public final void m6433z(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f5651h.post(runnable);
        } else {
            runnable.run();
        }
    }
}
