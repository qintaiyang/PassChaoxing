package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39219u;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1\n*L\n1#1,332:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5", m135786f = "Zip.kt", m135787i = {}, m135788l = {273}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36933xd7c321ea<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e[] $flows;
    final /* synthetic */ InterfaceC39219u $transform$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,332:1\n221#2,8:333\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1", m135786f = "Zip.kt", m135787i = {}, m135788l = {333}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, Object[], InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC39219u $transform$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC35446e interfaceC35446e, InterfaceC39219u interfaceC39219u) {
            super(3, interfaceC35446e);
            this.$transform$inlined = interfaceC39219u;
        }

        @Override // q50.InterfaceC39215q
        @Nullable
        public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull Object[] objArr, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(interfaceC35446e, this.$transform$inlined);
            anonymousClass1.L$0 = interfaceC36952f;
            anonymousClass1.L$1 = objArr;
            return anonymousClass1.invokeSuspend(C35487h2.f133515a);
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
                InterfaceC39219u interfaceC39219u = this.$transform$inlined;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                this.label = 1;
                C35639c0.m144234e(6);
                Object objInvoke = interfaceC39219u.invoke(interfaceC36952f, obj2, obj3, obj4, obj5, obj6, this);
                C35639c0.m144234e(7);
                if (objInvoke == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36933xd7c321ea(InterfaceC36951e[] interfaceC36951eArr, InterfaceC35446e interfaceC35446e, InterfaceC39219u interfaceC39219u) {
        super(2, interfaceC35446e);
        this.$flows = interfaceC36951eArr;
        this.$transform$inlined = interfaceC39219u;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        C36933xd7c321ea c36933xd7c321ea = new C36933xd7c321ea(this.$flows, interfaceC35446e, this.$transform$inlined);
        c36933xd7c321ea.L$0 = obj;
        return c36933xd7c321ea;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((C36933xd7c321ea) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
            InterfaceC36951e[] interfaceC36951eArr = this.$flows;
            InterfaceC39199a interfaceC39199aM151987r = FlowKt__ZipKt.m151987r();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$transform$inlined);
            this.label = 1;
            if (CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, interfaceC39199aM151987r, anonymousClass1, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
