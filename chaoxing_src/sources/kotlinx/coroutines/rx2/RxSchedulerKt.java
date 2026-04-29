package kotlinx.coroutines.rx2;

import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC37014g1;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterruptibleKt;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRxScheduler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxScheduler.kt\nkotlinx/coroutines/rx2/RxSchedulerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxSchedulerKt {
    @NotNull
    /* renamed from: d */
    public static final CoroutineDispatcher m152893d(@NotNull AbstractC34354h0 abstractC34354h0) {
        return abstractC34354h0 instanceof DispatcherScheduler ? ((DispatcherScheduler) abstractC34354h0).f137366c : new C37166r(abstractC34354h0);
    }

    @InterfaceC38925j(name = "asCoroutineDispatcher")
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.4.2, binary compatibility with earlier versions")
    /* renamed from: e */
    public static final /* synthetic */ C37166r m152894e(AbstractC34354h0 abstractC34354h0) {
        return new C37166r(abstractC34354h0);
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC34354h0 m152895f(@NotNull CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher instanceof C37166r ? ((C37166r) coroutineDispatcher).m152933n0() : new DispatcherScheduler(coroutineDispatcher);
    }

    /* renamed from: h */
    public static final void m152897h(Ref.ObjectRef objectRef) {
        InterfaceC37014g1 interfaceC37014g1 = (InterfaceC37014g1) objectRef.element;
        if (interfaceC37014g1 != null) {
            interfaceC37014g1.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m152898i(InterfaceC34340b interfaceC34340b, InterfaceC35450i interfaceC35450i, final Runnable runnable, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        RxSchedulerKt$scheduleTask$task$1 rxSchedulerKt$scheduleTask$task$1;
        if (interfaceC35446e instanceof RxSchedulerKt$scheduleTask$task$1) {
            rxSchedulerKt$scheduleTask$task$1 = (RxSchedulerKt$scheduleTask$task$1) interfaceC35446e;
            int i11 = rxSchedulerKt$scheduleTask$task$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rxSchedulerKt$scheduleTask$task$1.label = i11 - Integer.MIN_VALUE;
            } else {
                rxSchedulerKt$scheduleTask$task$1 = new RxSchedulerKt$scheduleTask$task$1(interfaceC35446e);
            }
        }
        Object obj = rxSchedulerKt$scheduleTask$task$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = rxSchedulerKt$scheduleTask$task$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                if (interfaceC34340b.isDisposed()) {
                    return C35487h2.f133515a;
                }
                InterfaceC39199a<C35487h2> interfaceC39199a = new InterfaceC39199a<C35487h2>() { // from class: kotlinx.coroutines.rx2.RxSchedulerKt$scheduleTask$task$2
                    @Override // q50.InterfaceC39199a
                    public /* bridge */ /* synthetic */ C35487h2 invoke() {
                        invoke2();
                        return C35487h2.f133515a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        runnable.run();
                    }
                };
                rxSchedulerKt$scheduleTask$task$1.L$0 = interfaceC35450i;
                rxSchedulerKt$scheduleTask$task$1.label = 1;
                if (InterruptibleKt.m151025c(null, interfaceC39199a, rxSchedulerKt$scheduleTask$task$1, 1, null) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC35450i = (InterfaceC35450i) rxSchedulerKt$scheduleTask$task$1.L$0;
                C35328a1.m140697n(obj);
            }
        } catch (Throwable th2) {
            C37150b.m152899a(th2, interfaceC35450i);
        }
        return C35487h2.f133515a;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [T, kotlinx.coroutines.g1] */
    /* renamed from: g */
    public static final InterfaceC34340b m152896g(InterfaceC37110o0 interfaceC37110o0, Runnable runnable, long j11, InterfaceC39210l<? super InterfaceC39210l<? super InterfaceC35446e<? super C35487h2>, ? extends Object>, ? extends Runnable> interfaceC39210l) {
        InterfaceC35450i coroutineContext = interfaceC37110o0.getCoroutineContext();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC34340b interfaceC34340bM137950f = C34341c.m137950f(new Runnable() { // from class: kotlinx.coroutines.rx2.l
            @Override // java.lang.Runnable
            public final void run() {
                RxSchedulerKt.m152897h(objectRef);
            }
        });
        Runnable runnableInvoke = interfaceC39210l.invoke(new RxSchedulerKt$scheduleTask$toSchedule$1(interfaceC34340bM137950f, coroutineContext, C41128a.m166355b0(runnable)));
        if (!C37115p0.m152723k(interfaceC37110o0)) {
            return C34341c.m137945a();
        }
        if (j11 <= 0) {
            runnableInvoke.run();
            return interfaceC34340bM137950f;
        }
        objectRef.element = DelayKt.m151020d(coroutineContext).invokeOnTimeout(j11, runnableInvoke, coroutineContext);
        return interfaceC34340bM137950f;
    }
}
