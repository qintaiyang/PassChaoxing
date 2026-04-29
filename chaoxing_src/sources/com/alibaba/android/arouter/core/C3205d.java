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
public class C3205d {

    /* renamed from: a */
    public static Map<String, Class<? extends IRouteGroup>> f5632a = new HashMap();

    /* renamed from: b */
    public static Map<String, RouteMeta> f5633b = new HashMap();

    /* renamed from: c */
    public static Map<Class, IProvider> f5634c = new HashMap();

    /* renamed from: d */
    public static Map<String, RouteMeta> f5635d = new HashMap();

    /* renamed from: e */
    public static Map<Integer, Class<? extends IInterceptor>> f5636e = new UniqueKeyTreeMap("More than one interceptors use same priority [%s]");

    /* renamed from: f */
    public static List<IInterceptor> f5637f = new ArrayList();

    /* renamed from: a */
    public static void m6383a() {
        f5633b.clear();
        f5632a.clear();
        f5634c.clear();
        f5635d.clear();
        f5637f.clear();
        f5636e.clear();
    }
}
