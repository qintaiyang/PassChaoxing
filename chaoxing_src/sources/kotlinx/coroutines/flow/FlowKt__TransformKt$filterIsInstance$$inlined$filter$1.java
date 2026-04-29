package kotlinx.coroutines.flow;

import androidx.activity.C0264s;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__TransformKt$filterIsInstance$$inlined$filter$1 implements InterfaceC36951e<Object> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f137002a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2:223\n36#2:224\n23#2:225\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2 */
    public static final class C369112<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36952f f137003a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", m135786f = "Transform.kt", m135787i = {}, m135788l = {223}, m135789m = "emit", m135790n = {}, m135791s = {})
        /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2$1, reason: invalid class name */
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
                return C369112.this.emit(null, this);
            }
        }

        @Nullable
        /* renamed from: a */
        public final Object m151963a(Object obj, @NotNull InterfaceC35446e interfaceC35446e) {
            C35639c0.m144234e(4);
            new AnonymousClass1(interfaceC35446e);
            C35639c0.m144234e(5);
            InterfaceC36952f interfaceC36952f = this.f137003a;
            C35645f0.m144285y(3, "R");
            if (C0264s.m968a(obj)) {
                C35639c0.m144234e(0);
                interfaceC36952f.emit(obj, interfaceC35446e);
                C35639c0.m144234e(1);
            }
            return C35487h2.f133515a;
        }

        public C369112(InterfaceC36952f interfaceC36952f) {
            this.f137003a = interfaceC36952f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
            AnonymousClass1 anonymousClass1;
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
                InterfaceC36952f interfaceC36952f = this.f137003a;
                C35645f0.m144285y(3, "R");
                if (C0264s.m968a(obj)) {
                    anonymousClass1.label = 1;
                    if (interfaceC36952f.emit(obj, anonymousClass1) == objM143544l) {
                        return objM143544l;
                    }
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj2);
            }
            return C35487h2.f133515a;
        }
    }

    @Nullable
    /* renamed from: d */
    public Object m151962d(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
        C35639c0.m144234e(4);
        new ContinuationImpl(interfaceC35446e) { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__TransformKt$filterIsInstance$$inlined$filter$1.this.collect(null, this);
            }
        };
        C35639c0.m144234e(5);
        InterfaceC36951e interfaceC36951e = this.f137002a;
        C35645f0.m144283w();
        C369112 c369112 = new C369112(interfaceC36952f);
        C35639c0.m144234e(0);
        interfaceC36951e.collect(c369112, interfaceC35446e);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    public FlowKt__TransformKt$filterIsInstance$$inlined$filter$1(InterfaceC36951e interfaceC36951e) {
        this.f137002a = interfaceC36951e;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super Object> interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
        InterfaceC36951e interfaceC36951e = this.f137002a;
        C35645f0.m144283w();
        Object objCollect = interfaceC36951e.collect(new C369112(interfaceC36952f), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }
}
