package p933rx.internal.util.atomic;

import d90.C32498p;
import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39902a<E> extends AbstractQueue<E> {

    /* renamed from: a */
    public final AtomicReferenceArray<E> f145502a;

    /* renamed from: b */
    public final int f145503b;

    /* renamed from: a */
    public final int m162119a(long j11) {
        return this.f145503b & ((int) j11);
    }

    /* renamed from: c */
    public final int m162120c(long j11, int i11) {
        return ((int) j11) & i11;
    }

    /* renamed from: d */
    public final E m162121d(int i11) {
        return this.f145502a.get(i11);
    }

    /* renamed from: f */
    public final E m162123f(int i11) {
        return m162124h(this.f145502a, i11);
    }

    /* renamed from: i */
    public final void m162125i(int i11, E e11) {
        this.f145502a.lazySet(i11, e11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final void m162127l(int i11, E e11) {
        this.f145502a.lazySet(i11, e11);
    }

    public AbstractC39902a(int i11) {
        int iM132336b = C32498p.m132336b(i11);
        this.f145503b = iM132336b - 1;
        this.f145502a = new AtomicReferenceArray<>(iM132336b);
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
    public final E m162122e(AtomicReferenceArray<E> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    /* renamed from: h */
    public final E m162124h(AtomicReferenceArray<E> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    /* renamed from: k */
    public final void m162126k(AtomicReferenceArray<E> atomicReferenceArray, int i11, E e11) {
        atomicReferenceArray.lazySet(i11, e11);
    }

    /* renamed from: m */
    public final void m162128m(AtomicReferenceArray<E> atomicReferenceArray, int i11, E e11) {
        atomicReferenceArray.lazySet(i11, e11);
    }

    /* renamed from: n */
    public final void m162129n(AtomicReferenceArray<E> atomicReferenceArray, int i11, E e11) {
        atomicReferenceArray.set(i11, e11);
    }
}
