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
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n90#2:114\n91#2,2:116\n93#2:119\n1855#3:115\n1856#3:118\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n90#1:115\n90#1:118\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ Iterable f136905a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", m135786f = "Builders.kt", m135787i = {0}, m135788l = {116}, m135789m = C33666o.f128687U, m135790n = {"$this$asFlow_u24lambda_u243"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 */
    public static final class C368661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368661(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(Iterable iterable) {
        this.f136905a = iterable;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368661 c368661;
        InterfaceC36952f interfaceC36952f2;
        Iterator<T> it;
        if (interfaceC35446e instanceof C368661) {
            c368661 = (C368661) interfaceC35446e;
            int i11 = c368661.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368661.label = i11 - Integer.MIN_VALUE;
            } else {
                c368661 = new C368661(interfaceC35446e);
            }
        }
        Object obj = c368661.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368661.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f;
            it = this.f136905a.iterator();
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c368661.L$1;
            InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) c368661.L$0;
            C35328a1.m140697n(obj);
            interfaceC36952f2 = interfaceC36952f3;
        }
        while (it.hasNext()) {
            T next = it.next();
            c368661.L$0 = interfaceC36952f2;
            c368661.L$1 = it;
            c368661.label = 1;
            if (interfaceC36952f2.emit(next, c368661) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
