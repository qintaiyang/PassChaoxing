package kotlinx.coroutines.selects;

import j50.InterfaceC35066i;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.InterfaceC37170s1;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.selects.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37196b<R> {
    /* renamed from: a */
    void mo153039a(@NotNull InterfaceC37197c interfaceC37197c, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l);

    /* renamed from: b */
    <Q> void mo153040b(@NotNull InterfaceC37199e<? extends Q> interfaceC37199e, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p);

    /* renamed from: e */
    <P, Q> void mo153041e(@NotNull InterfaceC37201g<? super P, ? extends Q> interfaceC37201g, P p11, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p);

    /* renamed from: f */
    <P, Q> void mo153042f(@NotNull InterfaceC37201g<? super P, ? extends Q> interfaceC37201g, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p);

    @InterfaceC35066i
    @InterfaceC37170s1
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @InterfaceC36765z0(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    /* renamed from: i */
    void mo153045i(long j11, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.selects.b$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static <R, P, Q> void m153078a(@NotNull InterfaceC37196b<? super R> interfaceC37196b, @NotNull InterfaceC37201g<? super P, ? extends Q> interfaceC37201g, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
            interfaceC37196b.mo153041e(interfaceC37201g, null, interfaceC39214p);
        }

        @InterfaceC35066i
        @InterfaceC37170s1
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @InterfaceC36765z0(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
        /* renamed from: b */
        public static <R> void m153079b(@NotNull InterfaceC37196b<? super R> interfaceC37196b, long j11, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
            C37195a.m153076a(interfaceC37196b, j11, interfaceC39210l);
        }
    }
}
