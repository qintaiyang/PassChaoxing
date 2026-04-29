package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayEach$1", m135786f = "Migration.kt", m135787i = {}, m135788l = {427}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__MigrationKt$delayEach$1<T> extends SuspendLambda implements InterfaceC39214p<T, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ long $timeMillis;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke2((FlowKt__MigrationKt$delayEach$1<T>) obj, interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MigrationKt$delayEach$1(long j11, InterfaceC35446e<? super FlowKt__MigrationKt$delayEach$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$timeMillis = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new FlowKt__MigrationKt$delayEach$1(this.$timeMillis, interfaceC35446e);
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(T t11, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__MigrationKt$delayEach$1) create(t11, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            long j11 = this.$timeMillis;
            this.label = 1;
            if (DelayKt.m151018b(j11, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
