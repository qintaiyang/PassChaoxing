package kotlinx.coroutines;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC37222u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37233x<T> extends InterfaceC37222u0<T> {
    /* renamed from: a */
    boolean mo153177a(@NotNull Throwable th2);

    /* renamed from: q */
    boolean mo153178q(T t11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.x$a */
    public static final class a {
        /* renamed from: b */
        public static <T, R> R m153180b(@NotNull InterfaceC37233x<T> interfaceC37233x, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
            return (R) InterfaceC37222u0.a.m153162b(interfaceC37233x, r11, interfaceC39214p);
        }

        @Nullable
        /* renamed from: c */
        public static <T, E extends InterfaceC35450i.b> E m153181c(@NotNull InterfaceC37233x<T> interfaceC37233x, @NotNull InterfaceC35450i.c<E> cVar) {
            return (E) InterfaceC37222u0.a.m153163c(interfaceC37233x, cVar);
        }

        @NotNull
        /* renamed from: d */
        public static <T> InterfaceC35450i m153182d(@NotNull InterfaceC37233x<T> interfaceC37233x, @NotNull InterfaceC35450i.c<?> cVar) {
            return InterfaceC37222u0.a.m153164d(interfaceC37233x, cVar);
        }

        @NotNull
        /* renamed from: e */
        public static <T> InterfaceC35450i m153183e(@NotNull InterfaceC37233x<T> interfaceC37233x, @NotNull InterfaceC35450i interfaceC35450i) {
            return InterfaceC37222u0.a.m153165e(interfaceC37233x, interfaceC35450i);
        }

        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @NotNull
        /* renamed from: f */
        public static <T> InterfaceC36798c2 m153184f(@NotNull InterfaceC37233x<T> interfaceC37233x, @NotNull InterfaceC36798c2 interfaceC36798c2) {
            return InterfaceC37222u0.a.m153166f(interfaceC37233x, interfaceC36798c2);
        }
    }
}
