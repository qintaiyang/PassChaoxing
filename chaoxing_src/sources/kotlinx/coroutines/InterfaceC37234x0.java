package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlinx.coroutines.InterfaceC37230w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37234x0 extends InterfaceC37230w0 {
    @NotNull
    /* renamed from: g */
    String m153185g(long j11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.x0$a */
    public static final class a {
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
        @Nullable
        /* renamed from: a */
        public static Object m153186a(@NotNull InterfaceC37234x0 interfaceC37234x0, long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objM153174a = InterfaceC37230w0.a.m153174a(interfaceC37234x0, j11, interfaceC35446e);
            if (objM153174a == C35460b.m143544l()) {
                return objM153174a;
            }
            return C35487h2.f133515a;
        }

        @NotNull
        /* renamed from: b */
        public static InterfaceC37014g1 m153187b(@NotNull InterfaceC37234x0 interfaceC37234x0, long j11, @NotNull Runnable runnable, @NotNull InterfaceC35450i interfaceC35450i) {
            return InterfaceC37230w0.a.m153175b(interfaceC37234x0, j11, runnable, interfaceC35450i);
        }
    }
}
