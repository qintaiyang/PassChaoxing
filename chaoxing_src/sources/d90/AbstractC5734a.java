package d90;

import java.util.Iterator;
import p336rx.internal.util.InterfaceC7137m;
import p336rx.internal.util.atomic.LinkedQueueNode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5734a<E> extends AbstractC5736b<E> {

    /* renamed from: K */
    public long f17781K;

    /* renamed from: L */
    public long f17782L;

    /* renamed from: M */
    public long f17783M;

    /* renamed from: N */
    public long f17784N;

    /* renamed from: O */
    public long f17785O;

    /* renamed from: P */
    public long f17786P;

    /* renamed from: Q */
    public long f17787Q;

    /* renamed from: R */
    public long f17788R;

    /* renamed from: S */
    public long f17789S;

    /* renamed from: T */
    public long f17790T;

    /* renamed from: U */
    public long f17791U;

    /* renamed from: V */
    public long f17792V;

    /* renamed from: W */
    public long f17793W;

    /* renamed from: X */
    public long f17794X;

    /* renamed from: Y */
    public long f17795Y;

    /* renamed from: Z */
    public long f17796Z;

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        if (m19271f() == m19274c()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        LinkedQueueNode<E> linkedQueueNodeLvNext;
        LinkedQueueNode<E> linkedQueueNodeM19271f = m19271f();
        LinkedQueueNode<E> linkedQueueNodeM19274c = m19274c();
        int i9 = 0;
        while (linkedQueueNodeM19271f != linkedQueueNodeM19274c && i9 < Integer.MAX_VALUE) {
            do {
                linkedQueueNodeLvNext = linkedQueueNodeM19271f.lvNext();
            } while (linkedQueueNodeLvNext == null);
            i9++;
            linkedQueueNodeM19271f = linkedQueueNodeLvNext;
        }
        return i9;
    }
}
