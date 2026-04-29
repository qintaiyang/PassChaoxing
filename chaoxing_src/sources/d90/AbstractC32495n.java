package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32495n<E> extends AbstractC32491l<E> {

    /* renamed from: P */
    public static final long f125759P = C32496n0.m132328a(AbstractC32495n.class, "producerIndex");

    /* renamed from: O */
    public volatile long f125760O;

    /* renamed from: s */
    public final boolean m132326s(long j11, long j12) {
        return C32496n0.f125761a.compareAndSwapLong(this, f125759P, j11, j12);
    }

    /* renamed from: t */
    public final long m132327t() {
        return this.f125760O;
    }

    public AbstractC32495n(int i11) {
        super(i11);
    }
}
