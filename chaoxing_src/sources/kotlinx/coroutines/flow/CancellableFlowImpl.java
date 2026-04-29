package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36859f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CancellableFlowImpl<T> implements InterfaceC36947a<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36951e<T> f136895a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Context.kt\nkotlinx/coroutines/flow/CancellableFlowImpl$collect$2\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,285:1\n329#2:286\n*S KotlinDebug\n*F\n+ 1 Context.kt\nkotlinx/coroutines/flow/CancellableFlowImpl$collect$2\n*L\n274#1:286\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.CancellableFlowImpl$collect$2 */
    public static final class C368622<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36952f<T> f136896a;

        /* JADX WARN: Multi-variable type inference failed */
        public C368622(InterfaceC36952f<? super T> interfaceC36952f) {
            this.f136896a = interfaceC36952f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            CancellableFlowImpl$collect$2$emit$1 cancellableFlowImpl$collect$2$emit$1;
            if (interfaceC35446e instanceof CancellableFlowImpl$collect$2$emit$1) {
                cancellableFlowImpl$collect$2$emit$1 = (CancellableFlowImpl$collect$2$emit$1) interfaceC35446e;
                int i11 = cancellableFlowImpl$collect$2$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    cancellableFlowImpl$collect$2$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    cancellableFlowImpl$collect$2$emit$1 = new CancellableFlowImpl$collect$2$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = cancellableFlowImpl$collect$2$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = cancellableFlowImpl$collect$2$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                C36859f2.m151785z(cancellableFlowImpl$collect$2$emit$1.getContext());
                InterfaceC36952f<T> interfaceC36952f = this.f136896a;
                cancellableFlowImpl$collect$2$emit$1.label = 1;
                if (interfaceC36952f.emit(t11, cancellableFlowImpl$collect$2$emit$1) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
            }
            return C35487h2.f133515a;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objCollect = this.f136895a.collect(new C368622(interfaceC36952f), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CancellableFlowImpl(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        this.f136895a = interfaceC36951e;
    }
}
