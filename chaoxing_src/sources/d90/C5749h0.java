package d90;

import java.util.Iterator;
import p336rx.internal.util.InterfaceC7137m;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5749h0<E> extends AbstractC5753j0<E> implements InterfaceC5764q {

    /* renamed from: w */
    public static final long f17912w;

    /* renamed from: x */
    public static final long f17913x;

    /* renamed from: y */
    public static final long f17914y;

    /* renamed from: z */
    public static final int f17915z;

    /* renamed from: v */
    public static final int f17911v = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: A */
    public static final Object f17910A = new Object();

    /* renamed from: f */
    public static long m19290f(long j9, long j10) {
        return m19289e(j9 & j10);
    }

    /* renamed from: k */
    public final E[] m19297k(E[] eArr) {
        return (E[]) ((Object[]) m19291i(eArr, m19289e(eArr.length - 1)));
    }

    /* renamed from: o */
    public final void m19301o(E[] eArr, long j9, long j10, E e10, long j11) {
        E[] eArr2 = (E[]) new Object[eArr.length];
        this.f17967e = eArr2;
        this.f17965c = (j11 + j9) - 1;
        m19292s(eArr2, j10, e10);
        m19303t(eArr, eArr2);
        m19292s(eArr, j10, f17910A);
        m19304u(j9 + 1);
    }

    /* renamed from: t */
    public final void m19303t(E[] eArr, E[] eArr2) {
        m19292s(eArr, m19289e(eArr.length - 1), eArr2);
    }

    static {
        Unsafe unsafe = C5761n0.f17986a;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            f17915z = 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            f17915z = 3;
        }
        f17914y = unsafe.arrayBaseOffset(Object[].class);
        try {
            f17912w = unsafe.objectFieldOffset(AbstractC5759m0.class.getDeclaredField("a"));
            try {
                f17913x = unsafe.objectFieldOffset(AbstractC5753j0.class.getDeclaredField("u"));
            } catch (NoSuchFieldException e10) {
                InternalError internalError = new InternalError();
                internalError.initCause(e10);
                throw internalError;
            }
        } catch (NoSuchFieldException e11) {
            InternalError internalError2 = new InternalError();
            internalError2.initCause(e11);
            throw internalError2;
        }
    }

    /* renamed from: e */
    public static long m19289e(long j9) {
        return f17914y + (j9 << f17915z);
    }

    /* renamed from: i */
    public static <E> Object m19291i(E[] eArr, long j9) {
        return C5761n0.f17986a.getObjectVolatile(eArr, j9);
    }

    /* renamed from: s */
    public static void m19292s(Object[] objArr, long j9, Object obj) {
        C5761n0.f17986a.putOrderedObject(objArr, j9, obj);
    }

    /* renamed from: d */
    public final void m19295d(int i9) {
        this.f17964b = Math.min(i9 / 4, f17911v);
    }

    /* renamed from: h */
    public final long m19296h() {
        return C5761n0.f17986a.getLongVolatile(this, f17913x);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final long m19298l() {
        return C5761n0.f17986a.getLongVolatile(this, f17912w);
    }

    /* renamed from: m */
    public final E m19299m(E[] eArr, long j9, long j10) {
        this.f17917t = eArr;
        return (E) m19291i(eArr, m19290f(j9, j10));
    }

    /* renamed from: n */
    public final E m19300n(E[] eArr, long j9, long j10) {
        this.f17917t = eArr;
        long jM19290f = m19290f(j9, j10);
        E e10 = (E) m19291i(eArr, jM19290f);
        if (e10 == null) {
            return null;
        }
        m19292s(eArr, jM19290f, null);
        m19302r(j9 + 1);
        return e10;
    }

    @Override // java.util.Queue
    public final boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.f17967e;
        long j9 = this.f17983a;
        long j10 = this.f17966d;
        long jM19290f = m19290f(j9, j10);
        if (j9 < this.f17965c) {
            return m19305w(eArr, e10, j9, jM19290f);
        }
        long j11 = this.f17964b + j9;
        if (m19291i(eArr, m19290f(j11, j10)) == null) {
            this.f17965c = j11 - 1;
            return m19305w(eArr, e10, j9, jM19290f);
        }
        if (m19291i(eArr, m19290f(j9 + 1, j10)) != null) {
            return m19305w(eArr, e10, j9, jM19290f);
        }
        m19301o(eArr, j9, jM19290f, e10, j10);
        return true;
    }

    @Override // java.util.Queue
    public final E peek() {
        E[] eArr = this.f17917t;
        long j9 = this.f17933u;
        long j10 = this.f17916s;
        E e10 = (E) m19291i(eArr, m19290f(j9, j10));
        return e10 == f17910A ? m19299m(m19297k(eArr), j9, j10) : e10;
    }

    @Override // java.util.Queue
    public final E poll() {
        E[] eArr = this.f17917t;
        long j9 = this.f17933u;
        long j10 = this.f17916s;
        long jM19290f = m19290f(j9, j10);
        E e10 = (E) m19291i(eArr, jM19290f);
        boolean z9 = e10 == f17910A;
        if (e10 == null || z9) {
            if (z9) {
                return m19300n(m19297k(eArr), j9, j10);
            }
            return null;
        }
        m19292s(eArr, jM19290f, null);
        m19302r(j9 + 1);
        return e10;
    }

    /* renamed from: r */
    public final void m19302r(long j9) {
        C5761n0.f17986a.putOrderedLong(this, f17913x, j9);
    }

    /* renamed from: u */
    public final void m19304u(long j9) {
        C5761n0.f17986a.putOrderedLong(this, f17912w, j9);
    }

    public C5749h0(int i9) {
        int iM19318b = C5763p.m19318b(i9);
        long j9 = iM19318b - 1;
        E[] eArr = (E[]) new Object[iM19318b + 1];
        this.f17967e = eArr;
        this.f17966d = j9;
        m19295d(iM19318b);
        this.f17917t = eArr;
        this.f17916s = j9;
        this.f17965c = j9 - 1;
        m19304u(0L);
    }

    @Override // d90.InterfaceC5764q
    /* renamed from: a */
    public long mo19293a() {
        return m19296h();
    }

    @Override // d90.InterfaceC5764q
    /* renamed from: c */
    public long mo19294c() {
        return m19298l();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long jM19296h = m19296h();
        while (true) {
            long jM19298l = m19298l();
            long jM19296h2 = m19296h();
            if (jM19296h == jM19296h2) {
                return (int) (jM19298l - jM19296h2);
            }
            jM19296h = jM19296h2;
        }
    }

    /* renamed from: w */
    public final boolean m19305w(E[] eArr, E e10, long j9, long j10) {
        m19292s(eArr, j10, e10);
        m19304u(j9 + 1);
        return true;
    }
}
