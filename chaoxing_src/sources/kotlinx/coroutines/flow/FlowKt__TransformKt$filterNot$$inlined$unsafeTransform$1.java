package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f137008a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39214p f137009b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n29#2,2:223\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2 */
    public static final class C369142<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36952f f137010a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39214p f137011b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2", m135786f = "Transform.kt", m135787i = {0, 0}, m135788l = {223, 223}, m135789m = "emit", m135790n = {"value", "$this$filterNot_u24lambda_u241"}, m135791s = {"L$0", "L$1"})
        /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(InterfaceC35446e interfaceC35446e) {
                super(interfaceC35446e);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C369142.this.emit(null, this);
            }
        }

        @Nullable
        /* renamed from: a */
        public final Object m151965a(Object obj, @NotNull InterfaceC35446e interfaceC35446e) {
            C35639c0.m144234e(4);
            new AnonymousClass1(interfaceC35446e);
            C35639c0.m144234e(5);
            InterfaceC36952f interfaceC36952f = this.f137010a;
            if (!((Boolean) this.f137011b.invoke(obj, interfaceC35446e)).booleanValue()) {
                C35639c0.m144234e(0);
                interfaceC36952f.emit(obj, interfaceC35446e);
                C35639c0.m144234e(1);
            }
            return C35487h2.f133515a;
        }

        public C369142(InterfaceC36952f interfaceC36952f, InterfaceC39214p interfaceC39214p) {
            this.f137010a = interfaceC36952f;
            this.f137011b = interfaceC39214p;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (r7.emit(r2, r0) == r1) goto L24;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            AnonymousClass1 anonymousClass1;
            Object obj;
            InterfaceC36952f interfaceC36952f;
            if (interfaceC35446e instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) interfaceC35446e;
                int i11 = anonymousClass1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label = i11 - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(interfaceC35446e);
                }
            }
            Object obj2 = anonymousClass1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = anonymousClass1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj2);
                InterfaceC36952f interfaceC36952f2 = this.f137010a;
                InterfaceC39214p interfaceC39214p = this.f137011b;
                anonymousClass1.L$0 = t11;
                anonymousClass1.L$1 = interfaceC36952f2;
                anonymousClass1.label = 1;
                Object objInvoke = interfaceC39214p.invoke(t11, anonymousClass1);
                if (objInvoke != objM143544l) {
                    obj = t11;
                    interfaceC36952f = interfaceC36952f2;
                    obj2 = objInvoke;
                }
                return objM143544l;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj2);
                return C35487h2.f133515a;
            }
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) anonymousClass1.L$1;
            obj = anonymousClass1.L$0;
            C35328a1.m140697n(obj2);
            interfaceC36952f = interfaceC36952f3;
            if (!((Boolean) obj2).booleanValue()) {
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
            }
            return C35487h2.f133515a;
        }
    }

    @Nullable
    /* renamed from: d */
    public Object m151964d(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
        C35639c0.m144234e(4);
        new ContinuationImpl(interfaceC35446e) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1.this.collect(null, this);
            }
        };
        C35639c0.m144234e(5);
        InterfaceC36951e interfaceC36951e = this.f137008a;
        C369142 c369142 = new C369142(interfaceC36952f, this.f137009b);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(c369142, interfaceC35446e);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    public FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1(InterfaceC36951e interfaceC36951e, InterfaceC39214p interfaceC39214p) {
        this.f137008a = interfaceC36951e;
        this.f137009b = interfaceC39214p;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
        Object objCollect = this.f137008a.collect(new C369142(interfaceC36952f, this.f137009b), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }
}
