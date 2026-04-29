package p933rx.internal.util.atomic;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39905d<E> extends AbstractC39902a<E> {

    /* renamed from: g */
    public static final Integer f145506g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: c */
    public final AtomicLong f145507c;

    /* renamed from: d */
    public long f145508d;

    /* renamed from: e */
    public final AtomicLong f145509e;

    /* renamed from: f */
    public final int f145510f;

    /* renamed from: o */
    public final long m162137o() {
        return this.f145509e.get();
    }

    @Override // java.util.Queue
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<E> atomicReferenceArray = this.f145502a;
        int i11 = this.f145503b;
        long j11 = this.f145507c.get();
        int iM162120c = m162120c(j11, i11);
        if (j11 >= this.f145508d) {
            long j12 = this.f145510f + j11;
            if (m162124h(atomicReferenceArray, m162120c(j12, i11)) == null) {
                this.f145508d = j12;
            } else if (m162124h(atomicReferenceArray, iM162120c) != null) {
                return false;
            }
        }
        m162126k(atomicReferenceArray, iM162120c, e11);
        m162140t(j11 + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return m162123f(m162119a(this.f145509e.get()));
    }

    @Override // java.util.Queue
    public E poll() {
        long j11 = this.f145509e.get();
        int iM162119a = m162119a(j11);
        AtomicReferenceArray<E> atomicReferenceArray = this.f145502a;
        E eM162124h = m162124h(atomicReferenceArray, iM162119a);
        if (eM162124h == null) {
            return null;
        }
        m162126k(atomicReferenceArray, iM162119a, null);
        m162139s(j11 + 1);
        return eM162124h;
    }

    /* renamed from: r */
    public final long m162138r() {
        return this.f145507c.get();
    }

    /* renamed from: s */
    public final void m162139s(long j11) {
        this.f145509e.lazySet(j11);
    }

    /* renamed from: t */
    public final void m162140t(long j11) {
        this.f145507c.lazySet(j11);
    }

    public C39905d(int i11) {
        super(i11);
        this.f145507c = new AtomicLong();
        this.f145509e = new AtomicLong();
        this.f145510f = Math.min(i11 / 4, f145506g.intValue());
    }

    @Override // p933rx.internal.util.atomic.AbstractC39902a, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        if (m162138r() == m162137o()) {
            return true;
        }
        return false;
    }

    @Override // p933rx.internal.util.atomic.AbstractC39902a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long jM162137o = m162137o();
        while (true) {
            long jM162138r = m162138r();
            long jM162137o2 = m162137o();
            if (jM162137o == jM162137o2) {
                return (int) (jM162138r - jM162137o2);
            }
            jM162137o = jM162137o2;
        }
    }
}
