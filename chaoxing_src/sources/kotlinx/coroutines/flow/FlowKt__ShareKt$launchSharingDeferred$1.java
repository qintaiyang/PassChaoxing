package kotlinx.coroutines.flow;

import com.alibaba.fastjson2.C3841a;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.C36859f2;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37233x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", m135786f = "Share.kt", m135787i = {}, m135788l = {C3841a.f7738g}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC37233x<InterfaceC36991u<T>> $result;
    final /* synthetic */ InterfaceC36951e<T> $upstream;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt$launchSharingDeferred$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,426:1\n1#2:427\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1$a */
    public static final class C36907a<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC36980j<T>> f136995a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC37110o0 f136996b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC37233x<InterfaceC36991u<T>> f136997c;

        public C36907a(Ref.ObjectRef<InterfaceC36980j<T>> objectRef, InterfaceC37110o0 interfaceC37110o0, InterfaceC37233x<InterfaceC36991u<T>> interfaceC37233x) {
            this.f136995a = objectRef;
            this.f136996b = interfaceC37110o0;
            this.f136997c = interfaceC37233x;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, kotlinx.coroutines.flow.j, kotlinx.coroutines.flow.u] */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            C35487h2 c35487h2;
            InterfaceC36980j<T> interfaceC36980j = this.f136995a.element;
            if (interfaceC36980j != null) {
                interfaceC36980j.setValue(t11);
                c35487h2 = C35487h2.f133515a;
            } else {
                c35487h2 = null;
            }
            if (c35487h2 == null) {
                InterfaceC37110o0 interfaceC37110o0 = this.f136996b;
                Ref.ObjectRef<InterfaceC36980j<T>> objectRef = this.f136995a;
                InterfaceC37233x<InterfaceC36991u<T>> interfaceC37233x = this.f136997c;
                ?? r42 = (T) C36992v.m152299a(t11);
                interfaceC37233x.mo153178q(new C36982l(r42, C36859f2.m151758B(interfaceC37110o0.getCoroutineContext())));
                objectRef.element = r42;
            }
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ShareKt$launchSharingDeferred$1(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC37233x<InterfaceC36991u<T>> interfaceC37233x, InterfaceC35446e<? super FlowKt__ShareKt$launchSharingDeferred$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$upstream = interfaceC36951e;
        this.$result = interfaceC37233x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__ShareKt$launchSharingDeferred$1 flowKt__ShareKt$launchSharingDeferred$1 = new FlowKt__ShareKt$launchSharingDeferred$1(this.$upstream, this.$result, interfaceC35446e);
        flowKt__ShareKt$launchSharingDeferred$1.L$0 = obj;
        return flowKt__ShareKt$launchSharingDeferred$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC36951e<T> interfaceC36951e = this.$upstream;
                C36907a c36907a = new C36907a(objectRef, interfaceC37110o0, this.$result);
                this.label = 1;
                if (interfaceC36951e.collect(c36907a, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        } catch (Throwable th2) {
            this.$result.mo153177a(th2);
            throw th2;
        }
    }
}
