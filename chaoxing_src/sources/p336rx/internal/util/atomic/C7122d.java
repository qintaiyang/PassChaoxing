package p336rx.internal.util.atomic;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7122d<E> extends AbstractC7119a<E> {

    /* renamed from: g */
    public static final Integer f22282g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: c */
    public final AtomicLong f22283c;

    /* renamed from: d */
    public long f22284d;

    /* renamed from: e */
    public final AtomicLong f22285e;

    /* renamed from: f */
    public final int f22286f;

    /* renamed from: o */
    public final long m23691o() {
        return this.f22285e.get();
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<E> atomicReferenceArray = this.f22278a;
        int i9 = this.f22279b;
        long j9 = this.f22283c.get();
        int iM23674c = m23674c(j9, i9);
        if (j9 >= this.f22284d) {
            long j10 = this.f22286f + j9;
            if (m23678h(atomicReferenceArray, m23674c(j10, i9)) == null) {
                this.f22284d = j10;
            } else if (m23678h(atomicReferenceArray, iM23674c) != null) {
                return false;
            }
        }
        m23680k(atomicReferenceArray, iM23674c, e10);
        m23694t(j9 + 1);
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return m23677f(m23673a(this.f22285e.get()));
    }

    @Override // java.util.Queue
    public E poll() {
        long j9 = this.f22285e.get();
        int iM23673a = m23673a(j9);
        AtomicReferenceArray<E> atomicReferenceArray = this.f22278a;
        E eM23678h = m23678h(atomicReferenceArray, iM23673a);
        if (eM23678h == null) {
            return null;
        }
        m23680k(atomicReferenceArray, iM23673a, null);
        m23693s(j9 + 1);
        return eM23678h;
    }

    /* renamed from: r */
    public final long m23692r() {
        return this.f22283c.get();
    }

    /* renamed from: s */
    public final void m23693s(long j9) {
        this.f22285e.lazySet(j9);
    }

    /* renamed from: t */
    public final void m23694t(long j9) {
        this.f22283c.lazySet(j9);
    }

    public C7122d(int i9) {
        super(i9);
        this.f22283c = new AtomicLong();
        this.f22285e = new AtomicLong();
        this.f22286f = Math.min(i9 / 4, f22282g.intValue());
    }

    @Override // p336rx.internal.util.atomic.AbstractC7119a, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        if (m23692r() == m23691o()) {
            return true;
        }
        return false;
    }

    @Override // p336rx.internal.util.atomic.AbstractC7119a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long jM23691o = m23691o();
        while (true) {
            long jM23692r = m23692r();
            long jM23691o2 = m23691o();
            if (jM23691o == jM23691o2) {
                return (int) (jM23692r - jM23691o2);
            }
            jM23691o = jM23691o2;
        }
    }
}
