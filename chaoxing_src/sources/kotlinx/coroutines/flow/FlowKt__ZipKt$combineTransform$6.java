package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.C32365n;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6\n*L\n1#1,332:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6", m135786f = "Zip.kt", m135787i = {}, m135788l = {C32365n.f125067n}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ZipKt$combineTransform$6<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T>[] $flows;
    final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6$1\n*L\n1#1,332:1\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$1 */
    public static final class C369361<T> extends Lambda implements InterfaceC39199a<T[]> {
        final /* synthetic */ InterfaceC36951e<T>[] $flows;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369361(InterfaceC36951e<? extends T>[] interfaceC36951eArr) {
            super(0);
            this.$flows = interfaceC36951eArr;
        }

        @Override // q50.InterfaceC39199a
        @Nullable
        public final T[] invoke() {
            int length = this.$flows.length;
            C35645f0.m144285y(0, "T?");
            return (T[]) new Object[length];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6$2\n*L\n1#1,332:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2", m135786f = "Zip.kt", m135787i = {}, m135788l = {C32365n.f125067n}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2 */
    public static final class C369372<T> extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369372(InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super C369372> interfaceC35446e) {
            super(3, interfaceC35446e);
            this.$transform = interfaceC39215q;
        }

        @Override // q50.InterfaceC39215q
        @Nullable
        public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull T[] tArr, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            C35645f0.m144283w();
            C369372 c369372 = new C369372(this.$transform, interfaceC35446e);
            c369372.L$0 = interfaceC36952f;
            c369372.L$1 = tArr;
            return c369372.invokeSuspend(C35487h2.f133515a);
        }

        @Nullable
        public final Object invokeSuspend$$forInline(@NotNull Object obj) {
            this.$transform.invoke((InterfaceC36952f) this.L$0, (Object[]) this.L$1, this);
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
                Object[] objArr = (Object[]) this.L$1;
                InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q = this.$transform;
                this.L$0 = null;
                this.label = 1;
                if (interfaceC39215q.invoke(interfaceC36952f, objArr, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combineTransform$6(InterfaceC36951e<? extends T>[] interfaceC36951eArr, InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super FlowKt__ZipKt$combineTransform$6> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$flows = interfaceC36951eArr;
        this.$transform = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__ZipKt$combineTransform$6 flowKt__ZipKt$combineTransform$6 = new FlowKt__ZipKt$combineTransform$6(this.$flows, this.$transform, interfaceC35446e);
        flowKt__ZipKt$combineTransform$6.L$0 = obj;
        return flowKt__ZipKt$combineTransform$6;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__ZipKt$combineTransform$6) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        InterfaceC36952f interfaceC36952f = (InterfaceC36952f) this.L$0;
        InterfaceC36951e<T>[] interfaceC36951eArr = this.$flows;
        C35645f0.m144283w();
        C369361 c369361 = new C369361(this.$flows);
        C35645f0.m144283w();
        C369372 c369372 = new C369372(this.$transform, null);
        C35639c0.m144234e(0);
        CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, c369361, c369372, this);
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
            InterfaceC36951e<T>[] interfaceC36951eArr = this.$flows;
            C35645f0.m144283w();
            C369361 c369361 = new C369361(this.$flows);
            C35645f0.m144283w();
            C369372 c369372 = new C369372(this.$transform, null);
            this.label = 1;
            if (CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, c369361, c369372, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
