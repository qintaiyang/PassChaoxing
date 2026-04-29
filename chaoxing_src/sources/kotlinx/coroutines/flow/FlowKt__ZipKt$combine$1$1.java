package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", m135786f = "Zip.kt", m135787i = {}, m135788l = {33, 33}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ZipKt$combine$1$1<R> extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, Object[], InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combine$1$1(InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super FlowKt__ZipKt$combine$1$1> interfaceC35446e) {
        super(3, interfaceC35446e);
        this.$transform = interfaceC39215q;
    }

    @Override // q50.InterfaceC39215q
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull Object[] objArr, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1(this.$transform, interfaceC35446e);
        flowKt__ZipKt$combine$1$1.L$0 = interfaceC36952f;
        flowKt__ZipKt$combine$1$1.L$1 = objArr;
        return flowKt__ZipKt$combine$1$1.invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r1.emit(r7, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36952f interfaceC36952f;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    C35328a1.m140697n(obj);
                    return C35487h2.f133515a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (InterfaceC36952f) this.L$0;
            C35328a1.m140697n(obj);
        } else {
            C35328a1.m140697n(obj);
            interfaceC36952f = (InterfaceC36952f) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> interfaceC39215q = this.$transform;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            this.L$0 = interfaceC36952f;
            this.label = 1;
            obj = interfaceC39215q.invoke(obj2, obj3, this);
            if (obj != objM143544l) {
            }
            return objM143544l;
        }
        this.L$0 = null;
        this.label = 2;
    }
}
