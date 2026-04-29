package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.C37069s0;
import kotlinx.coroutines.internal.C37073u0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37188n {

    /* renamed from: g */
    public static final int f137474g = 0;

    /* renamed from: h */
    public static final int f137475h = 1;

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public static final String f137468a = C37069s0.m152569e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* renamed from: b */
    @InterfaceC38922g
    public static final long f137469b = C37073u0.m152583f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* renamed from: c */
    @InterfaceC38922g
    public static final int f137470c = C37073u0.m152582e("kotlinx.coroutines.scheduler.core.pool.size", C41577u.m168385u(C37069s0.m152565a(), 2), 1, 0, 8, null);

    /* renamed from: d */
    @InterfaceC38922g
    public static final int f137471d = C37073u0.m152582e("kotlinx.coroutines.scheduler.max.pool.size", CoroutineScheduler.f137435v, 0, CoroutineScheduler.f137435v, 4, null);

    /* renamed from: e */
    @InterfaceC38922g
    public static final long f137472e = TimeUnit.SECONDS.toNanos(C37073u0.m152583f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* renamed from: f */
    @InterfaceC38922g
    @NotNull
    public static AbstractC37183i f137473f = C37181g.f137461a;

    /* renamed from: i */
    @InterfaceC38922g
    @NotNull
    public static final InterfaceC37185k f137476i = new C37186l(0);

    /* renamed from: j */
    @InterfaceC38922g
    @NotNull
    public static final InterfaceC37185k f137477j = new C37186l(1);

    /* renamed from: a */
    public static final boolean m152989a(@NotNull AbstractRunnableC37184j abstractRunnableC37184j) {
        return abstractRunnableC37184j.taskContext.mo152981f0() == 1;
    }
}
