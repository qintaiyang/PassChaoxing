package kotlinx.coroutines.sync;

import e50.C32727a;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.AbstractC37057m0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,397:1\n371#1,2:398\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n384#1:398,2\n*E\n"})
/* renamed from: kotlinx.coroutines.sync.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37216c extends AbstractC37057m0<C37216c> {

    /* renamed from: e */
    @NotNull
    public final AtomicReferenceArray f137564e;

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + this.f137211c + ", hashCode=" + hashCode() + ']';
    }

    @NotNull
    /* renamed from: v */
    public final AtomicReferenceArray m153151v() {
        return this.f137564e;
    }

    public C37216c(long j11, @Nullable C37216c c37216c, int i11) {
        super(j11, c37216c, i11);
        this.f137564e = new AtomicReferenceArray(SemaphoreKt.f137563f);
    }

    @Override // kotlinx.coroutines.internal.AbstractC37057m0
    /* renamed from: p */
    public int mo151524p() {
        return SemaphoreKt.f137563f;
    }

    @Override // kotlinx.coroutines.internal.AbstractC37057m0
    /* renamed from: q */
    public void mo151525q(int i11, @Nullable Throwable th2, @NotNull InterfaceC35450i interfaceC35450i) {
        m153151v().set(i11, SemaphoreKt.f137562e);
        m152504r();
    }

    /* renamed from: t */
    public final boolean m153149t(int i11, @Nullable Object obj, @Nullable Object obj2) {
        return C32727a.m133099a(m153151v(), i11, obj, obj2);
    }

    @Nullable
    /* renamed from: u */
    public final Object m153150u(int i11) {
        return m153151v().get(i11);
    }

    @Nullable
    /* renamed from: w */
    public final Object m153152w(int i11, @Nullable Object obj) {
        return m153151v().getAndSet(i11, obj);
    }

    /* renamed from: x */
    public final void m153153x(int i11, @Nullable Object obj) {
        m153151v().set(i11, obj);
    }
}
