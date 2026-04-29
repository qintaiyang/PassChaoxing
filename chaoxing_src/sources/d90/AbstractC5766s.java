package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5766s<E> extends AbstractC5768u<E> {

    /* renamed from: C0 */
    public static final long f17988C0 = C5761n0.m19310a(AbstractC5766s.class, "consumerIndex");

    /* renamed from: c0 */
    public volatile long f17989c0;

    /* renamed from: r */
    public final boolean m19319r(long j9, long j10) {
        return C5761n0.f17986a.compareAndSwapLong(this, f17988C0, j9, j10);
    }

    /* renamed from: s */
    public final long m19320s() {
        return this.f17989c0;
    }

    public AbstractC5766s(int i9) {
        super(i9);
    }
}
