package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.InterfaceC37238y0;
import kotlinx.coroutines.internal.C37061o0;
import kotlinx.coroutines.selects.InterfaceC37201g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36825s<E> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.channels.s$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ boolean m151612a(InterfaceC36825s interfaceC36825s, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return interfaceC36825s.mo151191w(th2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
        /* renamed from: c */
        public static <E> boolean m151614c(@NotNull InterfaceC36825s<? super E> interfaceC36825s, E e11) throws Throwable {
            Object objMo151188e = interfaceC36825s.mo151188e(e11);
            if (C36816j.m151514m(objMo151188e)) {
                return true;
            }
            Throwable thM151507f = C36816j.m151507f(objMo151188e);
            if (thM151507f == null) {
                return false;
            }
            throw C37061o0.m152539o(thM151507f);
        }

        @InterfaceC37238y0
        /* renamed from: b */
        public static /* synthetic */ void m151613b() {
        }
    }

    @NotNull
    /* renamed from: c */
    InterfaceC37201g<E, InterfaceC36825s<E>> mo151282c();

    @NotNull
    /* renamed from: e */
    Object mo151188e(E e11);

    /* renamed from: m */
    void mo151299m(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l);

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC36765z0(expression = "trySend(element).isSuccess", imports = {}))
    boolean offer(E e11);

    /* renamed from: r */
    boolean mo151190r();

    /* renamed from: w */
    boolean mo151191w(@Nullable Throwable th2);

    @Nullable
    /* renamed from: x */
    Object mo151192x(E e11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);
}
