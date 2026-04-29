package com.alibaba.android.arouter.core;

import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.alibaba.android.arouter.launcher.C3206a;
import com.alibaba.android.arouter.utils.C3208a;
import com.alibaba.android.arouter.utils.C3209b;
import com.alibaba.android.arouter.utils.C3211d;
import com.alibaba.android.arouter.utils.C3212e;
import com.alibaba.android.arouter.utils.C3213f;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.core.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3204c {

    /* renamed from: a */
    public static Context f5628a;

    /* renamed from: b */
    public static ThreadPoolExecutor f5629b;

    /* renamed from: c */
    public static boolean f5630c;

    /* renamed from: e */
    public static void m6375e() {
        f5630c = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.core.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5631a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f5631a = iArr;
            try {
                iArr[RouteType.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5631a[RouteType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m6371a(String str, IRouteGroup iRouteGroup) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        try {
            if (C3205d.f5632a.containsKey(str)) {
                C3205d.f5632a.get(str).getConstructor(null).newInstance(null).loadInto(C3205d.f5633b);
                C3205d.f5632a.remove(str);
            }
            if (iRouteGroup != null) {
                iRouteGroup.loadInto(C3205d.f5633b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public static Postcard m6372b(String str) {
        RouteMeta routeMeta = C3205d.f5635d.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    /* renamed from: c */
    public static synchronized void m6373c(Postcard postcard) {
        try {
            if (postcard == null) {
                throw new NoRouteFoundException("ARouter::No postcard!");
            }
            RouteMeta routeMeta = C3205d.f5633b.get(postcard.getPath());
            if (routeMeta != null) {
                postcard.setDestination(routeMeta.getDestination());
                postcard.setType(routeMeta.getType());
                postcard.setPriority(routeMeta.getPriority());
                postcard.setExtra(routeMeta.getExtra());
                Uri uri = postcard.getUri();
                if (uri != null) {
                    Map<String, String> mapM6451e = C3213f.m6451e(uri);
                    Map<String, Integer> paramsType = routeMeta.getParamsType();
                    if (C3211d.m6443b(paramsType)) {
                        for (Map.Entry<String, Integer> entry : paramsType.entrySet()) {
                            m6381k(postcard, entry.getValue(), entry.getKey(), mapM6451e.get(entry.getKey()));
                        }
                        postcard.getExtras().putStringArray(C3206a.f5640b, (String[]) paramsType.keySet().toArray(new String[0]));
                    }
                    postcard.withString(C3206a.f5639a, uri.toString());
                }
                int i9 = a.f5631a[routeMeta.getType().ordinal()];
                if (i9 == 1) {
                    Class<?> destination = routeMeta.getDestination();
                    IProvider iProvider = C3205d.f5634c.get(destination);
                    if (iProvider == null) {
                        try {
                            iProvider = (IProvider) destination.getConstructor(null).newInstance(null);
                            iProvider.init(f5628a);
                            C3205d.f5634c.put(destination, iProvider);
                        } catch (Exception e10) {
                            C3206a.f5643e.error("ARouter::", "Init provider failed!", e10);
                            throw new HandlerException("Init provider failed!");
                        }
                    }
                    postcard.setProvider(iProvider);
                    postcard.greenChannel();
                } else if (i9 == 2) {
                    postcard.greenChannel();
                }
            } else {
                if (!C3205d.f5632a.containsKey(postcard.getGroup())) {
                    throw new NoRouteFoundException("ARouter::There is no route match the path [" + postcard.getPath() + "], in group [" + postcard.getGroup() + "]");
                }
                try {
                    if (C3206a.m6386g()) {
                        C3206a.f5643e.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    m6371a(postcard.getGroup(), null);
                    if (C3206a.m6386g()) {
                        C3206a.f5643e.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    m6373c(postcard);
                } catch (Exception e11) {
                    throw new HandlerException("ARouter::Fatal exception when loading group meta. [" + e11.getMessage() + "]");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public static synchronized void m6374d(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        Set<String> setM6434a;
        try {
            f5628a = context;
            f5629b = threadPoolExecutor;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                m6375e();
                if (f5630c) {
                    C3206a.f5643e.info("ARouter::", "Load router map by arouter-auto-register plugin.");
                } else {
                    if (C3206a.m6386g() || C3212e.m6445b(context)) {
                        C3206a.f5643e.info("ARouter::", "Run with debug mode or new install, rebuild router map.");
                        setM6434a = C3208a.m6434a(f5628a, C3209b.f5674i);
                        if (!setM6434a.isEmpty()) {
                            context.getSharedPreferences(C3209b.f5675j, 0).edit().putStringSet(C3209b.f5676k, setM6434a).apply();
                        }
                        C3212e.m6446c(context);
                    } else {
                        C3206a.f5643e.info("ARouter::", "Load router map from cache.");
                        setM6434a = new HashSet<>(context.getSharedPreferences(C3209b.f5675j, 0).getStringSet(C3209b.f5676k, new HashSet()));
                    }
                    C3206a.f5643e.info("ARouter::", "Find router map finished, map size = " + setM6434a.size() + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                    jCurrentTimeMillis = System.currentTimeMillis();
                    for (String str : setM6434a) {
                        if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                            ((IRouteRoot) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(C3205d.f5632a);
                        } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                            ((IInterceptorGroup) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(C3205d.f5636e);
                        } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                            ((IProviderGroup) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(C3205d.f5635d);
                        }
                    }
                }
                C3206a.f5643e.info("ARouter::", "Load root element finished, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                if (C3205d.f5632a.size() == 0) {
                    C3206a.f5643e.error("ARouter::", "No mapping files were found, check your configuration please!");
                }
                if (C3206a.m6386g()) {
                    C3206a.f5643e.debug("ARouter::", String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", Integer.valueOf(C3205d.f5632a.size()), Integer.valueOf(C3205d.f5636e.size()), Integer.valueOf(C3205d.f5635d.size())));
                }
            } catch (Exception e10) {
                throw new HandlerException("ARouter::ARouter init logistics center exception! [" + e10.getMessage() + "]");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: f */
    public static void m6376f() {
        if (f5630c) {
            return;
        }
        f5630c = true;
    }

    /* renamed from: g */
    public static void m6377g(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (C3213f.m6450d(str)) {
            return;
        }
        try {
            Object objNewInstance = Class.forName(str).getConstructor(null).newInstance(null);
            if (objNewInstance instanceof IRouteRoot) {
                m6380j((IRouteRoot) objNewInstance);
                return;
            }
            if (objNewInstance instanceof IProviderGroup) {
                m6379i((IProviderGroup) objNewInstance);
                return;
            }
            if (objNewInstance instanceof IInterceptorGroup) {
                m6378h((IInterceptorGroup) objNewInstance);
                return;
            }
            C3206a.f5643e.info("ARouter::", "register failed, class name: " + str + " should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
        } catch (Exception e10) {
            C3206a.f5643e.error("ARouter::", "register class error:" + str, e10);
        }
    }

    /* renamed from: h */
    public static void m6378h(IInterceptorGroup iInterceptorGroup) {
        m6376f();
        if (iInterceptorGroup != null) {
            iInterceptorGroup.loadInto(C3205d.f5636e);
        }
    }

    /* renamed from: i */
    public static void m6379i(IProviderGroup iProviderGroup) {
        m6376f();
        if (iProviderGroup != null) {
            iProviderGroup.loadInto(C3205d.f5635d);
        }
    }

    /* renamed from: j */
    public static void m6380j(IRouteRoot iRouteRoot) {
        m6376f();
        if (iRouteRoot != null) {
            iRouteRoot.loadInto(C3205d.f5632a);
        }
    }

    /* renamed from: k */
    public static void m6381k(Postcard postcard, Integer num, String str, String str2) {
        if (!C3213f.m6450d(str) && !C3213f.m6450d(str2)) {
            try {
                if (num != null) {
                    if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                        postcard.withBoolean(str, Boolean.parseBoolean(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.BYTE.ordinal()) {
                        postcard.withByte(str, Byte.parseByte(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.SHORT.ordinal()) {
                        postcard.withShort(str, Short.parseShort(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.INT.ordinal()) {
                        postcard.withInt(str, Integer.parseInt(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.LONG.ordinal()) {
                        postcard.withLong(str, Long.parseLong(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                        postcard.withFloat(str, Float.parseFloat(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                        postcard.withDouble(str, Double.parseDouble(str2));
                        return;
                    }
                    if (num.intValue() == TypeKind.STRING.ordinal()) {
                        postcard.withString(str, str2);
                        return;
                    } else {
                        if (num.intValue() != TypeKind.PARCELABLE.ordinal()) {
                            if (num.intValue() == TypeKind.OBJECT.ordinal()) {
                                postcard.withString(str, str2);
                                return;
                            } else {
                                postcard.withString(str, str2);
                                return;
                            }
                        }
                        return;
                    }
                }
                postcard.withString(str, str2);
            } catch (Throwable th) {
                C3206a.f5643e.warning("ARouter::", "LogisticsCenter setValue failed! " + th.getMessage());
            }
        }
    }

    /* renamed from: l */
    public static void m6382l() {
        C3205d.m6383a();
    }
}
