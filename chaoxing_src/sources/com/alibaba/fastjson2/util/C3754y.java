package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3754y {

    /* renamed from: a */
    public static Class f7229a;

    /* renamed from: b */
    public static Class f7230b;

    /* renamed from: c */
    public static Class f7231c;

    /* renamed from: d */
    public static Class f7232d;

    /* renamed from: e */
    public static Method f7233e;

    /* renamed from: f */
    public static Method f7234f;

    /* renamed from: g */
    public static Method f7235g;

    /* renamed from: h */
    public static Method f7236h;

    /* renamed from: i */
    public static Method f7237i;

    /* renamed from: j */
    public static Method f7238j;

    /* renamed from: k */
    public static Method f7239k;

    /* renamed from: l */
    public static Method f7240l;

    /* renamed from: m */
    public static Method f7241m;

    /* renamed from: n */
    public static Method f7242n;

    /* renamed from: o */
    public static Method f7243o;

    /* renamed from: p */
    public static volatile boolean f7244p;

    /* renamed from: q */
    public static Constructor f7245q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$a */
    public static class a implements Function {

        /* renamed from: a */
        public final Method f7246a;

        /* renamed from: b */
        public final Method f7247b;

        @Override // java.util.function.Function
        public Object apply(Object obj) {
            Map map = (Map) obj;
            try {
                Object objInvoke = this.f7246a.invoke(null, null);
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        this.f7247b.invoke(objInvoke, entry.getKey(), (Iterable) entry.getValue());
                    } catch (Throwable th) {
                        throw new JSONException("putAll ArrayListMultimap error", th);
                    }
                }
                return objInvoke;
            } catch (Throwable th2) {
                throw new JSONException("create ArrayListMultimap error", th2);
            }
        }

        public a(Method method, Method method2) {
            this.f7246a = method;
            this.f7247b = method2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$b */
    public static class b implements InterfaceC7577o2 {

        /* renamed from: b */
        public Method f7248b;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            try {
                jSONWriter.mo7004j1((Map) this.f7248b.invoke(obj, null));
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                throw new JSONException("create Guava AsMapWriter error", e10);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            try {
                jSONWriter.mo7004j1((Map) this.f7248b.invoke(obj, null));
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                throw new JSONException("create Guava AsMapWriter error", e10);
            }
        }

        public b(Class cls) throws NoSuchMethodException, SecurityException {
            try {
                Method method = cls.getMethod("asMap", null);
                this.f7248b = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("create Guava AsMapWriter error", e10);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(a1.v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(a1.o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(a1.g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(a1.y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(a1.x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$c */
    public static class c implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (C3754y.f7230b == null) {
                C3754y.f7230b = C3745s0.m7916n("com.google.common.collect.ImmutableList");
            }
            if (C3754y.f7230b == null) {
                throw new JSONException("class not found : com.google.common.collect.ImmutableList");
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                if (C3754y.f7236h == null) {
                    try {
                        C3754y.f7236h = C3754y.f7230b.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, null);
                    } catch (NoSuchMethodException e10) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableList.of", e10);
                    }
                }
                try {
                    return C3754y.f7236h.invoke(null, null);
                } catch (IllegalAccessException | InvocationTargetException e11) {
                    throw new JSONException("create ImmutableSet error", e11);
                }
            }
            if (list.size() != 1) {
                if (C3754y.f7238j == null) {
                    try {
                        C3754y.f7238j = C3754y.f7230b.getMethod("copyOf", Collection.class);
                    } catch (NoSuchMethodException e12) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableList.copyOf", e12);
                    }
                }
                try {
                    return C3754y.f7238j.invoke(null, list);
                } catch (IllegalAccessException | InvocationTargetException e13) {
                    throw new JSONException("create ImmutableList error", e13);
                }
            }
            if (C3754y.f7237i == null) {
                try {
                    C3754y.f7237i = C3754y.f7230b.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class);
                } catch (NoSuchMethodException e14) {
                    throw new JSONException("method not found : com.google.common.collect.ImmutableList.of", e14);
                }
            }
            try {
                return C3754y.f7237i.invoke(null, list.get(0));
            } catch (IllegalAccessException | InvocationTargetException e15) {
                throw new JSONException("create ImmutableSet error", e15);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$d */
    public static class d implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (C3754y.f7231c == null) {
                C3754y.f7231c = C3745s0.m7916n("com.google.common.collect.ImmutableSet");
            }
            if (C3754y.f7231c == null) {
                throw new JSONException("class not found : com.google.common.collect.ImmutableSet");
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                if (C3754y.f7239k == null) {
                    try {
                        C3754y.f7239k = C3754y.f7231c.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, null);
                    } catch (NoSuchMethodException e10) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableSet.of", e10);
                    }
                }
                try {
                    return C3754y.f7239k.invoke(null, null);
                } catch (IllegalAccessException | InvocationTargetException e11) {
                    throw new JSONException("create ImmutableSet error", e11);
                }
            }
            if (list.size() != 1) {
                if (C3754y.f7241m == null) {
                    try {
                        C3754y.f7241m = C3754y.f7231c.getMethod("copyOf", Collection.class);
                    } catch (NoSuchMethodException e12) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableSet.copyOf", e12);
                    }
                }
                try {
                    return C3754y.f7241m.invoke(null, list);
                } catch (IllegalAccessException | InvocationTargetException e13) {
                    throw new JSONException("create ImmutableSet error", e13);
                }
            }
            if (C3754y.f7240l == null) {
                try {
                    C3754y.f7240l = C3754y.f7231c.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class);
                } catch (NoSuchMethodException e14) {
                    throw new JSONException("method not found : com.google.common.collect.ImmutableSet.of", e14);
                }
            }
            try {
                return C3754y.f7240l.invoke(null, list.get(0));
            } catch (IllegalAccessException | InvocationTargetException e15) {
                throw new JSONException("create ImmutableSet error", e15);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$e */
    public static class e implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) throws NoSuchMethodException, SecurityException {
            if (C3754y.f7229a == null) {
                C3754y.f7229a = C3745s0.m7916n("com.google.common.collect.ImmutableMap");
            }
            if (C3754y.f7229a == null) {
                throw new JSONException("class not found : com.google.common.collect.ImmutableMap");
            }
            Map map = (Map) obj;
            if (map.size() == 0) {
                if (C3754y.f7233e == null) {
                    try {
                        Method method = C3754y.f7229a.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, null);
                        method.setAccessible(true);
                        C3754y.f7233e = method;
                    } catch (NoSuchMethodException e10) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableMap.of", e10);
                    }
                }
                try {
                    return C3754y.f7233e.invoke(null, null);
                } catch (IllegalAccessException | InvocationTargetException e11) {
                    throw new JSONException("create map error", e11);
                }
            }
            if (map.size() != 1) {
                if (C3754y.f7235g == null) {
                    try {
                        Method method2 = C3754y.f7229a.getMethod("copyOf", Map.class);
                        method2.setAccessible(true);
                        C3754y.f7235g = method2;
                    } catch (NoSuchMethodException e12) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableBiMap.copyOf", e12);
                    }
                }
                try {
                    return C3754y.f7235g.invoke(null, map);
                } catch (IllegalAccessException | InvocationTargetException e13) {
                    throw new JSONException("create map error", e13);
                }
            }
            if (C3754y.f7234f == null) {
                try {
                    Method method3 = C3754y.f7229a.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class, Object.class);
                    method3.setAccessible(true);
                    C3754y.f7234f = method3;
                } catch (NoSuchMethodException e14) {
                    throw new JSONException("method not found : com.google.common.collect.ImmutableBiMap.of", e14);
                }
            }
            Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
            try {
                return C3754y.f7234f.invoke(null, entry.getKey(), entry.getValue());
            } catch (IllegalAccessException | InvocationTargetException e15) {
                throw new JSONException("create map error", e15);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$f */
    public static class f implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) throws NoSuchMethodException, SecurityException {
            if (C3754y.f7245q == null) {
                try {
                    Constructor declaredConstructor = C3745s0.m7916n("com.google.common.collect.SingletonImmutableBiMap").getDeclaredConstructor(Object.class, Object.class);
                    declaredConstructor.setAccessible(true);
                    C3754y.f7245q = declaredConstructor;
                } catch (NoSuchMethodException | SecurityException e10) {
                    throw new JSONException("method not found : com.google.common.collect.SingletonImmutableBiMap(Object, Object)", e10);
                }
            }
            Map.Entry entry = (Map.Entry) ((Map) obj).entrySet().iterator().next();
            try {
                return C3754y.f7245q.newInstance(entry.getKey(), entry.getValue());
            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException("create map error", e11);
            }
        }
    }

    /* renamed from: a */
    public static InterfaceC7577o2 m7967a(Class cls) {
        return new b(cls);
    }

    /* renamed from: c */
    public static Function m7969c() {
        return new c();
    }

    /* renamed from: d */
    public static Function m7970d() {
        return new e();
    }

    /* renamed from: e */
    public static Function m7971e() {
        return new d();
    }

    /* renamed from: f */
    public static Function m7972f() {
        return new f();
    }

    /* renamed from: b */
    public static Function m7968b(Class cls) {
        Method method;
        if (cls.getName().equals("com.google.common.collect.ArrayListMultimap")) {
            if (f7232d == null) {
                f7232d = cls;
            }
            if (!f7244p && f7242n == null) {
                try {
                    f7242n = f7232d.getMethod("create", null);
                } catch (Throwable unused) {
                    f7244p = true;
                }
            }
            if (!f7244p && f7243o == null) {
                try {
                    f7243o = f7232d.getMethod("putAll", Object.class, Iterable.class);
                } catch (Throwable unused2) {
                    f7244p = true;
                }
            }
            Method method2 = f7242n;
            if (method2 != null && (method = f7243o) != null) {
                return new a(method2, method);
            }
        }
        throw new JSONException("create map error : " + cls);
    }
}
