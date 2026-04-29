package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__LimitKt$drop$2$1<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ Ref.IntRef f136960a;

    /* renamed from: b */
    public final /* synthetic */ int f136961b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC36952f<T> f136962c;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$drop$2$1(Ref.IntRef intRef, int i11, InterfaceC36952f<? super T> interfaceC36952f) {
        this.f136960a = intRef;
        this.f136961b = i11;
        this.f136962c = interfaceC36952f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__LimitKt$drop$2$1$emit$1 flowKt__LimitKt$drop$2$1$emit$1;
        if (interfaceC35446e instanceof FlowKt__LimitKt$drop$2$1$emit$1) {
            flowKt__LimitKt$drop$2$1$emit$1 = (FlowKt__LimitKt$drop$2$1$emit$1) interfaceC35446e;
            int i11 = flowKt__LimitKt$drop$2$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$drop$2$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, interfaceC35446e);
            }
        }
        Object obj = flowKt__LimitKt$drop$2$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__LimitKt$drop$2$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.IntRef intRef = this.f136960a;
            int i13 = intRef.element;
            if (i13 < this.f136961b) {
                intRef.element = i13 + 1;
                return C35487h2.f133515a;
            }
            InterfaceC36952f<T> interfaceC36952f = this.f136962c;
            flowKt__LimitKt$drop$2$1$emit$1.label = 1;
            if (interfaceC36952f.emit(t11, flowKt__LimitKt$drop$2$1$emit$1) == objM143544l) {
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
