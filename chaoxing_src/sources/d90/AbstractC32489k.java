package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32489k<E> extends AbstractC32493m<E> {

    /* renamed from: W0 */
    public static final long f125709W0 = C32496n0.m132328a(AbstractC32489k.class, "consumerIndex");

    /* renamed from: V0 */
    public volatile long f125710V0;

    /* renamed from: u */
    public final boolean m132324u(long j11, long j12) {
        return C32496n0.f125761a.compareAndSwapLong(this, f125709W0, j11, j12);
    }

    /* renamed from: w */
    public final long m132325w() {
        return this.f125710V0;
    }

    public AbstractC32489k(int i11) {
        super(i11);
    }
}
