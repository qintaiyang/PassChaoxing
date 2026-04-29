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
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40903b2;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4280y {

    /* renamed from: a */
    public static Class f8956a;

    /* renamed from: b */
    public static Class f8957b;

    /* renamed from: c */
    public static Class f8958c;

    /* renamed from: d */
    public static Class f8959d;

    /* renamed from: e */
    public static Method f8960e;

    /* renamed from: f */
    public static Method f8961f;

    /* renamed from: g */
    public static Method f8962g;

    /* renamed from: h */
    public static Method f8963h;

    /* renamed from: i */
    public static Method f8964i;

    /* renamed from: j */
    public static Method f8965j;

    /* renamed from: k */
    public static Method f8966k;

    /* renamed from: l */
    public static Method f8967l;

    /* renamed from: m */
    public static Method f8968m;

    /* renamed from: n */
    public static Method f8969n;

    /* renamed from: o */
    public static Method f8970o;

    /* renamed from: p */
    public static volatile boolean f8971p;

    /* renamed from: q */
    public static Constructor f8972q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$a */
    public static class a implements Function {

        /* renamed from: a */
        public final Method f8973a;

        /* renamed from: b */
        public final Method f8974b;

        @Override // java.util.function.Function
        public Object apply(Object obj) {
            Map map = (Map) obj;
            try {
                Object objInvoke = this.f8973a.invoke(null, null);
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        this.f8974b.invoke(objInvoke, entry.getKey(), (Iterable) entry.getValue());
                    } catch (Throwable th2) {
                        throw new JSONException("putAll ArrayListMultimap error", th2);
                    }
                }
                return objInvoke;
            } catch (Throwable th3) {
                throw new JSONException("create ArrayListMultimap error", th3);
            }
        }

        public a(Method method, Method method2) {
            this.f8973a = method;
            this.f8974b = method2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$b */
    public static class b implements InterfaceC41010o2 {

        /* renamed from: b */
        public Method f8975b;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            try {
                jSONWriter.mo10286j1((Map) this.f8975b.invoke(obj, null));
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
                throw new JSONException("create Guava AsMapWriter error", e11);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            try {
                jSONWriter.mo10286j1((Map) this.f8975b.invoke(obj, null));
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
                throw new JSONException("create Guava AsMapWriter error", e11);
            }
        }

        public b(Class cls) throws NoSuchMethodException, SecurityException {
            try {
                Method method = cls.getMethod("asMap", null);
                this.f8975b = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("create Guava AsMapWriter error", e11);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: C */
        public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: E */
        public /* synthetic */ AbstractC40927e mo9778E(String str) {
            return C40903b2.m166000c(this, str);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: F */
        public /* synthetic */ boolean mo9779F(JSONWriter jSONWriter) {
            return C40903b2.m166002e(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: G */
        public /* synthetic */ boolean mo9780G(JSONWriter jSONWriter) {
            return C40903b2.m166013p(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: H */
        public /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166009l(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: J */
        public /* synthetic */ List mo9782J() {
            return C40903b2.m166001d(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: M */
        public /* synthetic */ void mo9783M(InterfaceC0047v interfaceC0047v) {
            C40903b2.m166004g(this, interfaceC0047v);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: N */
        public /* synthetic */ AbstractC40927e mo9784N(long j11) {
            return C40903b2.m165999b(this, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: R */
        public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
            C40903b2.m166003f(this, interfaceC0040o);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: h */
        public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
            C40903b2.m166007j(this, interfaceC0032g0);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: j */
        public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
            C40903b2.m166006i(this, interfaceC0050y);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: l */
        public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166014q(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: o */
        public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
            C40903b2.m166005h(this, interfaceC0049x);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: t */
        public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166010m(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: y */
        public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166008k(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: z */
        public /* synthetic */ void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166011n(this, jSONWriter, obj, obj2, type, j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$c */
    public static class c implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (C4280y.f8957b == null) {
                C4280y.f8957b = C4271s0.m11198n("com.google.common.collect.ImmutableList");
            }
            if (C4280y.f8957b == null) {
                throw new JSONException("class not found : com.google.common.collect.ImmutableList");
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                if (C4280y.f8963h == null) {
                    try {
                        C4280y.f8963h = C4280y.f8957b.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, null);
                    } catch (NoSuchMethodException e11) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableList.of", e11);
                    }
                }
                try {
                    return C4280y.f8963h.invoke(null, null);
                } catch (IllegalAccessException | InvocationTargetException e12) {
                    throw new JSONException("create ImmutableSet error", e12);
                }
            }
            if (list.size() != 1) {
                if (C4280y.f8965j == null) {
                    try {
                        C4280y.f8965j = C4280y.f8957b.getMethod("copyOf", Collection.class);
                    } catch (NoSuchMethodException e13) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableList.copyOf", e13);
                    }
                }
                try {
                    return C4280y.f8965j.invoke(null, list);
                } catch (IllegalAccessException | InvocationTargetException e14) {
                    throw new JSONException("create ImmutableList error", e14);
                }
            }
            if (C4280y.f8964i == null) {
                try {
                    C4280y.f8964i = C4280y.f8957b.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class);
                } catch (NoSuchMethodException e15) {
                    throw new JSONException("method not found : com.google.common.collect.ImmutableList.of", e15);
                }
            }
            try {
                return C4280y.f8964i.invoke(null, list.get(0));
            } catch (IllegalAccessException | InvocationTargetException e16) {
                throw new JSONException("create ImmutableSet error", e16);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$d */
    public static class d implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) {
            if (C4280y.f8958c == null) {
                C4280y.f8958c = C4271s0.m11198n("com.google.common.collect.ImmutableSet");
            }
            if (C4280y.f8958c == null) {
                throw new JSONException("class not found : com.google.common.collect.ImmutableSet");
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                if (C4280y.f8966k == null) {
                    try {
                        C4280y.f8966k = C4280y.f8958c.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, null);
                    } catch (NoSuchMethodException e11) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableSet.of", e11);
                    }
                }
                try {
                    return C4280y.f8966k.invoke(null, null);
                } catch (IllegalAccessException | InvocationTargetException e12) {
                    throw new JSONException("create ImmutableSet error", e12);
                }
            }
            if (list.size() != 1) {
                if (C4280y.f8968m == null) {
                    try {
                        C4280y.f8968m = C4280y.f8958c.getMethod("copyOf", Collection.class);
                    } catch (NoSuchMethodException e13) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableSet.copyOf", e13);
                    }
                }
                try {
                    return C4280y.f8968m.invoke(null, list);
                } catch (IllegalAccessException | InvocationTargetException e14) {
                    throw new JSONException("create ImmutableSet error", e14);
                }
            }
            if (C4280y.f8967l == null) {
                try {
                    C4280y.f8967l = C4280y.f8958c.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class);
                } catch (NoSuchMethodException e15) {
                    throw new JSONException("method not found : com.google.common.collect.ImmutableSet.of", e15);
                }
            }
            try {
                return C4280y.f8967l.invoke(null, list.get(0));
            } catch (IllegalAccessException | InvocationTargetException e16) {
                throw new JSONException("create ImmutableSet error", e16);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$e */
    public static class e implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) throws NoSuchMethodException, SecurityException {
            if (C4280y.f8956a == null) {
                C4280y.f8956a = C4271s0.m11198n("com.google.common.collect.ImmutableMap");
            }
            if (C4280y.f8956a == null) {
                throw new JSONException("class not found : com.google.common.collect.ImmutableMap");
            }
            Map map = (Map) obj;
            if (map.size() == 0) {
                if (C4280y.f8960e == null) {
                    try {
                        Method method = C4280y.f8956a.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, null);
                        method.setAccessible(true);
                        C4280y.f8960e = method;
                    } catch (NoSuchMethodException e11) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableMap.of", e11);
                    }
                }
                try {
                    return C4280y.f8960e.invoke(null, null);
                } catch (IllegalAccessException | InvocationTargetException e12) {
                    throw new JSONException("create map error", e12);
                }
            }
            if (map.size() != 1) {
                if (C4280y.f8962g == null) {
                    try {
                        Method method2 = C4280y.f8956a.getMethod("copyOf", Map.class);
                        method2.setAccessible(true);
                        C4280y.f8962g = method2;
                    } catch (NoSuchMethodException e13) {
                        throw new JSONException("method not found : com.google.common.collect.ImmutableBiMap.copyOf", e13);
                    }
                }
                try {
                    return C4280y.f8962g.invoke(null, map);
                } catch (IllegalAccessException | InvocationTargetException e14) {
                    throw new JSONException("create map error", e14);
                }
            }
            if (C4280y.f8961f == null) {
                try {
                    Method method3 = C4280y.f8956a.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class, Object.class);
                    method3.setAccessible(true);
                    C4280y.f8961f = method3;
                } catch (NoSuchMethodException e15) {
                    throw new JSONException("method not found : com.google.common.collect.ImmutableBiMap.of", e15);
                }
            }
            Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
            try {
                return C4280y.f8961f.invoke(null, entry.getKey(), entry.getValue());
            } catch (IllegalAccessException | InvocationTargetException e16) {
                throw new JSONException("create map error", e16);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.y$f */
    public static class f implements Function {
        @Override // java.util.function.Function
        public Object apply(Object obj) throws NoSuchMethodException, SecurityException {
            if (C4280y.f8972q == null) {
                try {
                    Constructor declaredConstructor = C4271s0.m11198n("com.google.common.collect.SingletonImmutableBiMap").getDeclaredConstructor(Object.class, Object.class);
                    declaredConstructor.setAccessible(true);
                    C4280y.f8972q = declaredConstructor;
                } catch (NoSuchMethodException | SecurityException e11) {
                    throw new JSONException("method not found : com.google.common.collect.SingletonImmutableBiMap(Object, Object)", e11);
                }
            }
            Map.Entry entry = (Map.Entry) ((Map) obj).entrySet().iterator().next();
            try {
                return C4280y.f8972q.newInstance(entry.getKey(), entry.getValue());
            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e12) {
                throw new JSONException("create map error", e12);
            }
        }
    }

    /* renamed from: a */
    public static InterfaceC41010o2 m11249a(Class cls) {
        return new b(cls);
    }

    /* renamed from: c */
    public static Function m11251c() {
        return new c();
    }

    /* renamed from: d */
    public static Function m11252d() {
        return new e();
    }

    /* renamed from: e */
    public static Function m11253e() {
        return new d();
    }

    /* renamed from: f */
    public static Function m11254f() {
        return new f();
    }

    /* renamed from: b */
    public static Function m11250b(Class cls) {
        Method method;
        if (cls.getName().equals("com.google.common.collect.ArrayListMultimap")) {
            if (f8959d == null) {
                f8959d = cls;
            }
            if (!f8971p && f8969n == null) {
                try {
                    f8969n = f8959d.getMethod("create", null);
                } catch (Throwable unused) {
                    f8971p = true;
                }
            }
            if (!f8971p && f8970o == null) {
                try {
                    f8970o = f8959d.getMethod("putAll", Object.class, Iterable.class);
                } catch (Throwable unused2) {
                    f8971p = true;
                }
            }
            Method method2 = f8969n;
            if (method2 != null && (method = f8970o) != null) {
                return new a(method2, method);
            }
        }
        throw new JSONException("create map error : " + cls);
    }
}
