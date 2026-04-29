package kotlin.reflect.jvm.internal;

import d60.C32411k;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nmoduleByClassLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 moduleByClassLoader.kt\nkotlin/reflect/jvm/internal/ModuleByClassLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36563p {

    /* renamed from: a */
    @NotNull
    public static final ConcurrentMap<C36570w, WeakReference<C32411k>> f136286a = new ConcurrentHashMap();

    /* renamed from: a */
    public static final void m149189a() {
        f136286a.clear();
    }

    @NotNull
    /* renamed from: b */
    public static final C32411k m149190b(@NotNull Class<?> cls) {
        C35645f0.m144276p(cls, "<this>");
        ClassLoader classLoaderM145797f = ReflectClassUtilKt.m145797f(cls);
        C36570w c36570w = new C36570w(classLoaderM145797f);
        ConcurrentMap<C36570w, WeakReference<C32411k>> concurrentMap = f136286a;
        WeakReference<C32411k> weakReference = concurrentMap.get(c36570w);
        if (weakReference != null) {
            C32411k c32411k = weakReference.get();
            if (c32411k != null) {
                return c32411k;
            }
            concurrentMap.remove(c36570w, weakReference);
        }
        C32411k c32411kM132050a = C32411k.f125416c.m132050a(classLoaderM145797f);
        while (true) {
            try {
                ConcurrentMap<C36570w, WeakReference<C32411k>> concurrentMap2 = f136286a;
                WeakReference<C32411k> weakReferencePutIfAbsent = concurrentMap2.putIfAbsent(c36570w, new WeakReference<>(c32411kM132050a));
                if (weakReferencePutIfAbsent == null) {
                    return c32411kM132050a;
                }
                C32411k c32411k2 = weakReferencePutIfAbsent.get();
                if (c32411k2 != null) {
                    return c32411k2;
                }
                concurrentMap2.remove(c36570w, weakReferencePutIfAbsent);
            } finally {
                c36570w.m149233a(null);
            }
        }
    }
}
