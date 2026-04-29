package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,426:1\n329#2:427\n*S KotlinDebug\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n*L\n417#1:427\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SubscribedFlowCollector<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36952f<T> f137074a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39214p<InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> f137075b;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (((kotlinx.coroutines.flow.SubscribedFlowCollector) r7).m152065a(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.SafeCollector] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m152065a(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1;
        SafeCollector safeCollector;
        SubscribedFlowCollector<T> subscribedFlowCollector;
        if (interfaceC35446e instanceof SubscribedFlowCollector$onSubscription$1) {
            subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription$1) interfaceC35446e;
            int i11 = subscribedFlowCollector$onSubscription$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                subscribedFlowCollector$onSubscription$1.label = i11 - Integer.MIN_VALUE;
            } else {
                subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, interfaceC35446e);
            }
        }
        Object obj = subscribedFlowCollector$onSubscription$1.result;
        Object objM143544l = C35460b.m143544l();
        ?? r22 = subscribedFlowCollector$onSubscription$1.label;
        try {
            if (r22 == 0) {
                C35328a1.m140697n(obj);
                safeCollector = new SafeCollector(this.f137074a, subscribedFlowCollector$onSubscription$1.getContext());
                InterfaceC39214p<InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> interfaceC39214p = this.f137075b;
                subscribedFlowCollector$onSubscription$1.L$0 = this;
                subscribedFlowCollector$onSubscription$1.L$1 = safeCollector;
                subscribedFlowCollector$onSubscription$1.label = 1;
                if (interfaceC39214p.invoke(safeCollector, subscribedFlowCollector$onSubscription$1) != objM143544l) {
                    subscribedFlowCollector = this;
                }
                return objM143544l;
            }
            if (r22 != 1) {
                if (r22 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
                return C35487h2.f133515a;
            }
            safeCollector = (SafeCollector) subscribedFlowCollector$onSubscription$1.L$1;
            subscribedFlowCollector = (SubscribedFlowCollector) subscribedFlowCollector$onSubscription$1.L$0;
            C35328a1.m140697n(obj);
            safeCollector.releaseIntercepted();
            InterfaceC36952f<T> interfaceC36952f = subscribedFlowCollector.f137074a;
            r22 = interfaceC36952f instanceof SubscribedFlowCollector;
            if (r22 == 0) {
                return C35487h2.f133515a;
            }
            subscribedFlowCollector$onSubscription$1.L$0 = null;
            subscribedFlowCollector$onSubscription$1.L$1 = null;
            subscribedFlowCollector$onSubscription$1.label = 2;
        } catch (Throwable th2) {
            r22.releaseIntercepted();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return this.f137074a.emit(t11, interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscribedFlowCollector(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        this.f137074a = interfaceC36952f;
        this.f137075b = interfaceC39214p;
    }
}
