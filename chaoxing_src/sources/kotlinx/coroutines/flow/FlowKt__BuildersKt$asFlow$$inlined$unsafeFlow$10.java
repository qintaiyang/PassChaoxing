package kotlinx.coroutines.flow;

import h50.C33543a;
import h50.InterfaceC33546d;
import hk.C33666o;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.AbstractC35370d1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41571o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n194#2:114\n195#2,2:116\n197#2:119\n1855#3:115\n1856#3:118\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n194#1:115\n194#1:118\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 implements InterfaceC36951e<Long> {

    /* renamed from: a */
    public final /* synthetic */ C41571o f136903a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10", m135786f = "Builders.kt", m135787i = {0}, m135788l = {116}, m135789m = C33666o.f128687U, m135790n = {"$this$asFlow_u24lambda_u2419"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10$1 */
    public static final class C368641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368641(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10(C41571o c41571o) {
        this.f136903a = c41571o;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super Long> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368641 c368641;
        InterfaceC36952f interfaceC36952f2;
        Iterator<Long> it;
        if (interfaceC35446e instanceof C368641) {
            c368641 = (C368641) interfaceC35446e;
            int i11 = c368641.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368641.label = i11 - Integer.MIN_VALUE;
            } else {
                c368641 = new C368641(interfaceC35446e);
            }
        }
        Object obj = c368641.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368641.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f;
            it = this.f136903a.iterator();
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c368641.L$1;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) c368641.L$0;
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f3;
        }
        while (it.hasNext()) {
            Long lM135783g = C33543a.m135783g(((AbstractC35370d1) it).nextLong());
            c368641.L$0 = interfaceC36952f2;
            c368641.L$1 = it;
            c368641.label = 1;
            if (interfaceC36952f2.emit(lM135783g, c368641) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
