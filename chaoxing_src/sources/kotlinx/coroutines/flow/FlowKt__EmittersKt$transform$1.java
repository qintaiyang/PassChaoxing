package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1\n*L\n1#1,222:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1", m135786f = "Emitters.kt", m135787i = {}, m135788l = {40}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$transform$1<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T> $this_transform;
    final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1\n*L\n1#1,222:1\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1 */
    public static final class C368851<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> f136937a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC36952f<R> f136938b;

        @Nullable
        /* renamed from: a */
        public final Object m151855a(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            C35639c0.m144234e(4);
            new FlowKt__EmittersKt$transform$1$1$emit$1(this, interfaceC35446e);
            C35639c0.m144234e(5);
            this.f136937a.invoke(this.f136938b, t11, interfaceC35446e);
            return C35487h2.f133515a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C368851(InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC36952f<? super R> interfaceC36952f) {
            this.f136937a = interfaceC39215q;
            this.f136938b = interfaceC36952f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            FlowKt__EmittersKt$transform$1$1$emit$1 flowKt__EmittersKt$transform$1$1$emit$1;
            if (interfaceC35446e instanceof FlowKt__EmittersKt$transform$1$1$emit$1) {
                flowKt__EmittersKt$transform$1$1$emit$1 = (FlowKt__EmittersKt$transform$1$1$emit$1) interfaceC35446e;
                int i11 = flowKt__EmittersKt$transform$1$1$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    flowKt__EmittersKt$transform$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    flowKt__EmittersKt$transform$1$1$emit$1 = new FlowKt__EmittersKt$transform$1$1$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = flowKt__EmittersKt$transform$1$1$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = flowKt__EmittersKt$transform$1$1$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q = this.f136937a;
                InterfaceC36952f<R> interfaceC36952f = this.f136938b;
                flowKt__EmittersKt$transform$1$1$emit$1.label = 1;
                if (interfaceC39215q.invoke(interfaceC36952f, t11, flowKt__EmittersKt$transform$1$1$emit$1) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
            }
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__EmittersKt$transform$1(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super FlowKt__EmittersKt$transform$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_transform = interfaceC36951e;
        this.$transform = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__EmittersKt$transform$1 flowKt__EmittersKt$transform$1 = new FlowKt__EmittersKt$transform$1(this.$this_transform, this.$transform, interfaceC35446e);
        flowKt__EmittersKt$transform$1.L$0 = obj;
        return flowKt__EmittersKt$transform$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__EmittersKt$transform$1) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        InterfaceC36952f interfaceC36952f = (InterfaceC36952f) this.L$0;
        InterfaceC36951e<T> interfaceC36951e = this.$this_transform;
        C368851 c368851 = new C368851(this.$transform, interfaceC36952f);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(c368851, this);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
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
            InterfaceC36951e<T> interfaceC36951e = this.$this_transform;
            C368851 c368851 = new C368851(this.$transform, interfaceC36952f);
            this.label = 1;
            if (interfaceC36951e.collect(c368851, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
