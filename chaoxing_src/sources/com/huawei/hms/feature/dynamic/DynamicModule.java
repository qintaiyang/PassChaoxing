package com.huawei.hms.feature.dynamic;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.IDynamicInstall;
import com.huawei.hms.feature.dynamic.IDynamicLoader;
import com.huawei.hms.feature.dynamic.p307e.C27332a;
import com.huawei.hms.feature.dynamic.p307e.C27334c;
import com.huawei.hms.feature.dynamic.p307e.C27335d;
import com.huawei.hms.feature.dynamic.p307e.C27336e;
import com.huawei.hms.feature.dynamic.p308f.C27339c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DynamicModule {
    public static final int MODULE_INTER_ERROR = 3;
    public static final int MODULE_NEED_UPDATE = 2;
    public static final int MODULE_NORMAL = 0;
    public static final int MODULE_NOT_EXIST = 1;
    public static final int MODULE_NOT_PRESET_HSF = 5;
    public static final int MODULE_NOT_READY = 4;

    /* renamed from: c */
    public static final int f102919c = 256;

    /* renamed from: d */
    public static final int f102920d = -100;

    /* renamed from: i */
    public static int f102925i = 0;

    /* renamed from: j */
    public static final int f102926j = 1;

    /* renamed from: k */
    public static final int f102927k = 2;

    /* renamed from: l */
    public static int f102928l;

    /* renamed from: a */
    public Context f102931a;
    public static final VersionPolicy PREFER_REMOTE = new C27336e();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new C27334c();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new C27335d();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new C27336e();

    /* renamed from: b */
    public static final String f102918b = DynamicModule.class.getSimpleName();

    /* renamed from: e */
    public static final ThreadLocal<HashMap<String, Boolean>> f102921e = new ThreadLocal<>();

    /* renamed from: f */
    public static final ThreadLocal<HashMap<String, String>> f102922f = new ThreadLocal<>();

    /* renamed from: g */
    public static final ThreadLocal<HashMap<String, IDynamicLoader>> f102923g = new ThreadLocal<>();

    /* renamed from: h */
    public static final ThreadLocal<HashMap<String, ClassLoader>> f102924h = new ThreadLocal<>();

    /* renamed from: m */
    public static HashMap<String, Boolean> f102929m = new HashMap<>();

    /* renamed from: n */
    public static HashMap<String, Boolean> f102930n = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DynamicLoaderClassLoader {

        /* renamed from: a */
        public static HashMap<String, ClassLoader> f102932a = new HashMap<>();

        public static ClassLoader getsClassLoader(String str) {
            return f102932a.get(str);
        }

        public static void setsClassLoader(String str, ClassLoader classLoader) {
            f102932a.put(str, classLoader);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LoadingException extends Exception {

        /* renamed from: a */
        public Bundle f102933a;

        public LoadingException(String str) {
            super(str);
        }

        public LoadingException(String str, Bundle bundle) {
            super(str);
            this.f102933a = bundle;
        }

        public Bundle getBundle() {
            return this.f102933a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface VersionPolicy {
        Bundle getModuleInfo(Context context, String str) throws LoadingException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$a */
    public static class C27318a extends HashMap<String, ClassLoader> {

        /* renamed from: a */
        public final /* synthetic */ String f102934a;

        /* renamed from: b */
        public final /* synthetic */ ClassLoader f102935b;

        public C27318a(String str, ClassLoader classLoader) {
            this.f102934a = str;
            this.f102935b = classLoader;
            put(str, classLoader);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$b */
    public static class C27319b extends HashMap<String, ClassLoader> {

        /* renamed from: a */
        public final /* synthetic */ String f102936a;

        /* renamed from: b */
        public final /* synthetic */ ClassLoader f102937b;

        public C27319b(String str, ClassLoader classLoader) {
            this.f102936a = str;
            this.f102937b = classLoader;
            put(str, classLoader);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$c */
    public static class CallableC27320c implements Callable<Bundle> {

        /* renamed from: a */
        public final /* synthetic */ Context f102938a;

        /* renamed from: b */
        public final /* synthetic */ Bundle f102939b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Bundle call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Bundle bundleQueryHMSModuleBundle = DynamicModule.queryHMSModuleBundle(this.f102938a, InterfaceC27329b.f102983e, this.f102939b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bundleQueryHMSModuleBundle;
            } catch (Exception e11) {
                Logger.m109760w(DynamicModule.f102918b, "Query provider error.", e11);
                Bundle bundle = new Bundle();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bundle;
            }
        }

        public CallableC27320c(Context context, Bundle bundle) {
            this.f102938a = context;
            this.f102939b = bundle;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Bundle call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bundle bundleCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bundleCall;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$d */
    public static class C27321d extends HashMap<String, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f102940a;

        public C27321d(String str) {
            this.f102940a = str;
            put(str, Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$e */
    public static class C27322e extends HashMap<String, String> {

        /* renamed from: a */
        public final /* synthetic */ String f102941a;

        /* renamed from: b */
        public final /* synthetic */ String f102942b;

        public C27322e(String str, String str2) {
            this.f102941a = str;
            this.f102942b = str2;
            put(str, str2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$f */
    public static class C27323f extends HashMap<String, IDynamicLoader> {

        /* renamed from: a */
        public final /* synthetic */ String f102943a;

        /* renamed from: b */
        public final /* synthetic */ IBinder f102944b;

        public C27323f(String str, IBinder iBinder) {
            this.f102943a = str;
            this.f102944b = iBinder;
            put(str, IDynamicLoader.Stub.asInterface(iBinder));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.feature.dynamic.DynamicModule$g */
    public static class C27324g extends Exception {
        public C27324g(String str) {
            super(str);
        }

        public /* synthetic */ C27324g(String str, C27318a c27318a) {
            this(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0116  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m109803a(Context context, String str, Bundle bundle) throws Throwable {
        int i11;
        boolean zM109816a;
        int i12;
        String str2;
        Bundle bundle2 = new Bundle();
        LoadingException loadingException = null;
        try {
            bundle2 = queryHMSModuleBundle(context, InterfaceC27329b.f102983e, bundle);
            i11 = bundle2.getInt(InterfaceC27329b.f102989k);
            try {
                zM109816a = m109816a(str, bundle2.getInt(InterfaceC27329b.f103004z));
            } catch (LoadingException e11) {
                e = e11;
                Logger.m109759w(f102918b, "Get loader in HMS failed:" + e.getMessage());
                loadingException = e.getBundle() != null ? new LoadingException(e.getMessage(), e.getBundle()) : new LoadingException(e.getMessage());
                zM109816a = false;
                Bundle assetModuleInfo = AssetLoadManager.getAssetModuleInfo(context, InterfaceC27329b.f102983e);
                i12 = assetModuleInfo.getInt(InterfaceC27329b.f102991m);
                String string = assetModuleInfo.getString(InterfaceC27329b.f102992n);
                if (i11 != 0) {
                }
                String str3 = f102918b;
                Logger.m109755i(str3, "HMS loader version:" + i11 + ", asset loader version:" + i12);
                if (i11 <= i12) {
                }
            } catch (Exception e12) {
                e = e12;
                Logger.m109759w(f102918b, "Get hms loader info failed:" + e.getMessage());
                zM109816a = false;
                Bundle assetModuleInfo2 = AssetLoadManager.getAssetModuleInfo(context, InterfaceC27329b.f102983e);
                i12 = assetModuleInfo2.getInt(InterfaceC27329b.f102991m);
                String string2 = assetModuleInfo2.getString(InterfaceC27329b.f102992n);
                if (i11 != 0) {
                }
                String str32 = f102918b;
                Logger.m109755i(str32, "HMS loader version:" + i11 + ", asset loader version:" + i12);
                if (i11 <= i12) {
                }
            }
        } catch (LoadingException e13) {
            e = e13;
            i11 = 0;
        } catch (Exception e14) {
            e = e14;
            i11 = 0;
        }
        Bundle assetModuleInfo22 = AssetLoadManager.getAssetModuleInfo(context, InterfaceC27329b.f102983e);
        i12 = assetModuleInfo22.getInt(InterfaceC27329b.f102991m);
        String string22 = assetModuleInfo22.getString(InterfaceC27329b.f102992n);
        if (i11 != 0 && i12 == 0) {
            Logger.m109759w(f102918b, "No available dynamic loader in HMS and asset.");
            if (loadingException == null) {
                return 0;
            }
            throw loadingException;
        }
        String str322 = f102918b;
        Logger.m109755i(str322, "HMS loader version:" + i11 + ", asset loader version:" + i12);
        if (i11 <= i12) {
            Logger.m109755i(str322, "Choose dynamicLoader in asset.");
            bundle.putString(InterfaceC27329b.f102996r, string22);
            bundle.putInt(InterfaceC27329b.f102995q, i12);
            return i12;
        }
        Logger.m109755i(str322, "Choose dynamicLoader in HMS.");
        if (zM109816a) {
            Logger.m109755i(str322, "Need to copy HMS dynamicLoader to local dir.");
            ModuleCopy.copyModule(context, bundle2);
        }
        String string3 = bundle2.getString(InterfaceC27329b.f102992n);
        if (TextUtils.isEmpty(string3) || !new File(string3).exists()) {
            str2 = "HMS dynamicloader is not available, choose assets loader as default.";
        } else {
            if (ModuleCopy.isLocalModuleFile(context, string3) || C27339c.m109843a(context, string3)) {
                bundle.putString(InterfaceC27329b.f102996r, string3);
                bundle.putInt(InterfaceC27329b.f102995q, i11);
                return i11;
            }
            str2 = "checkPathValidity failed, choose assets loader as default.";
        }
        Logger.m109755i(str322, str2);
        bundle.putString(InterfaceC27329b.f102996r, string22);
        bundle.putInt(InterfaceC27329b.f102995q, i12);
        return i11;
    }

    /* renamed from: b */
    public static Bundle m109817b(Context context, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, LoadingException, InvocationTargetException {
        boolean z11 = false;
        try {
            try {
                Class<?> clsM109812a = m109812a(context);
                Method declaredMethod = clsM109812a.getDeclaredMethod("getsClassLoader", String.class);
                Method declaredMethod2 = clsM109812a.getDeclaredMethod("setsClassLoader", String.class, ClassLoader.class);
                ClassLoader classLoader = (ClassLoader) declaredMethod.invoke(null, str);
                if (classLoader == null) {
                    try {
                        String str2 = f102918b;
                        Logger.m109755i(str2, "No available cached loader, query remote.");
                        Bundle bundleM109821c = m109821c(context, str);
                        synchronized (DynamicModule.class) {
                            try {
                                HashMap<String, String> map = f102922f.get();
                                Objects.requireNonNull(map);
                                String str3 = map.get(str);
                                if (TextUtils.isEmpty(str3)) {
                                    return bundleM109821c;
                                }
                                if (!C27339c.m109843a(context, str3)) {
                                    Logger.m109759w(str2, "The loaderPath is invalid.");
                                    throw new LoadingException("getHMSModuleInfo: checkPathValidity failed.");
                                }
                                C27332a c27332a = new C27332a(str3, ClassLoader.getSystemClassLoader());
                                m109815a(str, c27332a);
                                declaredMethod2.invoke(null, str, c27332a);
                                f102921e.set(new C27321d(str));
                                return bundleM109821c;
                            } finally {
                            }
                        }
                    } catch (C27324g unused) {
                    }
                } else if (classLoader != ClassLoader.getSystemClassLoader()) {
                    Logger.m109755i(f102918b, "Cached loader is available, ready to use it.");
                    try {
                        m109815a(str, classLoader);
                    } catch (LoadingException e11) {
                        Logger.m109760w(f102918b, "Get loader interface failed.", e11);
                    }
                    z11 = true;
                }
            } catch (LoadingException e12) {
                throw e12;
            }
        } catch (Exception e13) {
            Logger.m109760w(f102918b, "failed to load.", e13);
        }
        HashMap<String, Boolean> map2 = new HashMap<>();
        map2.put(str, Boolean.valueOf(z11));
        f102921e.set(map2);
        return new Bundle();
    }

    /* renamed from: c */
    public static Bundle m109821c(Context context, String str) throws C27324g, LoadingException {
        try {
            Bundle bundleQueryHMSModuleBundle = queryHMSModuleBundle(context, str);
            String string = bundleQueryHMSModuleBundle.getString(InterfaceC27329b.f102996r);
            if (!TextUtils.isEmpty(string) && new File(string).exists()) {
                f102922f.set(new C27322e(str, string));
                Logger.m109755i(f102918b, "Query remote version by module name:" + str + " success.");
                return bundleQueryHMSModuleBundle;
            }
            Logger.m109759w(f102918b, "The loader_path:" + string + " in query bundle is not available,change the module version to:-100");
            bundleQueryHMSModuleBundle.putInt(InterfaceC27329b.f102989k, -100);
            return bundleQueryHMSModuleBundle;
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception unused) {
            throw new C27324g("failed to Query remote version.", null);
        }
    }

    public static int getLocalVersion(Context context, String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        if (context == null || str.length() == 0 || str.length() > 256) {
            Logger.m109752e(f102918b, "Invalid context or moduleName.");
            return 0;
        }
        try {
            String str2 = AssetLoadManager.f102897d + str + ".ModuleDescriptor";
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            return context.getClassLoader().loadClass(str2).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.m109759w(f102918b, "Cannot find the class of module descriptor for " + str);
            return 0;
        } catch (Exception e11) {
            Logger.m109760w(f102918b, "Get local module info failed.", e11);
            return 0;
        }
    }

    public static DynamicModule loadV3(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        return loadV3(context, versionPolicy, str, new Bundle());
    }

    public static Bundle queryHMSModuleBundle(Context context, String str) throws C27324g, LoadingException {
        return queryHMSModuleBundle(context, str, null);
    }

    /* renamed from: a */
    public static int m109804a(VersionPolicy versionPolicy) {
        if (versionPolicy instanceof C27336e) {
            return 1;
        }
        if (versionPolicy instanceof C27335d) {
            return 2;
        }
        return versionPolicy instanceof C27334c ? 3 : 0;
    }

    /* renamed from: b */
    public static DynamicModule m109818b(Context context, VersionPolicy versionPolicy, String str, Bundle bundle) throws Throwable {
        String str2 = f102918b;
        Logger.m109755i(str2, "dynamic-api version: 10024300");
        m109814a(context, versionPolicy, str, bundle);
        try {
            int iM109803a = m109803a(context, str, bundle);
            if (iM109803a >= 10015300) {
                Logger.m109755i(str2, "Load start in new-version-policy.");
                return m109809a(context, str, versionPolicy, bundle);
            }
            if (iM109803a <= 0) {
                throw new LoadingException("Cannot find a valid dynamicLoader in HMS and local.");
            }
            Logger.m109755i(str2, "Load start in old-version-policy.");
            return m109808a(context, str, versionPolicy);
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception e12) {
            Logger.m109752e(f102918b, "Other exception:" + e12);
            throw new LoadingException("Load failed.");
        }
    }

    /* renamed from: c */
    public static DynamicModule m109822c(Context context, String str, Bundle bundle) throws LoadingException {
        Boolean bool;
        IDynamicLoader iDynamicLoader;
        try {
            synchronized (DynamicModule.class) {
                HashMap<String, Boolean> map = f102921e.get();
                Objects.requireNonNull(map);
                bool = map.get(str);
                HashMap<String, IDynamicLoader> map2 = f102923g.get();
                Objects.requireNonNull(map2);
                iDynamicLoader = map2.get(str);
            }
            if (bool == null || iDynamicLoader == null) {
                throw new LoadingException("The loader for " + str + " was not prepared.");
            }
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            Context contextM109805a = m109805a(context, str, bundle, iDynamicLoader);
            if (contextM109805a != null) {
                return new DynamicModule(contextM109805a);
            }
            throw new LoadingException("Failed to get remote module context: null");
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception unused) {
            throw new LoadingException("Load Module Error.");
        }
    }

    public static void enable3rdPhone(String str, boolean z11) {
        f102929m.put(str, Boolean.valueOf(z11));
    }

    public static void enableLowEMUI(String str, boolean z11) {
        f102930n.put(str, Boolean.valueOf(z11));
    }

    public static Bundle getRemoteModuleInfo(Context context, String str) throws LoadingException {
        try {
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception e12) {
            Logger.m109760w(f102918b, "Get remote module info for " + str + " failed.", e12);
        }
        synchronized (DynamicModule.class) {
            try {
                ThreadLocal<HashMap<String, Boolean>> threadLocal = f102921e;
                if (threadLocal.get() == null || threadLocal.get().get(str) == null || !threadLocal.get().get(str).booleanValue()) {
                    Bundle bundleM109817b = m109817b(context, str);
                    if (bundleM109817b.getInt(InterfaceC27329b.f102989k) > 0) {
                        return bundleM109817b;
                    }
                }
                if (threadLocal.get().get(str).booleanValue()) {
                    try {
                        return m109821c(context, str);
                    } catch (C27324g e13) {
                        Logger.m109760w(f102918b, "Query remote module info in HMS failed.", e13);
                    }
                }
                return new Bundle();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static int getRemoteVersion(Context context, String str) throws LoadingException {
        try {
            Bundle bundleM109821c = m109821c(context, str);
            if (bundleM109821c != null && !bundleM109821c.isEmpty()) {
                return bundleM109821c.getInt(InterfaceC27329b.f102989k);
            }
            Logger.m109759w(f102918b, "Query remote module:" + str + " info failed.");
            throw new LoadingException("Query remote module info failed: null or empty.");
        } catch (C27324g e11) {
            Logger.m109759w(f102918b, "Query remote module:" + str + " exception:" + e11);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void install(Context context, int i11) throws LoadingException {
        String str = f102918b;
        Logger.m109755i(str, "dynamic-api version: 10024300");
        if (context == null) {
            Logger.m109752e(str, "The input context is null.");
            return;
        }
        try {
            f102928l = i11;
            Logger.m109755i(str, "Query HMS provider timeOut is set to:" + f102928l + " ms.");
            IDynamicInstall iDynamicInstallM109820b = m109820b(context);
            if (iDynamicInstallM109820b == null) {
                throw new LoadingException("Get dynamicInstaller failed.");
            }
            Bundle bundleInstall = iDynamicInstallM109820b.install(ObjectWrapper.wrap(context), new Bundle());
            if (bundleInstall == null) {
                throw new LoadingException("Get install info failed: moduleBundle is null.");
            }
            C27331d.m109834a().m109835a(bundleInstall);
            Logger.m109755i(str, "Install module success.");
        } catch (RemoteException e11) {
            e = e11;
            if (f102925i != 2 || getLocalVersion(context, InterfaceC27329b.f102983e) <= 0) {
                Logger.m109760w(f102918b, "Install module failed.", e);
            }
            String str2 = f102918b;
            Logger.m109755i(str2, "Ready to use local loader-fallback to retry:");
            try {
                Bundle bundleInstall2 = m109823c(context).install(ObjectWrapper.wrap(context), new Bundle());
                if (bundleInstall2 == null) {
                    throw new LoadingException("Retry: get install info failed: moduleBundle is null.");
                }
                C27331d.m109834a().m109835a(bundleInstall2);
                Logger.m109755i(str2, "Retry install module with local loader-fallback success.");
            } catch (RemoteException | LoadingException | NullPointerException e12) {
                Logger.m109760w(f102918b, "Retry failed with local loader-fallback.", e12);
            }
        } catch (LoadingException e13) {
            e = e13;
            if (f102925i != 2) {
            }
            Logger.m109760w(f102918b, "Install module failed.", e);
        } catch (NullPointerException e14) {
            e = e14;
            if (f102925i != 2) {
            }
            Logger.m109760w(f102918b, "Install module failed.", e);
        }
    }

    public static DynamicModule load(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        return m109818b(context, versionPolicy, str, new Bundle());
    }

    public static DynamicModule loadV2(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        Bundle bundle = new Bundle();
        bundle.putString(InterfaceC27329b.f102997s, "v2");
        return m109818b(context, versionPolicy, str, bundle);
    }

    public static DynamicModule loadV3(Context context, VersionPolicy versionPolicy, String str, Bundle bundle) throws LoadingException {
        bundle.putString(InterfaceC27329b.f102997s, InterfaceC27329b.f102999u);
        return m109818b(context, versionPolicy, str, bundle);
    }

    public static Bundle queryHMSModuleBundle(Context context, String str, Bundle bundle) throws C27324g, LoadingException {
        C27318a c27318a = null;
        try {
            if (!C27339c.m109842a(context)) {
                Logger.m109759w(f102918b, "No valid HMS Core in this device.");
                throw new C27324g("HMS Core is not installed.", c27318a);
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                throw new C27324g("Query remote version failed: null contentResolver.", c27318a);
            }
            Bundle bundleCall = contentResolver.call(Uri.parse(InterfaceC27329b.f102979a), str, (String) null, bundle);
            if (bundleCall == null) {
                Logger.m109759w(f102918b, "Failed to get bundle info:null.");
                throw new C27324g("Query remote version failed: null bundle info.", c27318a);
            }
            int i11 = bundleCall.getInt(InterfaceC27329b.f102986h);
            String string = bundleCall.getString(InterfaceC27329b.f102996r);
            String str2 = f102918b;
            Logger.m109755i(str2, "bundle info: errorCode:" + i11 + ", moduleVersion:" + bundleCall.getInt(InterfaceC27329b.f102989k) + ", modulePath:" + bundleCall.getString(InterfaceC27329b.f102992n) + ", loader_version:" + bundleCall.getInt(InterfaceC27329b.f102995q) + ", loaderPath:" + string + ", armeabiType:" + bundleCall.getInt(InterfaceC27329b.f103000v));
            if (i11 == 0) {
                return bundleCall;
            }
            Logger.m109759w(str2, "Failed to get " + str + " bundle info, errcode:" + i11);
            throw new LoadingException("Query " + str + " unavailable, errorCode:" + i11, bundleCall);
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception unused) {
            throw new C27324g("failed to get :" + str + " info from HMS Core.", c27318a);
        }
    }

    public final Context getModuleContext() {
        return this.f102931a;
    }

    public DynamicModule(Context context) {
        this.f102931a = context;
    }

    /* renamed from: a */
    public static Context m109805a(Context context, String str, Bundle bundle, IDynamicLoader iDynamicLoader) throws LoadingException {
        try {
            IObjectWrapper iObjectWrapperLoad = iDynamicLoader.load(ObjectWrapper.wrap(context), str, bundle.getInt(InterfaceC27329b.f102989k), ObjectWrapper.wrap(bundle));
            Object objUnwrap = ObjectWrapper.unwrap(iObjectWrapperLoad);
            if (objUnwrap == null) {
                Logger.m109759w(f102918b, "Get remote context is null, module:" + str);
                return null;
            }
            if (objUnwrap instanceof Context) {
                Logger.m109755i(f102918b, "Get context for module:" + str + " success.");
                return (Context) objUnwrap;
            }
            if (objUnwrap instanceof Bundle) {
                Logger.m109755i(f102918b, "Get module info bundle for " + str);
                return m109806a(context, str, bundle, iDynamicLoader, (Bundle) objUnwrap);
            }
            if (!objUnwrap.getClass().getName().equals(LoadingException.class.getName())) {
                Logger.m109759w(f102918b, "Get remote context is null, module:" + str);
                return null;
            }
            Bundle bundle2 = (Bundle) ObjectWrapper.unwrap(iObjectWrapperLoad).getClass().getDeclaredMethod("getBundle", null).invoke(ObjectWrapper.unwrap(iObjectWrapperLoad), null);
            Logger.m109759w(f102918b, "Successfully get the bundle in exception.");
            throw new LoadingException("Failed to load, please check the bundle in exception.", bundle2);
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception e12) {
            Logger.m109760w(f102918b, "Failed to get module context for:" + str, e12);
            return null;
        }
    }

    /* renamed from: b */
    public static DynamicModule m109819b(Context context, String str, Bundle bundle) throws LoadingException {
        ClassLoader classLoader;
        synchronized (DynamicModule.class) {
            try {
                ThreadLocal<HashMap<String, ClassLoader>> threadLocal = f102924h;
                if (threadLocal.get() == null || threadLocal.get().get(str) == null) {
                    Logger.m109755i(f102918b, "No available cached loader for module:" + str);
                    classLoader = null;
                } else {
                    Logger.m109755i(f102918b, "Cached loader for module is available, ready to use it.");
                    classLoader = threadLocal.get().get(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        IDynamicLoader iDynamicLoaderM109811a = m109811a(context, str, bundle.getString(InterfaceC27329b.f102996r), classLoader);
        if (iDynamicLoaderM109811a == null) {
            throw new LoadingException("Failed to get iDynamicLoader: null.");
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        Context contextM109805a = m109805a(context, str, bundle, iDynamicLoaderM109811a);
        if (contextM109805a != null) {
            return new DynamicModule(contextM109805a);
        }
        throw new LoadingException("New version policy: Failed to get module context: null.");
    }

    /* renamed from: c */
    public static IDynamicInstall m109823c(Context context) throws LoadingException {
        try {
            return (IDynamicInstall) context.getClassLoader().loadClass(InterfaceC27329b.f102985g).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e11) {
            throw new LoadingException("getLocalLoaderFallback: failed to instantiate dynamic loader: " + e11.getMessage());
        }
    }

    public static Set<String> getInstalledModuleInfo() {
        return C27331d.m109834a().f103012a;
    }

    public static Bundle getLocalModuleInfo(Context context, String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        int localVersion = getLocalVersion(context, str);
        Bundle bundle = new Bundle();
        bundle.putString(InterfaceC27329b.f102988j, str);
        bundle.putInt(InterfaceC27329b.f102990l, localVersion);
        return bundle;
    }

    /* renamed from: a */
    public static Context m109806a(Context context, String str, Bundle bundle, IDynamicLoader iDynamicLoader, Bundle bundle2) throws SecurityException, LoadingException {
        Object objUnwrap;
        bundle.putInt(InterfaceC27329b.f103001w, 4);
        if (AssetLoadManager.getAssetModuleInfo(context, str).getInt(InterfaceC27329b.f102991m, 0) <= 0) {
            Logger.m109755i(f102918b, "No fallback module in assets.");
            throw new LoadingException("Load exception, please check the bundle in exception.", bundle2);
        }
        try {
            objUnwrap = ObjectWrapper.unwrap(iDynamicLoader.load(ObjectWrapper.wrap(context), str, bundle.getInt(InterfaceC27329b.f102989k), ObjectWrapper.wrap(bundle)));
        } catch (RemoteException e11) {
            Logger.m109760w(f102918b, "tryWithAssetsModule RemoteException.", e11);
            objUnwrap = null;
        }
        if (!(objUnwrap instanceof Context)) {
            Logger.m109759w(f102918b, "tryWithAssetsModule get dynamicContext failed: null or wrong type.");
            throw new LoadingException("Load exception, please check the bundle in exception.", bundle2);
        }
        Logger.m109755i(f102918b, "get dynamic module context for:" + str + " from assets fallback success.");
        return (Context) objUnwrap;
    }

    /* renamed from: b */
    public static IDynamicInstall m109820b(Context context) throws LoadingException {
        int i11;
        String string = null;
        int localVersion = 0;
        try {
            Bundle bundleM109807a = m109807a(context, (Bundle) null);
            string = bundleM109807a.getString(InterfaceC27329b.f102996r);
            i11 = bundleM109807a.getInt(InterfaceC27329b.f102995q);
        } catch (Exception e11) {
            Logger.m109760w(f102918b, "Cannot get remote HMS dynamicLoader.", e11);
            i11 = 0;
        }
        try {
            localVersion = getLocalVersion(context, InterfaceC27329b.f102983e);
        } catch (Exception e12) {
            Logger.m109760w(f102918b, "Cannot find local dynamicLoader fallback.", e12);
        }
        String str = f102918b;
        Logger.m109755i(str, "DynamicLoader remoteHMSVersion:" + i11 + ", hmsLoaderPath:" + string + ", localLoaderVersion:" + localVersion);
        int iMax = Math.max(i11, localVersion);
        if (iMax > 10009300) {
            if (i11 <= localVersion) {
                Logger.m109755i(str, "Choose local dynamicLoader fallback: ");
                f102925i = 2;
                return m109823c(context);
            }
            Logger.m109755i(str, "Choose hms dynamicLoader: " + string);
            f102925i = 1;
            return m109810a(context, string);
        }
        Logger.m109759w(str, "The current version:" + iMax + " is too low.");
        throw new LoadingException("The loader version:" + iMax + " is too low to support HFF.");
    }

    /* renamed from: a */
    public static Bundle m109807a(Context context, Bundle bundle) throws C27324g {
        C27318a c27318a = null;
        try {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            FutureTask futureTask = new FutureTask(new CallableC27320c(context, bundle));
            executorServiceNewSingleThreadExecutor.execute(futureTask);
            Bundle bundle2 = (Bundle) futureTask.get(f102928l, TimeUnit.MILLISECONDS);
            String string = bundle2.getString(InterfaceC27329b.f102996r);
            if (!TextUtils.isEmpty(string) && new File(string).exists()) {
                Logger.m109755i(f102918b, "Query HMS module:huawei_module_dynamicloader info success.");
                return bundle2;
            }
            Logger.m109759w(f102918b, "The loader_path:" + string + " is not available.");
            throw new C27324g("The loader_path in queryBundle is empty or not exist.", c27318a);
        } catch (TimeoutException unused) {
            Logger.m109759w(f102918b, "Query hms provider timeout: over " + f102928l + " ms, choose the local loader fallback.");
            return new Bundle();
        } catch (Exception e11) {
            Logger.m109760w(f102918b, "FutureTask: query provider exception.", e11);
            throw new C27324g("failed to get :huawei_module_dynamicloader info.", c27318a);
        }
    }

    /* renamed from: a */
    public static DynamicModule m109808a(Context context, String str, VersionPolicy versionPolicy) throws LoadingException {
        Bundle moduleInfo = versionPolicy.getModuleInfo(context, str);
        if (moduleInfo.getInt(InterfaceC27329b.f102989k) <= 0) {
            if (moduleInfo.getInt(InterfaceC27329b.f102990l) <= 0) {
                throw new LoadingException("Query remote version and local version failed.");
            }
            Logger.m109755i(f102918b, "Remote version is invalid, use local context.");
            return new DynamicModule(context.getApplicationContext());
        }
        try {
            return m109822c(context, str, moduleInfo);
        } catch (LoadingException e11) {
            Logger.m109760w(f102918b, "Failed to load remote module.", e11);
            if (getLocalVersion(context, str) <= 0) {
                throw e11;
            }
            Logger.m109750d(f102918b, "Local module version is valid, use local fallback.");
            return new DynamicModule(context.getApplicationContext());
        }
    }

    /* renamed from: a */
    public static DynamicModule m109809a(Context context, String str, VersionPolicy versionPolicy, Bundle bundle) throws LoadingException {
        int iM109804a = m109804a(versionPolicy);
        String string = bundle.getString(InterfaceC27329b.f102996r);
        Logger.m109755i(f102918b, "The loader path for module:" + str + " is:" + string + ", and versionType is:" + iM109804a);
        if (TextUtils.isEmpty(string)) {
            throw new LoadingException("Cannot find a valid dynamic loader in HMS or local.");
        }
        Boolean bool = f102930n.get(str);
        Boolean bool2 = f102929m.get(str);
        bundle.putString(InterfaceC27329b.f102988j, str);
        bundle.putInt(InterfaceC27329b.f103001w, iM109804a);
        bundle.putBoolean(InterfaceC27329b.f103002x, bool != null ? bool.booleanValue() : false);
        bundle.putBoolean(InterfaceC27329b.f103003y, bool2 != null ? bool2.booleanValue() : false);
        try {
            return m109819b(context, str, bundle);
        } catch (LoadingException e11) {
            throw e11;
        } catch (Exception e12) {
            Logger.m109753e(f102918b, "Other exception,", e12);
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            return new DynamicModule(context);
        }
    }

    /* renamed from: a */
    public static IDynamicInstall m109810a(Context context, String str) throws LoadingException {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (C27339c.m109843a(context, str)) {
                        return IDynamicInstall.Stub.asInterface((IBinder) new C27332a(str, ClassLoader.getSystemClassLoader()).loadClass(InterfaceC27329b.f102985g).getConstructor(null).newInstance(null));
                    }
                    Logger.m109759w(f102918b, "check path failed: invalid.");
                    throw new LoadingException("getHMSDynamicInstaller: checkPathValidity failed.");
                }
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e11.getMessage());
            }
        }
        throw new LoadingException("Failed to get dynamicLoader path.");
    }

    /* renamed from: a */
    public static IDynamicLoader m109811a(Context context, String str, String str2, ClassLoader classLoader) {
        if (classLoader == null) {
            try {
                classLoader = new C27332a(str2, ClassLoader.getSystemClassLoader());
                f102924h.set(new C27319b(str, classLoader));
            } catch (Exception e11) {
                Logger.m109760w(f102918b, "Get iDynamicLoader failed.", e11);
                return null;
            }
        }
        return IDynamicLoader.Stub.asInterface((IBinder) classLoader.loadClass(InterfaceC27329b.f102984f).getConstructor(null).newInstance(null));
    }

    /* renamed from: a */
    public static Class<?> m109812a(Context context) throws ClassNotFoundException, LoadingException {
        Class<?> clsLoadClass;
        try {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            clsLoadClass = context.getClassLoader().loadClass(DynamicLoaderClassLoader.class.getName());
        } catch (ClassNotFoundException unused) {
            Logger.m109759w(f102918b, "ClassLoader class not found when use client context.");
            clsLoadClass = null;
        }
        if (clsLoadClass == null) {
            try {
                ClassLoader classLoader = DynamicModule.class.getClassLoader();
                Objects.requireNonNull(classLoader);
                clsLoadClass = classLoader.loadClass(DynamicLoaderClassLoader.class.getName());
                if (clsLoadClass == null) {
                    throw new LoadingException("ClassLoader class is null.");
                }
            } catch (ClassNotFoundException unused2) {
                throw new LoadingException("ClassLoader class not found when use DynamicModule's classLoader.");
            }
        }
        return clsLoadClass;
    }

    /* renamed from: a */
    public static void m109814a(Context context, VersionPolicy versionPolicy, String str, Bundle bundle) throws LoadingException {
        if (context == null || versionPolicy == null || str == null || str.length() == 0 || str.length() > 256 || bundle == null) {
            throw new LoadingException("Null param, please check it.");
        }
    }

    /* renamed from: a */
    public static void m109815a(String str, ClassLoader classLoader) throws LoadingException {
        try {
            f102923g.set(new C27323f(str, (IBinder) classLoader.loadClass(InterfaceC27329b.f102984f).getConstructor(null).newInstance(null)));
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
            throw new LoadingException("Failed to get loader interface:" + e11.getMessage());
        }
    }

    /* renamed from: a */
    public static boolean m109816a(String str, int i11) {
        if (i11 == 1) {
            Boolean bool = f102930n.get(str);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        if (i11 != 2) {
            return i11 == 3 || i11 == 4;
        }
        Boolean bool2 = f102929m.get(str);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }
}
