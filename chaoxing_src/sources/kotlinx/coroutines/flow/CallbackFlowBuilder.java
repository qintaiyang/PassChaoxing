package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CallbackFlowBuilder<T> extends C36949c<T> {

    /* renamed from: e */
    @NotNull
    public final InterfaceC39214p<InterfaceC36823q<? super T>, InterfaceC35446e<? super C35487h2>, Object> f136894e;

    public /* synthetic */ CallbackFlowBuilder(InterfaceC39214p interfaceC39214p, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC39214p, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.C36949c, kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        CallbackFlowBuilder$collectTo$1 callbackFlowBuilder$collectTo$1;
        if (interfaceC35446e instanceof CallbackFlowBuilder$collectTo$1) {
            callbackFlowBuilder$collectTo$1 = (CallbackFlowBuilder$collectTo$1) interfaceC35446e;
            int i11 = callbackFlowBuilder$collectTo$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                callbackFlowBuilder$collectTo$1.label = i11 - Integer.MIN_VALUE;
            } else {
                callbackFlowBuilder$collectTo$1 = new CallbackFlowBuilder$collectTo$1(this, interfaceC35446e);
            }
        }
        Object obj = callbackFlowBuilder$collectTo$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = callbackFlowBuilder$collectTo$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            callbackFlowBuilder$collectTo$1.L$0 = interfaceC36823q;
            callbackFlowBuilder$collectTo$1.label = 1;
            if (super.mo151789h(interfaceC36823q, callbackFlowBuilder$collectTo$1) == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36823q = (InterfaceC36823q) callbackFlowBuilder$collectTo$1.L$0;
            C35328a1.m140697n(obj);
        }
        if (interfaceC36823q.mo151190r()) {
            return C35487h2.f133515a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // kotlinx.coroutines.flow.C36949c, kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new CallbackFlowBuilder(this.f136894e, interfaceC35450i, i11, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallbackFlowBuilder(@NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC39214p, interfaceC35450i, i11, bufferOverflow);
        this.f136894e = interfaceC39214p;
    }
}
