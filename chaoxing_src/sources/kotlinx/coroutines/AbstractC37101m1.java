package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.C35487h2;
import kotlinx.coroutines.AbstractC37096l1;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37101m1 extends AbstractC37091k1 {
    @NotNull
    public abstract Thread getThread();

    public void reschedule(long j11, @NotNull AbstractC37096l1.c cVar) {
        RunnableC37169s0.INSTANCE.schedule(j11, cVar);
    }

    public final void unpark() {
        C35487h2 c35487h2;
        Thread thread = getThread();
        if (Thread.currentThread() != thread) {
            AbstractC36790b abstractC36790bM151149b = C36795c.m151149b();
            if (abstractC36790bM151149b != null) {
                abstractC36790bM151149b.m151123g(thread);
                c35487h2 = C35487h2.f133515a;
            } else {
                c35487h2 = null;
            }
            if (c35487h2 == null) {
                LockSupport.unpark(thread);
            }
        }
    }
}
