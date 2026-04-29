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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", m135786f = "SharingStarted.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StartedWhileSubscribed$command$2 extends SuspendLambda implements InterfaceC39214p<SharingCommand, InterfaceC35446e<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public StartedWhileSubscribed$command$2(InterfaceC35446e<? super StartedWhileSubscribed$command$2> interfaceC35446e) {
        super(2, interfaceC35446e);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        StartedWhileSubscribed$command$2 startedWhileSubscribed$command$2 = new StartedWhileSubscribed$command$2(interfaceC35446e);
        startedWhileSubscribed$command$2.L$0 = obj;
        return startedWhileSubscribed$command$2;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull SharingCommand sharingCommand, @Nullable InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return ((StartedWhileSubscribed$command$2) create(sharingCommand, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        boolean z11;
        C35460b.m143544l();
        if (this.label == 0) {
            C35328a1.m140697n(obj);
            if (((SharingCommand) this.L$0) != SharingCommand.START) {
                z11 = true;
            } else {
                z11 = false;
            }
            return C33543a.m135777a(z11);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
