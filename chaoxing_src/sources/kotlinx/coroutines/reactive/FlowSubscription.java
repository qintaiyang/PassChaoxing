package kotlinx.coroutines.reactive;

import f70.C32987a;
import h50.C33548f;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReactiveFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/FlowSubscription\n+ 2 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,273:1\n163#2:274\n*S KotlinDebug\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/FlowSubscription\n*L\n212#1:274\n*E\n"})
@InterfaceC37239y1
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowSubscription<T> extends AbstractC36777a<C35487h2> implements Subscription {

    /* renamed from: c */
    @NotNull
    public static final AtomicLongFieldUpdater f137336c = AtomicLongFieldUpdater.newUpdater(FlowSubscription.class, "requested");

    /* renamed from: d */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137337d = AtomicReferenceFieldUpdater.newUpdater(FlowSubscription.class, Object.class, "producer");

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC36951e<T> f137338a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public final Subscriber<? super T> f137339b;
    private volatile boolean cancellationRequested;

    @InterfaceC38939x
    @Nullable
    private volatile Object producer;

    @InterfaceC38939x
    private volatile long requested;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nReactiveFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/FlowSubscription$consumeFlow$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,273:1\n314#2,11:274\n*S KotlinDebug\n*F\n+ 1 ReactiveFlow.kt\nkotlinx/coroutines/reactive/FlowSubscription$consumeFlow$2\n*L\n241#1:274,11\n*E\n"})
    /* renamed from: kotlinx.coroutines.reactive.FlowSubscription$a */
    public static final class C37130a<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ FlowSubscription<T> f137340a;

        public C37130a(FlowSubscription<T> flowSubscription) {
            this.f137340a = flowSubscription;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f137340a.f137339b.onNext(t11);
            if (FlowSubscription.f137336c.decrementAndGet(this.f137340a) > 0) {
                C36859f2.m151785z(this.f137340a.getCoroutineContext());
                return C35487h2.f133515a;
            }
            FlowSubscription<T> flowSubscription = this.f137340a;
            C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
            c37114p.initCancellability();
            FlowSubscription.f137337d.set(flowSubscription, c37114p);
            Object result = c37114p.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            return result == C35460b.m143544l() ? result : C35487h2.f133515a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n+ 2 ReactiveFlow.kt\nkotlinx/coroutines/reactive/FlowSubscription\n*L\n1#1,161:1\n204#2,2:162\n*E\n"})
    /* renamed from: kotlinx.coroutines.reactive.FlowSubscription$b */
    public static final class C37131b implements InterfaceC35446e<C35487h2> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35450i f137341a;

        /* renamed from: b */
        public final /* synthetic */ FlowSubscription f137342b;

        public C37131b(InterfaceC35450i interfaceC35450i, FlowSubscription flowSubscription) {
            this.f137341a = interfaceC35450i;
            this.f137342b = flowSubscription;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        @NotNull
        public InterfaceC35450i getContext() {
            return this.f137341a;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public void resumeWith(@NotNull Object obj) throws Throwable {
            C32987a.m134058d(new FlowSubscription$createInitialContinuation$1$1(this.f137342b), this.f137342b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowSubscription(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull Subscriber<? super T> subscriber, @NotNull InterfaceC35450i interfaceC35450i) {
        super(interfaceC35450i, false, true);
        this.f137338a = interfaceC36951e;
        this.f137339b = subscriber;
        this.producer = m152787p0();
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public void cancel() throws Throwable {
        this.cancellationRequested = true;
        cancel((CancellationException) null);
    }

    /* renamed from: o0 */
    public final Object m152786o0(InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = this.f137338a.collect(new C37130a(this), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m152788q0(InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowSubscription$flowProcessing$1 flowSubscription$flowProcessing$1;
        FlowSubscription<T> flowSubscription;
        if (interfaceC35446e instanceof FlowSubscription$flowProcessing$1) {
            flowSubscription$flowProcessing$1 = (FlowSubscription$flowProcessing$1) interfaceC35446e;
            int i11 = flowSubscription$flowProcessing$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowSubscription$flowProcessing$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowSubscription$flowProcessing$1 = new FlowSubscription$flowProcessing$1(this, interfaceC35446e);
            }
        }
        Object obj = flowSubscription$flowProcessing$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowSubscription$flowProcessing$1.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowSubscription = (FlowSubscription) flowSubscription$flowProcessing$1.L$0;
            try {
                C35328a1.m140697n(obj);
                try {
                    flowSubscription.f137339b.onComplete();
                } catch (Throwable th2) {
                    C37095l0.m152673b(flowSubscription.getCoroutineContext(), th2);
                }
                return C35487h2.f133515a;
            } catch (Throwable th3) {
                th = th3;
                if (flowSubscription.cancellationRequested) {
                    try {
                        flowSubscription.f137339b.onError(th);
                    } catch (Throwable th4) {
                        C36585s.m149258a(th, th4);
                        C37095l0.m152673b(flowSubscription.getCoroutineContext(), th);
                    }
                }
                return C35487h2.f133515a;
            }
        }
        C35328a1.m140697n(obj);
        try {
            flowSubscription$flowProcessing$1.L$0 = this;
            flowSubscription$flowProcessing$1.label = 1;
            if (m152786o0(flowSubscription$flowProcessing$1) == objM143544l) {
                return objM143544l;
            }
            flowSubscription = this;
            flowSubscription.f137339b.onComplete();
            return C35487h2.f133515a;
        } catch (Throwable th5) {
            th = th5;
            flowSubscription = this;
            if (flowSubscription.cancellationRequested || flowSubscription.isActive() || th != flowSubscription.getCancellationException()) {
                flowSubscription.f137339b.onError(th);
            }
            return C35487h2.f133515a;
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j11) {
        long j12;
        long j13;
        InterfaceC35446e interfaceC35446e;
        if (j11 <= 0) {
            return;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f137336c;
        do {
            j12 = atomicLongFieldUpdater.get(this);
            j13 = j12 + j11;
            if (j13 <= 0) {
                j13 = Long.MAX_VALUE;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j12, j13));
        if (j12 <= 0) {
            do {
                interfaceC35446e = (InterfaceC35446e) f137337d.getAndSet(this, null);
            } while (interfaceC35446e == null);
            Result.C35324a c35324a = Result.Companion;
            interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
        }
    }

    /* renamed from: p0 */
    public final InterfaceC35446e<C35487h2> m152787p0() {
        return new C37131b(getCoroutineContext(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r0 */
    public final long m152789r0(AtomicLongFieldUpdater atomicLongFieldUpdater, InterfaceC39210l<? super Long, Long> interfaceC39210l, Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
        while (true) {
            long j11 = atomicLongFieldUpdater2.get(obj);
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            Object obj2 = obj;
            if (atomicLongFieldUpdater3.compareAndSet(obj2, j11, interfaceC39210l.invoke(Long.valueOf(j11)).longValue())) {
                return j11;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            obj = obj2;
        }
    }
}
