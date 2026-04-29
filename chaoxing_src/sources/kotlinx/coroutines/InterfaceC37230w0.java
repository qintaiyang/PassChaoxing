package kotlinx.coroutines;

import h50.C33548f;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37230w0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,162:1\n314#2,11:163\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n*L\n30#1:163,11\n*E\n"})
    /* renamed from: kotlinx.coroutines.w0$a */
    public static final class a {
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
        @Nullable
        /* renamed from: a */
        public static Object m153174a(@NotNull InterfaceC37230w0 interfaceC37230w0, long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            if (j11 <= 0) {
                return C35487h2.f133515a;
            }
            C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
            c37114p.initCancellability();
            interfaceC37230w0.scheduleResumeAfterDelay(j11, c37114p);
            Object result = c37114p.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(interfaceC35446e);
            }
            return result == C35460b.m143544l() ? result : C35487h2.f133515a;
        }

        @NotNull
        /* renamed from: b */
        public static InterfaceC37014g1 m153175b(@NotNull InterfaceC37230w0 interfaceC37230w0, long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
            return C37218t0.m153154a().invokeOnTimeout(j11, runnable, interfaceC35450i);
        }
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @Nullable
    Object delay(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    @NotNull
    InterfaceC37014g1 invokeOnTimeout(long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i);

    void scheduleResumeAfterDelay(long j11, @NotNull InterfaceC37109o<? super C35487h2> interfaceC37109o);
}
