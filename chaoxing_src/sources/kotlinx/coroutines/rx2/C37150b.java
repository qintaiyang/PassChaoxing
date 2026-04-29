package kotlinx.coroutines.rx2;

import java.util.concurrent.CancellationException;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C37095l0;
import org.jetbrains.annotations.NotNull;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.rx2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37150b {
    /* renamed from: a */
    public static final void m152899a(@NotNull Throwable th2, @NotNull InterfaceC35450i interfaceC35450i) {
        if (th2 instanceof CancellationException) {
            return;
        }
        try {
            C41128a.m166350Y(th2);
        } catch (Throwable th3) {
            C36585s.m149258a(th2, th3);
            C37095l0.m152673b(interfaceC35450i, th2);
        }
    }
}
