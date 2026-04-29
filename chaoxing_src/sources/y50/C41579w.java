package y50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.C36649t1;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
/* renamed from: y50.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41579w implements Iterator<C36649t1>, InterfaceC39452a {

    /* renamed from: a */
    public final int f151003a;

    /* renamed from: b */
    public boolean f151004b;

    /* renamed from: c */
    public final int f151005c;

    /* renamed from: d */
    public int f151006d;

    public /* synthetic */ C41579w(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13);
    }

    public C41579w(int i11, int i12, int i13) {
        this.f151003a = i12;
        boolean z11 = false;
        int iCompare = Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE);
        if (i13 <= 0 ? iCompare >= 0 : iCompare <= 0) {
            z11 = true;
        }
        this.f151004b = z11;
        this.f151005c = C36649t1.m149667j(i13);
        this.f151006d = this.f151004b ? i11 : i12;
    }

    /* renamed from: a */
    public int m168407a() {
        int i11 = this.f151006d;
        if (i11 != this.f151003a) {
            this.f151006d = C36649t1.m149667j(this.f151005c + i11);
            return i11;
        }
        if (!this.f151004b) {
            throw new NoSuchElementException();
        }
        this.f151004b = false;
        return i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f151004b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ C36649t1 next() {
        return C36649t1.m149654b(m168407a());
    }
}
