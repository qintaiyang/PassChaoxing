package d90;

import com.umeng.analytics.pro.C30777bt;
import java.util.Iterator;
import p933rx.internal.util.InterfaceC39920m;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32484h0<E> extends AbstractC32488j0<E> implements InterfaceC32499q {

    /* renamed from: w */
    public static final long f125687w;

    /* renamed from: x */
    public static final long f125688x;

    /* renamed from: y */
    public static final long f125689y;

    /* renamed from: z */
    public static final int f125690z;

    /* renamed from: v */
    public static final int f125686v = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: A */
    public static final Object f125685A = new Object();

    /* renamed from: f */
    public static long m132308f(long j11, long j12) {
        return m132307e(j11 & j12);
    }

    /* renamed from: k */
    public final E[] m132315k(E[] eArr) {
        return (E[]) ((Object[]) m132309i(eArr, m132307e(eArr.length - 1)));
    }

    /* renamed from: o */
    public final void m132319o(E[] eArr, long j11, long j12, E e11, long j13) {
        E[] eArr2 = (E[]) new Object[eArr.length];
        this.f125742e = eArr2;
        this.f125740c = (j13 + j11) - 1;
        m132310s(eArr2, j12, e11);
        m132321t(eArr, eArr2);
        m132310s(eArr, j12, f125685A);
        m132322u(j11 + 1);
    }

    /* renamed from: t */
    public final void m132321t(E[] eArr, E[] eArr2) {
        m132310s(eArr, m132307e(eArr.length - 1), eArr2);
    }

    static {
        Unsafe unsafe = C32496n0.f125761a;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            f125690z = 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            f125690z = 3;
        }
        f125689y = unsafe.arrayBaseOffset(Object[].class);
        try {
            f125687w = unsafe.objectFieldOffset(AbstractC32494m0.class.getDeclaredField("a"));
            try {
                f125688x = unsafe.objectFieldOffset(AbstractC32488j0.class.getDeclaredField(C30777bt.f117964aN));
            } catch (NoSuchFieldException e11) {
                InternalError internalError = new InternalError();
                internalError.initCause(e11);
                throw internalError;
            }
        } catch (NoSuchFieldException e12) {
            InternalError internalError2 = new InternalError();
            internalError2.initCause(e12);
            throw internalError2;
        }
    }

    /* renamed from: e */
    public static long m132307e(long j11) {
        return f125689y + (j11 << f125690z);
    }

    /* renamed from: i */
    public static <E> Object m132309i(E[] eArr, long j11) {
        return C32496n0.f125761a.getObjectVolatile(eArr, j11);
    }

    /* renamed from: s */
    public static void m132310s(Object[] objArr, long j11, Object obj) {
        C32496n0.f125761a.putOrderedObject(objArr, j11, obj);
    }

    /* renamed from: d */
    public final void m132313d(int i11) {
        this.f125739b = Math.min(i11 / 4, f125686v);
    }

    /* renamed from: h */
    public final long m132314h() {
        return C32496n0.f125761a.getLongVolatile(this, f125688x);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final long m132316l() {
        return C32496n0.f125761a.getLongVolatile(this, f125687w);
    }

    /* renamed from: m */
    public final E m132317m(E[] eArr, long j11, long j12) {
        this.f125692t = eArr;
        return (E) m132309i(eArr, m132308f(j11, j12));
    }

    /* renamed from: n */
    public final E m132318n(E[] eArr, long j11, long j12) {
        this.f125692t = eArr;
        long jM132308f = m132308f(j11, j12);
        E e11 = (E) m132309i(eArr, jM132308f);
        if (e11 == null) {
            return null;
        }
        m132310s(eArr, jM132308f, null);
        m132320r(j11 + 1);
        return e11;
    }

    @Override // java.util.Queue
    public final boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.f125742e;
        long j11 = this.f125758a;
        long j12 = this.f125741d;
        long jM132308f = m132308f(j11, j12);
        if (j11 < this.f125740c) {
            return m132323w(eArr, e11, j11, jM132308f);
        }
        long j13 = this.f125739b + j11;
        if (m132309i(eArr, m132308f(j13, j12)) == null) {
            this.f125740c = j13 - 1;
            return m132323w(eArr, e11, j11, jM132308f);
        }
        if (m132309i(eArr, m132308f(j11 + 1, j12)) != null) {
            return m132323w(eArr, e11, j11, jM132308f);
        }
        m132319o(eArr, j11, jM132308f, e11, j12);
        return true;
    }

    @Override // java.util.Queue
    public final E peek() {
        E[] eArr = this.f125692t;
        long j11 = this.f125708u;
        long j12 = this.f125691s;
        E e11 = (E) m132309i(eArr, m132308f(j11, j12));
        return e11 == f125685A ? m132317m(m132315k(eArr), j11, j12) : e11;
    }

    @Override // java.util.Queue
    public final E poll() {
        E[] eArr = this.f125692t;
        long j11 = this.f125708u;
        long j12 = this.f125691s;
        long jM132308f = m132308f(j11, j12);
        E e11 = (E) m132309i(eArr, jM132308f);
        boolean z11 = e11 == f125685A;
        if (e11 == null || z11) {
            if (z11) {
                return m132318n(m132315k(eArr), j11, j12);
            }
            return null;
        }
        m132310s(eArr, jM132308f, null);
        m132320r(j11 + 1);
        return e11;
    }

    /* renamed from: r */
    public final void m132320r(long j11) {
        C32496n0.f125761a.putOrderedLong(this, f125688x, j11);
    }

    /* renamed from: u */
    public final void m132322u(long j11) {
        C32496n0.f125761a.putOrderedLong(this, f125687w, j11);
    }

    public C32484h0(int i11) {
        int iM132336b = C32498p.m132336b(i11);
        long j11 = iM132336b - 1;
        E[] eArr = (E[]) new Object[iM132336b + 1];
        this.f125742e = eArr;
        this.f125741d = j11;
        m132313d(iM132336b);
        this.f125692t = eArr;
        this.f125691s = j11;
        this.f125740c = j11 - 1;
        m132322u(0L);
    }

    @Override // d90.InterfaceC32499q
    /* renamed from: a */
    public long mo132311a() {
        return m132314h();
    }

    @Override // d90.InterfaceC32499q
    /* renamed from: c */
    public long mo132312c() {
        return m132316l();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        long jM132314h = m132314h();
        while (true) {
            long jM132316l = m132316l();
            long jM132314h2 = m132314h();
            if (jM132314h == jM132314h2) {
                return (int) (jM132316l - jM132314h2);
            }
            jM132314h = jM132314h2;
        }
    }

    /* renamed from: w */
    public final boolean m132323w(E[] eArr, E e11, long j11, long j12) {
        m132310s(eArr, j12, e11);
        m132322u(j11 + 1);
        return true;
    }
}
