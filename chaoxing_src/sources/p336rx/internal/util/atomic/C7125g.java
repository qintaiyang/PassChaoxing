package p336rx.internal.util.atomic;

import d90.C5763p;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7125g<T> implements Queue<T> {

    /* renamed from: i */
    public static final int f22297i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j */
    public static final Object f22298j = new Object();

    /* renamed from: a */
    public final AtomicLong f22299a;

    /* renamed from: b */
    public int f22300b;

    /* renamed from: c */
    public long f22301c;

    /* renamed from: d */
    public int f22302d;

    /* renamed from: e */
    public AtomicReferenceArray<Object> f22303e;

    /* renamed from: f */
    public int f22304f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f22305g;

    /* renamed from: h */
    public final AtomicLong f22306h;

    /* renamed from: d */
    public static int m23714d(long j9, int i9) {
        return m23713c(((int) j9) & i9);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public final void m23717a(int i9) {
        this.f22300b = Math.min(i9 / 4, f22297i);
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(T t9) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public final long m23718e() {
        return this.f22306h.get();
    }

    @Override // java.util.Queue
    public T element() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public final long m23719f() {
        return this.f22299a.get();
    }

    /* renamed from: h */
    public final long m23720h() {
        return this.f22306h.get();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final long m23722l() {
        return this.f22299a.get();
    }

    /* renamed from: m */
    public final T m23723m(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9) {
        this.f22305g = atomicReferenceArray;
        return (T) m23715i(atomicReferenceArray, m23714d(j9, i9));
    }

    /* renamed from: n */
    public final T m23724n(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9) {
        this.f22305g = atomicReferenceArray;
        int iM23714d = m23714d(j9, i9);
        T t9 = (T) m23715i(atomicReferenceArray, iM23714d);
        if (t9 == null) {
            return null;
        }
        m23726r(j9 + 1);
        m23716s(atomicReferenceArray, iM23714d, null);
        return t9;
    }

    @Override // java.util.Queue
    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22305g;
        long jM23718e = m23718e();
        int i9 = this.f22304f;
        T t9 = (T) m23715i(atomicReferenceArray, m23714d(jM23718e, i9));
        return t9 == f22298j ? m23723m(m23721k(atomicReferenceArray), jM23718e, i9) : t9;
    }

    @Override // java.util.Queue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22305g;
        long jM23718e = m23718e();
        int i9 = this.f22304f;
        int iM23714d = m23714d(jM23718e, i9);
        T t9 = (T) m23715i(atomicReferenceArray, iM23714d);
        boolean z9 = t9 == f22298j;
        if (t9 == null || z9) {
            if (z9) {
                return m23724n(m23721k(atomicReferenceArray), jM23718e, i9);
            }
            return null;
        }
        m23726r(jM23718e + 1);
        m23716s(atomicReferenceArray, iM23714d, null);
        return t9;
    }

    /* renamed from: r */
    public final void m23726r(long j9) {
        this.f22306h.lazySet(j9);
    }

    @Override // java.util.Queue
    public T remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: u */
    public final void m23728u(long j9) {
        this.f22299a.lazySet(j9);
    }

    /* renamed from: w */
    public final boolean m23729w(AtomicReferenceArray<Object> atomicReferenceArray, T t9, long j9, int i9) {
        m23728u(j9 + 1);
        m23716s(atomicReferenceArray, i9, t9);
        return true;
    }

    public C7125g(int i9) {
        int iM19318b = C5763p.m19318b(Math.max(8, i9));
        int i10 = iM19318b - 1;
        this.f22299a = new AtomicLong();
        this.f22306h = new AtomicLong();
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM19318b + 1);
        this.f22303e = atomicReferenceArray;
        this.f22302d = i10;
        m23717a(iM19318b);
        this.f22305g = atomicReferenceArray;
        this.f22304f = i10;
        this.f22301c = iM19318b - 2;
        m23728u(0L);
    }

    /* renamed from: i */
    public static <E> Object m23715i(AtomicReferenceArray<Object> atomicReferenceArray, int i9) {
        return atomicReferenceArray.get(i9);
    }

    /* renamed from: s */
    public static void m23716s(AtomicReferenceArray<Object> atomicReferenceArray, int i9, Object obj) {
        atomicReferenceArray.lazySet(i9, obj);
    }

    @Override // java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        if (m23722l() == m23720h()) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public final AtomicReferenceArray<Object> m23721k(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) m23715i(atomicReferenceArray, m23713c(atomicReferenceArray.length() - 1));
    }

    /* renamed from: o */
    public final void m23725o(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9, T t9, long j10) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f22303e = atomicReferenceArray2;
        this.f22301c = (j10 + j9) - 1;
        m23728u(j9 + 1);
        m23716s(atomicReferenceArray2, i9, t9);
        m23727t(atomicReferenceArray, atomicReferenceArray2);
        m23716s(atomicReferenceArray, i9, f22298j);
    }

    @Override // java.util.Queue
    public boolean offer(T t9) {
        t9.getClass();
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22303e;
        long jM23719f = m23719f();
        int i9 = this.f22302d;
        int iM23714d = m23714d(jM23719f, i9);
        if (jM23719f < this.f22301c) {
            return m23729w(atomicReferenceArray, t9, jM23719f, iM23714d);
        }
        long j9 = this.f22300b + jM23719f;
        if (m23715i(atomicReferenceArray, m23714d(j9, i9)) == null) {
            this.f22301c = j9 - 1;
            return m23729w(atomicReferenceArray, t9, jM23719f, iM23714d);
        }
        if (m23715i(atomicReferenceArray, m23714d(jM23719f + 1, i9)) != null) {
            return m23729w(atomicReferenceArray, t9, jM23719f, iM23714d);
        }
        m23725o(atomicReferenceArray, jM23719f, iM23714d, t9, i9);
        return true;
    }

    @Override // java.util.Collection
    public int size() {
        long jM23720h = m23720h();
        while (true) {
            long jM23722l = m23722l();
            long jM23720h2 = m23720h();
            if (jM23720h == jM23720h2) {
                return (int) (jM23722l - jM23720h2);
            }
            jM23720h = jM23720h2;
        }
    }

    /* renamed from: t */
    public final void m23727t(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m23716s(atomicReferenceArray, m23713c(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: c */
    public static int m23713c(int i9) {
        return i9;
    }
}
