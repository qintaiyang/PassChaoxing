package kotlinx.coroutines.flow;

import j50.InterfaceC35063f;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LintKt {
    /* renamed from: b */
    public static /* synthetic */ void m151993b(InterfaceC36952f interfaceC36952f, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        m151992a(interfaceC36952f, cancellationException);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "SharedFlow never completes, so this operator typically has not effect, it can only catch exceptions from 'onSubscribe' operator", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @InterfaceC35063f
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151995d(InterfaceC36984n<? extends T> interfaceC36984n, InterfaceC39215q<? super InterfaceC36952f<? super T>, ? super Throwable, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.catch>");
        return C36953g.m152217u(interfaceC36984n, interfaceC39215q);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @InterfaceC35063f
    /* renamed from: f */
    public static final <T> Object m151997f(InterfaceC36984n<? extends T> interfaceC36984n, InterfaceC35446e<? super Integer> interfaceC35446e) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.count>");
        C35639c0.m144234e(0);
        Object objM152143Y = C36953g.m152143Y(interfaceC36984n, interfaceC35446e);
        C35639c0.m144234e(1);
        return objM152143Y;
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "SharedFlow never completes, so this operator has no effect.", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @InterfaceC35063f
    /* renamed from: m */
    public static final <T> InterfaceC36951e<T> m152004m(InterfaceC36984n<? extends T> interfaceC36984n, long j11, InterfaceC39214p<? super Throwable, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retry>");
        return C36953g.m152225w1(interfaceC36984n, j11, interfaceC39214p);
    }

    /* renamed from: n */
    public static /* synthetic */ InterfaceC36951e m152005n(InterfaceC36984n interfaceC36984n, long j11, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = Long.MAX_VALUE;
        }
        if ((i11 & 2) != 0) {
            interfaceC39214p = new LintKt$retry$1(null);
        }
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retry>");
        return C36953g.m152225w1(interfaceC36984n, j11, interfaceC39214p);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "SharedFlow never completes, so this operator has no effect.", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @InterfaceC35063f
    /* renamed from: o */
    public static final <T> InterfaceC36951e<T> m152006o(InterfaceC36984n<? extends T> interfaceC36984n, InterfaceC39216r<? super InterfaceC36952f<? super T>, ? super Throwable, ? super Long, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39216r) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.retryWhen>");
        return C36953g.m152231y1(interfaceC36984n, interfaceC39216r);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final <T> Object m152007p(InterfaceC36984n<? extends T> interfaceC36984n, List<T> list, InterfaceC35446e<?> interfaceC35446e) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toList>");
        C35639c0.m144234e(0);
        C36953g.m152145Y1(interfaceC36984n, list, interfaceC35446e);
        C35639c0.m144234e(1);
        throw new IllegalStateException("this code is supposed to be unreachable");
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @InterfaceC35063f
    /* renamed from: q */
    public static final <T> Object m152008q(InterfaceC36984n<? extends T> interfaceC36984n, InterfaceC35446e<? super List<? extends T>> interfaceC35446e) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toList>");
        C35639c0.m144234e(0);
        Object objM151826c = FlowKt__CollectionKt.m151826c(interfaceC36984n, null, interfaceC35446e, 1, null);
        C35639c0.m144234e(1);
        return objM151826c;
    }

    @InterfaceC35063f
    /* renamed from: r */
    public static final <T> Object m152009r(InterfaceC36984n<? extends T> interfaceC36984n, Set<T> set, InterfaceC35446e<?> interfaceC35446e) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toSet>");
        C35639c0.m144234e(0);
        C36953g.m152152a2(interfaceC36984n, set, interfaceC35446e);
        C35639c0.m144234e(1);
        throw new IllegalStateException("this code is supposed to be unreachable");
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @InterfaceC35063f
    /* renamed from: s */
    public static final <T> Object m152010s(InterfaceC36984n<? extends T> interfaceC36984n, InterfaceC35446e<? super Set<? extends T>> interfaceC35446e) {
        C35645f0.m144274n(interfaceC36984n, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.toSet>");
        C35639c0.m144234e(0);
        Object objM151828e = FlowKt__CollectionKt.m151828e(interfaceC36984n, null, interfaceC35446e, 1, null);
        C35639c0.m144234e(1);
        return objM151828e;
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "cancel() is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().cancel() instead or specify the receiver of cancel() explicitly", replaceWith = @InterfaceC36765z0(expression = "currentCoroutineContext().cancel(cause)", imports = {}))
    /* renamed from: a */
    public static final void m151992a(@NotNull InterfaceC36952f<?> interfaceC36952f, @Nullable CancellationException cancellationException) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Applying 'cancellable' to a SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36951e<T> m151994c(@NotNull InterfaceC36984n<? extends T> interfaceC36984n) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Applying 'conflate' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151996e(@NotNull InterfaceC36991u<? extends T> interfaceC36991u) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Applying 'distinctUntilChanged' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC36951e<T> m151998g(@NotNull InterfaceC36991u<? extends T> interfaceC36991u) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Applying 'flowOn' to SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @InterfaceC36765z0(expression = "this", imports = {}))
    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36951e<T> m151999h(@NotNull InterfaceC36984n<? extends T> interfaceC36984n, @NotNull InterfaceC35450i interfaceC35450i) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC35450i m152000i(@NotNull InterfaceC36952f<?> interfaceC36952f) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    /* renamed from: k */
    public static final boolean m152002k(@NotNull InterfaceC36952f<?> interfaceC36952f) {
        C36953g.m152159c1();
        throw new KotlinNothingValueException();
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "coroutineContext is resolved into the property of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext() instead or specify the receiver of coroutineContext explicitly", replaceWith = @InterfaceC36765z0(expression = "currentCoroutineContext()", imports = {}))
    /* renamed from: j */
    public static /* synthetic */ void m152001j(InterfaceC36952f interfaceC36952f) {
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "isActive is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().isActive or cancellable() operator instead or specify the receiver of isActive explicitly. Additionally, flow {} builder emissions are cancellable by default.", replaceWith = @InterfaceC36765z0(expression = "currentCoroutineContext().isActive", imports = {}))
    /* renamed from: l */
    public static /* synthetic */ void m152003l(InterfaceC36952f interfaceC36952f) {
    }
}
