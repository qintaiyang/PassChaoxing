package y50;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC35370d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41570n extends AbstractC35370d1 {

    /* renamed from: a */
    public final long f150989a;

    /* renamed from: b */
    public final long f150990b;

    /* renamed from: c */
    public boolean f150991c;

    /* renamed from: d */
    public long f150992d;

    /* renamed from: a */
    public final long m168221a() {
        return this.f150989a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f150991c;
    }

    @Override // kotlin.collections.AbstractC35370d1
    public long nextLong() {
        long j11 = this.f150992d;
        if (j11 != this.f150990b) {
            this.f150992d = this.f150989a + j11;
            return j11;
        }
        if (!this.f150991c) {
            throw new NoSuchElementException();
        }
        this.f150991c = false;
        return j11;
    }

    public C41570n(long j11, long j12, long j13) {
        this.f150989a = j13;
        this.f150990b = j12;
        boolean z11 = false;
        if (j13 <= 0 ? j11 >= j12 : j11 <= j12) {
            z11 = true;
        }
        this.f150991c = z11;
        this.f150992d = z11 ? j11 : j12;
    }
}
