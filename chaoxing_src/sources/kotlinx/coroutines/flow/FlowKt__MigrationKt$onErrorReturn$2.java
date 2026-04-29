package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2", m135786f = "Migration.kt", m135787i = {}, m135788l = {306}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__MigrationKt$onErrorReturn$2<T> extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super T>, Throwable, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ T $fallback;
    final /* synthetic */ InterfaceC39210l<Throwable, Boolean> $predicate;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__MigrationKt$onErrorReturn$2(InterfaceC39210l<? super Throwable, Boolean> interfaceC39210l, T t11, InterfaceC35446e<? super FlowKt__MigrationKt$onErrorReturn$2> interfaceC35446e) {
        super(3, interfaceC35446e);
        this.$predicate = interfaceC39210l;
        this.$fallback = t11;
    }

    @Override // q50.InterfaceC39215q
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull Throwable th2, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__MigrationKt$onErrorReturn$2 flowKt__MigrationKt$onErrorReturn$2 = new FlowKt__MigrationKt$onErrorReturn$2(this.$predicate, this.$fallback, interfaceC35446e);
        flowKt__MigrationKt$onErrorReturn$2.L$0 = interfaceC36952f;
        flowKt__MigrationKt$onErrorReturn$2.L$1 = th2;
        return flowKt__MigrationKt$onErrorReturn$2.invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36952f interfaceC36952f = (InterfaceC36952f) this.L$0;
            Throwable th2 = (Throwable) this.L$1;
            if (this.$predicate.invoke(th2).booleanValue()) {
                T t11 = this.$fallback;
                this.L$0 = null;
                this.label = 1;
                if (interfaceC36952f.emit(t11, this) == objM143544l) {
                    return objM143544l;
                }
            } else {
                throw th2;
            }
        }
        return C35487h2.f133515a;
    }
}
