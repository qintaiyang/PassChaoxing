package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37182h extends ExecutorCoroutineDispatcher {

    /* renamed from: b */
    public final int f137462b;

    /* renamed from: c */
    public final int f137463c;

    /* renamed from: d */
    public final long f137464d;

    /* renamed from: e */
    @NotNull
    public final String f137465e;

    /* renamed from: f */
    @NotNull
    public CoroutineScheduler f137466f;

    public C37182h() {
        this(0, 0, 0L, null, 15, null);
    }

    /* renamed from: p0 */
    public final synchronized void m152987p0(long j11) {
        this.f137466f.m152969x0(j11);
    }

    /* renamed from: q0 */
    public final synchronized void m152988q0() {
        this.f137466f.m152969x0(1000L);
        this.f137466f = m152984m0();
    }

    public /* synthetic */ C37182h(int i11, int i12, long j11, String str, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? C37188n.f137470c : i11, (i13 & 2) != 0 ? C37188n.f137471d : i12, (i13 & 4) != 0 ? C37188n.f137472e : j11, (i13 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    /* renamed from: m0 */
    private final CoroutineScheduler m152984m0() {
        return new CoroutineScheduler(this.f137462b, this.f137463c, this.f137464d, this.f137465e);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.f137466f.close();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        CoroutineScheduler.m152943l0(this.f137466f, runnable, null, false, 6, null);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        CoroutineScheduler.m152943l0(this.f137466f, runnable, null, true, 2, null);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    @NotNull
    /* renamed from: l0 */
    public Executor mo151022l0() {
        return this.f137466f;
    }

    /* renamed from: n0 */
    public final void m152985n0(@NotNull Runnable runnable, @NotNull InterfaceC37185k interfaceC37185k, boolean z11) {
        this.f137466f.m152953i0(runnable, interfaceC37185k, z11);
    }

    /* renamed from: o0 */
    public final void m152986o0() {
        m152988q0();
    }

    public C37182h(int i11, int i12, long j11, @NotNull String str) {
        this.f137462b = i11;
        this.f137463c = i12;
        this.f137464d = j11;
        this.f137465e = str;
        this.f137466f = m152984m0();
    }
}
