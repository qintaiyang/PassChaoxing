package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SubscribedSharedFlow<T> implements InterfaceC36984n<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36984n<T> f137076a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39214p<InterfaceC36952f<? super T>, InterfaceC35446e<? super C35487h2>, Object> f137077b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.SubscribedSharedFlow", m135786f = "Share.kt", m135787i = {}, m135788l = {409}, m135789m = C33666o.f128687U, m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.SubscribedSharedFlow$collect$1 */
    public static final class C369461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ SubscribedSharedFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C369461(SubscribedSharedFlow<T> subscribedSharedFlow, InterfaceC35446e<? super C369461> interfaceC35446e) {
            super(interfaceC35446e);
            this.this$0 = subscribedSharedFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36984n
    @NotNull
    /* renamed from: a */
    public List<T> mo152049a() {
        return this.f137076a.mo152049a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36984n, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        C369461 c369461;
        if (interfaceC35446e instanceof C369461) {
            c369461 = (C369461) interfaceC35446e;
            int i11 = c369461.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c369461.label = i11 - Integer.MIN_VALUE;
            } else {
                c369461 = new C369461(this, interfaceC35446e);
            }
        }
        Object obj = c369461.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c369461.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36984n<T> interfaceC36984n = this.f137076a;
            SubscribedFlowCollector subscribedFlowCollector = new SubscribedFlowCollector(interfaceC36952f, this.f137077b);
            c369461.label = 1;
            if (interfaceC36984n.collect(subscribedFlowCollector, c369461) == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscribedSharedFlow(@NotNull InterfaceC36984n<? extends T> interfaceC36984n, @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        this.f137076a = interfaceC36984n;
        this.f137077b = interfaceC39214p;
    }
}
