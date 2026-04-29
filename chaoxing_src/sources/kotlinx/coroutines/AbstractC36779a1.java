package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37054l;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.AbstractRunnableC37184j;
import kotlinx.coroutines.scheduling.InterfaceC37185k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,222:1\n1#2:223\n107#3,10:224\n118#3,2:238\n220#4:234\n221#4:237\n61#5,2:235\n75#6:240\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n*L\n90#1:224,10\n90#1:238,2\n103#1:234\n103#1:237\n103#1:235,2\n142#1:240\n*E\n"})
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36779a1<T> extends AbstractRunnableC37184j {

    @InterfaceC38922g
    public int resumeMode;

    @NotNull
    public abstract InterfaceC35446e<T> getDelegate$kotlinx_coroutines_core();

    @Nullable
    public abstract Object takeState$kotlinx_coroutines_core();

    @Nullable
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@Nullable Object obj) {
        C36796c0 c36796c0 = obj instanceof C36796c0 ? (C36796c0) obj : null;
        if (c36796c0 != null) {
            return c36796c0.f136713a;
        }
        return null;
    }

    public final void handleFatalException$kotlinx_coroutines_core(@Nullable Throwable th2, @Nullable Throwable th3) {
        if (th2 == null && th3 == null) {
            return;
        }
        if (th2 != null && th3 != null) {
            C36585s.m149258a(th2, th3);
        }
        if (th2 == null) {
            th2 = th3;
        }
        C35645f0.m144273m(th2);
        C37095l0.m152673b(getDelegate$kotlinx_coroutines_core().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM170506constructorimpl;
        Object objM170506constructorimpl2;
        InterfaceC37185k interfaceC37185k = this.taskContext;
        try {
            InterfaceC35446e<T> delegate$kotlinx_coroutines_core = getDelegate$kotlinx_coroutines_core();
            C35645f0.m144274n(delegate$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C37054l c37054l = (C37054l) delegate$kotlinx_coroutines_core;
            InterfaceC35446e<T> interfaceC35446e = c37054l.continuation;
            Object obj = c37054l.countOrElement;
            InterfaceC35450i context = interfaceC35446e.getContext();
            Object objM152433c = ThreadContextKt.m152433c(context, obj);
            C37103m3<?> c37103m3M151014g = objM152433c != ThreadContextKt.f137172a ? CoroutineContextKt.m151014g(interfaceC35446e, context, objM152433c) : null;
            try {
                InterfaceC35450i context2 = interfaceC35446e.getContext();
                Object objTakeState$kotlinx_coroutines_core = takeState$kotlinx_coroutines_core();
                Throwable exceptionalResult$kotlinx_coroutines_core = getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
                InterfaceC36798c2 interfaceC36798c2 = (exceptionalResult$kotlinx_coroutines_core == null && C36792b1.m151137c(this.resumeMode)) ? (InterfaceC36798c2) context2.get(InterfaceC36798c2.f136715y0) : null;
                if (interfaceC36798c2 != null && !interfaceC36798c2.isActive()) {
                    CancellationException cancellationException = interfaceC36798c2.getCancellationException();
                    cancelCompletedResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core, cancellationException);
                    Result.C35324a c35324a = Result.Companion;
                    interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(cancellationException)));
                } else if (exceptionalResult$kotlinx_coroutines_core != null) {
                    Result.C35324a c35324a2 = Result.Companion;
                    interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(exceptionalResult$kotlinx_coroutines_core)));
                } else {
                    Result.C35324a c35324a3 = Result.Companion;
                    interfaceC35446e.resumeWith(Result.m170506constructorimpl(getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core)));
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                    ThreadContextKt.m152431a(context, objM152433c);
                }
                try {
                    Result.C35324a c35324a4 = Result.Companion;
                    interfaceC37185k.mo152980D();
                    objM170506constructorimpl2 = Result.m170506constructorimpl(c35487h2);
                } catch (Throwable th2) {
                    Result.C35324a c35324a5 = Result.Companion;
                    objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th2));
                }
                handleFatalException$kotlinx_coroutines_core(null, Result.m170509exceptionOrNullimpl(objM170506constructorimpl2));
            } catch (Throwable th3) {
                if (c37103m3M151014g == null || c37103m3M151014g.m152690k0()) {
                    ThreadContextKt.m152431a(context, objM152433c);
                }
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                Result.C35324a c35324a6 = Result.Companion;
                interfaceC37185k.mo152980D();
                objM170506constructorimpl = Result.m170506constructorimpl(C35487h2.f133515a);
            } catch (Throwable th5) {
                Result.C35324a c35324a7 = Result.Companion;
                objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th5));
            }
            handleFatalException$kotlinx_coroutines_core(th4, Result.m170509exceptionOrNullimpl(objM170506constructorimpl));
        }
    }

    public AbstractC36779a1(int i11) {
        this.resumeMode = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object obj) {
        return obj;
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(@Nullable Object obj, @NotNull Throwable th2) {
    }
}
