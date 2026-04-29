package y50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* renamed from: y50.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41582z implements Iterator<C36760x1>, InterfaceC39452a {

    /* renamed from: a */
    public final long f151013a;

    /* renamed from: b */
    public boolean f151014b;

    /* renamed from: c */
    public final long f151015c;

    /* renamed from: d */
    public long f151016d;

    public /* synthetic */ C41582z(long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13);
    }

    public C41582z(long j11, long j12, long j13) {
        this.f151013a = j12;
        boolean z11 = false;
        int iCompare = Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE);
        if (j13 <= 0 ? iCompare >= 0 : iCompare <= 0) {
            z11 = true;
        }
        this.f151014b = z11;
        this.f151015c = C36760x1.m150955j(j13);
        this.f151016d = this.f151014b ? j11 : j12;
    }

    /* renamed from: a */
    public long m168419a() {
        long j11 = this.f151016d;
        if (j11 != this.f151013a) {
            this.f151016d = C36760x1.m150955j(this.f151015c + j11);
            return j11;
        }
        if (!this.f151014b) {
            throw new NoSuchElementException();
        }
        this.f151014b = false;
        return j11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f151014b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ C36760x1 next() {
        return C36760x1.m150942b(m168419a());
    }
}
