package kotlinx.coroutines;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCompletionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletionState.kt\nkotlinx/coroutines/CompletionStateKt\n+ 2 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,67:1\n61#2,2:68\n61#2,2:70\n*S KotlinDebug\n*F\n+ 1 CompletionState.kt\nkotlinx/coroutines/CompletionStateKt\n*L\n21#1:68,2\n27#1:70,2\n*E\n"})
/* renamed from: kotlinx.coroutines.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37018h0 {
    @NotNull
    /* renamed from: a */
    public static final <T> Object m152351a(@Nullable Object obj, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        if (obj instanceof C36796c0) {
            Result.C35324a c35324a = Result.Companion;
            return Result.m170506constructorimpl(C35328a1.m140684a(((C36796c0) obj).f136713a));
        }
        Result.C35324a c35324a2 = Result.Companion;
        return Result.m170506constructorimpl(obj);
    }

    /* renamed from: d */
    public static /* synthetic */ Object m152354d(Object obj, InterfaceC39210l interfaceC39210l, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            interfaceC39210l = null;
        }
        return m152353c(obj, interfaceC39210l);
    }

    @Nullable
    /* renamed from: b */
    public static final <T> Object m152352b(@NotNull Object obj, @NotNull InterfaceC37109o<?> interfaceC37109o) {
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl == null) {
            return obj;
        }
        return new C36796c0(thM170509exceptionOrNullimpl, false, 2, null);
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m152353c(@NotNull Object obj, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl == null) {
            if (interfaceC39210l != null) {
                return new C36828d0(obj, interfaceC39210l);
            }
            return obj;
        }
        return new C36796c0(thM170509exceptionOrNullimpl, false, 2, null);
    }
}
