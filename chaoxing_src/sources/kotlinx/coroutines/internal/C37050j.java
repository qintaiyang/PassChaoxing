package kotlinx.coroutines.internal;

import java.util.Iterator;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.InterfaceC37090k0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37050j {
    /* renamed from: a */
    public static final void m152493a(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Throwable th2) {
        Iterator<InterfaceC37090k0> it = C37048i.m152490b().iterator();
        while (it.hasNext()) {
            try {
                it.next().mo151102v(interfaceC35450i, th2);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th3) {
                C37048i.m152491c(C37095l0.m152674c(th2, th3));
            }
        }
        try {
            C36585s.m149258a(th2, new DiagnosticCoroutineContextException(interfaceC35450i));
        } catch (Throwable unused2) {
        }
        C37048i.m152491c(th2);
    }
}
