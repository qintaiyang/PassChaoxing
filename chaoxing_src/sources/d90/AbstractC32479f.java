package d90;

import java.util.Iterator;
import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32479f<E> extends AbstractC32481g<E> {

    /* renamed from: s */
    public static final int f125657s;

    /* renamed from: t */
    public static final int f125658t = 32;

    /* renamed from: u */
    public static final long f125659u;

    /* renamed from: v */
    public static final int f125660v;

    /* renamed from: q */
    public final long f125661q;

    /* renamed from: r */
    public final E[] f125662r;

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        f125657s = iIntValue;
        int iArrayIndexScale = C32496n0.f125761a.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            f125660v = iIntValue + 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            f125660v = iIntValue + 3;
        }
        f125659u = r1.arrayBaseOffset(Object[].class) + (32 << (f125660v - iIntValue));
    }

    /* renamed from: a */
    public final long m132294a(long j11) {
        return m132295c(j11, this.f125661q);
    }

    /* renamed from: c */
    public final long m132295c(long j11, long j12) {
        return f125659u + ((j11 & j12) << f125660v);
    }

    /* renamed from: d */
    public final E m132296d(long j11) {
        return m132297e(this.f125662r, j11);
    }

    /* renamed from: e */
    public final E m132297e(E[] eArr, long j11) {
        return (E) C32496n0.f125761a.getObject(eArr, j11);
    }

    /* renamed from: f */
    public final E m132298f(long j11) {
        return m132299h(this.f125662r, j11);
    }

    /* renamed from: h */
    public final E m132299h(E[] eArr, long j11) {
        return (E) C32496n0.f125761a.getObjectVolatile(eArr, j11);
    }

    /* renamed from: i */
    public final void m132300i(long j11, E e11) {
        m132301k(this.f125662r, j11, e11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: k */
    public final void m132301k(E[] eArr, long j11, E e11) {
        C32496n0.f125761a.putOrderedObject(eArr, j11, e11);
    }

    /* renamed from: l */
    public final void m132302l(long j11, E e11) {
        m132303m(this.f125662r, j11, e11);
    }

    /* renamed from: m */
    public final void m132303m(E[] eArr, long j11, E e11) {
        C32496n0.f125761a.putObject(eArr, j11, e11);
    }

    public AbstractC32479f(int i11) {
        int iM132336b = C32498p.m132336b(i11);
        this.f125661q = iM132336b - 1;
        this.f125662r = (E[]) new Object[(iM132336b << f125657s) + 64];
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }
}
