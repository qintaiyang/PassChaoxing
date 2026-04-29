package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5752j<E> extends AbstractC5754k<E> {

    /* renamed from: X0 */
    public long f17918X0;

    /* renamed from: Y0 */
    public long f17919Y0;

    /* renamed from: Z0 */
    public long f17920Z0;

    /* renamed from: a1 */
    public long f17921a1;

    /* renamed from: b1 */
    public long f17922b1;

    /* renamed from: c1 */
    public long f17923c1;

    /* renamed from: d1 */
    public long f17924d1;

    /* renamed from: e1 */
    public long f17925e1;

    /* renamed from: f1 */
    public long f17926f1;

    /* renamed from: g1 */
    public long f17927g1;

    /* renamed from: h1 */
    public long f17928h1;

    /* renamed from: i1 */
    public long f17929i1;

    /* renamed from: j1 */
    public long f17930j1;

    /* renamed from: k1 */
    public long f17931k1;

    /* renamed from: l1 */
    public long f17932l1;

    public C5752j(int i9) {
        super(Math.max(2, i9));
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public boolean offer(E e10) {
        long[] jArr;
        C5752j<E> c5752j = this;
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        long j9 = c5752j.f17886q + 1;
        long[] jArr2 = c5752j.f17909w;
        long j10 = Long.MAX_VALUE;
        while (true) {
            long jM19309t = c5752j.m19309t();
            long j11 = j9;
            long jM19286n = c5752j.m19286n(jM19309t);
            long jM19287o = c5752j.m19287o(jArr2, jM19286n) - jM19309t;
            if (jM19287o == 0) {
                long j12 = jM19309t + 1;
                if (c5752j.m19308s(jM19309t, j12)) {
                    c5752j.m19284l(c5752j.m19276a(jM19309t), e10);
                    c5752j.m19288r(jArr2, jM19286n, j12);
                    return true;
                }
                jArr = jArr2;
            } else {
                jArr = jArr2;
                if (jM19287o < 0) {
                    long j13 = jM19309t - j11;
                    if (j13 <= j10) {
                        long jM19307w = m19307w();
                        if (j13 <= jM19307w) {
                            return false;
                        }
                        j10 = jM19307w;
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            jArr2 = jArr;
            j9 = j11;
            c5752j = this;
        }
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public E poll() {
        C5752j<E> c5752j = this;
        long[] jArr = c5752j.f17909w;
        long jM19309t = -1;
        while (true) {
            long jM19307w = c5752j.m19307w();
            long j9 = jM19309t;
            long jM19286n = c5752j.m19286n(jM19307w);
            long j10 = jM19307w + 1;
            long jM19287o = c5752j.m19287o(jArr, jM19286n) - j10;
            if (jM19287o != 0) {
                if (jM19287o < 0 && jM19307w >= j9) {
                    jM19309t = m19309t();
                    if (jM19307w == jM19309t) {
                        return null;
                    }
                }
                c5752j = this;
            } else if (c5752j.m19306u(jM19307w, j10)) {
                long jM19276a = c5752j.m19276a(jM19307w);
                E eM19278d = c5752j.m19278d(jM19276a);
                c5752j.m19284l(jM19276a, null);
                c5752j.m19288r(jArr, jM19286n, jM19307w + c5752j.f17886q + 1);
                return eM19278d;
            }
            jM19309t = j9;
            c5752j = this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC5750i
    public boolean isEmpty() {
        if (m19307w() == m19309t()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public E peek() {
        long jM19307w;
        E eM19278d;
        do {
            jM19307w = m19307w();
            eM19278d = m19278d(m19276a(jM19307w));
            if (eM19278d != null) {
                break;
            }
        } while (jM19307w != m19309t());
        return eM19278d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC5750i
    public int size() {
        long jM19307w = m19307w();
        while (true) {
            long jM19309t = m19309t();
            long jM19307w2 = m19307w();
            if (jM19307w == jM19307w2) {
                return (int) (jM19309t - jM19307w2);
            }
            jM19307w = jM19307w2;
        }
    }
}
