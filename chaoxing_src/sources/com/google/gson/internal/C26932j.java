package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26932j {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.j$b */
    public static abstract class b {

        /* renamed from: a */
        public static final b f101462a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.j$b$a */
        public class a extends b {

            /* renamed from: b */
            public final /* synthetic */ Method f101463b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Method method) {
                super();
                this.f101463b = method;
            }

            @Override // com.google.gson.internal.C26932j.b
            /* renamed from: a */
            public boolean mo108238a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f101463b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e11) {
                    throw new RuntimeException("Failed invoking canAccess", e11);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.j$b$b, reason: collision with other inner class name */
        public class C42203b extends b {
            public C42203b() {
                super();
            }

            @Override // com.google.gson.internal.C26932j.b
            /* renamed from: a */
            public boolean mo108238a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        public b() {
        }

        /* renamed from: a */
        public abstract boolean mo108238a(AccessibleObject accessibleObject, Object obj);

        static {
            b aVar;
            if (C26926d.m108219e()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C42203b();
            }
            f101462a = aVar;
        }
    }

    /* renamed from: a */
    public static boolean m108231a(AccessibleObject accessibleObject, Object obj) {
        return b.f101462a.mo108238a(accessibleObject, obj);
    }

    /* renamed from: d */
    public static boolean m108234d(String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || m108237g(str);
    }

    /* renamed from: g */
    public static boolean m108237g(String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }

    /* renamed from: b */
    public static ReflectionAccessFilter.FilterResult m108232b(List<ReflectionAccessFilter> list, Class<?> cls) {
        Iterator<ReflectionAccessFilter> it = list.iterator();
        while (it.hasNext()) {
            ReflectionAccessFilter.FilterResult filterResultMo107956a = it.next().mo107956a(cls);
            if (filterResultMo107956a != ReflectionAccessFilter.FilterResult.INDECISIVE) {
                return filterResultMo107956a;
            }
        }
        return ReflectionAccessFilter.FilterResult.ALLOW;
    }

    /* renamed from: c */
    public static boolean m108233c(Class<?> cls) {
        return m108234d(cls.getName());
    }

    /* renamed from: e */
    public static boolean m108235e(Class<?> cls) {
        String name = cls.getName();
        if (!m108234d(name) && !name.startsWith("kotlin.") && !name.startsWith("kotlinx.") && !name.startsWith("scala.")) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m108236f(Class<?> cls) {
        return m108237g(cls.getName());
    }
}
