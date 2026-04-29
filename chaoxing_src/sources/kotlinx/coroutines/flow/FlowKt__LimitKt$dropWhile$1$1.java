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
public final class FlowKt__LimitKt$dropWhile$1$1<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ Ref.BooleanRef f136963a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36952f<T> f136964b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC39214p<T, InterfaceC35446e<? super Boolean>, Object> f136965c;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$dropWhile$1$1(Ref.BooleanRef booleanRef, InterfaceC36952f<? super T> interfaceC36952f, InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        this.f136963a = booleanRef;
        this.f136964b = interfaceC36952f;
        this.f136965c = interfaceC39214p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r8.emit(r7, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (r8.emit(r7, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        FlowKt__LimitKt$dropWhile$1$1<T> flowKt__LimitKt$dropWhile$1$1;
        if (interfaceC35446e instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) interfaceC35446e;
            int i11 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, interfaceC35446e);
            }
        }
        Object objInvoke = flowKt__LimitKt$dropWhile$1$1$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__LimitKt$dropWhile$1$1$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objInvoke);
            if (this.f136963a.element) {
                InterfaceC36952f<T> interfaceC36952f = this.f136964b;
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = 1;
            } else {
                InterfaceC39214p<T, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.f136965c;
                flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = this;
                flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = t11;
                flowKt__LimitKt$dropWhile$1$1$emit$1.label = 2;
                objInvoke = interfaceC39214p.invoke(t11, flowKt__LimitKt$dropWhile$1$1$emit$1);
                if (objInvoke != objM143544l) {
                    flowKt__LimitKt$dropWhile$1$1 = this;
                    if (!((Boolean) objInvoke).booleanValue()) {
                    }
                }
            }
            return objM143544l;
        }
        if (i12 == 1) {
            C35328a1.m140697n(objInvoke);
            return C35487h2.f133515a;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(objInvoke);
            return C35487h2.f133515a;
        }
        t11 = (T) flowKt__LimitKt$dropWhile$1$1$emit$1.L$1;
        flowKt__LimitKt$dropWhile$1$1 = (FlowKt__LimitKt$dropWhile$1$1) flowKt__LimitKt$dropWhile$1$1$emit$1.L$0;
        C35328a1.m140697n(objInvoke);
        if (!((Boolean) objInvoke).booleanValue()) {
            return C35487h2.f133515a;
        }
        flowKt__LimitKt$dropWhile$1$1.f136963a.element = true;
        InterfaceC36952f<T> interfaceC36952f2 = flowKt__LimitKt$dropWhile$1$1.f136964b;
        flowKt__LimitKt$dropWhile$1$1$emit$1.L$0 = null;
        flowKt__LimitKt$dropWhile$1$1$emit$1.L$1 = null;
        flowKt__LimitKt$dropWhile$1$1$emit$1.label = 3;
    }
}
