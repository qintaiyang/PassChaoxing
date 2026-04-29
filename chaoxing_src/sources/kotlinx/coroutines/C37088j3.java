package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37088j3 implements InterfaceC39210l<Throwable, C35487h2> {

    /* renamed from: d */
    @NotNull
    public static final AtomicIntegerFieldUpdater f137279d = AtomicIntegerFieldUpdater.newUpdater(C37088j3.class, "_state");

    @InterfaceC38939x
    private volatile int _state;

    /* renamed from: a */
    @NotNull
    public final InterfaceC36798c2 f137280a;

    /* renamed from: b */
    public final Thread f137281b = Thread.currentThread();

    /* renamed from: c */
    @Nullable
    public InterfaceC37014g1 f137282c;

    /* renamed from: a */
    public final void m152663a() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137279d;
        while (true) {
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m152664b(i11);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (f137279d.compareAndSet(this, i11, 1)) {
                InterfaceC37014g1 interfaceC37014g1 = this.f137282c;
                if (interfaceC37014g1 != null) {
                    interfaceC37014g1.dispose();
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: b */
    public final Void m152664b(int i11) {
        throw new IllegalStateException(("Illegal state " + i11).toString());
    }

    /* renamed from: e */
    public void m152665e(@Nullable Throwable th2) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = f137279d;
        do {
            i11 = atomicIntegerFieldUpdater2.get(this);
            if (i11 != 0) {
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    return;
                }
                m152664b(i11);
                throw new KotlinNothingValueException();
            }
            atomicIntegerFieldUpdater = f137279d;
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 2));
        this.f137281b.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    /* renamed from: g */
    public final void m152666g() {
        int i11;
        this.f137282c = this.f137280a.invokeOnCompletion(true, true, this);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f137279d;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 != 0) {
                if (i11 == 2 || i11 == 3) {
                    return;
                }
                m152664b(i11);
                throw new KotlinNothingValueException();
            }
        } while (!f137279d.compareAndSet(this, i11, 0));
    }

    @Override // q50.InterfaceC39210l
    public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
        m152665e(th2);
        return C35487h2.f133515a;
    }

    public C37088j3(@NotNull InterfaceC36798c2 interfaceC36798c2) {
        this.f137280a = interfaceC36798c2;
    }

    /* renamed from: f */
    private final void m152662f(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, InterfaceC39210l<? super Integer, C35487h2> interfaceC39210l, Object obj) {
        while (true) {
            interfaceC39210l.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }
}
