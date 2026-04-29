package d90;

import p933rx.internal.util.InterfaceC39920m;
import p933rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32471b<E> extends AbstractC32475d<E> {

    /* renamed from: J */
    public static final long f125574J = C32496n0.m132328a(AbstractC32471b.class, "consumerNode");

    /* renamed from: I */
    public LinkedQueueNode<E> f125575I;

    /* renamed from: e */
    public final LinkedQueueNode<E> m132288e() {
        return this.f125575I;
    }

    /* renamed from: f */
    public final LinkedQueueNode<E> m132289f() {
        return (LinkedQueueNode) C32496n0.f125761a.getObjectVolatile(this, f125574J);
    }

    /* renamed from: h */
    public final void m132290h(LinkedQueueNode<E> linkedQueueNode) {
        this.f125575I = linkedQueueNode;
    }
}
