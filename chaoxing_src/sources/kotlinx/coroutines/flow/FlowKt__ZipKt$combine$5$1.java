package kotlinx.coroutines.flow;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$1\n*L\n1#1,332:1\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ZipKt$combine$5$1<T> extends Lambda implements InterfaceC39199a<T[]> {
    final /* synthetic */ InterfaceC36951e<T>[] $flows;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combine$5$1(InterfaceC36951e<? extends T>[] interfaceC36951eArr) {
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
