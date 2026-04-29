package com.alibaba.android.arouter.core;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.core.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3730d {

    /* renamed from: a */
    public static Map<String, Class<? extends IRouteGroup>> f7359a = new HashMap();

    /* renamed from: b */
    public static Map<String, RouteMeta> f7360b = new HashMap();

    /* renamed from: c */
    public static Map<Class, IProvider> f7361c = new HashMap();

    /* renamed from: d */
    public static Map<String, RouteMeta> f7362d = new HashMap();

    /* renamed from: e */
    public static Map<Integer, Class<? extends IInterceptor>> f7363e = new UniqueKeyTreeMap("More than one interceptors use same priority [%s]");

    /* renamed from: f */
    public static List<IInterceptor> f7364f = new ArrayList();

    /* renamed from: a */
    public static void m9671a() {
        f7360b.clear();
        f7359a.clear();
        f7361c.clear();
        f7362d.clear();
        f7364f.clear();
        f7363e.clear();
    }
}
