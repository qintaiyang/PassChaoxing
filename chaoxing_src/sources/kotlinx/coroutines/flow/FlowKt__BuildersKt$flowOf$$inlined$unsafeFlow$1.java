package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,113:1\n123#2,4:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ Object[] f136912a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", m135786f = "Builders.kt", m135787i = {0, 0}, m135788l = {115}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$flowOf_u24lambda_u248"}, m135791s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1 */
    public static final class C368731 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368731(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1(Object[] objArr) {
        this.f136912a = objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005e -> B:19:0x0061). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368731 c368731;
        int i11;
        InterfaceC36952f interfaceC36952f2;
        int length;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1<T> flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1;
        if (interfaceC35446e instanceof C368731) {
            c368731 = (C368731) interfaceC35446e;
            int i12 = c368731.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c368731.label = i12 - Integer.MIN_VALUE;
            } else {
                c368731 = new C368731(interfaceC35446e);
            }
        }
        Object obj = c368731.result;
        Object objM143544l = C35460b.m143544l();
        int i13 = c368731.label;
        if (i13 == 0) {
            C35328a1.m140697n(obj);
            i11 = 0;
            interfaceC36952f2 = interfaceC36952f;
            length = this.f136912a.length;
            flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 = this;
            if (i11 < length) {
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = c368731.I$1;
            i11 = c368731.I$0;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) c368731.L$1;
            flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 = (FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1) c368731.L$0;
            C35328a1.m140697n(obj);
            InterfaceC36952f interfaceC36952f4 = interfaceC36952f3;
            i11++;
            interfaceC36952f2 = interfaceC36952f4;
            if (i11 < length) {
                Object obj2 = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.f136912a[i11];
                c368731.L$0 = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1;
                c368731.L$1 = interfaceC36952f2;
                c368731.I$0 = i11;
                c368731.I$1 = length;
                c368731.label = 1;
                Object objEmit = interfaceC36952f2.emit(obj2, c368731);
                interfaceC36952f4 = interfaceC36952f2;
                if (objEmit == objM143544l) {
                    return objM143544l;
                }
                i11++;
                interfaceC36952f2 = interfaceC36952f4;
                if (i11 < length) {
                    return C35487h2.f133515a;
                }
            }
        }
    }
}
