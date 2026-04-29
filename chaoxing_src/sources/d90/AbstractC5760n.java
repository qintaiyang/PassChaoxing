package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5760n<E> extends AbstractC5756l<E> {

    /* renamed from: P */
    public static final long f17984P = C5761n0.m19310a(AbstractC5760n.class, "producerIndex");

    /* renamed from: O */
    public volatile long f17985O;

    /* renamed from: s */
    public final boolean m19308s(long j9, long j10) {
        return C5761n0.f17986a.compareAndSwapLong(this, f17984P, j9, j10);
    }

    /* renamed from: t */
    public final long m19309t() {
        return this.f17985O;
    }

    public AbstractC5760n(int i9) {
        super(i9);
    }
}
