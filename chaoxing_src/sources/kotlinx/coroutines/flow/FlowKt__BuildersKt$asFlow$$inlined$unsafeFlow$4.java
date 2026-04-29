package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import java.util.Iterator;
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
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,113:1\n99#2:114\n100#2,2:116\n102#2:119\n32#3:115\n33#3:118\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n99#1:115\n99#1:118\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ Iterator f136906a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4", m135786f = "Builders.kt", m135787i = {0}, m135788l = {116}, m135789m = C33666o.f128687U, m135790n = {"$this$asFlow_u24lambda_u245"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1 */
    public static final class C368671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368671(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4(Iterator it) {
        this.f136906a = it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368671 c368671;
        InterfaceC36952f interfaceC36952f2;
        Iterator it;
        if (interfaceC35446e instanceof C368671) {
            c368671 = (C368671) interfaceC35446e;
            int i11 = c368671.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368671.label = i11 - Integer.MIN_VALUE;
            } else {
                c368671 = new C368671(interfaceC35446e);
            }
        }
        Object obj = c368671.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368671.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f;
            it = this.f136906a;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c368671.L$1;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) c368671.L$0;
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            c368671.L$0 = interfaceC36952f2;
            c368671.L$1 = it;
            c368671.label = 1;
            if (interfaceC36952f2.emit(next, c368671) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
