package kotlinx.coroutines.flow;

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
public final class FlowKt__CountKt$count$4<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39214p<T, InterfaceC35446e<? super Boolean>, Object> f136921a;

    /* renamed from: b */
    public final /* synthetic */ Ref.IntRef f136922b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__CountKt$count$4(InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, Ref.IntRef intRef) {
        this.f136921a = interfaceC39214p;
        this.f136922b = intRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__CountKt$count$4$emit$1 flowKt__CountKt$count$4$emit$1;
        FlowKt__CountKt$count$4<T> flowKt__CountKt$count$4;
        if (interfaceC35446e instanceof FlowKt__CountKt$count$4$emit$1) {
            flowKt__CountKt$count$4$emit$1 = (FlowKt__CountKt$count$4$emit$1) interfaceC35446e;
            int i11 = flowKt__CountKt$count$4$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$4$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$4$emit$1 = new FlowKt__CountKt$count$4$emit$1(this, interfaceC35446e);
            }
        }
        Object objInvoke = flowKt__CountKt$count$4$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__CountKt$count$4$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objInvoke);
            InterfaceC39214p<T, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.f136921a;
            flowKt__CountKt$count$4$emit$1.L$0 = this;
            flowKt__CountKt$count$4$emit$1.label = 1;
            objInvoke = interfaceC39214p.invoke(t11, flowKt__CountKt$count$4$emit$1);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            flowKt__CountKt$count$4 = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__CountKt$count$4 = (FlowKt__CountKt$count$4) flowKt__CountKt$count$4$emit$1.L$0;
            C35328a1.m140697n(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            flowKt__CountKt$count$4.f136922b.element++;
        }
        return C35487h2.f133515a;
    }
}
