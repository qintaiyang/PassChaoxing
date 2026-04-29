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
import com.alibaba.android.arouter.core.C3729c;
import com.alibaba.android.arouter.core.InstrumentationC3728b;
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
import com.alibaba.android.arouter.utils.C3735c;
import com.alibaba.android.arouter.utils.C3738f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import p729l0.C37287b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.launcher.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3732b {

    /* renamed from: a */
    public static ILogger f7371a = new C3735c("ARouter::");

    /* renamed from: b */
    public static volatile boolean f7372b = false;

    /* renamed from: c */
    public static volatile boolean f7373c = false;

    /* renamed from: d */
    public static volatile boolean f7374d = false;

    /* renamed from: e */
    public static volatile C3732b f7375e = null;

    /* renamed from: f */
    public static volatile boolean f7376f = false;

    /* renamed from: g */
    public static volatile ThreadPoolExecutor f7377g = C37287b.m153251a();

    /* renamed from: h */
    public static Handler f7378h;

    /* renamed from: i */
    public static Context f7379i;

    /* renamed from: j */
    public static InterceptorService f7380j;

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
            Toast.makeText(C3732b.f7379i, "There's no route matched!\n Path = [" + this.val$postcard.getPath() + "]\n Group = [" + this.val$postcard.getGroup() + "]", 1).show();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.launcher.b$b */
    public class b implements InterceptorCallback {

        /* renamed from: a */
        public final /* synthetic */ int f7381a;

        /* renamed from: b */
        public final /* synthetic */ NavigationCallback f7382b;

        /* renamed from: c */
        public final /* synthetic */ Postcard f7383c;

        public b(int i11, NavigationCallback navigationCallback, Postcard postcard) {
            this.f7381a = i11;
            this.f7382b = navigationCallback;
            this.f7383c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            C3732b.this.m9713a(postcard, this.f7381a, this.f7382b);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th2) {
            NavigationCallback navigationCallback = this.f7382b;
            if (navigationCallback != null) {
                navigationCallback.onInterrupt(this.f7383c);
            }
            C3732b.f7371a.info("ARouter::", "Navigation failed, termination by interceptor : " + th2.getMessage());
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

        public c(int i11, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
            this.val$requestCode = i11;
            this.val$currentContext = context;
            this.val$intent = intent;
            this.val$postcard = postcard;
            this.val$callback = navigationCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3732b.this.m9712C(this.val$requestCode, this.val$currentContext, this.val$intent, this.val$postcard, this.val$callback);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: v */
    public <T> T m9720v(Class<? extends T> cls) {
        try {
            Postcard postcardM9660b = C3729c.m9660b(cls.getName());
            if (postcardM9660b == null) {
                postcardM9660b = C3729c.m9660b(cls.getSimpleName());
            }
            if (postcardM9660b == null) {
                return null;
            }
            postcardM9660b.setContext(f7379i);
            C3729c.m9661c(postcardM9660b);
            return (T) postcardM9660b.getProvider();
        } catch (NoRouteFoundException e11) {
            f7371a.warning("ARouter::", e11.getMessage());
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.launcher.b$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7385a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f7385a = iArr;
            try {
                iArr[RouteType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7385a[RouteType.PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7385a[RouteType.BOARDCAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7385a[RouteType.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7385a[RouteType.FRAGMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7385a[RouteType.METHOD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7385a[RouteType.SERVICE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: A */
    public static synchronized void m9693A(ThreadPoolExecutor threadPoolExecutor) {
        f7377g = threadPoolExecutor;
    }

    /* renamed from: B */
    public static void m9694B(ILogger iLogger) {
        if (iLogger != null) {
            f7371a = iLogger;
        }
    }

    @Deprecated
    /* renamed from: g */
    public static void m9699g() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Log.i("ARouter::", "ARouter start attachBaseContext");
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            declaredField.set(objInvoke, new InstrumentationC3728b());
            Log.i("ARouter::", "ARouter hook instrumentation success!");
        } catch (Exception e11) {
            Log.e("ARouter::", "ARouter hook instrumentation failed! [" + e11.getMessage() + "]");
        }
    }

    @Deprecated
    /* renamed from: k */
    public static boolean m9700k() {
        return f7374d;
    }

    /* renamed from: l */
    public static boolean m9701l() {
        return f7373c;
    }

    /* renamed from: m */
    public static synchronized void m9702m() {
        try {
            if (m9701l()) {
                f7376f = false;
                C3729c.m9670l();
                f7371a.info("ARouter::", "ARouter destroy success!");
            } else {
                f7371a.error("ARouter::", "Destroy can be used in debug mode only!");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    /* renamed from: n */
    public static synchronized void m9703n() {
        f7374d = true;
    }

    /* renamed from: p */
    public static C3732b m9704p() {
        if (!f7376f) {
            throw new InitException("ARouterCore::Init::Invoke init(context) first!");
        }
        if (f7375e == null) {
            synchronized (C3732b.class) {
                try {
                    if (f7375e == null) {
                        f7375e = new C3732b();
                    }
                } finally {
                }
            }
        }
        return f7375e;
    }

    /* renamed from: q */
    public static synchronized boolean m9705q(Application application) {
        f7379i = application;
        C3729c.m9662d(application, f7377g);
        f7371a.info("ARouter::", "ARouter init success!");
        f7376f = true;
        f7378h = new Handler(Looper.getMainLooper());
        return true;
    }

    /* renamed from: s */
    public static boolean m9707s() {
        return f7372b;
    }

    /* renamed from: t */
    public static synchronized void m9708t() {
        f7372b = true;
        f7371a.info("ARouter::", "ARouter monitorMode on");
    }

    /* renamed from: w */
    public static synchronized void m9709w() {
        f7373c = true;
        f7371a.info("ARouter::", "ARouter openDebug");
    }

    /* renamed from: x */
    public static synchronized void m9710x() {
        f7371a.showLog(true);
        f7371a.info("ARouter::", "ARouter openLog");
    }

    /* renamed from: y */
    public static synchronized void m9711y() {
        f7371a.showStackTrace(true);
        f7371a.info("ARouter::", "ARouter printStackTrace");
    }

    /* renamed from: C */
    public final void m9712C(int i11, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i11 < 0) {
            ContextCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity) context, intent, i11, postcard.getOptionsBundle());
        } else {
            f7371a.warning("ARouter::", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (-1 != postcard.getEnterAnim() && -1 != postcard.getExitAnim() && (context instanceof Activity)) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }

    /* renamed from: e */
    public boolean m9714e(IRouteGroup iRouteGroup) {
        if (iRouteGroup == null) {
            return false;
        }
        try {
            HashMap map = new HashMap();
            iRouteGroup.loadInto(map);
            String str = null;
            for (Map.Entry<String, RouteMeta> entry : map.entrySet()) {
                String strM9718o = m9718o(entry.getKey());
                RouteMeta value = entry.getValue();
                if (str == null) {
                    str = strM9718o;
                }
                if (str != null && str.equals(strM9718o) && str.equals(value.getGroup())) {
                }
                return false;
            }
            C3729c.m9659a(str, iRouteGroup);
            f7371a.info("ARouter::", "Add route group [" + str + "] finish, " + map.size() + " new route meta.");
            return true;
        } catch (Exception e11) {
            f7371a.error("ARouter::", "Add route group dynamic exception!", e11);
            return false;
        }
    }

    /* renamed from: h */
    public Postcard m9715h(Uri uri) {
        if (uri == null || C3738f.m9738d(uri.toString())) {
            throw new HandlerException("ARouter::Parameter invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) C3731a.m9676j().m9692p(PathReplaceService.class);
        if (pathReplaceService != null) {
            uri = pathReplaceService.forUri(uri);
        }
        return new Postcard(uri.getPath(), m9718o(uri.getPath()), uri, null);
    }

    /* renamed from: f */
    public static void m9698f() {
        f7380j = (InterceptorService) C3731a.m9676j().m9687d("/arouter/service/interceptor").navigation();
    }

    /* renamed from: r */
    public static void m9706r(Object obj) {
        AutowiredService autowiredService = (AutowiredService) C3731a.m9676j().m9687d("/arouter/service/autowired").navigation();
        if (autowiredService != null) {
            autowiredService.autowire(obj);
        }
    }

    /* renamed from: a */
    public final Object m9713a(Postcard postcard, int i11, NavigationCallback navigationCallback) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Context context = postcard.getContext();
        int i12 = d.f7385a[postcard.getType().ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3 || i12 == 4 || i12 == 5) {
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
                    } catch (Exception e11) {
                        f7371a.error("ARouter::", "Fetch fragment instance error, " + C3738f.m9735a(e11.getStackTrace()));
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
            intent.addFlags(268435456);
        }
        String action = postcard.getAction();
        if (!C3738f.m9738d(action)) {
            intent.setAction(action);
        }
        m9721z(new c(i11, context, intent, postcard, navigationCallback));
        return null;
    }

    /* renamed from: i */
    public Postcard m9716i(String str) {
        if (!C3738f.m9738d(str)) {
            PathReplaceService pathReplaceService = (PathReplaceService) C3731a.m9676j().m9692p(PathReplaceService.class);
            if (pathReplaceService != null) {
                str = pathReplaceService.forString(str);
            }
            return m9717j(str, m9718o(str), Boolean.TRUE);
        }
        throw new HandlerException("ARouter::Parameter is invalid!");
    }

    /* renamed from: j */
    public Postcard m9717j(String str, String str2, Boolean bool) {
        PathReplaceService pathReplaceService;
        if (!C3738f.m9738d(str) && !C3738f.m9738d(str2)) {
            if (!bool.booleanValue() && (pathReplaceService = (PathReplaceService) C3731a.m9676j().m9692p(PathReplaceService.class)) != null) {
                str = pathReplaceService.forString(str);
            }
            return new Postcard(str, str2);
        }
        throw new HandlerException("ARouter::Parameter is invalid!");
    }

    /* renamed from: o */
    public final String m9718o(String str) {
        if (!C3738f.m9738d(str) && str.startsWith("/")) {
            try {
                String strSubstring = str.substring(1, str.indexOf("/", 1));
                if (!C3738f.m9738d(strSubstring)) {
                    return strSubstring;
                }
                throw new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
            } catch (Exception e11) {
                f7371a.warning("ARouter::", "Failed to extract default group! " + e11.getMessage());
                return null;
            }
        }
        throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
    }

    /* renamed from: u */
    public Object m9719u(Context context, Postcard postcard, int i11, NavigationCallback navigationCallback) {
        Context context2;
        PretreatmentService pretreatmentService = (PretreatmentService) C3731a.m9676j().m9692p(PretreatmentService.class);
        if (pretreatmentService != null && !pretreatmentService.onPretreatment(context, postcard)) {
            return null;
        }
        if (context == null) {
            context2 = f7379i;
        } else {
            context2 = context;
        }
        postcard.setContext(context2);
        try {
            C3729c.m9661c(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (!postcard.isGreenChannel()) {
                f7380j.doInterceptions(postcard, new b(i11, navigationCallback, postcard));
                return null;
            }
            return m9713a(postcard, i11, navigationCallback);
        } catch (NoRouteFoundException e11) {
            f7371a.warning("ARouter::", e11.getMessage());
            if (m9701l()) {
                m9721z(new a(postcard));
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) C3731a.m9676j().m9692p(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    /* renamed from: z */
    public final void m9721z(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f7378h.post(runnable);
        } else {
            runnable.run();
        }
    }
}
