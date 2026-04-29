package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C32487j<E> extends AbstractC32489k<E> {

    /* renamed from: X0 */
    public long f125693X0;

    /* renamed from: Y0 */
    public long f125694Y0;

    /* renamed from: Z0 */
    public long f125695Z0;

    /* renamed from: a1 */
    public long f125696a1;

    /* renamed from: b1 */
    public long f125697b1;

    /* renamed from: c1 */
    public long f125698c1;

    /* renamed from: d1 */
    public long f125699d1;

    /* renamed from: e1 */
    public long f125700e1;

    /* renamed from: f1 */
    public long f125701f1;

    /* renamed from: g1 */
    public long f125702g1;

    /* renamed from: h1 */
    public long f125703h1;

    /* renamed from: i1 */
    public long f125704i1;

    /* renamed from: j1 */
    public long f125705j1;

    /* renamed from: k1 */
    public long f125706k1;

    /* renamed from: l1 */
    public long f125707l1;

    public C32487j(int i11) {
        super(Math.max(2, i11));
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public boolean offer(E e11) {
        long[] jArr;
        C32487j<E> c32487j = this;
        if (e11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        long j11 = c32487j.f125661q + 1;
        long[] jArr2 = c32487j.f125684w;
        long j12 = Long.MAX_VALUE;
        while (true) {
            long jM132327t = c32487j.m132327t();
            long j13 = j11;
            long jM132304n = c32487j.m132304n(jM132327t);
            long jM132305o = c32487j.m132305o(jArr2, jM132304n) - jM132327t;
            if (jM132305o == 0) {
                long j14 = jM132327t + 1;
                if (c32487j.m132326s(jM132327t, j14)) {
                    c32487j.m132302l(c32487j.m132294a(jM132327t), e11);
                    c32487j.m132306r(jArr2, jM132304n, j14);
                    return true;
                }
                jArr = jArr2;
            } else {
                jArr = jArr2;
                if (jM132305o < 0) {
                    long j15 = jM132327t - j13;
                    if (j15 <= j12) {
                        long jM132325w = m132325w();
                        if (j15 <= jM132325w) {
                            return false;
                        }
                        j12 = jM132325w;
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            jArr2 = jArr;
            j11 = j13;
            c32487j = this;
        }
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public E poll() {
        C32487j<E> c32487j = this;
        long[] jArr = c32487j.f125684w;
        long jM132327t = -1;
        while (true) {
            long jM132325w = c32487j.m132325w();
            long j11 = jM132327t;
            long jM132304n = c32487j.m132304n(jM132325w);
            long j12 = jM132325w + 1;
            long jM132305o = c32487j.m132305o(jArr, jM132304n) - j12;
            if (jM132305o != 0) {
                if (jM132305o < 0 && jM132325w >= j11) {
                    jM132327t = m132327t();
                    if (jM132325w == jM132327t) {
                        return null;
                    }
                }
                c32487j = this;
            } else if (c32487j.m132324u(jM132325w, j12)) {
                long jM132294a = c32487j.m132294a(jM132325w);
                E eM132296d = c32487j.m132296d(jM132294a);
                c32487j.m132302l(jM132294a, null);
                c32487j.m132306r(jArr, jM132304n, jM132325w + c32487j.f125661q + 1);
                return eM132296d;
            }
            jM132327t = j11;
            c32487j = this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC32485i
    public boolean isEmpty() {
        if (m132325w() == m132327t()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public E peek() {
        long jM132325w;
        E eM132296d;
        do {
            jM132325w = m132325w();
            eM132296d = m132296d(m132294a(jM132325w));
            if (eM132296d != null) {
                break;
            }
        } while (jM132325w != m132327t());
        return eM132296d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC32485i
    public int size() {
        long jM132325w = m132325w();
        while (true) {
            long jM132327t = m132327t();
            long jM132325w2 = m132325w();
            if (jM132325w == jM132325w2) {
                return (int) (jM132327t - jM132325w2);
            }
            jM132325w = jM132325w2;
        }
    }
}
