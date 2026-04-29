package d90;

import p336rx.internal.util.InterfaceC7137m;
import p336rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5742e<E> extends AbstractC5738c<E> {

    /* renamed from: r */
    public static final long f17865r = C5761n0.m19310a(AbstractC5742e.class, "producerNode");

    /* renamed from: q */
    public LinkedQueueNode<E> f17866q;

    /* renamed from: a */
    public final LinkedQueueNode<E> m19273a() {
        return this.f17866q;
    }

    /* renamed from: c */
    public final LinkedQueueNode<E> m19274c() {
        return (LinkedQueueNode) C5761n0.f17986a.getObjectVolatile(this, f17865r);
    }

    /* renamed from: d */
    public final void m19275d(LinkedQueueNode<E> linkedQueueNode) {
        this.f17866q = linkedQueueNode;
    }
}
