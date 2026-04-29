package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlinx.coroutines.scheduling.CoroutineScheduler;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37106n1 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC37091k1 m152695a() {
        return new C37012g(Thread.currentThread());
    }

    @InterfaceC36762y0
    @InterfaceC37238y0
    @InterfaceC37239y1
    /* renamed from: b */
    public static final boolean m152696b(@NotNull Thread thread) {
        if (thread instanceof CoroutineScheduler.C37174c) {
            return ((CoroutineScheduler.C37174c) thread).isIo();
        }
        return false;
    }

    @InterfaceC37239y1
    /* renamed from: d */
    public static final long m152698d() {
        AbstractC37091k1 abstractC37091k1M151749a = C36855e3.f136889a.m151749a();
        if (abstractC37091k1M151749a != null) {
            return abstractC37091k1M151749a.processNextEvent();
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: c */
    public static final void m152697c(@NotNull InterfaceC39199a<C35487h2> interfaceC39199a) {
        interfaceC39199a.invoke();
    }

    @InterfaceC36762y0
    @InterfaceC37238y0
    @InterfaceC37239y1
    /* renamed from: e */
    public static final long m152699e() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof CoroutineScheduler.C37174c) {
            return ((CoroutineScheduler.C37174c) threadCurrentThread).runSingleTask();
        }
        throw new IllegalStateException("Expected CoroutineScheduler.Worker, but got " + threadCurrentThread);
    }
}
