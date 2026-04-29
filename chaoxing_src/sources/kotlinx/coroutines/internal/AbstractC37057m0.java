package kotlinx.coroutines.internal;

import androidx.core.internal.view.SupportMenu;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37122q2;
import kotlinx.coroutines.internal.AbstractC37057m0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/Segment\n+ 2 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n*L\n1#1,269:1\n252#2,4:270\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/Segment\n*L\n225#1:270,4\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37057m0<S extends AbstractC37057m0<S>> extends AbstractC37044g<S> implements InterfaceC37122q2 {

    /* renamed from: d */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137210d = AtomicIntegerFieldUpdater.newUpdater(AbstractC37057m0.class, "cleanedAndPointers");

    /* renamed from: c */
    @InterfaceC38922g
    public final long f137211c;

    @InterfaceC38939x
    private volatile int cleanedAndPointers;

    /* renamed from: p */
    public abstract int mo151524p();

    /* renamed from: q */
    public abstract void mo151525q(int i11, @Nullable Throwable th2, @NotNull InterfaceC35450i interfaceC35450i);

    @Override // kotlinx.coroutines.internal.AbstractC37044g
    /* renamed from: h */
    public boolean mo152482h() {
        return f137210d.get(this) == mo151524p() && !m152483i();
    }

    /* renamed from: o */
    public final boolean m152503o() {
        return f137210d.addAndGet(this, SupportMenu.CATEGORY_MASK) == mo151524p() && !m152483i();
    }

    /* renamed from: r */
    public final void m152504r() {
        if (f137210d.incrementAndGet(this) == mo151524p()) {
            m152486l();
        }
    }

    /* renamed from: s */
    public final boolean m152505s() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137210d;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 == mo151524p() && !m152483i()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 65536 + i11));
        return true;
    }

    public AbstractC37057m0(long j11, @Nullable S s11, int i11) {
        super(s11);
        this.f137211c = j11;
        this.cleanedAndPointers = i11 << 16;
    }
}
