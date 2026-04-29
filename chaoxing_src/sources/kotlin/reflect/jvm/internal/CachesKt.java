package kotlin.reflect.jvm.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35737h;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.full.C35733e;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ncaches.kt\nKotlin\n*S Kotlin\n*F\n+ 1 caches.kt\nkotlin/reflect/jvm/internal/CachesKt\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n73#2,2:75\n1#3:77\n*S KotlinDebug\n*F\n+ 1 caches.kt\nkotlin/reflect/jvm/internal/CachesKt\n*L\n68#1:75,2\n68#1:77\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CachesKt {

    /* renamed from: a */
    @NotNull
    public static final AbstractC35770a<KClassImpl<? extends Object>> f133790a = C35771b.m145072a(new InterfaceC39210l<Class<?>, KClassImpl<? extends Object>>() { // from class: kotlin.reflect.jvm.internal.CachesKt$K_CLASS_CACHE$1
        @Override // q50.InterfaceC39210l
        @NotNull
        public final KClassImpl<? extends Object> invoke(@NotNull Class<?> it) {
            C35645f0.m144276p(it, "it");
            return new KClassImpl<>(it);
        }
    });

    /* renamed from: b */
    @NotNull
    public static final AbstractC35770a<KPackageImpl> f133791b = C35771b.m145072a(new InterfaceC39210l<Class<?>, KPackageImpl>() { // from class: kotlin.reflect.jvm.internal.CachesKt$K_PACKAGE_CACHE$1
        @Override // q50.InterfaceC39210l
        @NotNull
        public final KPackageImpl invoke(@NotNull Class<?> it) {
            C35645f0.m144276p(it, "it");
            return new KPackageImpl(it);
        }
    });

    /* renamed from: c */
    @NotNull
    public static final AbstractC35770a<InterfaceC36578r> f133792c = C35771b.m145072a(new InterfaceC39210l<Class<?>, InterfaceC36578r>() { // from class: kotlin.reflect.jvm.internal.CachesKt$CACHE_FOR_BASE_CLASSIFIERS$1
        @Override // q50.InterfaceC39210l
        @NotNull
        public final InterfaceC36578r invoke(@NotNull Class<?> it) {
            C35645f0.m144276p(it, "it");
            return C35733e.m144888b(CachesKt.m144923d(it), C35381h0.m142535J(), false, C35381h0.m142535J());
        }
    });

    /* renamed from: d */
    @NotNull
    public static final AbstractC35770a<InterfaceC36578r> f133793d = C35771b.m145072a(new InterfaceC39210l<Class<?>, InterfaceC36578r>() { // from class: kotlin.reflect.jvm.internal.CachesKt$CACHE_FOR_NULLABLE_BASE_CLASSIFIERS$1
        @Override // q50.InterfaceC39210l
        @NotNull
        public final InterfaceC36578r invoke(@NotNull Class<?> it) {
            C35645f0.m144276p(it, "it");
            return C35733e.m144888b(CachesKt.m144923d(it), C35381h0.m142535J(), true, C35381h0.m142535J());
        }
    });

    /* renamed from: e */
    @NotNull
    public static final AbstractC35770a<ConcurrentHashMap<Pair<List<C36580t>, Boolean>, InterfaceC36578r>> f133794e = C35771b.m145072a(new InterfaceC39210l<Class<?>, ConcurrentHashMap<Pair<? extends List<? extends C36580t>, ? extends Boolean>, InterfaceC36578r>>() { // from class: kotlin.reflect.jvm.internal.CachesKt$CACHE_FOR_GENERIC_CLASSIFIERS$1
        @Override // q50.InterfaceC39210l
        @NotNull
        public final ConcurrentHashMap<Pair<List<C36580t>, Boolean>, InterfaceC36578r> invoke(@NotNull Class<?> it) {
            C35645f0.m144276p(it, "it");
            return new ConcurrentHashMap<>();
        }
    });

    /* renamed from: a */
    public static final void m144920a() {
        f133790a.mo145070a();
        f133791b.mo145070a();
        f133792c.mo145070a();
        f133793d.mo145070a();
        f133794e.mo145070a();
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36578r m144921b(@NotNull Class<T> jClass, @NotNull List<C36580t> arguments, boolean z11) {
        C35645f0.m144276p(jClass, "jClass");
        C35645f0.m144276p(arguments, "arguments");
        return arguments.isEmpty() ? z11 ? f133793d.mo145071b(jClass) : f133792c.mo145071b(jClass) : m144922c(jClass, arguments, z11);
    }

    /* renamed from: c */
    public static final <T> InterfaceC36578r m144922c(Class<T> cls, List<C36580t> list, boolean z11) {
        ConcurrentHashMap<Pair<List<C36580t>, Boolean>, InterfaceC36578r> concurrentHashMapMo145071b = f133794e.mo145071b(cls);
        Pair<List<C36580t>, Boolean> pairM144207a = C35632j1.m144207a(list, Boolean.valueOf(z11));
        InterfaceC36578r interfaceC36578r = concurrentHashMapMo145071b.get(pairM144207a);
        if (interfaceC36578r == null) {
            InterfaceC36578r interfaceC36578rM144888b = C35733e.m144888b(m144923d(cls), list, z11, C35381h0.m142535J());
            InterfaceC36578r interfaceC36578rPutIfAbsent = concurrentHashMapMo145071b.putIfAbsent(pairM144207a, interfaceC36578rM144888b);
            interfaceC36578r = interfaceC36578rPutIfAbsent == null ? interfaceC36578rM144888b : interfaceC36578rPutIfAbsent;
        }
        C35645f0.m144275o(interfaceC36578r, "cache.getOrPut(arguments…lable, emptyList())\n    }");
        return interfaceC36578r;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> KClassImpl<T> m144923d(@NotNull Class<T> jClass) {
        C35645f0.m144276p(jClass, "jClass");
        InterfaceC35737h interfaceC35737hMo145071b = f133790a.mo145071b(jClass);
        C35645f0.m144274n(interfaceC35737hMo145071b, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl) interfaceC35737hMo145071b;
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC35737h m144924e(@NotNull Class<T> jClass) {
        C35645f0.m144276p(jClass, "jClass");
        return f133791b.mo145071b(jClass);
    }
}
