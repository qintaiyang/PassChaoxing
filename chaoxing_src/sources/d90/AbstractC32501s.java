package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32501s<E> extends AbstractC32503u<E> {

    /* renamed from: C0 */
    public static final long f125763C0 = C32496n0.m132328a(AbstractC32501s.class, "consumerIndex");

    /* renamed from: c0 */
    public volatile long f125764c0;

    /* renamed from: r */
    public final boolean m132337r(long j11, long j12) {
        return C32496n0.f125761a.compareAndSwapLong(this, f125763C0, j11, j12);
    }

    /* renamed from: s */
    public final long m132338s() {
        return this.f125764c0;
    }

    public AbstractC32501s(int i11) {
        super(i11);
    }
}
