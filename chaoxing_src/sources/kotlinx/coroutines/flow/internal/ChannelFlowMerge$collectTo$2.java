package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.sync.InterfaceC37215b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelFlowMerge$collectTo$2<T> implements InterfaceC36952f {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36798c2 f137089a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC37215b f137090b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC36823q<T> f137091c;

    /* renamed from: d */
    public final /* synthetic */ C36977m<T> f137092d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", m135786f = "Merge.kt", m135787i = {}, m135788l = {69}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1 */
    public static final class C369571 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ C36977m<T> $collector;
        final /* synthetic */ InterfaceC36951e<T> $inner;
        final /* synthetic */ InterfaceC37215b $semaphore;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369571(InterfaceC36951e<? extends T> interfaceC36951e, C36977m<T> c36977m, InterfaceC37215b interfaceC37215b, InterfaceC35446e<? super C369571> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$inner = interfaceC36951e;
            this.$collector = c36977m;
            this.$semaphore = interfaceC37215b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return new C369571(this.$inner, this.$collector, this.$semaphore, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C369571) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        C35328a1.m140697n(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    C35328a1.m140697n(obj);
                    InterfaceC36951e<T> interfaceC36951e = this.$inner;
                    C36977m<T> c36977m = this.$collector;
                    this.label = 1;
                    if (interfaceC36951e.collect(c36977m, this) == objM143544l) {
                        return objM143544l;
                    }
                }
                this.$semaphore.release();
                return C35487h2.f133515a;
            } catch (Throwable th2) {
                this.$semaphore.release();
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowMerge$collectTo$2(InterfaceC36798c2 interfaceC36798c2, InterfaceC37215b interfaceC37215b, InterfaceC36823q<? super T> interfaceC36823q, C36977m<T> c36977m) {
        this.f137089a = interfaceC36798c2;
        this.f137090b = interfaceC37215b;
        this.f137091c = interfaceC36823q;
        this.f137092d = c36977m;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        ChannelFlowMerge$collectTo$2$emit$1 channelFlowMerge$collectTo$2$emit$1;
        ChannelFlowMerge$collectTo$2<T> channelFlowMerge$collectTo$2;
        if (interfaceC35446e instanceof ChannelFlowMerge$collectTo$2$emit$1) {
            channelFlowMerge$collectTo$2$emit$1 = (ChannelFlowMerge$collectTo$2$emit$1) interfaceC35446e;
            int i11 = channelFlowMerge$collectTo$2$emit$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                channelFlowMerge$collectTo$2$emit$1.label = i11 - Integer.MIN_VALUE;
            } else {
                channelFlowMerge$collectTo$2$emit$1 = new ChannelFlowMerge$collectTo$2$emit$1(this, interfaceC35446e);
            }
        }
        Object obj = channelFlowMerge$collectTo$2$emit$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = channelFlowMerge$collectTo$2$emit$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36798c2 interfaceC36798c2 = this.f137089a;
            if (interfaceC36798c2 != null) {
                C36859f2.m151757A(interfaceC36798c2);
            }
            InterfaceC37215b interfaceC37215b = this.f137090b;
            channelFlowMerge$collectTo$2$emit$1.L$0 = this;
            channelFlowMerge$collectTo$2$emit$1.L$1 = interfaceC36951e;
            channelFlowMerge$collectTo$2$emit$1.label = 1;
            if (interfaceC37215b.mo153123c(channelFlowMerge$collectTo$2$emit$1) == objM143544l) {
                return objM143544l;
            }
            channelFlowMerge$collectTo$2 = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36951e = (InterfaceC36951e) channelFlowMerge$collectTo$2$emit$1.L$1;
            channelFlowMerge$collectTo$2 = (ChannelFlowMerge$collectTo$2) channelFlowMerge$collectTo$2$emit$1.L$0;
            C35328a1.m140697n(obj);
        }
        C37084j.m152652f(channelFlowMerge$collectTo$2.f137091c, null, null, new C369571(interfaceC36951e, channelFlowMerge$collectTo$2.f137092d, channelFlowMerge$collectTo$2.f137090b, null), 3, null);
        return C35487h2.f133515a;
    }
}
