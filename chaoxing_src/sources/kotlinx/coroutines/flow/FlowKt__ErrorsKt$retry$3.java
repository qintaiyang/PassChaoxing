package kotlinx.coroutines.flow;

import h50.C33543a;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39216r;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", m135786f = "Errors.kt", m135787i = {}, m135788l = {95}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ErrorsKt$retry$3<T> extends SuspendLambda implements InterfaceC39216r<InterfaceC36952f<? super T>, Throwable, Long, InterfaceC35446e<? super Boolean>, Object> {
    final /* synthetic */ InterfaceC39214p<Throwable, InterfaceC35446e<? super Boolean>, Object> $predicate;
    final /* synthetic */ long $retries;
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // q50.InterfaceC39216r
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th2, Long l11, InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return invoke((InterfaceC36952f) obj, th2, l11.longValue(), interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ErrorsKt$retry$3(long j11, InterfaceC39214p<? super Throwable, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super FlowKt__ErrorsKt$retry$3> interfaceC35446e) {
        super(4, interfaceC35446e);
        this.$retries = j11;
        this.$predicate = interfaceC39214p;
    }

    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull Throwable th2, long j11, @Nullable InterfaceC35446e<? super Boolean> interfaceC35446e) {
        FlowKt__ErrorsKt$retry$3 flowKt__ErrorsKt$retry$3 = new FlowKt__ErrorsKt$retry$3(this.$retries, this.$predicate, interfaceC35446e);
        flowKt__ErrorsKt$retry$3.L$0 = th2;
        flowKt__ErrorsKt$retry$3.J$0 = j11;
        return flowKt__ErrorsKt$retry$3.invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        boolean z11 = true;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            Throwable th2 = (Throwable) this.L$0;
            if (this.J$0 < this.$retries) {
                InterfaceC39214p<Throwable, InterfaceC35446e<? super Boolean>, Object> interfaceC39214p = this.$predicate;
                this.label = 1;
                obj = interfaceC39214p.invoke(th2, this);
                if (obj == objM143544l) {
                    return objM143544l;
                }
            }
            z11 = false;
            return C33543a.m135777a(z11);
        }
        if (!((Boolean) obj).booleanValue()) {
            z11 = false;
        }
        return C33543a.m135777a(z11);
    }
}
