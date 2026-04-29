package d90;

import java.util.Iterator;
import p933rx.internal.util.InterfaceC39920m;
import p933rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32469a<E> extends AbstractC32471b<E> {

    /* renamed from: K */
    public long f125556K;

    /* renamed from: L */
    public long f125557L;

    /* renamed from: M */
    public long f125558M;

    /* renamed from: N */
    public long f125559N;

    /* renamed from: O */
    public long f125560O;

    /* renamed from: P */
    public long f125561P;

    /* renamed from: Q */
    public long f125562Q;

    /* renamed from: R */
    public long f125563R;

    /* renamed from: S */
    public long f125564S;

    /* renamed from: T */
    public long f125565T;

    /* renamed from: U */
    public long f125566U;

    /* renamed from: V */
    public long f125567V;

    /* renamed from: W */
    public long f125568W;

    /* renamed from: X */
    public long f125569X;

    /* renamed from: Y */
    public long f125570Y;

    /* renamed from: Z */
    public long f125571Z;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (m132289f() == m132292c()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM132289f = m132289f();
        LinkedQueueNode<E> linkedQueueNodeM132292c = m132292c();
        int i11 = 0;
        while (linkedQueueNodeM132289f != linkedQueueNodeM132292c && i11 < Integer.MAX_VALUE) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM132289f.lvNext();
            } while (linkedQueueNodeLvNext == null);
            i11++;
            linkedQueueNodeM132289f = linkedQueueNodeLvNext;
        }
        return i11;
    }
}
