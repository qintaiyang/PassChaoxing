package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35364c<T> implements Iterator<T>, InterfaceC39452a {

    /* renamed from: a */
    public int f133412a;

    /* renamed from: b */
    @Nullable
    public T f133413b;

    /* renamed from: a */
    public abstract void mo142463a();

    /* renamed from: c */
    public final void m142464c() {
        this.f133412a = 2;
    }

    /* renamed from: h */
    public final boolean m142466h() {
        this.f133412a = 3;
        mo142463a();
        return this.f133412a == 1;
    }

    /* renamed from: d */
    public final void m142465d(T t11) {
        this.f133413b = t11;
        this.f133412a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i11 = this.f133412a;
        if (i11 == 0) {
            return m142466h();
        }
        if (i11 == 1) {
            return true;
        }
        if (i11 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public T next() {
        int i11 = this.f133412a;
        if (i11 == 1) {
            this.f133412a = 0;
            return this.f133413b;
        }
        if (i11 == 2 || !m142466h()) {
            throw new NoSuchElementException();
        }
        this.f133412a = 0;
        return this.f133413b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
