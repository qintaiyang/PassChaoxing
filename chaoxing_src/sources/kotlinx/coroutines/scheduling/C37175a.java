package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.scheduling.CoroutineScheduler;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37175a {
    @InterfaceC38925j(name = "isSchedulerWorker")
    /* renamed from: a */
    public static final boolean m152972a(@NotNull Thread thread) {
        return thread instanceof CoroutineScheduler.C37174c;
    }

    @InterfaceC38925j(name = "mayNotBlock")
    /* renamed from: b */
    public static final boolean m152973b(@NotNull Thread thread) {
        return (thread instanceof CoroutineScheduler.C37174c) && ((CoroutineScheduler.C37174c) thread).state == CoroutineScheduler.WorkerState.CPU_ACQUIRED;
    }
}
