package kotlinx.coroutines;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37222u0<T> extends InterfaceC36798c2 {
    @NotNull
    /* renamed from: c0 */
    InterfaceC37199e<T> mo153158c0();

    @InterfaceC37170s1
    @Nullable
    Throwable getCompletionExceptionOrNull();

    @InterfaceC37170s1
    /* renamed from: h */
    T mo153159h();

    @Nullable
    /* renamed from: i */
    Object mo153160i(@NotNull InterfaceC35446e<? super T> interfaceC35446e);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.u0$a */
    public static final class a {
        /* renamed from: b */
        public static <T, R> R m153162b(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
            return (R) InterfaceC36798c2.a.m151164d(interfaceC37222u0, r11, interfaceC39214p);
        }

        @Nullable
        /* renamed from: c */
        public static <T, E extends InterfaceC35450i.b> E m153163c(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, @NotNull InterfaceC35450i.c<E> cVar) {
            return (E) InterfaceC36798c2.a.m151165e(interfaceC37222u0, cVar);
        }

        @NotNull
        /* renamed from: d */
        public static <T> InterfaceC35450i m153164d(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, @NotNull InterfaceC35450i.c<?> cVar) {
            return InterfaceC36798c2.a.m151168h(interfaceC37222u0, cVar);
        }

        @NotNull
        /* renamed from: e */
        public static <T> InterfaceC35450i m153165e(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, @NotNull InterfaceC35450i interfaceC35450i) {
            return InterfaceC36798c2.a.m151169i(interfaceC37222u0, interfaceC35450i);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: f */
        public static <T> InterfaceC36798c2 m153166f(@NotNull InterfaceC37222u0<? extends T> interfaceC37222u0, @NotNull InterfaceC36798c2 interfaceC36798c2) {
            return InterfaceC36798c2.a.m151170j(interfaceC37222u0, interfaceC36798c2);
        }
    }
}
