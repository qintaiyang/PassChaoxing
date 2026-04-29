package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33546d;
import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m135786f = "Merge.kt", m135787i = {}, m135788l = {27}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ChannelFlowTransformLatest$flowCollect$3 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36952f<R> $collector;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1 */
    public static final class C369581<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC36798c2> f137095a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC37110o0 f137096b;

        /* renamed from: c */
        public final /* synthetic */ ChannelFlowTransformLatest<T, R> f137097c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC36952f<R> f137098d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m135786f = "Merge.kt", m135787i = {}, m135788l = {34}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
        /* renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
            final /* synthetic */ InterfaceC36952f<R> $collector;
            final /* synthetic */ T $value;
            int label;
            final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, InterfaceC36952f<? super R> interfaceC36952f, T t11, InterfaceC35446e<? super AnonymousClass2> interfaceC35446e) {
                super(2, interfaceC35446e);
                this.this$0 = channelFlowTransformLatest;
                this.$collector = interfaceC36952f;
                this.$value = t11;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
                return new AnonymousClass2(this.this$0, this.$collector, this.$value, interfaceC35446e);
            }

            @Override // q50.InterfaceC39214p
            @Nullable
            public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                return ((AnonymousClass2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                    InterfaceC39215q interfaceC39215q = this.this$0.f137094e;
                    Object obj2 = this.$collector;
                    T t11 = this.$value;
                    this.label = 1;
                    if (interfaceC39215q.invoke(obj2, t11, this) == objM143544l) {
                        return objM143544l;
                    }
                }
                return C35487h2.f133515a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C369581(Ref.ObjectRef<InterfaceC36798c2> objectRef, InterfaceC37110o0 interfaceC37110o0, ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, InterfaceC36952f<? super R> interfaceC36952f) {
            this.f137095a = objectRef;
            this.f137096b = interfaceC37110o0;
            this.f137097c = channelFlowTransformLatest;
            this.f137098d = interfaceC36952f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
            C369581<T> c369581;
            if (interfaceC35446e instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) interfaceC35446e;
                int i11 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                InterfaceC36798c2 interfaceC36798c2 = this.f137095a.element;
                if (interfaceC36798c2 != null) {
                    interfaceC36798c2.cancel((CancellationException) new ChildCancelledException());
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = t11;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = interfaceC36798c2;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                    if (interfaceC36798c2.join(channelFlowTransformLatest$flowCollect$3$1$emit$1) == objM143544l) {
                        return objM143544l;
                    }
                }
                c369581 = this;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t11 = (T) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
                c369581 = (C369581) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
                C35328a1.m140697n(obj);
            }
            c369581.f137095a.element = (T) C37084j.m152652f(c369581.f137096b, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(c369581.f137097c, c369581.f137098d, t11, null), 1, null);
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest$flowCollect$3(ChannelFlowTransformLatest<T, R> channelFlowTransformLatest, InterfaceC36952f<? super R> interfaceC36952f, InterfaceC35446e<? super ChannelFlowTransformLatest$flowCollect$3> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = channelFlowTransformLatest;
        this.$collector = interfaceC36952f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ChannelFlowTransformLatest$flowCollect$3 channelFlowTransformLatest$flowCollect$3 = new ChannelFlowTransformLatest$flowCollect$3(this.this$0, this.$collector, interfaceC35446e);
        channelFlowTransformLatest$flowCollect$3.L$0 = obj;
        return channelFlowTransformLatest$flowCollect$3;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ChannelFlowTransformLatest$flowCollect$3) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ChannelFlowTransformLatest<T, R> channelFlowTransformLatest = this.this$0;
            InterfaceC36951e<S> interfaceC36951e = channelFlowTransformLatest.f137093d;
            C369581 c369581 = new C369581(objectRef, interfaceC37110o0, channelFlowTransformLatest, this.$collector);
            this.label = 1;
            if (interfaceC36951e.collect(c369581, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
