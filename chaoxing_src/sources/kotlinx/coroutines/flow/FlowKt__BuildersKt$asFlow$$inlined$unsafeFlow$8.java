package kotlinx.coroutines.flow;

import h50.C33543a;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,113:1\n176#2:114\n177#2,2:116\n179#2:119\n13607#3:115\n13608#3:118\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n176#1:115\n176#1:118\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 implements InterfaceC36951e<Long> {

    /* renamed from: a */
    public final /* synthetic */ long[] f136910a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8", m135786f = "Builders.kt", m135787i = {0, 0}, m135788l = {116}, m135789m = C33666o.f128687U, m135790n = {"$this$asFlow_u24lambda_u2415", "$this$forEach$iv"}, m135791s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1 */
    public static final class C368711 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368711(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8(long[] jArr) {
        this.f136910a = jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super Long> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368711 c368711;
        long[] jArr;
        InterfaceC36952f interfaceC36952f2;
        int i11;
        int i12;
        if (interfaceC35446e instanceof C368711) {
            c368711 = (C368711) interfaceC35446e;
            int i13 = c368711.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c368711.label = i13 - Integer.MIN_VALUE;
            } else {
                c368711 = new C368711(interfaceC35446e);
            }
        }
        Object obj = c368711.result;
        Object objM143544l = C35460b.m143544l();
        int i14 = c368711.label;
        if (i14 == 0) {
            C35328a1.m140697n(obj);
            long[] jArr2 = this.f136910a;
            int length = jArr2.length;
            jArr = jArr2;
            interfaceC36952f2 = interfaceC36952f;
            i11 = length;
            i12 = 0;
            if (i12 < i11) {
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c368711.I$1;
            i12 = c368711.I$0;
            jArr = (long[]) c368711.L$1;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) c368711.L$0;
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f3;
            i12++;
            if (i12 < i11) {
                Long lM135783g = C33543a.m135783g(jArr[i12]);
                c368711.L$0 = interfaceC36952f2;
                c368711.L$1 = jArr;
                c368711.I$0 = i12;
                c368711.I$1 = i11;
                c368711.label = 1;
                if (interfaceC36952f2.emit(lM135783g, c368711) == objM143544l) {
                    return objM143544l;
                }
                i12++;
                if (i12 < i11) {
                    return C35487h2.f133515a;
                }
            }
        }
    }
}
