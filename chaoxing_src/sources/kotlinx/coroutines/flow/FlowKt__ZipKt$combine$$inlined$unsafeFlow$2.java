package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,113:1\n238#2,2:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ZipKt$combine$$inlined$unsafeFlow$2<R> implements InterfaceC36951e<R> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e[] f137046a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39214p f137047b;

    @Nullable
    /* renamed from: d */
    public Object m151989d(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
        C35639c0.m144234e(4);
        new ContinuationImpl(interfaceC35446e) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$2.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return FlowKt__ZipKt$combine$$inlined$unsafeFlow$2.this.collect(null, this);
            }
        };
        C35639c0.m144234e(5);
        InterfaceC36951e[] interfaceC36951eArr = this.f137046a;
        C35645f0.m144283w();
        FlowKt__ZipKt$combine$5$1 flowKt__ZipKt$combine$5$1 = new FlowKt__ZipKt$combine$5$1(this.f137046a);
        C35645f0.m144283w();
        FlowKt__ZipKt$combine$5$2 flowKt__ZipKt$combine$5$2 = new FlowKt__ZipKt$combine$5$2(this.f137047b, null);
        C35639c0.m144234e(0);
        CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, flowKt__ZipKt$combine$5$1, flowKt__ZipKt$combine$5$2, interfaceC35446e);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$2(InterfaceC36951e[] interfaceC36951eArr, InterfaceC39214p interfaceC39214p) {
        this.f137046a = interfaceC36951eArr;
        this.f137047b = interfaceC39214p;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        InterfaceC36951e[] interfaceC36951eArr = this.f137046a;
        C35645f0.m144283w();
        FlowKt__ZipKt$combine$5$1 flowKt__ZipKt$combine$5$1 = new FlowKt__ZipKt$combine$5$1(this.f137046a);
        C35645f0.m144283w();
        Object objM152254a = CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, flowKt__ZipKt$combine$5$1, new FlowKt__ZipKt$combine$5$2(this.f137047b, null), interfaceC35446e);
        return objM152254a == C35460b.m143544l() ? objM152254a : C35487h2.f133515a;
    }
}
