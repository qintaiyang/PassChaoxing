package kotlinx.coroutines.flow;

import h50.C33543a;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.C36816j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,415:1\n514#2,6:416\n548#2,5:422\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1$1$1\n*L\n403#1:416,6\n405#1:422,5\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", m135786f = "Delay.kt", m135787i = {0}, m135788l = {404}, m135789m = "invokeSuspend", m135790n = {"$this$onSuccess_u2dWpGqRn0$iv"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__DelayKt$timeoutInternal$1$1$1<T> extends SuspendLambda implements InterfaceC39214p<C36816j<? extends T>, InterfaceC35446e<? super Boolean>, Object> {
    final /* synthetic */ InterfaceC36952f<T> $downStream;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__DelayKt$timeoutInternal$1$1$1(InterfaceC36952f<? super T> interfaceC36952f, InterfaceC35446e<? super FlowKt__DelayKt$timeoutInternal$1$1$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$downStream = interfaceC36952f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__DelayKt$timeoutInternal$1$1$1 flowKt__DelayKt$timeoutInternal$1$1$1 = new FlowKt__DelayKt$timeoutInternal$1$1$1(this.$downStream, interfaceC35446e);
        flowKt__DelayKt$timeoutInternal$1$1$1.L$0 = obj;
        return flowKt__DelayKt$timeoutInternal$1$1$1;
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(Object obj, InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return m170523invokeWpGqRn0(((C36816j) obj).m151516o(), interfaceC35446e);
    }

    @Nullable
    /* renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m170523invokeWpGqRn0(@NotNull Object obj, @Nullable InterfaceC35446e<? super Boolean> interfaceC35446e) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$1) create(C36816j.m151503b(obj), interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM151516o;
        Object obj2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                obj2 = this.L$0;
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            objM151516o = ((C36816j) this.L$0).m151516o();
            InterfaceC36952f<T> interfaceC36952f = this.$downStream;
            if (!(objM151516o instanceof C36816j.c)) {
                this.L$0 = objM151516o;
                this.label = 1;
                if (interfaceC36952f.emit(objM151516o, this) == objM143544l) {
                    return objM143544l;
                }
                obj2 = objM151516o;
            }
            if (!(objM151516o instanceof C36816j.a)) {
                C36816j.m151507f(objM151516o);
                return C33543a.m135777a(false);
            }
            return C33543a.m135777a(true);
        }
        objM151516o = obj2;
        if (!(objM151516o instanceof C36816j.a)) {
        }
    }
}
