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
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3733a;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.android.arouter.utils.C3736d;
import com.alibaba.android.arouter.utils.C3737e;
import com.alibaba.android.arouter.utils.C3738f;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.core.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3729c {

    /* renamed from: a */
    public static Context f7355a;

    /* renamed from: b */
    public static ThreadPoolExecutor f7356b;

    /* renamed from: c */
    public static boolean f7357c;

    /* renamed from: e */
    public static void m9663e() {
        f7357c = false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.core.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7358a;

        static {
            int[] iArr = new int[RouteType.values().length];
            f7358a = iArr;
            try {
                iArr[RouteType.PROVIDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7358a[RouteType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m9659a(String str, IRouteGroup iRouteGroup) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        try {
            if (C3730d.f7359a.containsKey(str)) {
                C3730d.f7359a.get(str).getConstructor(null).newInstance(null).loadInto(C3730d.f7360b);
                C3730d.f7359a.remove(str);
            }
            if (iRouteGroup != null) {
                iRouteGroup.loadInto(C3730d.f7360b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static Postcard m9660b(String str) {
        RouteMeta routeMeta = C3730d.f7362d.get(str);
        if (routeMeta == null) {
            return null;
        }
        return new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    /* renamed from: c */
    public static synchronized void m9661c(Postcard postcard) {
        try {
            if (postcard == null) {
                throw new NoRouteFoundException("ARouter::No postcard!");
            }
            RouteMeta routeMeta = C3730d.f7360b.get(postcard.getPath());
            if (routeMeta != null) {
                postcard.setDestination(routeMeta.getDestination());
                postcard.setType(routeMeta.getType());
                postcard.setPriority(routeMeta.getPriority());
                postcard.setExtra(routeMeta.getExtra());
                Uri uri = postcard.getUri();
                if (uri != null) {
                    Map<String, String> mapM9739e = C3738f.m9739e(uri);
                    Map<String, Integer> paramsType = routeMeta.getParamsType();
                    if (C3736d.m9731b(paramsType)) {
                        for (Map.Entry<String, Integer> entry : paramsType.entrySet()) {
                            m9669k(postcard, entry.getValue(), entry.getKey(), mapM9739e.get(entry.getKey()));
                        }
                        postcard.getExtras().putStringArray(C3731a.f7367b, (String[]) paramsType.keySet().toArray(new String[0]));
                    }
                    postcard.withString(C3731a.f7366a, uri.toString());
                }
                int i11 = a.f7358a[routeMeta.getType().ordinal()];
                if (i11 == 1) {
                    Class<?> destination = routeMeta.getDestination();
                    IProvider iProvider = C3730d.f7361c.get(destination);
                    if (iProvider == null) {
                        try {
                            iProvider = (IProvider) destination.getConstructor(null).newInstance(null);
                            iProvider.init(f7355a);
                            C3730d.f7361c.put(destination, iProvider);
                        } catch (Exception e11) {
                            C3731a.f7370e.error("ARouter::", "Init provider failed!", e11);
                            throw new HandlerException("Init provider failed!");
                        }
                    }
                    postcard.setProvider(iProvider);
                    postcard.greenChannel();
                } else if (i11 == 2) {
                    postcard.greenChannel();
                }
            } else {
                if (!C3730d.f7359a.containsKey(postcard.getGroup())) {
                    throw new NoRouteFoundException("ARouter::There is no route match the path [" + postcard.getPath() + "], in group [" + postcard.getGroup() + "]");
                }
                try {
                    if (C3731a.m9674g()) {
                        C3731a.f7370e.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    m9659a(postcard.getGroup(), null);
                    if (C3731a.m9674g()) {
                        C3731a.f7370e.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", postcard.getGroup(), postcard.getPath()));
                    }
                    m9661c(postcard);
                } catch (Exception e12) {
                    throw new HandlerException("ARouter::Fatal exception when loading group meta. [" + e12.getMessage() + "]");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public static synchronized void m9662d(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        Set<String> setM9722a;
        try {
            f7355a = context;
            f7356b = threadPoolExecutor;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                m9663e();
                if (f7357c) {
                    C3731a.f7370e.info("ARouter::", "Load router map by arouter-auto-register plugin.");
                } else {
                    if (C3731a.m9674g() || C3737e.m9733b(context)) {
                        C3731a.f7370e.info("ARouter::", "Run with debug mode or new install, rebuild router map.");
                        setM9722a = C3733a.m9722a(f7355a, C3734b.f7401i);
                        if (!setM9722a.isEmpty()) {
                            context.getSharedPreferences(C3734b.f7402j, 0).edit().putStringSet(C3734b.f7403k, setM9722a).apply();
                        }
                        C3737e.m9734c(context);
                    } else {
                        C3731a.f7370e.info("ARouter::", "Load router map from cache.");
                        setM9722a = new HashSet<>(context.getSharedPreferences(C3734b.f7402j, 0).getStringSet(C3734b.f7403k, new HashSet()));
                    }
                    C3731a.f7370e.info("ARouter::", "Find router map finished, map size = " + setM9722a.size() + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                    jCurrentTimeMillis = System.currentTimeMillis();
                    for (String str : setM9722a) {
                        if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                            ((IRouteRoot) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(C3730d.f7359a);
                        } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                            ((IInterceptorGroup) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(C3730d.f7363e);
                        } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                            ((IProviderGroup) Class.forName(str).getConstructor(null).newInstance(null)).loadInto(C3730d.f7362d);
                        }
                    }
                }
                C3731a.f7370e.info("ARouter::", "Load root element finished, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms.");
                if (C3730d.f7359a.size() == 0) {
                    C3731a.f7370e.error("ARouter::", "No mapping files were found, check your configuration please!");
                }
                if (C3731a.m9674g()) {
                    C3731a.f7370e.debug("ARouter::", String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", Integer.valueOf(C3730d.f7359a.size()), Integer.valueOf(C3730d.f7363e.size()), Integer.valueOf(C3730d.f7362d.size())));
                }
            } catch (Exception e11) {
                throw new HandlerException("ARouter::ARouter init logistics center exception! [" + e11.getMessage() + "]");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public static void m9664f() {
        if (f7357c) {
            return;
        }
        f7357c = true;
    }

    /* renamed from: g */
    public static void m9665g(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (C3738f.m9738d(str)) {
            return;
        }
        try {
            Object objNewInstance = Class.forName(str).getConstructor(null).newInstance(null);
            if (objNewInstance instanceof IRouteRoot) {
                m9668j((IRouteRoot) objNewInstance);
                return;
            }
            if (objNewInstance instanceof IProviderGroup) {
                m9667i((IProviderGroup) objNewInstance);
                return;
            }
            if (objNewInstance instanceof IInterceptorGroup) {
                m9666h((IInterceptorGroup) objNewInstance);
                return;
            }
            C3731a.f7370e.info("ARouter::", "register failed, class name: " + str + " should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
        } catch (Exception e11) {
            C3731a.f7370e.error("ARouter::", "register class error:" + str, e11);
        }
    }

    /* renamed from: h */
    public static void m9666h(IInterceptorGroup iInterceptorGroup) {
        m9664f();
        if (iInterceptorGroup != null) {
            iInterceptorGroup.loadInto(C3730d.f7363e);
        }
    }

    /* renamed from: i */
    public static void m9667i(IProviderGroup iProviderGroup) {
        m9664f();
        if (iProviderGroup != null) {
            iProviderGroup.loadInto(C3730d.f7362d);
        }
    }

    /* renamed from: j */
    public static void m9668j(IRouteRoot iRouteRoot) {
        m9664f();
        if (iRouteRoot != null) {
            iRouteRoot.loadInto(C3730d.f7359a);
        }
    }

    /* renamed from: k */
    public static void m9669k(Postcard postcard, Integer num, String str, String str2) {
        if (!C3738f.m9738d(str) && !C3738f.m9738d(str2)) {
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
            } catch (Throwable th2) {
                C3731a.f7370e.warning("ARouter::", "LogisticsCenter setValue failed! " + th2.getMessage());
            }
        }
    }

    /* renamed from: l */
    public static void m9670l() {
        C3730d.m9671a();
    }
}
