package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC36798c2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35700o(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.s2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37171s2 extends InterfaceC36798c2 {
    @InterfaceC37239y1
    @NotNull
    CancellationException getChildJobCancellationCause();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.s2$a */
    public static final class a {
        /* renamed from: b */
        public static <R> R m152936b(@NotNull InterfaceC37171s2 interfaceC37171s2, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
            return (R) InterfaceC36798c2.a.m151164d(interfaceC37171s2, r11, interfaceC39214p);
        }

        @Nullable
        /* renamed from: c */
        public static <E extends InterfaceC35450i.b> E m152937c(@NotNull InterfaceC37171s2 interfaceC37171s2, @NotNull InterfaceC35450i.c<E> cVar) {
            return (E) InterfaceC36798c2.a.m151165e(interfaceC37171s2, cVar);
        }

        @NotNull
        /* renamed from: d */
        public static InterfaceC35450i m152938d(@NotNull InterfaceC37171s2 interfaceC37171s2, @NotNull InterfaceC35450i.c<?> cVar) {
            return InterfaceC36798c2.a.m151168h(interfaceC37171s2, cVar);
        }

        @NotNull
        /* renamed from: e */
        public static InterfaceC35450i m152939e(@NotNull InterfaceC37171s2 interfaceC37171s2, @NotNull InterfaceC35450i interfaceC35450i) {
            return InterfaceC36798c2.a.m151169i(interfaceC37171s2, interfaceC35450i);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: f */
        public static InterfaceC36798c2 m152940f(@NotNull InterfaceC37171s2 interfaceC37171s2, @NotNull InterfaceC36798c2 interfaceC36798c2) {
            return InterfaceC36798c2.a.m151170j(interfaceC37171s2, interfaceC36798c2);
        }
    }
}
