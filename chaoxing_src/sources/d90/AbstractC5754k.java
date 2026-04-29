package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5754k<E> extends AbstractC5758m<E> {

    /* renamed from: W0 */
    public static final long f17934W0 = C5761n0.m19310a(AbstractC5754k.class, "consumerIndex");

    /* renamed from: V0 */
    public volatile long f17935V0;

    /* renamed from: u */
    public final boolean m19306u(long j9, long j10) {
        return C5761n0.f17986a.compareAndSwapLong(this, f17934W0, j9, j10);
    }

    /* renamed from: w */
    public final long m19307w() {
        return this.f17935V0;
    }

    public AbstractC5754k(int i9) {
        super(i9);
    }
}
