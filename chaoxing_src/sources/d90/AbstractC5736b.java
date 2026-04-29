package d90;

import p336rx.internal.util.InterfaceC7137m;
import p336rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5736b<E> extends AbstractC5740d<E> {

    /* renamed from: J */
    public static final long f17799J = C5761n0.m19310a(AbstractC5736b.class, "consumerNode");

    /* renamed from: I */
    public LinkedQueueNode<E> f17800I;

    /* renamed from: e */
    public final LinkedQueueNode<E> m19270e() {
        return this.f17800I;
    }

    /* renamed from: f */
    public final LinkedQueueNode<E> m19271f() {
        return (LinkedQueueNode) C5761n0.f17986a.getObjectVolatile(this, f17799J);
    }

    /* renamed from: h */
    public final void m19272h(LinkedQueueNode<E> linkedQueueNode) {
        this.f17800I = linkedQueueNode;
    }
}
