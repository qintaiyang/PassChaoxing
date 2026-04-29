package kotlinx.coroutines.flow;

import h50.C33543a;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__CountKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.FlowKt__CountKt$a */
    public static final class C36878a<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.IntRef f136920a;

        public C36878a(Ref.IntRef intRef) {
            this.f136920a = intRef;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            this.f136920a.element++;
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151829a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super Integer> interfaceC35446e) throws Throwable {
        FlowKt__CountKt$count$1 flowKt__CountKt$count$1;
        Ref.IntRef intRef;
        if (interfaceC35446e instanceof FlowKt__CountKt$count$1) {
            flowKt__CountKt$count$1 = (FlowKt__CountKt$count$1) interfaceC35446e;
            int i11 = flowKt__CountKt$count$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$1 = new FlowKt__CountKt$count$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__CountKt$count$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__CountKt$count$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            InterfaceC36952f<? super Object> c36878a = new C36878a<>(intRef2);
            flowKt__CountKt$count$1.L$0 = intRef2;
            flowKt__CountKt$count$1.label = 1;
            if (interfaceC36951e.collect(c36878a, flowKt__CountKt$count$1) == objM143544l) {
                return objM143544l;
            }
            intRef = intRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) flowKt__CountKt$count$1.L$0;
            C35328a1.m140697n(obj);
        }
        return C33543a.m135782f(intRef.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151830b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super Integer> interfaceC35446e) throws Throwable {
        FlowKt__CountKt$count$3 flowKt__CountKt$count$3;
        Ref.IntRef intRef;
        if (interfaceC35446e instanceof FlowKt__CountKt$count$3) {
            flowKt__CountKt$count$3 = (FlowKt__CountKt$count$3) interfaceC35446e;
            int i11 = flowKt__CountKt$count$3.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$3.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$3 = new FlowKt__CountKt$count$3(interfaceC35446e);
            }
        }
        Object obj = flowKt__CountKt$count$3.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__CountKt$count$3.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            InterfaceC36952f<? super Object> flowKt__CountKt$count$4 = new FlowKt__CountKt$count$4<>(interfaceC39214p, intRef2);
            flowKt__CountKt$count$3.L$0 = intRef2;
            flowKt__CountKt$count$3.label = 1;
            if (interfaceC36951e.collect(flowKt__CountKt$count$4, flowKt__CountKt$count$3) == objM143544l) {
                return objM143544l;
            }
            intRef = intRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) flowKt__CountKt$count$3.L$0;
            C35328a1.m140697n(obj);
        }
        return C33543a.m135782f(intRef.element);
    }
}
