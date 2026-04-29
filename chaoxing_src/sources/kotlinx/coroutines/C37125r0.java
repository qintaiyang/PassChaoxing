package kotlinx.coroutines;

import kotlin.C35328a1;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37054l;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDebugStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugStrings.kt\nkotlinx/coroutines/DebugStringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
/* renamed from: kotlinx.coroutines.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37125r0 {
    @NotNull
    /* renamed from: c */
    public static final String m152750c(@NotNull InterfaceC35446e<?> interfaceC35446e) {
        Object objM170506constructorimpl;
        if (interfaceC35446e instanceof C37054l) {
            return interfaceC35446e.toString();
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(interfaceC35446e + '@' + m152749b(interfaceC35446e));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl) != null) {
            objM170506constructorimpl = interfaceC35446e.getClass().getName() + '@' + m152749b(interfaceC35446e);
        }
        return (String) objM170506constructorimpl;
    }

    @NotNull
    /* renamed from: a */
    public static final String m152748a(@NotNull Object obj) {
        return obj.getClass().getSimpleName();
    }

    @NotNull
    /* renamed from: b */
    public static final String m152749b(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }
}
