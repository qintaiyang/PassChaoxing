package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32500r<E> extends AbstractC32504v<E> {
    @Override // java.util.Queue, d90.InterfaceC32485i
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.f125662r;
        long j11 = this.f125661q;
        long jM132339n = m132339n();
        long jM132294a = m132294a(jM132339n);
        if (m132299h(eArr, jM132294a) != null) {
            if (jM132339n - m132338s() > j11) {
                return false;
            }
            while (m132299h(eArr, jM132294a) != null) {
            }
        }
        m132303m(eArr, jM132294a, e11);
        m132340o(jM132339n + 1);
        return true;
    }

    public C32500r(int i11) {
        super(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC32485i
    public boolean isEmpty() {
        if (m132338s() == m132339n()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public E peek() {
        E eM132298f;
        long jM132341t = m132341t();
        do {
            long jM132338s = m132338s();
            if (jM132338s >= jM132341t) {
                long jM132339n = m132339n();
                if (jM132338s >= jM132339n) {
                    return null;
                }
                m132342u(jM132339n);
            }
            eM132298f = m132298f(m132294a(jM132338s));
        } while (eM132298f == null);
        return eM132298f;
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public E poll() {
        long jM132338s;
        long jM132341t = m132341t();
        do {
            jM132338s = m132338s();
            if (jM132338s >= jM132341t) {
                long jM132339n = m132339n();
                if (jM132338s >= jM132339n) {
                    return null;
                }
                m132342u(jM132339n);
            }
        } while (!m132337r(jM132338s, 1 + jM132338s));
        long jM132294a = m132294a(jM132338s);
        E[] eArr = this.f125662r;
        E eM132297e = m132297e(eArr, jM132294a);
        m132301k(eArr, jM132294a, null);
        return eM132297e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC32485i
    public int size() {
        long jM132338s = m132338s();
        while (true) {
            long jM132339n = m132339n();
            long jM132338s2 = m132338s();
            if (jM132338s == jM132338s2) {
                return (int) (jM132339n - jM132338s2);
            }
            jM132338s = jM132338s2;
        }
    }
}
