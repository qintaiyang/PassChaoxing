package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32483h<E> extends AbstractC32479f<E> {

    /* renamed from: x */
    public static final long f125682x;

    /* renamed from: y */
    public static final int f125683y;

    /* renamed from: w */
    public final long[] f125684w;

    static {
        if (8 != C32496n0.f125761a.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        f125683y = AbstractC32479f.f125657s + 3;
        f125682x = r0.arrayBaseOffset(long[].class) + (32 << (r3 - r2));
    }

    /* renamed from: n */
    public final long m132304n(long j11) {
        return f125682x + ((j11 & this.f125661q) << f125683y);
    }

    /* renamed from: o */
    public final long m132305o(long[] jArr, long j11) {
        return C32496n0.f125761a.getLongVolatile(jArr, j11);
    }

    /* renamed from: r */
    public final void m132306r(long[] jArr, long j11, long j12) {
        C32496n0.f125761a.putOrderedLong(jArr, j11, j12);
    }

    public AbstractC32483h(int i11) {
        super(i11);
        int i12 = (int) (this.f125661q + 1);
        this.f125684w = new long[(i12 << AbstractC32479f.f125657s) + 64];
        for (long j11 = 0; j11 < i12; j11++) {
            m132306r(this.f125684w, m132304n(j11), j11);
        }
    }
}
