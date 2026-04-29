package p336rx.internal.util.atomic;

import d90.C5763p;
import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7119a<E> extends AbstractQueue<E> {

    /* renamed from: a */
    public final AtomicReferenceArray<E> f22278a;

    /* renamed from: b */
    public final int f22279b;

    /* renamed from: a */
    public final int m23673a(long j9) {
        return this.f22279b & ((int) j9);
    }

    /* renamed from: c */
    public final int m23674c(long j9, int i9) {
        return ((int) j9) & i9;
    }

    /* renamed from: d */
    public final E m23675d(int i9) {
        return this.f22278a.get(i9);
    }

    /* renamed from: f */
    public final E m23677f(int i9) {
        return m23678h(this.f22278a, i9);
    }

    /* renamed from: i */
    public final void m23679i(int i9, E e10) {
        this.f22278a.lazySet(i9, e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final void m23681l(int i9, E e10) {
        this.f22278a.lazySet(i9, e10);
    }

    public AbstractC7119a(int i9) {
        int iM19318b = C5763p.m19318b(i9);
        this.f22279b = iM19318b - 1;
        this.f22278a = new AtomicReferenceArray<>(iM19318b);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: e */
    public final E m23676e(AtomicReferenceArray<E> atomicReferenceArray, int i9) {
        return atomicReferenceArray.get(i9);
    }

    /* renamed from: h */
    public final E m23678h(AtomicReferenceArray<E> atomicReferenceArray, int i9) {
        return atomicReferenceArray.get(i9);
    }

    /* renamed from: k */
    public final void m23680k(AtomicReferenceArray<E> atomicReferenceArray, int i9, E e10) {
        atomicReferenceArray.lazySet(i9, e10);
    }

    /* renamed from: m */
    public final void m23682m(AtomicReferenceArray<E> atomicReferenceArray, int i9, E e10) {
        atomicReferenceArray.lazySet(i9, e10);
    }

    /* renamed from: n */
    public final void m23683n(AtomicReferenceArray<E> atomicReferenceArray, int i9, E e10) {
        atomicReferenceArray.set(i9, e10);
    }
}
