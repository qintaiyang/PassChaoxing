package d90;

import p933rx.internal.util.InterfaceC39920m;
import p933rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32477e<E> extends AbstractC32473c<E> {

    /* renamed from: r */
    public static final long f125640r = C32496n0.m132328a(AbstractC32477e.class, "producerNode");

    /* renamed from: q */
    public LinkedQueueNode<E> f125641q;

    /* renamed from: a */
    public final LinkedQueueNode<E> m132291a() {
        return this.f125641q;
    }

    /* renamed from: c */
    public final LinkedQueueNode<E> m132292c() {
        return (LinkedQueueNode) C32496n0.f125761a.getObjectVolatile(this, f125640r);
    }

    /* renamed from: d */
    public final void m132293d(LinkedQueueNode<E> linkedQueueNode) {
        this.f125641q = linkedQueueNode;
    }
}
