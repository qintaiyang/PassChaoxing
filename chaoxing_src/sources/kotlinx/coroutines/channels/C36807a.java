package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.C37116p1;
import kotlinx.coroutines.C37125r0;
import kotlinx.coroutines.InterfaceC36798c2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36807a<E> extends C36814h<E> implements InterfaceC36809c<E> {
    public C36807a(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC36813g<E> interfaceC36813g, boolean z11) {
        super(interfaceC35450i, interfaceC36813g, false, z11);
        initParentJob((InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0));
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean handleJobException(@NotNull Throwable th2) {
        C37095l0.m152673b(getContext(), th2);
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void onCancelling(@Nullable Throwable th2) {
        InterfaceC36813g<E> interfaceC36813gM151493k0 = m151493k0();
        CancellationException cancellationExceptionM152726a = null;
        if (th2 != null) {
            if (th2 instanceof CancellationException) {
                cancellationExceptionM152726a = (CancellationException) th2;
            }
            if (cancellationExceptionM152726a == null) {
                cancellationExceptionM152726a = C37116p1.m152726a(C37125r0.m152748a(this) + " was cancelled", th2);
            }
        }
        interfaceC36813gM151493k0.cancel(cancellationExceptionM152726a);
    }
}
