package kotlinx.coroutines;

import kotlin.Result;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCompletableDeferred.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletableDeferred.kt\nkotlinx/coroutines/CompletableDeferredKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
/* renamed from: kotlinx.coroutines.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37241z {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC37233x<T> m153191a(T t11) {
        C37237y c37237y = new C37237y(null);
        c37237y.mo153178q(t11);
        return c37237y;
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC37233x<T> m153192b(@Nullable InterfaceC36798c2 interfaceC36798c2) {
        return new C37237y(interfaceC36798c2);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC37233x m153193c(InterfaceC36798c2 interfaceC36798c2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC36798c2 = null;
        }
        return m153192b(interfaceC36798c2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final <T> boolean m153194d(@NotNull InterfaceC37233x<T> interfaceC37233x, @NotNull Object obj) {
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl == null) {
            return interfaceC37233x.mo153178q(obj);
        }
        return interfaceC37233x.mo153177a(thM170509exceptionOrNullimpl);
    }
}
