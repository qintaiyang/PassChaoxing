package kotlinx.coroutines.rx2;

import com.chaoxing.fanya.aphone.C6929b;
import h50.InterfaceC33554l;
import io.reactivex.disposables.InterfaceC34340b;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class RxSchedulerKt$scheduleTask$toSchedule$1 extends FunctionReferenceImpl implements InterfaceC39210l<InterfaceC35446e<? super C35487h2>, Object>, InterfaceC33554l {
    final /* synthetic */ InterfaceC35450i $ctx;
    final /* synthetic */ Runnable $decoratedBlock;
    final /* synthetic */ InterfaceC34340b $disposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RxSchedulerKt$scheduleTask$toSchedule$1(InterfaceC34340b interfaceC34340b, InterfaceC35450i interfaceC35450i, Runnable runnable) {
        super(1, C35645f0.a.class, C6929b.f21816b, "scheduleTask$task(Lio/reactivex/disposables/Disposable;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.$disposable = interfaceC34340b;
        this.$ctx = interfaceC35450i;
        this.$decoratedBlock = runnable;
    }

    @Override // q50.InterfaceC39210l
    @Nullable
    public final Object invoke(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return RxSchedulerKt.m152898i(this.$disposable, this.$ctx, this.$decoratedBlock, interfaceC35446e);
    }
}
